public class ShoppingCartFixed {
    public static void main(String[] args){
try{
    int quantity = Integer.parseInt("123");
    double price = 100.0;
    double total = quantity * price;
    System.out.println("total: $"+ total);
} catch (NumberFormatException e){
    System.out.println("Invalid quantity entered. Please enter a number");
    System.out.println("Using default quantity:1");
    double total = 100.0; //fallback value
    System.out.println("Total:$"+total);
}
System.out.println("Checkout completed successfully");
    }
    
}

