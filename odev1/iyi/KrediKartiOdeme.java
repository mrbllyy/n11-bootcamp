package com.n11.odev1.iyi;

/**
 * Kredi kartı ile ödeme yapan sınıf. (Mevcut ödeme yöntemi)
 *
 * IOdemeYontemi interface'ini implement ediyor.
 * SRP: Sadece kredi kartı ödeme işleminden sorumlu.
 * Derste gördüğümüz DbLog sınıfının karşılığı.
 */
public class KrediKartiOdeme implements IOdemeYontemi {

    @Override
    public OdemeSonucu odemeYap(double tutar) {
        // Gerçek uygulamada burada banka API'sine istek atılır
        System.out.println("Kredi kartı ile ödeme işlemi başlatıldı...");
        return new OdemeSonucu(true, "Kredi kartı ile " + tutar + " TL ödeme yapıldı.", tutar);
    }
}
