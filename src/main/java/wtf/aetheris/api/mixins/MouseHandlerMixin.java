package wtf.aetheris.api.mixins;

import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wtf.aetheris.Aetheris;
import wtf.aetheris.api.events.EventMouse;
import wtf.aetheris.utils.IMinecraft;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin implements IMinecraft {

    @Inject(method = "onButton", at = @At("HEAD"))
    public void onMouseButton(long handle, MouseButtonInfo rawButtonInfo, int action, CallbackInfo ci) {
        double mouseX = mc.mouseHandler.getScaledXPos(mc.getWindow());
        double mouseY = mc.mouseHandler.getScaledYPos(mc.getWindow());
        EventMouse eventMouse = new EventMouse(rawButtonInfo.button(), action, mouseX, mouseY);
        Aetheris.getInstance().getEventBus().post(eventMouse);
    }
}