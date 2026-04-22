package appel.free.ui;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.Route;
import jakarta.inject.Inject;
import appel.free.JavaAiService;

@Route("")
public class MainView extends VerticalLayout {

    @Inject
    JavaAiService aiService;

    private final Div factDiv = new Div();
    private final ProgressBar progressBar = new ProgressBar();

    public MainView() {
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setSpacing(false);

        // Title
        H1 title = new H1("🚀 Cool Java Facts");
        title.getStyle()
            .set("padding", "20px")
            .set("text-align", "center");

        // Fact display div - centered and styled with 112x50 dimensions
        factDiv.getStyle()
                .set("border", "2px solid #007bff")
                .set("border-radius", "8px")
                .set("padding", "5px")
                .set("width", "70%")
                .set("height", "30%")
                .set("background-color", "#f8f9fa")
                .set("display", "flex")
                .set("align-items", "center")
                .set("justify-content", "center")
                .set("text-align", "center")
                .set("font-size", "30px")
                .set("line-height", "1.4")
                .set("color", "#333")
                .set("overflow", "auto");
        factDiv.setText("Click the button to get a cool Java fact!");

        // Progress bar (hidden by default)
        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        progressBar.setWidth("400px");

        Button getFactButton = new Button("Get Random Java Fact", e -> fetchFact());
        getFactButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        getFactButton.setWidth("200px");
        getFactButton.getStyle().set("margin-top", "30px");

        add(title, factDiv, progressBar, getFactButton);
    }

    private void fetchFact() {
        progressBar.setVisible(true);
        factDiv.setText("Loading...");
        getUI()
        .ifPresent(ui -> ui.access(() -> updateUi(ui)));
    }
    
    private void updateUi(UI ui){
        try {
            String fact = aiService.getRandomJavaFact();
            ui.getCurrent().access(() -> {
                factDiv.setText(fact);
                progressBar.setVisible(false);
            });
        } catch (Exception e) {
            ui.getCurrent().access(() -> {
                factDiv.setText("Error: " + e.getMessage());
                progressBar.setVisible(false);
                Notification.show("Error: " + e.getMessage(), 3000, Notification.Position.TOP_CENTER);
            });
        }
    }
}

