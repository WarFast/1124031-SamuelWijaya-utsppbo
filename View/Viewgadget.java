package View;
import java.util.ArrayList;
import java.util.Scanner;
import Controller.*;
import Model.*;
class Input {
    private static final Scanner scanner = new Scanner(System.in);

    public static String getString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static int getInt(String prompt) {
        System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine(); 
                return value;
    }
}
 class Main {
    private static final ArrayList<gadget> daftarGadget = new ArrayList<>();
    public static void main(String[] args) {
        
         while (true) {
            System.out.println(" MENU KENDARAAN");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Print Semua Kendaraan");
            System.out.println("3. Keluar");
            int pilihan = Input.getInt("Pilih opsi: ");
            if (pilihan == 1) {
                tambahGadgetMenu();
            } else if (pilihan == 2) {
                printSemuaGadget();
            } else if (pilihan == 3) {
                System.out.println("Program selesai. Terima kasih!");
                break;
            } else {
                System.out.println("Opsi tidak valid!");
            }
        }
        private static void tambahGadgetMenu() {
        System.out.println(" Pilih Jenis Gadget");
        System.out.println("1. Smartphone");
        System.out.println("2. Laptop");
        System.out.println("3. Komputer");
        int tipe = Input.getInt("Pilih: ");
        switch (tipe) {
            case 1:
                String brandSmartphone = Input.getString("Brand: ");
                String modelSmartphone = Input.getString("Model ");
                String osInputsmartphone = Input.getString("Jenis os ").toUpperCase();
                int ramSize = Input.getInt("total ram")
                int storageSize = Input.getInt("total storage")
                daftarGadget.add(new Handphone(brandSmartphone, modelSmartphone,ramSize,storageSize));
                System.out.println("Motor berhasil ditambahkan!");
                break;
            case 2:
                String brandLaptop = Input.getString(" brand ");
                String modelLaptop = Input.getString("Model ");

                String osInput = Input.getString("Jenis os ").toUpperCase();
                int ramSize = Input.getInt("total ram")
                int storageSize = Input.getInt("total storage")
                Jenis operatingsystem os = OSPC.WINDOWS;
                if (osInput.equals("LINUX")) os = OSPC.LINUX;

                daftarGadget.add(new Laptop(nopolMobil, modelMobil, kapMobil, bb));
                System.out.println("Mobil berhasil ditambahkan!");
                break;

            case 3:
                String brandKomputer = Input.getString(" brand ");
                String modelKomputer = Input.getString("Model ");
                String osInputkomputer = Input.getString("Jenis os ").toUpperCase();
                int ramSizekomputer = Input.getInt("total ram")

                break;
            default:
                System.out.println("Jenis gadget tidak diketahui.");
        }
    }
    }
    }

