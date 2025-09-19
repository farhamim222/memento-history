public class Main {
    public static void main(String[] args) {
        Originator originator = new Originator();
        Caretaker caretaker = new Caretaker();

        // First state
        originator.setState("Red");
        caretaker.save(originator.saveToMemento());

        // Second state
        originator.setState("Green");
        caretaker.save(originator.saveToMemento());

        // Third state
        originator.setState("Blue");
        caretaker.save(originator.saveToMemento());

        System.out.println("History:");
        caretaker.getHistory().forEach(System.out::println);

        // Undo
        Memento undoM = caretaker.undo(originator.saveToMemento());
        originator.restoreFromMemento(undoM);
        System.out.println("After undo: " + originator.getState());

        // Redo
        Memento redoM = caretaker.redo(originator.saveToMemento());
        originator.restoreFromMemento(redoM);
        System.out.println("After redo: " + originator.getState());
    }
}
