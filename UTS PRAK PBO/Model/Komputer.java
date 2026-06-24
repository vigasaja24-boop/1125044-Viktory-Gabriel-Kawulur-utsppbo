package Model;

public class Komputer extends Device implements replace_Komputer {

    private String cpu;
    private String gpu;

    public Komputer (String Nama, String brand, String model, int ramSize, int storageSize, String cpu, String gpu){
        super(brand, model, OS.ANDROID, ramSize, storageSize);
        this.Nama = Nama;
        this.brand = brand;
        this.model = model;
        this.ramSize = ramSize;
        this.storageSize = storageSize;
        this.cpu = cpu;
        this.gpu = gpu;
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
               " | Ram size : " + ramSize + "RAM | Storage size : " + storageSize + "GB | CPU : " + cpu +"  | Storage size : " + gpu + "GB";
    
    }
    @Override
    public void replaceRAM() {
        System.out.println(ramSize);
    }
    @Override
    public void replaceStorage() {
        System.out.println(storageSize);
    }
    @Override
    public void replaceCPU() {
        System.out.println(cpu);
    }
    @Override
    public void replaceGPU() {
        System.out.println(gpu);
    }
}