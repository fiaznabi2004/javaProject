package engine;

public enum inventory{
    BOOK(0.2),
    PRODUCT(0.3),
    CLOTHING(0.2);

    private final double  taxRate;
   
    inventory(double taxRate){
      this.taxRate=taxRate;
    }
    //getter
    public double returnTaxrate (){
        return this.taxRate; 
    }

}
//each constant carries its own data via the constructor, not just a name.