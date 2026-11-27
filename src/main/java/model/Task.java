package model;

import java.time.LocalDate;

/** Immutable task value. Instances are created through Builder. */
public final class Task {
    private final int id;
    private final Integer parentId;
    private final String title, description;
    private final boolean completed;
    private final LocalDate dueDate;
    private final Priority priority;
    private final String recurrence;

    private Task(Builder b) {
        this.id=b.id; this.parentId=b.parentId; this.title=b.title; this.description=b.description;
        this.completed=b.completed; this.dueDate=b.dueDate; this.priority=b.priority; this.recurrence=b.recurrence;
    }
    public int getId(){return id;} public Integer getParentId(){return parentId;}
    public String getTitle(){return title;} public String getDescription(){return description;}
    public boolean isCompleted(){return completed;} public LocalDate getDueDate(){return dueDate;}
    public Priority getPriority(){return priority;} public String getRecurrence(){return recurrence;}
    public Builder toBuilder(){return new Builder().id(id).parentId(parentId).title(title).description(description).completed(completed).dueDate(dueDate).priority(priority).recurrence(recurrence);}
    public static Builder builder(){return new Builder();}
    public static final class Builder {
        private int id; private Integer parentId; private String title,description; private boolean completed;
        private LocalDate dueDate; private Priority priority=Priority.MEDIUM; private String recurrence;
        public Builder id(int v){id=v;return this;} public Builder parentId(Integer v){parentId=v;return this;}
        public Builder title(String v){title=v;return this;} public Builder description(String v){description=v;return this;}
        public Builder completed(boolean v){completed=v;return this;} public Builder dueDate(LocalDate v){dueDate=v;return this;}
        public Builder priority(Priority v){priority=v;return this;} public Builder recurrence(String v){recurrence=v;return this;}
        public Task build(){if(title==null||description==null) throw new IllegalStateException("title and description are required"); return new Task(this);}
    }
    @Override public String toString(){return "Task{id="+id+", parentId="+parentId+", title='"+title+"', completed="+completed+", dueDate="+dueDate+", priority="+priority+"}";}
}
