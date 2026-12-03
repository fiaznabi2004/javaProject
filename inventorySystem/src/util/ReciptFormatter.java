package util;

import contact.Sellable;

public class ReciptFormatter {
   public void reciptFormTop(){
    System.out.println("\t\t\t\t\t\t\t My Shop\n");
    System.out.println("\t\t\t\t\t\t\tShop Recipt\n");
    System.out.println("===================================\n");
   }
   public  void reciptFormBottom(){
    System.out.println("===================================\n");
    System.out.println("\t\t\t\t\t\t\t Thank you !");
   }
   public void OrderFormat(){

   }
   public <T extends Sellable> void modelFormat(T x){// this is how we extend a generic from the interface and its subtype
    System.out.println("\n\t\tQuantity :\n");
    System.out.println("-----------------------------------\n");
     x.toString();     
    System.out.println("-----------------------------------\n");
    System.out.println("Subtotal     \n");
    System.out.println(String.format("Tax  (%lf)    \n",x.returnInventory().returnTaxrate()));
    System.out.println("===================================\n");
    
    }

}
