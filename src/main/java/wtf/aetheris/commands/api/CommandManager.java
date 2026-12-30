package wtf.aetheris.commands.api;

import lombok.Getter;
import wtf.aetheris.Aetheris;
import wtf.aetheris.commands.impl.HelpCommand;

import java.util.ArrayList;
import java.util.List;

public class CommandManager {
    @Getter
    List<Command> commands = new ArrayList<>();

    public CommandManager() {
        Aetheris.getInstance().getEventBus().register(this);
        addCommands(
                new HelpCommand()
        );
    }
    private void addCommands(Command... commands) {
        for (Command command : commands) {
            this.commands.add(command);
            Aetheris.getInstance().getEventBus().register(command);
        }
    }
}
