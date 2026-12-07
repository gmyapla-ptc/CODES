/* 
Exercise 1: EASY
Create a Java class named Book.

Requirements:
1. Create three attributes:
   - title (String)
   - author (String)
   - price (double)
2. Create a constructor that initializes all three attributes.
3. Create a method named displayInfo() that prints the book's details.
4. In main(), create one Book object and call displayInfo().
Rules: Use an online Java compiler. No NetBeans needed for this simple console exercise.

Write the code yourself and paste it here. I'll review it before we proceed to Medium difficulty.
*/

class Book {

   //attributes
   String title;
   String author;
   double price;

   //constructor
   public Book(String title, String author, double price) {
       this.title = title;
       this.author = author;
       this.price = price;
          }
//displayInfo
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
          }


//main
    public static void main (String[] args) {
        Book mybook = new Book("How to Rich in 5 days Illegally", "Gerecho Yapla", 255);
        mybook.displayInfo();
        
    }

        
    }
    




    
