import java.util.ArrayList;
import java.util.List;

public class User{
    private Integer userId;
    private String firstName;
    private String lastName;
    private List<Book> booksBorrowed;

    public User (Integer userId, String firstName, String lastName){
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.booksBorrowed = new ArrayList<>();
    }

    public void setUserId(Integer userId){
        this.userId = userId;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public int getUserId(){
        return userId;
    }    

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getFullName(){
        return firstName + " " + lastName;
    }


    public void userBorrowsBook(Book bookChoice, int amount){
        booksBorrowed.add(bookChoice);
    }

    public void userReturnsBook(Book returnedBook, int amount){
        booksBorrowed.remove(returnedBook);
    }

    public List<String> getBooksBorrowed(){
        List<String> formattedList = new ArrayList<>();
        for (Book book : this.booksBorrowed){
            formattedList.add(book.getBookTitle());
        }
        return formattedList;
    }

    @Override
    public String toString(){
        return """
                User details:
                User ID: %d
                First name: %s
                Last name: %s
                Books borrowed: %s
                """.formatted(userId, firstName, lastName, this.getBooksBorrowed());
    }
}