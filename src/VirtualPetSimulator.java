import java.util.Scanner;

public class VirtualPetSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Virtual Pet Care Simulator!");
        System.out.print("Enter your pet type (Dog/Cat): ");
        String type = sc.nextLine();

        System.out.print("Enter your pet's name: ");
        String name = sc.nextLine();

        System.out.print("Enter your pet's age: ");
        int age = sc.nextInt();
        sc.nextLine();

        Pet myPet;

        if (type.equalsIgnoreCase("Dog")) {
            myPet = new Dog(name, age);
        } else if (type.equalsIgnoreCase("Cat")) {
            myPet = new Cat(name, age);
        } else {
            System.out.println("Invalid pet type! Defaulting to Dog.");
            myPet = new Dog(name, age);
        }

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Pet Care Menu ---");
            System.out.println("1. Feed Pet");
            System.out.println("2. Play with Pet");
            System.out.println("3. Let Pet Sleep");
            System.out.println("4. Pet Sound");
            System.out.println("5. Special Action");
            System.out.println("6. Show Pet Status");
            System.out.println("7. Exit");
            System.out.print("Choose an action: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> myPet.eat();
                case 2 -> myPet.play();
                case 3 -> myPet.sleep();
                case 4 -> myPet.makeSound();
                case 5 -> myPet.specialAction();
                case 6 -> myPet.showStatus();
                case 7 -> {
                    exit = true;
                    System.out.println("Thanks for playing with your pet!");
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
