package wtf.aetheris.api.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor @Getter
public class EventMessage {
    String message;
    boolean isCmd;
}
