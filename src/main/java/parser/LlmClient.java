package parser;
/** Instructor-style seam for an HTTP-backed LLM client. */
public interface LlmClient {String complete(String prompt) throws Exception;}
