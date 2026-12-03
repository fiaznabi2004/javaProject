package models;

public class Category {
    private final String id;
    private String name;

    public Category(String id,String name){
        this.id = id;
        this.name = name;
    }
    public String describe(){
        return id+""+name;
    }
}
