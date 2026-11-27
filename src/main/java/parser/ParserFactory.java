package parser;
public final class ParserFactory {private ParserFactory(){} public static TaskParser create(String apiKey,LlmClient client){if(apiKey==null||apiKey.isBlank())return new RuleBasedTaskParser();return new LlmTaskParser(client);}}
