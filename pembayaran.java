package E31253091_TRIHAYU_PUTRININGRAT;
// Class parent (overloading)
class SistemPembayaran {

    void bayar(int jumlah) {
        System.out.println("Membayar sebesar Rp" + jumlah);
    }

    void bayar(int jumlah, String metode) {
        System.out.println("Membayar Rp" + jumlah + " menggunakan " + metode);
    }
}

// Child class (override)
class EWallet extends SistemPembayaran {

    @Override
    void bayar(int jumlah) {
        System.out.println("Pembayaran digital Rp" + jumlah + " berhasil!");
    }
}

public class pembayaran {
    public static void main(String[] args) {
   // Objek parent
        SistemPembayaran p = new SistemPembayaran();

        System.out.println("=== PEMBAYARAN BIASA ===");
        p.bayar(50000); // overloading 1
        p.bayar(75000, "Transfer Bank"); // overloading 2

        System.out.println("\n=== PEMBAYARAN E-WALLET ===");

        // Objek child
        EWallet e = new EWallet();

        e.bayar(100000); // overriding
        e.bayar(120000, "QRIS"); // overloading dari parent
    }
}
