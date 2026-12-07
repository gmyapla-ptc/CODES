/*Exercise 2: MEDIUM
New challenge
Upgrade your Book class.

Requirements:
1. Make all three attributes private.
2. Add getters for title, author, and price.
3. Add a setter for price.
4. Add a method applyDiscount(double percentage) that reduces the book's price.
5. Add a method displayInfo() that displays the updated information.
6. In main():
   - Create one Book object.
   - Display its original information.
   - Apply a 10% discount.
   - Display its updated information.
Important: Do not copy your previous code blindly. Build on it and think about how each method interacts with the object's attributes.

I'll review your code before we unlock Exercise 3. */

class Book1 {

   //attributes PRIVATE 
   private String title;
   private String author;
   private double price;

   //constructor
       public Book1(String title, String author, double price) {
       this.title = title;
       this.author = author;
       setPrice(price);
          }

  //GETTERS 
  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public double getPrice() {
    return price;
  }

public void setPrice(double price) { 
  if (price >= 0) {
    this.price = price;
  }
  else {
  System.out.println("INVALID");
}
} 

public void applyDiscount(double percentage) {
  if (percentage >= 0 && percentage <= 100) {  
  double discount = price * (percentage / 100);
  price = price - discount;
   }  else {
        System.out.println("INVALID DISCOUNT");
    }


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
        System.out.println("DISCOUNT : 10%");
        mybook.applyDiscount(10);
        mybook.displayInfo();
        
    }

        
    }
