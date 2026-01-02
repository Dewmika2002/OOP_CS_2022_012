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

public class PetManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pets> pets = new ArrayList<>();
        ArrayList<Cats> catList = new ArrayList<>();
        ArrayList<Dogs> dogList = new ArrayList<>();

        while (true) {
            System.out.print("Enter pet name (or STOP to finish): ");
            String petName = sc.nextLine();
            if (petName.equalsIgnoreCase("STOP")) break;

            System.out.print("Enter pet type ('c' for Cat, 'd' for Dog): ");
            String petType = sc.nextLine();

            if (petType.equalsIgnoreCase("c")) {
                System.out.print("Enter coat color: ");
                String coatColor = sc.nextLine();
                Cats cat = new Cats(petName, coatColor);
                pets.add(cat);
                catList.add(cat);
            } else if (petType.equalsIgnoreCase("d")) {
                System.out.print("Enter weight: ");
                double weight = sc.nextDouble();
                sc.nextLine();
                Dogs dog = new Dogs(petName, weight);
                pets.add(dog);
                dogList.add(dog);
            } else {
                System.out.println("Invalid input, pet not added.");
            }
        }

        int choice;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add Cat");
            System.out.println("2. Add Dog");
            System.out.println("3. Remove Cat");
            System.out.println("4. Remove Dog");
            System.out.println("0. Quit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter cat name: ");
                    String catName = sc.nextLine();
                    System.out.print("Enter coat color: ");
                    String coatColor = sc.nextLine();
                    Cats newCat = new Cats(catName, coatColor);
                    pets.add(newCat);
                    catList.add(newCat);
                    break;
                case 2:
                    System.out.print("Enter dog name: ");
                    String dogName = sc.nextLine();
                    System.out.print("Enter weight: ");
                    double weight = sc.nextDouble();
                    sc.nextLine();
                    Dogs newDog = new Dogs(dogName, weight);
                    pets.add(newDog);
                    dogList.add(newDog);
                    break;
                case 3:
                    System.out.print("Enter cat name to remove: ");
                    String removeCatName = sc.nextLine();
                    Cats catToRemove = null;
                    for (Cats c : catList) {
                        if (c.getName().equalsIgnoreCase(removeCatName)) {
                            catToRemove = c;
                            break;
                        }
                    }
                    if (catToRemove != null) {
                        catList.remove(catToRemove);
                        pets.remove(catToRemove);
                        System.out.println("Cat removed.");
                    } else {
                        System.out.println("Cat not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter dog name to remove: ");
                    String removeDogName = sc.nextLine();
                    Dogs dogToRemove = null;
                    for (Dogs d : dogList) {
                        if (d.getName().equalsIgnoreCase(removeDogName)) {
                            dogToRemove = d;
                            break;
                        }
                    }
                    if (dogToRemove != null) {
                        dogList.remove(dogToRemove);
                        pets.remove(dogToRemove);
                        System.out.println("Dog removed.");
                    } else {
                        System.out.println("Dog not found.");
                    }
                    break;
                case 0:
                    System.out.println("Quitting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }

            System.out.println("\nCurrent Cats:");
            for (Cats c : catList) {
                System.out.println(c.getName() + " - Coat Color: " + c.getCoatColor());
            }
            System.out.println("\nCurrent Dogs:");
            for (Dogs d : dogList) {
                System.out.println(d.getName() + " - Weight: " + d.getWeight());
            }

        } while (choice != 0);

        sc.close();
    }
}
