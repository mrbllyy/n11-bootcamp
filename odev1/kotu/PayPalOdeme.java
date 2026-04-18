package com.n11.odev1.kotu;

/**
 * PayPal ile ödeme işlemi yapan sınıf.
 * Kötü tasarımda her sınıfın metot adı farklı (paypalIleOde),
 * bu da tutarsızlık yaratıyor.
 */
public class PayPalOdeme {

    public boolean paypalIleOde(double tutar) {
        System.out.println(tutar + " TL PayPal ile ödendi.");
        return true;
    }
}
