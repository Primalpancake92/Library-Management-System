import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class InputHandler{
    private Scanner sc;
    private Book book;  

    public InputHandler(){
        this.sc = new Scanner(System.in);
    }

    public void whatToDo(String action){
        Map<String, Runnable> recognisedActions = new HashMap<>();

        recognisedActions.put("Borrow", Book::borrowBook());
        
        if (recognisedActions.containsKey(userAction)){
            
        }
    }
}