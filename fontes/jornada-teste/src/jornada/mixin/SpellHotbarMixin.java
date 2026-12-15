package jornada.mixin;

import jornada.WeaponPowers;
import java.util.List;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.spell_engine.client.casting.ClientCastController;
import net.spell_engine.client.input.SpellHotbar;
import net.spell_engine.internals.casting.SpellCast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = SpellHotbar.class, remap = false)
public abstract class SpellHotbarMixin {
    @Redirect(method = "update", at = @At(value = "INVOKE", target =
        "Lnet/spell_engine/client/casting/ClientCastController;displayOptions()Ljava/util/List;"))
    private List<SpellCast.Option> jornadaNumberedSpells(ClientCastController controller, LocalPlayer player, Options options) {
        return controller.displayOptions().stream().filter(option -> WeaponPowers.onNumberKey(player, option)).toList();
    }
}
