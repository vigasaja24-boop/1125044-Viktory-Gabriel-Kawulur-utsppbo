import Controller.ControllerDevice;
import Model.*;


public class Main {

    public static void main(String[] args) {

        ControllerDevice dc =
                new ControllerDevice();

        dc.tambah(new Handphone("HandPhone", "VIVO", "J24Prime", 30, 256));
        dc.tambah(new Komputer("Komputer","SHARK","AMD SHARK PRO", 70,800, "AMD RYZEN 7000", "INTEL CORE"));
        dc.tambah(new Laptop("Laptop", "VIVO", "J24Prime", 30, 256));

        System.out.println("=== Data Device ===");
        dc.tampilkan();

    }
}