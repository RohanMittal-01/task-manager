package org.task.UI;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ConsoleUI {

    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void header(String title) {
        System.out.println("================================");
        System.out.println("  " + title);
        System.out.println("================================");
    }

    public static void footer(String text) {
        System.out.println("--------------------------------");
        System.out.println(text);
    }
}