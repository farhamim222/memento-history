import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Caretaker {
    private final Deque<Memento> undoStack = new ArrayDeque<>();
    private final Deque<Memento> redoStack = new ArrayDeque<>();
    private final List<Memento> history = new ArrayList<>();

    public void save(Memento m) {
        undoStack.push(m);
        history.add(m);
        redoStack.clear(); // new action clears redo
    }

    public Memento undo(Memento current) {
        if (!undoStack.isEmpty()) {
            redoStack.push(current);
            return undoStack.pop();
        }
        return current;
    }

    public Memento redo(Memento current) {
        if (!redoStack.isEmpty()) {
            undoStack.push(current);
            return redoStack.pop();
        }
        return current;
    }

    public List<Memento> getHistory() {
        return history;
    }
}
