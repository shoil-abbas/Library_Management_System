import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!");
    }

    // Register Member
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("✅ Member registered successfully!");
    }

    // Display All Books
    public void displayAllBooks() {
        System.out.println("\n=== ALL BOOKS ===");
        for (Book book : books) {
            book.displayBook();
        }
    }

    // Display Available Books
    public void displayAvailableBooks() {
        System.out.println("\n=== AVAILABLE BOOKS ===");
        for (Book book : books) {
            if (book.isAvailable()) {
                book.displayBook();
            }
        }
    }

    // Search Books
    public void searchBooks(String keyword) {
        System.out.println("\nSearch Results:");
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                book.displayBook();
            }
        }
    }

    // Borrow Book
    public void borrowBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member == null) {
            System.out.println("❌ Member not found!");
            return;
        }

        if (book == null) {
            System.out.println("❌ Book not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("❌ Book is already borrowed!");
            return;
        }

        book.setAvailability(false);
        member.borrowBook(book);

        System.out.println("✅ Book borrowed successfully!");
        System.out.println("Member: " + member.getName());
        System.out.println("Book: " + book.getTitle());
    }

    // Return Book
    public void returnBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member == null || book == null) {
            System.out.println("❌ Invalid Member ID or ISBN!");
            return;
        }

        book.setAvailability(true);
        member.returnBook(book);
        System.out.println("✅ Book returned successfully!");
    }

    // Helper Methods
    private Book findBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    private Member findMember(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }
}
