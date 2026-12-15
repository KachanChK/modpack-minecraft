package jornada.mixin;

import jornada.BookLoadout;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.spell_engine.client.gui.HudRenderHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HudRenderHelper.SpellHotBarWidget.class, remap = false)
public abstract class BookHudMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private static void jornadaKeycap(GuiGraphics graphics, int width, int height,
            HudRenderHelper.SpellHotBarWidget.ViewModel hotbar, CallbackInfo callback) {
        var client = Minecraft.m_91087_();
        var player = client.f_91074_;
        if (player == null || player.m_5833_() || !BookLoadout.equipped(player).bothPresent()) return;
        var key = ClientStateAccess.jornadaCycleBooks();
        if (key.m_90862_()) return;
        var text = key.m_90863_().getString();
        if (text.length() > 4) text = text.substring(0,4);
        int size = Math.max(13,client.f_91062_.m_92895_(text) + 6);
        var rect = HudRenderHelper.SpellHotBarWidget.lastRendered;
        int x = width / 2 + 94;
        int y = height - 18;
        if (!hotbar.isEmpty() && rect != null) {
            x = (int) rect.bottomRight().f_82470_ + 3;
            y = (int) rect.topLeft().f_82471_ + 4;
            if (x + size > width - 2) x = (int) rect.topLeft().f_82470_ - size - 3;
        }
        x = Math.max(2, Math.min(width - size - 2, x));
        y = Math.max(2, Math.min(height - 15, y));
        graphics.m_280509_(x,y,x+size,y+13,0xFF191919);
        graphics.m_280509_(x+1,y+1,x+size-1,y+12,0xFF727272);
        graphics.m_280509_(x+2,y+2,x+size-2,y+11,0xFF383838);
        graphics.m_280056_(client.f_91062_,text,x+(size-client.f_91062_.m_92895_(text))/2,y+2,0xFFF5F5F5,true);
    }
}
