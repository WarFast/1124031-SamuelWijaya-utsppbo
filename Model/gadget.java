package Model;

public abstract class gadget {
    private String brand;
    private String model;
    private int ramSize;
    private int storageSize;
    public gadget (String brand, String model,int ramSize,int storageSize){
        this.brand = brand;
        this.model = model;
        this.ramSize = ramSize;
        this.storageSize = storageSize;

    }
    public String getBrand(){
        return brand;
    }
    public String getModel (){
        return model;
    }
    public int getRamsize(){
        return ramSize;
    }
    public int getStoragsize(){
        return storageSize;
    }
    public abstract String getPrint();
}
