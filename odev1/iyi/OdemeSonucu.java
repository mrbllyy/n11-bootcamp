package com.n11.odev1.iyi;

import java.time.LocalDateTime;

/**
 * Ödeme işleminin sonucunu taşıyan model sınıfı.
 * SRP: Bu sınıfın tek sorumluluğu ödeme sonuç bilgisini tutmak.
 */
public class OdemeSonucu {

    private final boolean basarili;
    private final String mesaj;
    private final double tutar;
    private final LocalDateTime tarih;

    public OdemeSonucu(boolean basarili, String mesaj, double tutar) {
        this.basarili = basarili;
        this.mesaj = mesaj;
        this.tutar = tutar;
        this.tarih = LocalDateTime.now();
    }

    public boolean isBasarili() {
        return basarili;
    }

    public String getMesaj() {
        return mesaj;
    }

    public double getTutar() {
        return tutar;
    }

    public LocalDateTime getTarih() {
        return tarih;
    }

    @Override
    public String toString() {
        return "[" + (basarili ? "BAŞARILI" : "BAŞARISIZ") + "] "
                + mesaj + " | Tutar: " + tutar + " TL | Tarih: " + tarih;
    }
}
