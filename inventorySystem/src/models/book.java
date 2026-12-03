package models;

import contact.Sellable;
import engine.inventory;

public class book implements Sellable<book>{
    private String name;
    private String author;
    private Category category;
    private double price;
    private inventory Status;

    book(String name,String author,double price,Category category){
        this.author=author;
        this.category=category;
        this.name=name;
        this.price=price;
    }
    @Override 
    public double itemPrice(){
        return this.price;
    } 
    public inventory returnInventory(){
        return this.Status.BOOK;
    }
    @Override 
    public String description(){
        return String.format("book:%s |author %s | price %0.2f",this.name,this.author,this.price);
    }

    @Override 
    public book discount(double price)
    {
        double discountprice = this.price - (this.price * price)/100;
        return new book(this.name, this.author, discountprice, this.category);
    }
    @Override 
    public String toString(){
      return String.format("book:%s |author %s | category %s",this.name,this.author,this.category.describe());
    }
}
