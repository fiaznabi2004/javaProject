package models;

import contact.Sellable;
import engine.inventory;

public class clothing implements Sellable<clothing> {
    private String Size;
    private String material;
    private double price;
    private Category category;
    private String name;
    private inventory Status;

    clothing(String name, String Size, String material, double price, Category category) {
        this.Size = Size;
        this.category = category;
        this.material = material;
        this.name = name;
        this.price = price;
    }

    @Override
    public double itemPrice() {
        return this.price;
    }
  public inventory returnInventory(){
        return this.Status.CLOTHING;
    }
    @Override
    public String description() {
        return String.format("Product %s | price %0.2f", this.name, this.price);
    }

    @Override
    public clothing discount(double discountprice) {
        double discountPrice = this.price - (this.price * discountprice) / 100;
        return new clothing(this.name, this.Size, this.material, discountPrice, this.category);
    }

    @Override
    public String toString() {
        return String.format("Product : %s  %s ", this.name, this.category.describe());
    }

    public void Extra_details() {
        System.out.println(String.format("The size of the clothing is %s and material used in this clothing is %s",
                this.Size, this.material));
    }
}
 