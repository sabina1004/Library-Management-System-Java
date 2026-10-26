public class Library {
    private String name;
    private int capacity;
    private Book[] books;
    private int bookCount;
    private int totalBooks;

    public Library(String name, int capacity) {
        if(name == null || name.trim().isEmpty()) {
            System.out.println("Library name cannot be empty!");
        }
        if (capacity <= 0 ) {
            System.out.println("Capacity cannot be negative!");
        }

        this.name = name.trim();
        this.capacity = capacity;
        this.books = new Book[capacity];
        this.bookCount = 0;
        this.totalBooks = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            System.out.println("Name cannot be empty!");
        }
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
    if(capacity > 0 && capacity > totalBooks) {
        this.capacity = capacity;
    }

    if(books.length < capacity) {
        Book[] newBooks = new Book[capacity];

        for (int i = 0; i < bookCount; i++) {
            newBooks[i] = books[i];
        }
        books = newBooks;
    }
    else {
        System.out.println("Capacity cannot be less than total books.");
    }

    }

    public int getTotalBooks() {
        return totalBooks;
    }

    public int getAvailableSpace() {
        return capacity - totalBooks;
    }

    public int getBookCount() {
        return bookCount;
    }


    public Book[] getBooks() {
        Book[] copy = new Book[bookCount];

        for (int i = 0; i < bookCount; i++) {
            copy[i] = new Book(
                    books[i].getTitle(),
                    books[i].getQuantity()
            );
        }

        return copy;
    }

    public boolean addBook(String title, int quantity) {
        if (title == null || title.trim().isEmpty() || quantity <= 0) {
            System.out.println("Invalid title or quantity.");
            return false;
        }

        if (quantity > getAvailableSpace()) {
            System.out.println("Not enough space in this library.");
            return false;
        }

        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title.trim())) {

                books[i].setQuantity(books[i].getQuantity() + quantity);

                totalBooks += quantity;

                System.out.println("Book quantity updated successfully.");
                return true;
            }
        }

        if (bookCount < books.length) {
            books[bookCount] = new Book(title, quantity);
            bookCount++;
            totalBooks += quantity;

            System.out.println("Book added successfully.");
            return true;
        }

        return false;
    }

    public void showBooks() {
        System.out.println("\nLibrary: " + name);

        if (bookCount == 0) {
            System.out.println("No books in this library.");
            return;
        }

        for (int i = 0; i < bookCount; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
    }

    @Override
    public String toString() {
        return "Library: " + name
                + "\nCapacity: " + capacity
                + "\nTotal Books: " + totalBooks
                + "\nAvailable Space: " + getAvailableSpace();
    }
}