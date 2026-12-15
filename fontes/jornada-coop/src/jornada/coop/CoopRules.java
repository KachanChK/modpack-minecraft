package jornada.coop;

import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;
import java.util.Set;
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
    private static final Set<String> TREASURES = Set.of("bastion_treasure", "end_city_treasure", "ancient_city",
        "buried_treasure", "stronghold_library", "woodland_mansion", "shipwreck_treasure", "keep", "puzzle",
        "armory", "storage", "vault", "throne", "frosted_prison", "labyrinth", "treasure");
    private static final Set<String> STRUCTURE_LOOT_NAMESPACES = Set.of("medievalend","medieval_nether",
        "medieval_buildings","betterfortresses","betterdungeons","dungeonnowloading","cataclysm","structory",
        "towns_and_towers","nova_structures","alexscaves","twilightforest","mowziesmobs","born_in_chaos_v1");
    private int tables;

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
        boolean chest = TEMPLATE_TABLES.contains(id.toString()) || path.startsWith("chests/") || path.startsWith("chest/")
            || path.contains("/chests/") || path.startsWith("structures/") || path.startsWith("structure/");
        if (!chest && STRUCTURE_LOOT_NAMESPACES.contains(namespace)) {
            chest = path.contains("treasure") || path.contains("cache") || path.contains("chest")
                || path.startsWith("dungeon_loot/") || path.startsWith("barrels/");
        }
        if (!chest || path.startsWith("entities/") || path.startsWith("blocks/")) return;
        boolean excellent = TREASURES.stream().anyMatch(path::contains);
        var table = event.getTable();
        if (table.getPool("jornada_supplies") != null) return;
        table.addPool(pool("jornada_supplies","supplies",excellent ? 0.58f : 0.42f));
        table.addPool(pool("jornada_rare","rare",excellent ? 0.14f : 0.055f));
        if (excellent) table.addPool(pool("jornada_relic","relic",0.028f));
        if (namespace.equals("betterfortresses") && path.equals("chests/keep")) {
            table.addPool(LootPool.m_79043_().name("jornada_end_remastered_eye").m_165133_(ConstantValue.m_165692_(1))
                .m_79076_(LootTableReference.m_79776_(new ResourceLocation("endrem:minecraft/chests/nether_bridge")))
                .m_79082_());
        }
        tables++;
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
