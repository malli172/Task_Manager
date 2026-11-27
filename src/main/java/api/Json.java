package api;
import java.util.*;
/** Small JSON serializer for this dependency-free exercise. */
public final class Json {private Json(){} public static String stringify(Object v){if(v==null)return "null";if(v instanceof String)return quote((String)v);if(v instanceof Number||v instanceof Boolean)return v.toString();if(v instanceof Map){StringJoiner j=new StringJoiner(",","{","}");((Map<?,?>)v).forEach((k,x)->j.add(quote(String.valueOf(k))+":"+stringify(x)));return j.toString();}if(v instanceof Iterable){StringJoiner j=new StringJoiner(",","[","]");for(Object x:(Iterable<?>)v)j.add(stringify(x));return j.toString();}return quote(v.toString());} private static String quote(String s){return "\""+s.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r")+"\"";}}
