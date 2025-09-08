import java.util.HashMap;

public class Library {
    private final HashMap<Integer, Integer> library;

    public Library(){
        this.library = new HashMap<>();
    }

    public void returnBookToLibrary(Integer bookId, Integer quantity){
        if (quantity < 0){
            System.out.println("There cannot be less than 0 books.");
            return;
        } 
        int currentQuantity = library.getOrDefault(bookId, 0);
        library.put(bookId, currentQuantity + quantity);
    }

    public void borrowBookFromLibrary(Integer bookId, Integer quantity){
        if (!library.containsKey(bookId)) {
            System.out.println("There is no such book ID in the library.");
            return;
        }
        if (quantity <= 0) {
            System.out.println("Quantity to remove must be positive.");
            return;
        }

        int currentQuantity = library.get(bookId);
        int newQuantity = currentQuantity - quantity;
        
        if (newQuantity <= 0) {
            library.remove(bookId);
            System.out.printf("All copies of book ID %d have been removed.%n", bookId);
        } else {
            library.put(bookId, newQuantity);
            System.out.printf("Removed %d copies of book ID %d. %d remaining.%n", quantity, bookId, newQuantity);
        }
    }

    public String getBookQuantities(){
        if (library.isEmpty()){
            return "There are no books.";
        }
        
        String libInventory = "";
        for (Integer bookId : library.keySet()){
            Integer amount = library.get(bookId);
            libInventory += "%d : %d".formatted(bookId, amount);
        }

        return libInventory;
    }
}
