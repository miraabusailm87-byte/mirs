package view;

import java.util.Scanner;
import model.GeneratedScript;

public class ScriptView {
    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("Unity C# Template Generator");
        System.out.println("1) Player Movement Script");
        System.out.print("Choose option: ");
    }

    public int readOption() {
        return scanner.nextInt();
    }

    public float readSpeed() {
        System.out.print("Enter player speed: ");
        return scanner.nextFloat();
    }

    public String readUnityVersion() {
        System.out.print("Enter Unity version (example: 2021): ");
        scanner.nextLine(); // تنظيف
        return scanner.nextLine();
    }

    public void displayCode(GeneratedScript script) {
        System.out.println("\nGenerated Script Name: " + script.getScriptName());
        System.out.println("====================================");
        System.out.println(script.getCode());
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }
}