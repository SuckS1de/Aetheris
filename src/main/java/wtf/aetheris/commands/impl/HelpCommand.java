package wtf.aetheris.commands.impl;

import com.google.common.eventbus.Subscribe;
import net.minecraft.network.chat.Component;
import wtf.aetheris.Aetheris;
import wtf.aetheris.api.events.EventMessage;
import wtf.aetheris.commands.api.Command;

import java.util.List;

import static wtf.aetheris.utils.IMinecraft.mc;

public class HelpCommand extends Command {
    public HelpCommand() {
        super("help", "View a list of available commands");
    }

    @Subscribe
    public void onHandleChatInput(EventMessage e) {
        if (e.isCmd() && e.getMessage().startsWith(Command.prefix + "help")) {
            List<Command> commands = Aetheris.getInstance().getCommandManager().getCommands();

            for (Command command : commands) {
                mc.gui.hud.getChat().addClientSystemMessage(
                        Component.literal(command.getAlias() + " - " + command.getDesc())
                );
            }
        }
    }
}