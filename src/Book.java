public class Book {
    private String title;
    private int quantity;

    public Book(String title, int quantity){
        setTitle(title);
        setQuantity(quantity);
    }
    public String getTitle(){
        return title;
    }

    public void setTitle(String title) {
        if(title != null && !title.trim().isEmpty()) {
            this.title = title;
        } else {
            System.out.println("Title cannot be empty!");
        }
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        if(quantity > 0 ) {
            this.quantity = quantity;
        } else {
            System.out.println("Quantity cannot be negative");
        }
    }
    @Override
    public String toString() {
        return title + " " + quantity + " " + "copies";
    }


}
