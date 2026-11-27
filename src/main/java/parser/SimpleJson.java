package parser;
import java.util.regex.*;
/** Minimal flat JSON string-field reader; suitable for controlled LLM responses in this project. */
public final class SimpleJson {
    private SimpleJson() {}
    public static String getString(String json, String key) {
        String expression = "\\\"" + Pattern.quote(key) + "\\\"\\s*:\\s*(null|\\\"((?:\\\\\\\\.|[^\\\"\\\\\\\\])*)\\\")";
        Matcher matcher = Pattern.compile(expression).matcher(json);
        if (!matcher.find()) return null;
        if ("null".equals(matcher.group(1))) return null;
        return matcher.group(2).replace("\\n", "\n").replace("\\\"", "\"").replace("\\\\", "\\");
    }
}
