package jornada.mixin;

import jornada.ClientState;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = ClientState.class, remap = false)
public interface ClientStateAccess {
    @Accessor("CYCLE_BOOKS")
    static KeyMapping jornadaCycleBooks() {
        throw new AssertionError();
    }
}
