package com.n11.odev1.iyi;

/**
 * Kripto para ile ödeme yapan sınıf. (Yeni eklenen ödeme yöntemi 2)
 *
 * IOdemeYontemi interface'ini implement ediyor.
 * Bu sınıfı eklerken de mevcut kodlara HİÇ DOKUNMADIK.
 *
 * Dikkat: Bu sınıfı sisteme eklemek için sadece:
 * 1. Bu dosyayı oluşturduk
 * 2. Test.java'da new KriptoOdeme() ile kullandık
 * OdemeYoneticisi sınıfında HİÇBİR DEĞİŞİKLİK yapmadık!
 */
public class KriptoOdeme implements IOdemeYontemi {

    @Override
    public OdemeSonucu odemeYap(double tutar) {
        // Gerçek uygulamada burada blockchain transaction başlatılır
        System.out.println("Kripto cüzdan ile ödeme işlemi başlatıldı...");
        return new OdemeSonucu(true, "Kripto (BTC) ile " + tutar + " TL ödeme yapıldı.", tutar);
    }
}
