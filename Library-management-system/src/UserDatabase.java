import java.util.ArrayList;
import java.util.List;

public class UserDatabase {
    private final List<Integer> users;

    public UserDatabase(){
        this.users = new ArrayList<>();
    }

    public String existingUser(Integer userId){
        if (users.contains(userId)){
            return "The user %d was found.".formatted(userId);
        }
        
        return "The user ID that you entered was not found.";
    }

    public void addUserToDatabase(Integer userId, List<String> books){
        users.add(userId);

        System.out.println("You have successfully registered to the database.");
    }

    @Override
    public String toString(){
        return "";
    }
}
