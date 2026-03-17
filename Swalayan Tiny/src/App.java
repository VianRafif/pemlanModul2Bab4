import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Contoh pelanggan
        Customer cust1 = new Customer("Owi", "3812345678", 50000, 1234); // Silver
        Customer cust2 = new Customer("Owo", "5612345678", 200000, 5678); // Gold
        Customer cust3 = new Customer("Jack", "7412345678", 1000000, 9012); // Platinum

        Customer[] customers = { cust1, cust2, cust3 };
        System.out.println("=================================");
        System.out.println("Selamat datang di Swalayan Tiny!");

        System.out.println("1. " + cust1.getNama() + " - Saldo: Rp" + cust1.getSaldo());
        System.out.println("2. " + cust2.getNama() + " - Saldo: Rp" + cust2.getSaldo());
        System.out.println("3. " + cust3.getNama() + " - Saldo: Rp" + cust3.getSaldo());
        System.out.println("=================================");
        System.out.println("Pilih pelanggan (1-3):");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice < 1 || choice > 3) {
            System.out.println("Pilihan tidak valid.");
            return;
        }
        Customer current = customers[choice - 1];

        boolean authenticated = false;
        while (!authenticated && !current.diblokir()) {
            System.out.println("Masukkan nomor pelanggan:");
            String nomor = scanner.nextLine();
            System.out.println("Masukkan PIN:");
            int pin = scanner.nextInt();
            scanner.nextLine();
            authenticated = current.authenticate(nomor, pin);
        }
        if (current.diblokir()) {
            return;
        }

        while (true) {
            System.out.println("=================================");
            System.out.println("Pilih transaksi:");
            System.out.println("1. Top Up");
            System.out.println("2. Pembelian");
            System.out.println("3. Keluar");
            System.out.println("---------------------------------");
            int transaksi = scanner.nextInt();
            scanner.nextLine();

            if (transaksi == 1) {
                System.out.println("Masukkan jumlah top up:");
                double jumlah = scanner.nextDouble();
                current.topUp(jumlah);
                System.out.println("=================================");
                System.out.println("Informasi saldo pengguna:");
                System.out.println(current.getNama() + " - Saldo: Rp" + current.getSaldo());

            } else if (transaksi == 2) {
                System.out.println("Masukkan jumlah pembelian:");
                double jumlah = scanner.nextDouble();
                System.out.println("----------------------------------");
                current.pembelian(jumlah);

            } else if (transaksi == 3) {
                break;
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        scanner.close();
    }
}
