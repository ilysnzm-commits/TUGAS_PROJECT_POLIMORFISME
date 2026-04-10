public class Bank {
    // Overloading 1: Transfer Standar
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer sebesar Rp" + jumlah + " ke rekening " + rekeningTujuan);
    }

    // Overloading 2 & 3: Digabung dengan parameter opsional di Main (atau dipisah)
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transfer sebesar Rp" + jumlah + " ke " + bankTujuan + " (" + rekeningTujuan + ")");
    }

    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("Transfer sebesar Rp" + jumlah + " ke " + bankTujuan + " (" + rekeningTujuan + ") Pesan: " + berita);
    }

    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }

    // Metode untuk Bonus Challenge
    public int hitungBiayaAdmin(String bankTujuan) {
        return 6500; // Biaya default antar bank
    }
}