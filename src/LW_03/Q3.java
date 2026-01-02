package LW_03;

import java.util.Scanner;

class Owner {
    private String ownerName;
    private String phoneNo;

    public Owner(){
        ownerName = "Unknown";
        phoneNo = "Not available";
    }

    public Owner(String ownerName, String phoneNo){
        this.ownerName = ownerName;
        this.phoneNo = phoneNo;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}
class Bicycle {

    private Owner owner;

    public Bicycle(){
        owner = new Owner();
    }

    public Bicycle(String name, String phone){
        owner = new Owner(name, phone);
    }

    public Owner getOwner(){
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}


public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter owner name : ");
        String name = sc.next();

        System.out.print("Enter owner phone number : ");
        String phone = sc.next();

        Owner newOwner = new Owner(name,phone);

        System.out.println("Owner name :");

        
    }
}
