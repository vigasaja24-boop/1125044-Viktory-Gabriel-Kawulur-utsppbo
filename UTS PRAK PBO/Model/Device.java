package Model;

public abstract class Device {
    protected String Nama;
    protected OS Os;
    protected int ramSize;
    protected int storageSize;
    protected String brand;
    protected String model;

    public Device (String Nama, String brand, String model, int ramSize, int storageSize, OS Os){
        this.Nama = Nama;
        this.brand = brand;
        this.model = model;
        this.Os = Os;
        this.ramSize = ramSize;
        this.storageSize = storageSize;
    }
    public Device(String brand2, String model2, OS android, int ramSize2, int storageSize2) {
        //TODO Auto-generated constructor stub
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
    public OS getOS() {
        return Os;
    }
    public int getRam() {
        return ramSize;
    }
    public int getStorage() {
        return storageSize;
    }
    public abstract String getDetails();
    public void replaceCPU(int cpu) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'replaceCPU'");
    }
}