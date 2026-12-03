package models;
import contact.Sellable;
import engine.inventory;
 
public class Product implements Sellable<Product>{
    
private String name;
private double price;
private Category category;
private inventory Status;
Product(double price,String name,Category category){
    this.category=category;
    this.name=name;
    this.price=price;
}
@Override
public double itemPrice(){
    return this.price;
}
 public inventory returnInventory(){
        return this.Status.PRODUCT;
    }
@Override
public String description(){
  return  String.format("Product : %s | Price : %0.2f | Category : %s",this.name,this.price,this.category.describe());//%lf is in c++ not java
}
@Override
public Product discount(double discountProduct){
   double discountprice = this.price - (this.price*discountProduct)/100;//we cant take this.price as we can mutate the actual price
    return new Product(discountprice,this.name,this.category);
}

@Override
public String toString() {
    //return super.toString(); --> returns Object toString()
    return String.format("Product : %s | %s",this.name, this.category.describe());
}
}
/*
enum
%s doesn't actually mean "String type" as strictly as it sounds — 
it means "call .toString() on whatever I give you, and print that."
 Every enum in Java automatically gets a working toString() for free 
 (inherited from Enum class), which by default just returns the constant's name.

*/