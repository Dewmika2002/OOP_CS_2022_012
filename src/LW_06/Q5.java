package LW_06;

ArrayList<Dogs> dogList = new ArrayList<>();


for (Pets p : pets) {
        if (p.getType().equalsIgnoreCase("Dog")) {
        dogList.add((Dogs) p);
        }
        }

        if (!dogList.isEmpty()) {
double sum = 0;
double min = dogList.get(0).getWeight();
double max = dogList.get(0).getWeight();

    for (Dogs d : dogList) {
double w = d.getWeight();
sum += w;
        if (w < min) min = w;
        if (w > max) max = w;
    }

double average = sum / dogList.size();

    System.out.println("Number of dogs: " + dogList.size());
        System.out.println("Average weight: " + average);
    System.out.println("Minimum weight: " + min);
    System.out.println("Maximum weight: " + max);
} else {
        System.out.println("No dogs in the list.");
}

