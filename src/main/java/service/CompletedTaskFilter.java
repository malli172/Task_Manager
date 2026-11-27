package service;
import model.Task;
public class CompletedTaskFilter implements TaskFilter { private final boolean completed; public CompletedTaskFilter(boolean completed){this.completed=completed;} public boolean matches(Task t){return t.isCompleted()==completed;} }
