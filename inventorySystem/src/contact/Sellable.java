package contact;

import engine.inventory;

public interface Sellable<T>{
 double itemPrice();
 T discount(double discountPercent);
 String description();
 inventory returnInventory();
}
/*
// <T> T discount(double discountPercent);

wrote <T> again on the method itself, right before the return type.
 That declares a brand new, unrelated type parameter also confusingly named T,
  which has
  nothing to do with the interface's Sellable<T>.
   Java lets you do this syntactically, but it defeats the whole purpose — 
this method could now return literally any type, unconnected to what the interface promised.
*/