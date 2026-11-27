package repository;
import model.Task; import java.util.*; import java.util.concurrent.atomic.AtomicInteger;
/** Singleton in-memory repository. Data is intentionally non-persistent. */
public final class InMemoryTaskRepository implements TaskRepository {
    private static final InMemoryTaskRepository INSTANCE=new InMemoryTaskRepository();
    private final Map<Integer,Task> tasks=new LinkedHashMap<>(); private final AtomicInteger ids=new AtomicInteger(1);
    private InMemoryTaskRepository(){} public static InMemoryTaskRepository getInstance(){return INSTANCE;}
    @Override public synchronized Task save(Task task){Task saved=task.getId()==0?task.toBuilder().id(ids.getAndIncrement()).build():task;tasks.put(saved.getId(),saved);return saved;}
    @Override public synchronized Optional<Task> findById(int id){return Optional.ofNullable(tasks.get(id));}
    @Override public synchronized List<Task> findAll(){return new ArrayList<>(tasks.values());}
    @Override public synchronized boolean delete(int id){return tasks.remove(id)!=null;}
    @Override public synchronized void deleteChildren(int parentId){tasks.values().removeIf(t->Objects.equals(t.getParentId(),parentId));}
    public synchronized void clear(){tasks.clear();ids.set(1);}
}
