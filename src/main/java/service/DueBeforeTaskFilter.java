package service;
import model.Task; import java.time.LocalDate;
public class DueBeforeTaskFilter implements TaskFilter { private final LocalDate date; public DueBeforeTaskFilter(LocalDate d){date=d;} public boolean matches(Task t){return t.getDueDate()!=null&&!t.getDueDate().isAfter(date);} }
