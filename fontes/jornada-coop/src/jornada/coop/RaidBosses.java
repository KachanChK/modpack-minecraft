package jornada.coop;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.registries.ForgeRegistries;

final class RaidBosses {
    private static final UUID EXTRA_HEALTH = UUID.fromString("255a54aa-6b63-49d7-bd80-248a02d36511");
    private static final Set<String> BOSSES = Set.of("minecraft:ender_dragon", "minecraft:wither",
        "cataclysm:ancient_remnant", "cataclysm:maledictus", "cataclysm:netherite_monstrosity",
        "cataclysm:ignis", "cataclysm:the_harbinger", "cataclysm:the_leviathan", "cataclysm:scylla",
        "cataclysm:ender_guardian", "cataclysm:clawdian", "cataclysm:ender_golem", "cataclysm:ignited_revenant",
        "twilightforest:naga", "twilightforest:lich", "twilightforest:minoshroom", "twilightforest:hydra",
        "twilightforest:knight_phantom", "twilightforest:ur_ghast", "twilightforest:alpha_yeti", "twilightforest:snow_queen",
        "mowziesmobs:ferrous_wroughtnaut", "mowziesmobs:frostmaw", "mowziesmobs:umvuthi",
        "bosses_of_mass_destruction:lich", "bosses_of_mass_destruction:void_blossom",
        "bosses_of_mass_destruction:gauntlet", "bosses_of_mass_destruction:obsidilith",
        "dungeonnowloading:chaos_spawner", "dungeonnowloading:fairkeeper_boros", "dungeonnowloading:fairkeeper_ouros",
        "alexscaves:magnetron", "alexscaves:luxtructosaurus", "alexscaves:forsaken", "alexscaves:gum_worm");
    private static final String SIZE = "JornadaRaidSize";
    private static final String PHASE = "JornadaRaidPhase";
    private static final String PULSE = "JornadaRaidPulse";
    private static final String CAP_FACTOR = "JornadaRaidCapFactor";

    private boolean raid(Entity entity) {
        var key = ForgeRegistries.ENTITY_TYPES.getKey(entity.m_6095_());
        return key != null && BOSSES.contains(key.toString());
    }

    void spawn(EntityJoinLevelEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getEntity() instanceof LivingEntity boss) || !raid(boss)) return;
        scale(boss, Math.max(1, activePlayers(level,boss,56).size()));
    }

    void tick(LivingEvent.LivingTickEvent event) {
        var boss = event.getEntity();
        if (boss.f_19797_ % 10 != 0 || !(boss.m_9236_() instanceof ServerLevel level)
                || !boss.getPersistentData().m_128441_(SIZE) || !boss.m_6084_()) return;
        var state = boss.getPersistentData();
        var party = activePlayers(level,boss,56);
        if (party.isEmpty()) return;
        scale(boss,party.size());
        int size = state.m_128451_(SIZE);
        if (size < 3) return;
        long now = level.m_46467_();
        long resolves = state.m_128454_(PULSE);
        if (resolves > 0 && now >= resolves) {
            state.m_128473_(PULSE);
            var nearby = activePlayers(level,boss,16);
            for (var player : nearby) {
                if (player.m_20280_(boss) > 81) continue;
                player.m_7292_(new MobEffectInstance(MobEffects.f_19597_,80,0));
                player.m_7292_(new MobEffectInstance(MobEffects.f_19613_,100,0));
            }
            drawRing(level,boss);
            return;
        }
        int phase = state.m_128451_(PHASE);
        float healthRatio = boss.m_21223_() / boss.m_21233_();
        if (resolves == 0 && (phase == 0 && healthRatio <= 0.70f || phase == 1 && healthRatio <= 0.35f)) {
            state.m_128405_(PHASE,phase+1);
            state.m_128356_(PULSE,now+80);
            for (var player : party) player.m_5661_(Component.m_237110_("jornada_coop.raid.warning", boss.m_7755_()),true);
            drawRing(level,boss);
        } else if (resolves > 0) {
            drawRing(level,boss);
        }
    }

    void bossDamage(LivingHurtEvent event) {
        var target = event.getEntity();
        if (target.getPersistentData().m_128441_(CAP_FACTOR)) {
            event.setAmount(event.getAmount() * target.getPersistentData().m_128457_(CAP_FACTOR));
        }
        var source = event.getSource().m_7639_();
        if (!(source instanceof LivingEntity boss) || !(event.getEntity() instanceof ServerPlayer)
                || !boss.getPersistentData().m_128441_(SIZE)) return;
        int players = boss.getPersistentData().m_128451_(SIZE);
        event.setAmount(event.getAmount() * (float) (1.05 + 0.025 * (players - 1)));
    }

    void scale(LivingEntity boss, int players) {
        var health = boss.m_21051_(Attributes.f_22276_);
        if (health == null) return;
        var state = boss.getPersistentData();
        int previous = state.m_128451_(SIZE);
        int next = Math.max(previous, Math.min(7, players));
        if (next == previous && health.m_22111_(EXTRA_HEALTH) != null && state.m_128441_(CAP_FACTOR)) return;
        float oldMax = boss.m_21233_();
        float ratio = oldMax > 0 ? boss.m_21223_() / oldMax : 1;
        health.m_22120_(EXTRA_HEALTH);
        double extra = 0.22 + 0.27 * (next - 1);
        double intended = boss.m_21233_() * (1 + extra);
        health.m_22118_(new AttributeModifier(EXTRA_HEALTH,"Jornada raid health",
            extra, AttributeModifier.Operation.MULTIPLY_TOTAL));
        state.m_128405_(SIZE,next);
        state.m_128350_(CAP_FACTOR,intended > 0 ? (float)Math.min(1,boss.m_21233_()/intended) : 1);
        boss.m_21153_(Math.min(1,ratio) * boss.m_21233_());
    }

    private List<ServerPlayer> activePlayers(ServerLevel level, LivingEntity boss, int radius) {
        return level.m_6443_(ServerPlayer.class,boss.m_20191_().m_82400_(radius),player ->
            player.m_6084_() && !player.m_5833_() && !player.m_7500_() && player.m_20280_(boss) <= (double)radius * radius);
    }

    private void drawRing(ServerLevel level, LivingEntity boss) {
        for (int i=0; i<16; i++) {
            double angle = i*Math.PI/8;
            level.m_8767_(ParticleTypes.f_123745_, boss.m_20185_()+9*Math.cos(angle), boss.m_20186_()+0.25,
                boss.m_20189_()+9*Math.sin(angle),2,0.10,0.10,0.10,0.01);
        }
    }
}
