package LW_01;

public class Q_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length in centimeters: ");
        double cm = sc.nextDouble();

        double totalInches = cm / 2.54;

        int feet = (int) (totalInches / 12);

        double inches = totalInches % 12;

        System.out.println("Feet: " + feet);
        System.out.println("Inches: " + String.format("%.2f", inches));
    }
}
