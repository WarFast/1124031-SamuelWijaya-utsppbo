package Model;

public abstract class gadget {
    private String brand;
    private String model;
    public gadget (String brand, String model){
        this.brand = brand;
        this.model = model;
    }
    public String getBrand(){
        return brand;
    }
    public String getModel (){
        return model;
    }
    public abstract String getBootInfo();
}
