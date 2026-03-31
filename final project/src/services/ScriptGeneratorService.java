package services;

import model.GeneratedScript;
import model.ScriptRequest;

public class ScriptGeneratorService {

    private final TemplateService templateService = new TemplateService();

    public GeneratedScript generate(ScriptRequest request) {
        
        String code = templateService.getPlayerMovementTemplate(request.getSpeed());
        return new GeneratedScript("PlayerMovement.cs", code);
    }
}