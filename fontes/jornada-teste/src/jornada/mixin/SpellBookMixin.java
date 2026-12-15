package jornada.mixin;

import jornada.BookLoadout;
import jornada.WeaponPowers;
import java.util.LinkedHashSet;
import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.spell_engine.api.spell.Spell;
import net.spell_engine.api.spell.container.SpellContainer;
import net.spell_engine.api.spell.container.SpellContainerHelper;
import net.spell_engine.internals.container.SpellContainerSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = SpellContainerSource.class, remap = false)
public abstract class SpellBookMixin {
    @Redirect(method = "update", at = @At(value = "INVOKE", target =
        "Lnet/spell_engine/internals/container/SpellContainerSource;mergedContainerSources1(Ljava/util/List;Lnet/spell_engine/api/spell/container/SpellContainer;Lnet/spell_engine/api/spell/Spell$Type;Lnet/minecraft/world/level/Level;)Lnet/spell_engine/internals/container/SpellContainerSource$MergeResult;"))
    private static SpellContainerSource.MergeResult jornadaSeparateSources(
        List<SpellContainerSource.SourcedContainer> sources, SpellContainer resolver,
        Spell.Type type, Level level, Player player) {
        var mainHand = player.m_21205_();
        var book = BookLoadout.active(player);
        var selected = sources.stream()
            .filter(source -> !BookLoadout.isBook(source.itemStack())
                || source.itemStack() == mainHand
                || net.minecraft.world.item.ItemStack.m_150942_(source.itemStack(), book))
            .toList();
        var selectedContainer = SpellContainerHelper.containerFromItemStack(book);
        if (resolver.access() == SpellContainer.ContentType.CONTAINED
                && WeaponPowers.isWeapon(mainHand) && selectedContainer != null) {
            var ids = new LinkedHashSet<>(resolver.spell_ids());
            ids.addAll(selectedContainer.spell_ids());
            return SpellContainerSource.mergedContainerSources1(selected, resolver.copyWith(List.copyOf(ids)), type, level);
        }
        var result = SpellContainerSource.mergedContainerSources1(selected, resolver, type, level);
        if (!WeaponPowers.isWeapon(mainHand) || resolver.spell_ids().isEmpty()) return result;
        var powers = SpellContainerSource.mergedContainerSources1(selected,
            resolver.withContentType(SpellContainer.ContentType.CONTAINED), type, level);
        var combined = new LinkedHashSet<>(result.spells());
        combined.addAll(powers.spells());
        return new SpellContainerSource.MergeResult(result.container(), List.copyOf(combined));
    }
}
