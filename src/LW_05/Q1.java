package LW_05;

import com.sun.jdi.connect.Connector;

import java.util.ArrayList;

abstract class BorrowableItems{

     abstract void displayInfo();

 }

 class Book extends BorrowableItems{

     private String title;
     private String author;
     private String ISBN;
     private boolean available;

     Book(){
         title = "Unknown";
         author = "Unknown";
         ISBN = "Undefined";
         available = false;
     }

     Book(String title, String author, String ISBN, boolean available) {
         this.title = title;
         this.author = author;
         this.ISBN = ISBN;
         this.available = available;
     }

     public String getTitle() {
         return title;
     }

     public void setTitle(String title) {
         this.title = title;
     }

     public String getAuthor() {
         return author;
     }

     public void setAuthor(String author) {
         this.author = author;
     }

     public String getISBN() {
         return ISBN;
     }

     public void setISBN(String ISBN) {
         this.ISBN = ISBN;
     }

     public boolean isAvailable() {
         return available;
     }

     public void setAvailable(boolean available) {
         this.available = available;
     }

     void displayInfo();
 }

 class Person{

    private String name;

    Person(){
        name = "Unknown";
    }

    Person(String name){
        this.name = name;
    }

 }

 class Student extends Person{

 }

 class Library{

     ArrayList<BorrowableItems> borrowableItemsList = new ArrayList<>();

     public void addItems(BorrowableItems item){
        borrowableItemsList.add(item);
        System.out.println("Item add to the library");
     }

     public boolean checkItems(){

     }

     public void displayItems(){

     }

     public void displayInformation(){

     }


 }


public class Q1 {
    public static void main(String[] args) {

    }
}
