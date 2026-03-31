package generator;

import controller.ScriptController;
import view.ScriptView;

public class Main {

    public static void main(String[] args) {

        ScriptView view = new ScriptView();
        ScriptController controller = new ScriptController(view);

        controller.start();
    }
}