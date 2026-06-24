package Controller;
import java.util.*;

import Model.Device;

public class ControllerDevice {

    private ArrayList<Device> daftar = new ArrayList<>();

    public void tambah(Device k) {
        daftar.add(k);
    }

    public void tampilkan() {
        for (Device k : daftar) {
            System.out.println(k.getDetails());
        }
    }
}