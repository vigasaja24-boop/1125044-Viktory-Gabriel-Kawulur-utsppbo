package View;
import Model.Device;

public class DeviceView {

    public void tampilMenu() {
        System.out.println("1. Tambah Device");
        System.out.println("2. Tampilkan Device");
    }

    public void tampilData(Device k) {
        System.out.println(k.getDetails());
    }
}