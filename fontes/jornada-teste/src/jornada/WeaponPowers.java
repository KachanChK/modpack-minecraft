package jornada;

import java.util.List;
import net.bettercombat.logic.WeaponRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.spell_engine.api.spell.container.SpellContainerHelper;
import net.spell_engine.internals.casting.SpellCast;

public final class WeaponPowers {
    private static final List<TagKey<Item>> WEAPON_ARCHETYPES = List.of("melee_damage_weapon","magic_damage_weapon",
        "ranged_damage_weapon","defense_weapon","healing_weapon").stream().map(
            name -> TagKey.m_203882_(Registries.f_256913_,new ResourceLocation("rpg_series:archetype/"+name))).toList();

    private WeaponPowers() {}

    public static boolean isWeapon(ItemStack stack) {
        var item = stack.m_41720_();
        return item instanceof SwordItem || item instanceof TridentItem || item instanceof ProjectileWeaponItem
            || WeaponRegistry.getAttributes(stack) != null || WEAPON_ARCHETYPES.stream().anyMatch(stack::m_204117_);
    }

    public static List<String> intrinsic(Player player) {
        var hand = player.m_21205_();
        if (!isWeapon(hand)) return List.of();
        var container = SpellContainerHelper.containerFromItemStack(hand);
        if (container == null) return List.of();
        return container.spell_ids();
    }

    public static boolean onAttack(Player player, SpellCast.Option option) {
        return intrinsic(player).contains(option.id().toString());
    }

    public static boolean onNumberKey(Player player, SpellCast.Option option) {
        if (!onAttack(player,option)) return true;
        var book = SpellContainerHelper.containerFromItemStack(BookLoadout.active(player));
        return book != null && book.spell_ids().contains(option.id().toString());
    }
}
