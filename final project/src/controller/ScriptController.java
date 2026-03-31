package controller;

import model.GeneratedScript;
import model.ScriptRequest;
import services.NotificationService;
import services.ScriptGeneratorService;
import services.ValidationService;
import view.ScriptView;

public class ScriptController {

    private final ScriptView view;
    private final ScriptGeneratorService generatorService;
    private final ValidationService validationService;
    private final NotificationService notificationService;

    public ScriptController(ScriptView view) {
        this.view = view;
        this.generatorService = new ScriptGeneratorService();
        this.validationService = new ValidationService();
        this.notificationService = new NotificationService();
    }

    public void start() {

        view.showMenu();
        int option = view.readOption();

        if (option != 1) {
            view.showMessage("Only option 1 is available حاليا");
            return;
        }

        float speed = view.readSpeed();
        String unityVersion = view.readUnityVersion();

        ScriptRequest request = new ScriptRequest("Movement", speed, unityVersion);

        String error = validationService.validate(request);
        if (error != null) {
            view.showError(error);
            return;
        }

        GeneratedScript script = generatorService.generate(request);

        notificationService.notifyUser("Script Generated Successfully");
        view.displayCode(script);
    }
}