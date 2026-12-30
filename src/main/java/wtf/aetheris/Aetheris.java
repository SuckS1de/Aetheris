package wtf.aetheris;

import com.google.common.eventbus.EventBus;
import lombok.Getter;
import net.fabricmc.api.ModInitializer;
import wtf.aetheris.commands.api.CommandManager;
import wtf.aetheris.modules.api.ModuleManager;

public class Aetheris implements ModInitializer {
    @Getter
    private static Aetheris instance;
    @Getter
    private EventBus eventBus;
    @Getter
    private ModuleManager moduleManager;
    @Getter
    private CommandManager commandManager;
	@Override
	public void onInitialize() {
        instance = this;
        eventBus = new EventBus();
        eventBus.register(this);
        moduleManager = new ModuleManager();
        commandManager = new CommandManager();
	}
}
