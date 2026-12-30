package wtf.aetheris.modules.api;

import com.google.common.eventbus.Subscribe;
import lombok.Getter;
import wtf.aetheris.Aetheris;
import wtf.aetheris.api.events.EventKey;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    @Getter
    List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        Aetheris.getInstance().getEventBus().register(this);
        addModules();
    }
    private void addModules(Module... modules) {
        for (Module module : modules) {
            this.modules.add(module);
        }
    }
    @Subscribe
    public void onKey(EventKey e) {
        if (e.getAction() != 1) return;
        for (Module module : modules) {
            if (module.getBind() == e.getKey()) {
                module.toggle();
            }
        }
    }
}
