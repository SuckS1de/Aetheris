package wtf.aetheris.api.mixins;

import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wtf.aetheris.Aetheris;
import wtf.aetheris.api.events.EventMessage;
import wtf.aetheris.commands.api.Command;

@Mixin(ChatScreen.class)
public class ChatScreenMixin {
    @Inject(method = "handleChatInput", at = @At("HEAD"), cancellable = true)
    public void onHandleChatInput(String msg, boolean addToRecent, CallbackInfo ci) {
        boolean isCmd = msg.startsWith(Command.prefix);
        if (isCmd) {
            ci.cancel();
        }
        EventMessage eventMessage = new EventMessage(msg, isCmd);
        Aetheris.getInstance().getEventBus().post(eventMessage);
    }
}
