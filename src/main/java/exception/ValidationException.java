package exception;
import java.util.*;
public class ValidationException extends ApiException {private final List<Map<String,String>> details; public ValidationException(List<Map<String,String>> details){super(400,"VALIDATION_ERROR","Validation failed");this.details=List.copyOf(details);} public List<Map<String,String>> getDetails(){return details;}}
