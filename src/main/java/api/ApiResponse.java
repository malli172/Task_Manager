package api;
import java.util.*;
public class ApiResponse {private final int statusCode;private final Map<String,Object> body; public ApiResponse(int statusCode,Map<String,Object> body){this.statusCode=statusCode;this.body=Collections.unmodifiableMap(new LinkedHashMap<>(body));} public int getStatusCode(){return statusCode;} public Map<String,Object> getBody(){return body;} public String toJson(){return Json.stringify(body);} @Override public String toString(){return "HTTP "+statusCode+" "+toJson();}}
