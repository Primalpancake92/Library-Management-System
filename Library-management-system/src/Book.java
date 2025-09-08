public class Book {
    private int bookId;
    private String bookTitle;
    private String author;
    private String genre;
    private int year;
    private boolean borrowed = false;

    public Book(int bookId, String bookTitle, String author, String genre, int year){
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.author = author;
        this.genre = genre;
        this.year = year;
    }

    public void setBookId(int bookId){
        this.bookId = bookId;
    }

    public void setBookTitle(String bookTitle){
        this.bookTitle = bookTitle;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public void setGenre(String genre){
        this.genre = genre;
    }

    public void setYear(int year){
        this.year = year;
    }

    public int getBookId(){
        return bookId;
    }

    public String getBookTitle(){
        return bookTitle;
    }

    public String getAuthor(){
        return author;
    }

    public String getGenre(){
        return genre;
    }

    public int getYear(){
        return year;
    }

    public String borrowBook(){
        if (this.borrowed == true){
            return "This book is borrowed already.";
        } else {
            this.borrowed = true;
            return "You have borrowed this book.";
        }
    }

    @Override
    public String toString() {
        return "Book ID: " + bookId +
            ", Title: " + bookTitle +
            ", Author: " + author +
            ", Genre: " + genre +
            ", Year: " + year;
    }
}
