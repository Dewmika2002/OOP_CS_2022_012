package LW_06;

class Pet {
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String petName) {
        name = petName;
    }
    public String speak() {
        return "I'm your cuddly little pet.";
    }
}

class Cat extends Pet{

    @Override
    public String speak(){
        return"";
    }
}

class Dog extends Pet{

    @Override
    public String speak(){
        return"";
    }
}

public class Q1 {
    public static void main(String[] args) {
        Dog c = new Dog();
        System.out.println(c.speak());
    }
}
