package com.n11.odev1.iyi;

/**
 * İYİ TASARIM - SOLID prensiplerine uygun ödeme yöneticisi.
 *
 * Derste gördüğümüz iyi Logger örneği ile aynı mantık:
 * - Logger sadece ILog'a bağımlıydı → OdemeYoneticisi sadece IOdemeYontemi'ne bağımlı
 * - Logger(ILog iLog) constructor injection → OdemeYoneticisi(IOdemeYontemi yontem) constructor injection
 * - switch-case YOK → polimorfizm ile çözülüyor
 *
 * SOLID Prensipleri:
 * - SRP: Sadece ödeme işlemini tetiklemekten sorumlu. Hangi yöntemle ödeme yapılacağını BİLMİYOR.
 * - OCP: Yeni ödeme yöntemi eklemek için bu sınıfa DOKUNMAYA GEREK YOK.
 * - DIP: Concrete sınıflara (KrediKartiOdeme, PayPalOdeme) değil, soyutlamaya (IOdemeYontemi) bağımlı.
 */
public class OdemeYoneticisi {

    private IOdemeYontemi odemeYontemi;

    /**
     * Constructor Injection ile bağımlılık dışarıdan veriliyor.
     * Hangi ödeme yöntemi gelirse gelsin, bu sınıf değişmez.
     *
     * @param odemeYontemi kullanılacak ödeme yöntemi
     */
    public OdemeYoneticisi(IOdemeYontemi odemeYontemi) {
        this.odemeYontemi = odemeYontemi;
    }

    /**
     * Ödeme işlemini başlatır.
     * Switch-case YOK — polimorfizm sayesinde doğru metot otomatik çağrılıyor.
     */
    public OdemeSonucu odemeIslemiYap(double tutar) {
        if (tutar <= 0) {
            return new OdemeSonucu(false, "Tutar 0'dan büyük olmalıdır!", tutar);
        }
        return this.odemeYontemi.odemeYap(tutar);
    }
}
