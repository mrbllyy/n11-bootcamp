package com.n11.odev1.iyi;

/**
 * Ödeme yöntemi arayüzü (Strategy Pattern).
 *
 * Tüm ödeme yöntemlerinin uyması gereken sözleşme.
 * Derste gördüğümüz ILog interface'inin ödeme karşılığı.
 *
 * Yeni bir ödeme yöntemi eklemek için sadece bu interface'i
 * implement eden yeni bir sınıf yazmak yeterli.
 * Mevcut kodlara DOKUNMAYA GEREK YOK → Open/Closed Principle
 */
public interface IOdemeYontemi {

    /**
     * Ödeme işlemini gerçekleştirir.
     * @param tutar ödenecek tutar
     * @return ödeme sonucu
     */
    OdemeSonucu odemeYap(double tutar);
}
