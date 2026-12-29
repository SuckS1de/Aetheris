package wtf.aetheris.api.mixins;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import wtf.aetheris.Aetheris;
import wtf.aetheris.api.events.EventUpdate;

import static wtf.aetheris.utils.client.Constants.client;
import static wtf.aetheris.utils.client.Constants.version;


@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    public void onTick(CallbackInfo ci) {
        Aetheris.getInstance().getEventBus().post(new EventUpdate());
    }
    @Inject(method = "createTitle", at = @At("RETURN"), cancellable = true)
    private void onCreateTitle(CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(String.format(client + " " + version));
    }
}
