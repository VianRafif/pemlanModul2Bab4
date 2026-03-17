public class Customer {
    private String nama;
    private String nomorPelanggan;
    private double saldo;
    private String jenisRekening;
    private boolean diblokir;
    private int percobaan;
    private int pin;

    public Customer(String nama, String nomorPelanggan, double saldo, int pin) {
        this.nama = nama;
        this.nomorPelanggan = nomorPelanggan;
        this.saldo = saldo;
        this.pin = pin;
        this.diblokir = false;
        this.percobaan = 0;
        this.jenisRekening = nomorPelanggan.substring(0, 2);

    }

    public double getSaldo() {
        return saldo;
    }

    public String getNama() {
        return nama;
    }

    public boolean authenticate(String nomor, int pin) {
        if (diblokir) {
            System.out.println("Akun Anda telah diblokir.");
            return false;
        }
        if (this.nomorPelanggan.equals(nomor) && this.pin == pin) {
            percobaan = 0;
            return true;
        } else {
            percobaan++;
            if (percobaan >= 3) {
                diblokir = true;
                System.out.println("Akun Anda telah diblokir karena 3x kesalahan autentifikasi.");
            } else {
                System.out.println("Nomor pelanggan atau PIN salah. Percobaan tersisa: " + (3 - percobaan));
                System.out.println("=================================");
            }
            return false;
        }
    }

    public void topUp(double jumlah) {
        if (jumlah > 0) {
            saldo += jumlah;
            System.out.println("Top up berhasil. Saldo sekarang: Rp" + saldo);
        } else {
            System.out.println("Jumlah top up harus positif.");
        }
    }

    public void pembelian(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pembelian harus positif.");
            return;
        }
        double cashback = 0;
        if (jenisRekening.equals("38")) { // Silver
            if (jumlah > 1000000) {
                cashback = jumlah * 0.05;
            }
        } else if (jenisRekening.equals("56")) { // Gold
            if (jumlah > 1000000) {
                cashback = jumlah * 0.07;
            } else {
                cashback = jumlah * 0.02;
            }
        } else if (jenisRekening.equals("74")) { // Platinum
            if (jumlah > 1000000) {
                cashback = jumlah * 0.10;
            } else {
                cashback = jumlah * 0.05;
            }
        }
        double totalHarga = jumlah - cashback;
        if (saldo - totalHarga < 10000) {
            System.out.println("Transaksi gagal. Saldo tidak mencukupi (minimal Rp10.000 setelah transaksi).");
            return;
        }
        saldo -= totalHarga;
        System.out.println("Pembelian berhasil. Cashback: Rp" + cashback + ". Saldo sekarang: Rp" + saldo);
    }

    public boolean diblokir() {
        return diblokir;
    }
}
