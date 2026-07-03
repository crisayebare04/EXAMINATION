/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class LibraryDemo {
    
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 =
            new Book("001",
                     "Java Programming",
                     "David Hope");

        Book b2 =
            new Book("002",
                     "OOP Concepts",
                     "John");

        Book b3 =
            new Book("003",
                     "Database Systems",
                     "Mary");

        Member m1 =
            new Member("M001",
                       "Chris");

        Member m2 =
            new Member("M002",
                       "Ryan");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        library.registerMember(m1);
        library.registerMember(m2);

        System.out.println(
            "===== BEFORE ====="
        );

        library.printLibrary();

        library.lendBook(
            b1,
            m1,
            "16/06/2026",
            "23/06/2026"
        );

        library.lendBook(
            b1,
            m2,
            "16/06/2026",
            "23/06/2026"
        );

        library.returnBook(b1);

        System.out.println(
            "\n===== AFTER ====="
        );

        library.printLibrary();
    }
}
    
