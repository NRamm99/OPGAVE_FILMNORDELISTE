import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String[] movies = new String[5];

        createList(movies);
        printList(movies);

        EditList(movies);
    }

    private static void EditList(String[] movies) {
       while(true){
           printList(movies);
           printToConsole("""
                ----- Vil du ændre listen? -----
                1... Ja
                2... Nej
                --------------------------------
                """);
           int userInput = input.nextInt();
           if (userInput == 1) {
               clearConsole();
               printList(movies);
               printToConsole("Indtast nummeret på hvilken film du ønsker at ændre.");
               System.out.print("Jeg ønsker at ændre: ");
               userInput = input.nextInt();
               input.nextLine();
               clearConsole();
               movies[(userInput-1)] = "▶[DU ER HER]◀";
               printList(movies);
               printToConsole("Du ændrer nu nummer " + userInput + ".");
               System.out.print("Nye film: ");
               movies[(userInput-1)] = input.nextLine();
           } else {
               return;
           }
       }
    }

    private static void createList(String[] movies) {
        for (int n = 0; n <= (movies.length - 1); n++) {
            printToConsole("Indtast film #" + (n + 1) + ":", true);
            movies[n] = input.nextLine();
        }
    }

    public static void printList(String[] movies) {
        clearConsole();
        System.out.println("---------- Filmliste ----------");
        for (int n = 0; n <= movies.length - 1; n++) {
            System.out.println((n + 1) + ": " + movies[n]);
        }
        System.out.println();
    }

    public static void clearConsole() {
        for (int n = 0; n < 20 - 1; n++) {
            System.out.println();
        }
    }

    public static void printToConsole(String text, boolean clear) {
        if (clear) {
            clearConsole();
        }
        System.out.println(text);
    }

    public static void printToConsole(String text) {
        printToConsole(text, false);
    }

}