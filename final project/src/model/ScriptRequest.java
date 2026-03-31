package model;

public class ScriptRequest {
    private String scriptType;
    private float speed;
    private String unityVersion;

    public ScriptRequest(String scriptType, float speed, String unityVersion) {
        this.scriptType = scriptType;
        this.speed = speed;
        this.unityVersion = unityVersion;
    }

    public String getScriptType() {
        return scriptType;
    }

    public float getSpeed() {
        return speed;
    }

    public String getUnityVersion() {
        return unityVersion;
    }
}