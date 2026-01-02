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
    private String coatColor;

    public Cats(String petName, String coatColor) {
        super(petName);
        this.coatColor = coatColor;
    }

    public String getCoatColor() {
        return coatColor;
    }

    public void setCoatColor(String coatColor) {
        this.coatColor = coatColor;
    }

    @Override
    public String getType() {
        return "Cat";
    }
}

class Dogs extends Pets {
    private double weight;

    public Dogs(String petName, double weight) {
        super(petName);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String getType() {
        return "Dog";
    }
}

public class Q4 {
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
                System.out.print("Enter coat color: ");
                String coatColor = sc.nextLine();
                pets.add(new Cats(petName, coatColor));
            } else if (petType.equalsIgnoreCase("d")) {
                System.out.print("Enter weight: ");
                double weight = sc.nextDouble();
                sc.nextLine();
                pets.add(new Dogs(petName, weight));
            } else {
                System.out.println("Invalid input, pet not added.");
            }
        }

        System.out.println("\nCats:");
        for (Pets p : pets) {
            if (p.getType().equalsIgnoreCase("Cat")) {
                Cats cat = (Cats) p;
                System.out.println(cat.getName() + " - " + cat.getType() + " - Coat Color: " + cat.getCoatColor());
            }
        }

        System.out.println("\nDogs:");
        for (Pets p : pets) {
            if (p.getType().equalsIgnoreCase("Dog")) {
                Dogs dog = (Dogs) p;
                System.out.println(dog.getName() + " - " + dog.getType() + " - Weight: " + dog.getWeight());
            }
        }

        sc.close();
    }
}

