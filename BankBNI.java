public class BankBNI extends Bank {
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BNI adalah : 4%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        // Memastikan bankTujuan selalu BNI saat menggunakan class ini
        System.out.println("[BNI Mobile] Transfer Rp" + jumlah + " ke rekening BNI " + rekeningTujuan);
    }
    
    @Override
    public int hitungBiayaAdmin(String bankTujuan) {
        return 0; // BNI ke BNI gratis
    }
}