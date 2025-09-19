public class LibraryDemo19 {
    public static void main(String[] args) {
        Library19 lib = new Library19("City Library");

        Book19 b1 = new Book19("Java Programming", "Herbert Schildt", "12345");
        Book19 b2 = new Book19("Database Systems", "Ramez Elmasri", "67890");

        Member19 m1 = new Member19("M001", "Alice");
        Member19 m2 = new Member19("M002", "Bob");

        lib.addBook(b1);
        lib.addBook(b2);
        lib.registerMember(m1);
        lib.registerMember(m2);

        lib.showBooks();

        m1.borrow(b1); 
        m2.borrow(b1); 
        m1.listBorrowedBooks();

        m1.returnBook(b1); 
        m2.borrow(b1);     
        m2.listBorrowedBooks();
    }
}
