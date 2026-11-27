package service;
import model.*;
public class PriorityTaskFilter implements TaskFilter { private final Priority priority; public PriorityTaskFilter(Priority p){priority=p;} public boolean matches(Task t){return t.getPriority()==priority;} }
