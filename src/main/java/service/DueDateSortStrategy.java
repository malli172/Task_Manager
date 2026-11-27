package service;
import model.Task; import java.util.Comparator;
public class DueDateSortStrategy implements SortStrategy { public Comparator<Task> comparator(){return Comparator.comparing(Task::getDueDate,Comparator.nullsLast(Comparator.naturalOrder()));} }
