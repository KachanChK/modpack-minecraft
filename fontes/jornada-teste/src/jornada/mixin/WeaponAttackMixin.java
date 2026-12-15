package jornada.mixin;

import jornada.WeaponPowers;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.HitResult;
import net.spell_engine.client.casting.ClientCastController;
import net.spell_engine.internals.casting.SpellCaster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Minecraft.class, priority = 1600, remap = false)
public abstract class WeaponAttackMixin {
    @Unique private net.spell_engine.internals.casting.SpellCast.Option jornada$heldAttack;

    @Inject(method = "m_202354_()Z", at = @At("HEAD"), cancellable = true)
    private void jornadaClickPower(CallbackInfoReturnable<Boolean> callback) {
        var client = (Minecraft) (Object) this;
        var player = client.f_91074_;
        if (player == null || player.m_5833_() || player.m_6117_()) return;
        if (client.f_91077_ != null && client.f_91077_.m_6662_() == HitResult.Type.BLOCK) return;
        var controller = ((SpellCaster.Client) player).getCastController();
        for (var option : controller.displayOptions()) {
            if (!WeaponPowers.onAttack(player, option)) continue;
            var reaction = controller.keyHeld(option, true, true);
            if (reaction.type() == ClientCastController.Reaction.Type.NONE) continue;
            if (reaction.attempt() != null && !reaction.attempt().isSuccess()) continue;
            jornada$heldAttack = option;
            callback.setReturnValue(true);
            return;
        }
    }

    @Inject(method = "m_91383_(Z)V", at = @At("HEAD"))
    private void jornadaReleasePower(boolean held, CallbackInfo callback) {
        if (held || jornada$heldAttack == null) return;
        var player = ((Minecraft) (Object) this).f_91074_;
        if (player != null) ((SpellCaster.Client) player).getCastController().keyUp(jornada$heldAttack);
        jornada$heldAttack = null;
    }
}
