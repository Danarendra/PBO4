import java.util.ArrayList;
public class Book19 {
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    public Book19(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() { 
        return author; 
    }

    public String getIsbn() {
        return isbn; 
    }

    public boolean getIsAvailable() {
        return isAvailable; 
    }

    public void setTitle(String title) {
        this.title = title; 
    }

    public void setAuthor(String author) { 
        this.author = author; 
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn; 
    }
    
    public void setIsAvailable(boolean available) { 
        this.isAvailable = available; 
    }

    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    public void returnBook() {
        isAvailable = true;
        System.out.println(title + " has been returned.");
    }

    public String getInfo() {
        return title + " by " + author + " (ISBN: " + isbn + ") - " +
               (isAvailable ? "Available" : "Not Available");
    }
}
