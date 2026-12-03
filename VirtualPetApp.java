package virtualpet;

import java.util.Scanner;

public class VirtualPetApp {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("1. Create Pet   2. Exit");

            while (input.hasNextLine()) {
                String choice = input.nextLine().trim();

                if (choice.equals("2")) {
                    break;
                }

                if (choice.equals("1")) {
                    System.out.print("Enter pet name: ");
                    if (!input.hasNextLine()) {
                        break;
                    }

                    Pet pet = new Pet(input.nextLine());
                    pet.addObserver(new MoodMonitor());
                    System.out.println(pet.name + " has been born!");
                    runMenu(input, pet);
                    break;
                }

                System.out.println("Choose 1 or 2.");
            }
        }

        System.out.println("Goodbye!");
    }

    static void runMenu(Scanner input, Pet pet) {
        while (true) {
            System.out.println("\n" + pet.status());
            System.out.println(
                "1 Feed | 2 Play | 3 Exit | 4 Water | 5 Sleep/Wake | 6 Hat | 7 Scarf"
            );

            if (!input.hasNextLine()) {
                return;
            }

            switch (input.nextLine().trim()) {
                case "1":
                    pet.care(Care.FEED);
                    break;
                case "2":
                    pet.care(Care.PLAY);
                    break;
                case "3":
                    return;
                case "4":
                    pet.care(Care.WATER);
                    break;
                case "5":
                    pet.toggleSleep();
                    break;
                case "6":
                    pet.wear("hat");
                    break;
                case "7":
                    pet.wear("scarf");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
