package com.n11.odev1.kotu;

/**
 * Kredi kartı ile ödeme işlemi yapan sınıf.
 * Kötü tasarımda her sınıfın metot adı farklı (krediKartiIleOde),
 * bu da tutarsızlık yaratıyor.
 */
public class KrediKartiOdeme {

    public boolean krediKartiIleOde(double tutar) {
        System.out.println(tutar + " TL kredi kartı ile ödendi.");
        return true;
    }
}
