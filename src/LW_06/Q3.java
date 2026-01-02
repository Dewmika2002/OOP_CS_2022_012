package LW_06;

import java.util.ArrayList;
import java.util.Scanner;

class Pets {
    private String petName;

    public Pets(String petName) {
        this.petName = petName;
    }

    public String getName() {
        return petName;
    }

    public String getType() {
        return "Pet";
    }
}

class Cats extends Pets {
    public Cats(String petName) {
        super(petName);
    }

    @Override
    public String getType() {
        return "Cat";
    }
}

class Dogs extends Pets {
    public Dogs(String petName) {
        super(petName);
    }

    @Override
    public String getType() {
        return "Dog";
    }
}

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pets> pets = new ArrayList<>();

        while (true) {
            System.out.print("Enter pet name (or STOP to finish): ");
            String petName = sc.nextLine();
            if (petName.equalsIgnoreCase("STOP")) {
                break;
            }

            System.out.print("Enter pet type ('c' for Cat, 'd' for Dog): ");
            String petType = sc.nextLine();

            if (petType.equalsIgnoreCase("c")) {
                pets.add(new Cats(petName));
            } else if (petType.equalsIgnoreCase("d")) {
                pets.add(new Dogs(petName));
            } else {
                System.out.println("Invalid input, pet not added.");
            }
        }

        System.out.println("\nCats:");
        for (Pets p : pets) {
            if (p.getType().equalsIgnoreCase("Cat")) {
                System.out.println(p.getName());
            }
        }

        System.out.println("\nDogs:");
        for (Pets p : pets) {
            if (p.getType().equalsIgnoreCase("Dog")) {
                System.out.println(p.getName());
            }
        }

        sc.close();
    }
}

