package wtf.aetheris.modules.api;

import lombok.Getter;
import lombok.Setter;
import wtf.aetheris.Aetheris;

public class Module {
    @Getter
    String name;
    @Getter
    Category category;
    @Getter @Setter
    int bind;

    boolean toggled;

    public Module(String name, Category category, int bind) {
        this.name = name;
        this.category = category;
        this.bind = bind;
    }
    public void onEnable() {
        Aetheris.getInstance().getEventBus().register(this);
        System.out.println("[Aetheris] Module enabled");
    }
    public void onDisable() {
        Aetheris.getInstance().getEventBus().unregister(this);
        System.out.println("[Aetheris] Module disabled");
    }
    public void toggle() {
        if (toggled) {
            toggled = false;
            onDisable();
        } else {
            toggled = true;
            onEnable();
        }
    }
}
