package model;
import java.time.LocalDate;
public final class TaskQuery {
    private final Boolean completed; private final Priority priority; private final String search; private final LocalDate dueBefore,dueAfter;
    private final String sortBy; private final boolean descending; private final int page,pageSize;
    private TaskQuery(Builder b){completed=b.completed;priority=b.priority;search=b.search;dueBefore=b.dueBefore;dueAfter=b.dueAfter;sortBy=b.sortBy;descending=b.descending;page=b.page;pageSize=b.pageSize;}
    public Boolean getCompleted(){return completed;} public Priority getPriority(){return priority;} public String getSearch(){return search;}
    public LocalDate getDueBefore(){return dueBefore;} public LocalDate getDueAfter(){return dueAfter;} public String getSortBy(){return sortBy;}
    public boolean isDescending(){return descending;} public int getPage(){return page;} public int getPageSize(){return pageSize;}
    public static Builder builder(){return new Builder();}
    public static class Builder {private Boolean completed;private Priority priority;private String search;private LocalDate dueBefore,dueAfter;private String sortBy="id";private boolean descending;private int page=1,pageSize=10;
        public Builder completed(Boolean v){completed=v;return this;} public Builder priority(Priority v){priority=v;return this;} public Builder search(String v){search=v;return this;}
        public Builder dueBefore(LocalDate v){dueBefore=v;return this;} public Builder dueAfter(LocalDate v){dueAfter=v;return this;} public Builder sortBy(String v){sortBy=v;return this;}
        public Builder descending(boolean v){descending=v;return this;} public Builder page(int v){page=v;return this;} public Builder pageSize(int v){pageSize=v;return this;}
        public TaskQuery build(){if(page<1||pageSize<1)throw new IllegalArgumentException("page and pageSize must be positive");return new TaskQuery(this);}}
}
