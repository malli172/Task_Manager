package service;
import model.Task;
public class TextSearchTaskFilter implements TaskFilter { private final String text; public TextSearchTaskFilter(String text){this.text=text.toLowerCase();} public boolean matches(Task t){return (t.getTitle()+" "+t.getDescription()).toLowerCase().contains(text);} }
