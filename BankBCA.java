public class BankBCA extends Bank {
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BCA adalah : 4.5%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("[BCA Klik] Transfer Rp" + jumlah + " ke rekening BCA " + rekeningTujuan);
    }

    @Override
    public int hitungBiayaAdmin(String bankTujuan) {
        return 0; // BCA ke BCA gratis
    }
}