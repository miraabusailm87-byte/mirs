package services;

public class TemplateService {

    public String getPlayerMovementTemplate(float speed) {
        return "using UnityEngine;\n\n" +
               "public class PlayerMovement : MonoBehaviour\n" +
               "{\n" +
               "    public float speed = " + speed + "f;\n\n" +
               "    void Update()\n" +
               "    {\n" +
               "        float move = Input.GetAxis(\"Horizontal\");\n" +
               "        transform.Translate(Vector3.right * move * speed * Time.deltaTime);\n" +
               "    }\n" +
               "}\n";
    }
}