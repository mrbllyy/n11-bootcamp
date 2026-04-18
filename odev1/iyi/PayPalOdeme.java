package com.n11.odev1.iyi;

/**
 * PayPal ile ödeme yapan sınıf. (Yeni eklenen ödeme yöntemi 1)
 *
 * IOdemeYontemi interface'ini implement ediyor.
 * Bu sınıfı eklerken mevcut kodlara (OdemeYoneticisi, KrediKartiOdeme)
 * HİÇ DOKUNMADIK → Open/Closed Principle
 *
 * Derste gördüğümüz TextLog sınıfının karşılığı.
 */
public class PayPalOdeme implements IOdemeYontemi {

    @Override
    public OdemeSonucu odemeYap(double tutar) {
        // Gerçek uygulamada burada PayPal API'sine istek atılır
        System.out.println("PayPal ile ödeme işlemi başlatıldı...");
        return new OdemeSonucu(true, "PayPal ile " + tutar + " TL ödeme yapıldı.", tutar);
    }
}
