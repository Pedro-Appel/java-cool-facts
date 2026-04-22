package appel.free;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class JavaAiService {
    private static final Logger log = LoggerFactory.getLogger(JavaAiService.class);

    @ConfigProperty(name = "ollama.base-url", defaultValue = "http://localhost:11434")
    String ollamaBaseUrl;

    @ConfigProperty(name = "ollama.model.name", defaultValue = "mistral")
    String modelName;

    @Inject
    ModelDebugger debugger;

    private JavaCoolFactsAi javaAi;

    @PostConstruct
    public void init() {
        try {
            log.info("Initializing JavaAiService with Ollama at: {} using model: {}", ollamaBaseUrl, modelName);
            ChatLanguageModel model = OllamaChatModel.builder()
                    .baseUrl(ollamaBaseUrl)
                    .modelName(modelName)
                    .build();

            javaAi = AiServices.create(JavaCoolFactsAi.class, model);
            log.info("JavaAiService initialized successfully");
        } catch (Exception e) {
            log.error("Failed to connect to Ollama", e);
            debugger.logError("Failed to initialize Ollama connection", e);
        }
    }

    public String getRandomJavaFact() {
        if (javaAi == null) {
            String errorMsg = "Ollama service not available. Make sure Ollama is running at " + ollamaBaseUrl;
            log.error(errorMsg);
            return errorMsg;
        }
        
            String fact = javaAi.tellMeRandomCoolJavaFact();
            log.info("Successfully retrieved Java fact");
            return fact;
    }

    public interface JavaCoolFactsAi {
        
        @SystemMessage("""
                You are a Java expert. 
                Always use a friendly and direct language.
                Respond without questions, always one frase at maximum.
                Don't start with "Did you know" but start with the fact it self.
                Keep your responses short, no more than 20 words e.g. "Java was originally called "Oak" during its early development at Sun Microsystems."
                Your job is to prrovide interesting and cool facts about Java programming language. 
                Each fact should be unique and different from what you've said before.""")
        @UserMessage("Tell me one random cool fact about Java")
        String tellMeRandomCoolJavaFact();
    }
}
