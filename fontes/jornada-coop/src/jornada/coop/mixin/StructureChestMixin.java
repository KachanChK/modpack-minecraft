package jornada.coop.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value=StructureTemplate.class, remap=false)
public class StructureChestMixin {
    @Redirect(method="m_230328_", at=@At(value="INVOKE",
        target="Lnet/minecraft/world/level/block/entity/BlockEntity;m_142466_(Lnet/minecraft/nbt/CompoundTag;)V"))
    private void jornadaFillFixedChest(BlockEntity entity, CompoundTag nbt, ServerLevelAccessor world, BlockPos anchor,
            BlockPos pivot, StructurePlaceSettings settings, RandomSource structureRandom, int flags) {
        boolean container = entity instanceof ChestBlockEntity || entity instanceof BarrelBlockEntity || entity instanceof ShulkerBoxBlockEntity;
        if (!(world instanceof WorldGenRegion) || !container || !nbt.m_128461_("LootTable").isEmpty()) {
            entity.m_142466_(nbt);
            return;
        }
        var level = world.m_6018_();
        var position = entity.m_58899_();
        long seed = level.m_7328_() ^ position.m_121878_() * 0x9E3779B97F4A7C15L ^ 0x1B51F0D3691E36F3L;
        var copy = nbt.m_6426_();
        ListTag items = copy.m_128437_("Items",10);
        if (items.isEmpty()) {
            copy.m_128359_("LootTable","jornada_coop:rewards/fixed");
            copy.m_128356_("LootTableSeed",seed);
            entity.m_142466_(copy);
            return;
        }
        var params = new LootParams.Builder(level).m_287286_(LootContextParams.f_81460_,Vec3.m_82512_(position))
            .m_287235_(LootContextParamSets.f_81411_);
        var loot = level.m_7654_().m_278653_().m_278676_(new ResourceLocation("jornada_coop:rewards/fixed")).m_287214_(params,seed);
        boolean[] occupied = new boolean[27];
        for (int i=0; i<items.size(); i++) {
            int slot = items.m_128728_(i).m_128445_("Slot") & 255;
            if (slot < occupied.length) occupied[slot] = true;
        }
        int slot = 0;
        for (var stack : loot) {
            while (slot < occupied.length && occupied[slot]) slot++;
            if (slot == occupied.length) break;
            var stackTag = stack.m_41739_(new CompoundTag());
            stackTag.m_128344_("Slot",(byte)slot++);
            items.add(stackTag);
        }
        copy.m_128365_("Items",items);
        entity.m_142466_(copy);
    }
}
