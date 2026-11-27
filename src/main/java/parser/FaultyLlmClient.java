package parser;
public class FaultyLlmClient implements LlmClient {private final boolean throwsError;public FaultyLlmClient(boolean throwsError){this.throwsError=throwsError;}public String complete(String prompt)throws Exception{if(throwsError)throw new Exception("Simulated timeout");return "{\"title\":\"\",\"description\":\"bad model output\",\"dueDate\":\"2026-02-30\",\"recurrence\":null}";}}
