package exception;
public class BadGatewayException extends ApiException {public BadGatewayException(String message){super(502,"LLM_ERROR",message);} public BadGatewayException(String message,Throwable cause){this(message);initCause(cause);}}
