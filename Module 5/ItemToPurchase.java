public class ItemToPurchase {
   //Private fields
   private String itemName;
   private int itemPrice;
   private int itemQuantity;

   //Default Constructor
   public ItemToPurchase (/*String itemName, int itemPrice, int itemQuantity*/) {
      this.itemName = "none";
      this.itemPrice = 0;
      this.itemQuantity = 0;
   }
    
   //public member methods (mutators & accessors)
   //ItemName
   public String getItemName() {
      return itemName;
   }
   
   public void setItemName(String itemName) {
      this.itemName = itemName;
   }
   
   //ItemPrice
   public int getItemPrice() {
      return itemPrice;
   }
   
   public void setItemPrice(int itemPrice) {
      this.itemPrice = itemPrice;
   }
   
   //Item Quantity
   public int getItemQuantity() {
      return itemQuantity;
   }
   
   public void setItemQuantity(int itemQuantity) {
      this.itemQuantity = itemQuantity;
   }
   
   //print item to purchase
   public void printItemPurchase() {
      System.out.println(itemQuantity + " " + itemName + " $" + itemPrice +  
                         " = $" + (itemPrice * itemQuantity));
   }
}