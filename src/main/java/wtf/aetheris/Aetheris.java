package wtf.aetheris;

import com.google.common.eventbus.EventBus;
import lombok.Getter;
import net.fabricmc.api.ModInitializer;

public class Aetheris implements ModInitializer {
    @Getter
    private static Aetheris instance;
    @Getter
    private EventBus eventBus;
	@Override
	public void onInitialize() {
        instance = this;
        eventBus = new EventBus();
        eventBus.register(this);
	}
}
