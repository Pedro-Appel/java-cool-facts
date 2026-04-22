package appel.free;

import jakarta.enterprise.context.ApplicationScoped;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class ModelDebugger {
    private static final Logger log = LoggerFactory.getLogger(ModelDebugger.class);

    public void logPromptSent(String prompt) {
        log.debug("=== PROMPT SENT TO MODEL ===");
        log.debug("Prompt: {}", prompt);
        log.debug("============================");
    }

    public void logResponseReceived(String prompt, String response) {
        log.debug("=== RESPONSE FROM MODEL ===");
        log.debug("Prompt: {}", prompt);
        log.debug("Response: {}", response);
        log.debug("===========================");
    }

    public void logError(String message, Exception e) {
        log.error("=== ERROR WITH MODEL ===");
        log.error("Message: {}", message, e);
        log.error("Error Type: {}", e.getClass().getName());
    }
}
