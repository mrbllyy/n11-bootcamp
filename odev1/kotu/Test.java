package com.n11.odev1.kotu;

/**
 * Kötü tasarımın test sınıfı.
 * Çalışıyor ama genişlemeye kapalı, her yeni ödeme yöntemi için
 * birden çok sınıfı değiştirmek gerekiyor.
 */
public class Test {

    public static void main(String[] args) {

        KrediKartiOdeme krediKarti = new KrediKartiOdeme();
        PayPalOdeme payPal = new PayPalOdeme();

        OdemeYoneticisi yonetici = new OdemeYoneticisi(krediKarti, payPal);

        System.out.println("=== KÖTÜ TASARIM ===");
        System.out.println("(Switch-case ile, OCP'ye aykırı)\n");

        yonetici.odemeYap(OdemeTipi.KrediKarti, 150.0);
        yonetici.odemeYap(OdemeTipi.PayPal, 200.0);

        System.out.println("\n→ Yeni bir ödeme yöntemi (ör: Kripto) eklemek istesek");
        System.out.println("  OdemeYoneticisi sınıfını değiştirmek zorundayız!");
        System.out.println("  Bu, Open/Closed Principle'a aykırıdır.");
    }
}
