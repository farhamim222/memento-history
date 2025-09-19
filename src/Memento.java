import java.time.LocalDateTime;

public class Memento {
    private final String state;
    private final LocalDateTime savedTime;

    public Memento(String state) {
        this.state = state;
        this.savedTime = LocalDateTime.now();
    }

    public String getState() {
        return state;
    }

    public LocalDateTime getSavedTime() {
        return savedTime;
    }

    public String getDescription() {
        return "State: " + state;
    }

    @Override
    public String toString() {
        return savedTime + " - " + state;
    }
}
