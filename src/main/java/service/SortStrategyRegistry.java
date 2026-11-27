package service;
import java.util.*;
/** Register a new sort strategy without changing TaskService. */
public final class SortStrategyRegistry {private static final Map<String,SortStrategy> STRATEGIES=new HashMap<>();static{register("id",new IdSortStrategy());register("title",new TitleSortStrategy());register("duedate",new DueDateSortStrategy());register("priority",new PrioritySortStrategy());}private SortStrategyRegistry(){}public static synchronized void register(String name,SortStrategy strategy){STRATEGIES.put(name.toLowerCase(Locale.ROOT),strategy);}public static synchronized SortStrategy get(String name){return STRATEGIES.getOrDefault(name.toLowerCase(Locale.ROOT),STRATEGIES.get("id"));}}
