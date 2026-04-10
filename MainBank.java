           public class MainBank {
    public static void main(String[] args) {
        // Membuat objek
        Bank bankUmum = new Bank();
        BankBNI bni = new BankBNI();
        BankBCA bca = new BankBCA();

        System.out.println("=== PENGUJIAN METHOD OVERLOADING ===");
        bankUmum.transferUang(50000, "112233");
        bankUmum.transferUang(150000, "445566", "Mandiri");
        bankUmum.transferUang(25000, "778899", "BRI", "Bayar Hutang");
        bankUmum.sukuBunga();

        System.out.println("\n=== PENGUJIAN METHOD OVERRIDING ===");
        bni.sukuBunga();
        bni.transferUang(100000, "001234", "BNI");

        bca.sukuBunga();
        bca.transferUang(200000, "005678", "BCA");

        System.out.println("\n=== PENGUJIAN BONUS CHALLENGE ===");
        System.out.println("Biaya admin transfer antar bank: Rp" + bankUmum.hitungBiayaAdmin("Mandiri"));
        System.out.println("Biaya admin transfer sesama BNI: Rp" + bni.hitungBiayaAdmin("BNI"));
    }
} 