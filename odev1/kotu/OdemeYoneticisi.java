package com.n11.odev1.kotu;

/**
 * KÖTÜ TASARIM - OCP ve DIP ihlali içeren ödeme yöneticisi.
 *
 * SORUNLAR:
 * 1. OCP İhlali: Yeni ödeme yöntemi eklemek için bu sınıfı DEĞİŞTİRMEK gerekiyor (switch'e yeni case)
 * 2. DIP İhlali: Üst seviye modül (OdemeYoneticisi), alt seviye modüllere (KrediKartiOdeme, PayPalOdeme) doğrudan bağımlı
 * 3. SRP İhlali: Hangi ödeme yöntemini seçeceğine karar verme + ödeme işlemi = 2 sorumluluk
 * 4. Tutarsızlık: Her sınıfın metot adı farklı (krediKartiIleOde, paypalIleOde)
 *
 * Derste gördüğümüz kötü Logger örneği ile aynı mantık.
 */
public class OdemeYoneticisi {

    private KrediKartiOdeme krediKartiOdeme;
    private PayPalOdeme payPalOdeme;

    public OdemeYoneticisi(KrediKartiOdeme krediKartiOdeme, PayPalOdeme payPalOdeme) {
        this.krediKartiOdeme = krediKartiOdeme;
        this.payPalOdeme = payPalOdeme;
    }

    /**
     * Ödeme işlemini gerçekleştirir.
     * Yeni bir ödeme yöntemi eklenirse bu switch'e yeni case eklemek zorundayız!
     * Ayrıca constructor'a da yeni parametre eklemek gerekiyor.
     * → Bu, Open/Closed Principle'a aykırı.
     */
    public void odemeYap(OdemeTipi tip, double tutar) {
        switch (tip) {
            case KrediKarti:
                krediKartiOdeme.krediKartiIleOde(tutar);
                break;
            case PayPal:
                payPalOdeme.paypalIleOde(tutar);
                break;
            // Yeni bir yöntem eklemek istesek? Örn: Kripto
            // 1) KriptoOdeme sınıfı yaz
            // 2) OdemeTipi enum'a Kripto ekle
            // 3) Buraya yeni case ekle
            // 4) Constructor'a yeni parametre ekle
            // → 4 farklı yeri değiştirmek gerekiyor!
        }
    }
}
