package com.n11.odev1.iyi;

/**
 * İyi tasarımın test sınıfı.
 *
 * Kötü tasarım ile karşılaştırma:
 *
 * KÖTÜ: OdemeYoneticisi(krediKarti, payPal) → her yöntemi bilmek zorunda
 * İYİ:  OdemeYoneticisi(herhangiYontem)     → sadece interface'i biliyor
 *
 * KÖTÜ: switch(tip) { case X: ... } → yeni tip = yeni case
 * İYİ:  odemeYontemi.odemeYap(tutar) → yeni tip = yeni sınıf, mevcut kod değişmez
 */
public class Test {

    public static void main(String[] args) {

        System.out.println("=== İYİ TASARIM ===");
        System.out.println("(Interface + Polimorfizm ile, SOLID'e uygun)\n");

        // 1. Mevcut yöntem: Kredi Kartı
        IOdemeYontemi krediKarti = new KrediKartiOdeme();
        OdemeYoneticisi yonetici1 = new OdemeYoneticisi(krediKarti);
        OdemeSonucu sonuc1 = yonetici1.odemeIslemiYap(150.0);
        System.out.println(sonuc1);

        System.out.println();

        // 2. Yeni eklenen yöntem: PayPal
        // OdemeYoneticisi sınıfına HİÇ dokunmadık!
        IOdemeYontemi payPal = new PayPalOdeme();
        OdemeYoneticisi yonetici2 = new OdemeYoneticisi(payPal);
        OdemeSonucu sonuc2 = yonetici2.odemeIslemiYap(200.0);
        System.out.println(sonuc2);

        System.out.println();

        // 3. Yeni eklenen yöntem: Kripto
        // Yine OdemeYoneticisi sınıfına HİÇ dokunmadık!
        IOdemeYontemi kripto = new KriptoOdeme();
        OdemeYoneticisi yonetici3 = new OdemeYoneticisi(kripto);
        OdemeSonucu sonuc3 = yonetici3.odemeIslemiYap(500.0);
        System.out.println(sonuc3);

        System.out.println();

        // 4. Hatalı tutar kontrolü
        OdemeSonucu hataliSonuc = yonetici3.odemeIslemiYap(-50.0);
        System.out.println(hataliSonuc);

        System.out.println("\n========================================");
        System.out.println("Kötü tasarımdaki sorunlar burada YOK:");
        System.out.println("✓ Switch-case yok → Polimorfizm var");
        System.out.println("✓ OdemeYoneticisi sadece IOdemeYontemi'ne bağımlı");
        System.out.println("✓ Yeni yöntem eklemek = Sadece yeni sınıf yazmak");
        System.out.println("✓ Mevcut kodlara dokunmaya gerek yok");
        System.out.println("========================================");
    }
}
