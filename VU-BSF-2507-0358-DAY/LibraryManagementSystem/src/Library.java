/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void lendBook(Book book,
                         Member member,
                         String borrowDate,
                         String dueDate) {

        if (!book.isAvailable()) {
            System.out.println(
                "Book already on loan!"
            );
            return;
        }

        Loan loan =
            new Loan(member,
                     book,
                     borrowDate,
                     dueDate);

        loans.add(loan);
        member.getLoans().add(loan);

        book.setAvailable(false);

        System.out.println(
            book.getTitle()
            + " lent to "
            + member.getName()
        );
    }

    public void returnBook(Book book) {

        book.setAvailable(true);

        System.out.println(
            book.getTitle()
            + " returned."
        );
    }

    public void printLibrary() {

        System.out.println("\nBOOKS");

        for (Book b : books) {
            System.out.println(b);
        }

        System.out.println("\nMEMBERS");

        for (Member m : members) {
            System.out.println(m);
        }
    }
}
    
