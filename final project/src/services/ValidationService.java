package services;

import model.ScriptRequest;

public class ValidationService {

    public String validate(ScriptRequest request) {
        if (request.getSpeed() <= 0) {
            return "Speed must be greater than 0";
        }
        if (request.getUnityVersion() == null || request.getUnityVersion().trim().isEmpty()) {
            return "Unity version is required";
        }
        return null;
    }
}