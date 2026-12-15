package jornada.coop;

import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod("jornada_coop")
public final class CoopRules {
    private static final Logger LOG = LogUtils.getLogger();
    private static final Set<String> TEMPLATE_TABLES = templateTables();
    private static final String LABYRINTH = "chests/labyrinth/";
    private static final Set<String> LABYRINTH_COMBAT = Set.of("arrows", "flame_bow", "potion_bow");
    private static final Set<String> VILLAGE_WORKSHOPS = Set.of("armorer", "blacksmith", "weaponsmith", "toolsmith",
        "fletcher", "temple", "archery_range", "barracks", "village_wizard", "wandering_trader");
    private static final Set<String> TREASURES = Set.of("ancient_city", "buried_treasure", "stronghold_library",
        "woodland_mansion", "keep", "puzzle", "armory", "storage", "vault", "throne", "frosted_prison", "treasure");
    private static final Set<String> STRUCTURE_LOOT_NAMESPACES = Set.of("medievalend","medieval_nether",
        "medieval_buildings","betterfortresses","betterdungeons","dungeonnowloading","cataclysm","structory",
        "towns_and_towers","nova_structures","alexscaves","twilightforest","mowziesmobs","born_in_chaos_v1");
    private int tables;

    private enum ChestGrade {
        EXPLORATION("rpg_starter", .46f, .08f, .50f, .06f, .01f),
        VILLAGE("rpg_starter", .46f, .08f, .62f, .08f, .01f),
        WORKSHOP("rpg_starter", .48f, .12f, .78f, .12f, .015f),
        OUTPOST("rpg_adventurer", .50f, .12f, .72f, .13f, .025f),
        LABYRINTH_SUPPLIES("rpg_adventurer", .48f, .10f, .55f, .085f, .015f),
        LABYRINTH_ARMORY("rpg_adventurer", .50f, .14f, .73f, .13f, .025f),
        LABYRINTH_REWARD("rpg_adventurer", .58f, .17f, .85f, .22f, .06f),
        DUNGEON("rpg_adventurer", .52f, .14f, .70f, .11f, .025f),
        TREASURE("rpg_adventurer", .58f, .18f, .80f, .14f, .04f);

        private final String equipment;
        private final float supplies;
        private final float rare;
        private final float rpg;
        private final float strong;
        private final float legendary;

        ChestGrade(String equipment, float supplies, float rare, float rpg, float strong, float legendary) {
            this.equipment = equipment;
            this.supplies = supplies;
            this.rare = rare;
            this.rpg = rpg;
            this.strong = strong;
            this.legendary = legendary;
        }
    }

    public CoopRules() {
        var bus = MinecraftForge.EVENT_BUS;
        var bosses = new RaidBosses();
        bus.addListener(bosses::spawn);
        bus.addListener(bosses::tick);
        bus.addListener(bosses::bossDamage);
        bus.addListener(this::addChestLoot);
        bus.addListener(this::loaded);
    }

    private void loaded(ServerStartedEvent event) {
        LOG.info("Jornada Coop attached supplemental rolls to {} loot tables", tables);
    }

    private void addChestLoot(LootTableLoadEvent event) {
        var id = event.getName();
        var namespace = id.m_135827_();
        var path = id.m_135815_();
        if (namespace.equals("jornada_coop") || namespace.equals("endrem") || namespace.startsWith("lootintegration")) return;
        // The Labyrinth reward chest calls these tables several times to assemble its original loot.
        if (namespace.equals("dungeonnowloading") && path.startsWith(LABYRINTH + "rewards/")) return;
        boolean chest = TEMPLATE_TABLES.contains(id.toString()) || path.startsWith("chests/") || path.startsWith("chest/")
            || path.contains("/chests/") || path.startsWith("structures/") || path.startsWith("structure/");
        if (!chest && STRUCTURE_LOOT_NAMESPACES.contains(namespace)) {
            chest = path.contains("treasure") || path.contains("cache") || path.contains("chest")
                || path.startsWith("dungeon_loot/") || path.startsWith("barrels/");
        }
        if (!chest || path.startsWith("entities/") || path.startsWith("blocks/")) return;
        var table = event.getTable();
        if (table.getPool("jornada_supplies") != null) return;
        var grade = grade(namespace, path);
        table.addPool(pool("jornada_supplies", "supplies", grade.supplies));
        table.addPool(pool("jornada_rare", "rare", grade.rare));
        table.addPool(pool("jornada_rpg", grade.equipment, grade.rpg));
        table.addPool(pool("jornada_strong", "strong", grade.strong));
        table.addPool(pool("jornada_relic", "relic", grade.legendary));
        if (namespace.equals("betterfortresses") && path.equals("chests/keep")) {
            table.addPool(LootPool.m_79043_().name("jornada_end_remastered_eye").m_165133_(ConstantValue.m_165692_(1))
                .m_79076_(LootTableReference.m_79776_(new ResourceLocation("endrem:minecraft/chests/nether_bridge")))
                .m_79082_());
        }
        tables++;
    }

    private static ChestGrade grade(String namespace, String path) {
        if (namespace.equals("dungeonnowloading") && path.startsWith(LABYRINTH)) {
            var room = path.substring(LABYRINTH.length());
            if (room.equals("reward")) return ChestGrade.LABYRINTH_REWARD;
            return LABYRINTH_COMBAT.contains(room) ? ChestGrade.LABYRINTH_ARMORY : ChestGrade.LABYRINTH_SUPPLIES;
        }
        if (path.contains("outpost") || path.contains("illager_camp") || path.endsWith("/pillager_top")) {
            return ChestGrade.OUTPOST;
        }
        if (path.startsWith("village/") || path.startsWith("chests/village/") || path.contains("village_")
            || path.equals("chests/archery_range") || path.equals("chests/barracks")) {
            return VILLAGE_WORKSHOPS.stream().anyMatch(path::contains) ? ChestGrade.WORKSHOP : ChestGrade.VILLAGE;
        }
        if (TREASURES.stream().anyMatch(path::contains)) return ChestGrade.TREASURE;
        if (namespace.equals("betterdungeons") || path.contains("dungeon") || path.contains("crypt")
            || path.startsWith("top/")) return ChestGrade.DUNGEON;
        return ChestGrade.EXPLORATION;
    }

    private static LootPool pool(String key, String table, float chance) {
        return LootPool.m_79043_().name(key).m_165133_(ConstantValue.m_165692_(1))
            .m_79080_(LootItemRandomChanceCondition.m_81927_(chance))
            .m_79076_(LootTableReference.m_79776_(new ResourceLocation("jornada_coop","rewards/" + table)))
            .m_79082_();
    }

    private static Set<String> templateTables() {
        var stream = CoopRules.class.getResourceAsStream("/coop-template-loot.txt");
        if (stream == null) throw new IllegalStateException("Missing Jornada structure loot index");
        try (var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines().filter(line -> !line.isBlank()).collect(Collectors.toUnmodifiableSet());
        } catch (java.io.IOException failure) {
            throw new IllegalStateException("Unable to read Jornada structure loot index",failure);
        }
    }
}
