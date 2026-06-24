package Model;

public class Laptop extends Device implements Replace_Laptop {

    public Laptop (String Nama, String brand, String model, int ramSize, int storageSize){
        super(brand, model, OS.ANDROID, ramSize, storageSize);
        this.Nama = Nama;
        this.brand = brand;
        this.model = model;
        this.ramSize = ramSize;
        this.storageSize = storageSize;
    }
    public String getNama() {
        return Nama;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public int getRam() {
        return ramSize;
    }
    public int getStorage() {
        return storageSize;
    }
    
    public void turnOn() {
        System.out.println( " Berfungsi ");
    }
        
    public void turnOff() {
        System.out.println( " Berfungsi ");
    }
        
    public void update() {
        System.out.println( " Terbaru ");
    }
    @Override
    public String getDetails(){
                return "Barang : " + Nama +
               " | Brand : " + brand +
               " | Model : " + model +
               " | Operating System : " + Os +
               " | Ram size : " + ramSize + "RAM | Storage size : " + storageSize + "GB";
    
    }
    @Override
    public void replaceRAM() {
        System.out.println(ramSize);
    }
    @Override
    public void replaceStorage() {
        System.out.println(ramSize);
    }
}