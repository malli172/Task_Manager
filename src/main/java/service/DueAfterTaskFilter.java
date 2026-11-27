package service;
import model.Task; import java.time.LocalDate;
public class DueAfterTaskFilter implements TaskFilter { private final LocalDate date; public DueAfterTaskFilter(LocalDate d){date=d;} public boolean matches(Task t){return t.getDueDate()!=null&&!t.getDueDate().isBefore(date);} }
