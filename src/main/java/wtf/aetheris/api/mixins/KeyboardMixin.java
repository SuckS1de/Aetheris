package wtf.aetheris.api.mixins;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wtf.aetheris.Aetheris;
import wtf.aetheris.api.events.EventKey;

@Mixin(KeyboardHandler.class)
public class KeyboardMixin {
    @Inject(method = "keyPress", at = @At("HEAD"))
    public void keyPress(long handle, int action, KeyEvent event, CallbackInfo ci) {
        EventKey eventKey = new EventKey(event.key(), action);
        Aetheris.getInstance().getEventBus().post(eventKey);
    }
}
