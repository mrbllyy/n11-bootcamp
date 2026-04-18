# 💳 Ödev 1: Yeni Ödeme Yöntemi Entegrasyonu (SOLID Prensipleri)

## 📌 Hakkında
Bu projede, bir ödeme sistemine yeni ödeme yöntemlerinin nasıl eklenebileceği **iki farklı yaklaşımla** gösterilmektedir:

1. **Kötü Tasarım** (`kotu/`) — Switch-case ile, SOLID'e aykırı
2. **İyi Tasarım** (`iyi/`) — Interface + Polimorfizm ile, SOLID'e uygun

Bu karşılaştırma, derste gördüğümüz **Logger örneğinden** (kötü Logger vs iyi Logger) ilham alınarak ödeme sistemine uyarlanmıştır.

---

## 🔴 Kötü Tasarım — Ne Yanlış?

```
kotu/
├── OdemeTipi.java         ← Enum
├── KrediKartiOdeme.java   ← Farklı metot adı: krediKartiIleOde()
├── PayPalOdeme.java       ← Farklı metot adı: paypalIleOde()
├── OdemeYoneticisi.java   ← Switch-case, her sınıfa doğrudan bağımlı
└── Test.java
```

**Sorunlar:**
- `OdemeYoneticisi` her concrete sınıfa doğrudan bağımlı (DIP ihlali)
- Yeni ödeme yöntemi = switch'e yeni case + constructor'a yeni parametre (OCP ihlali)
- Her sınıfın metot adı farklı: `krediKartiIleOde()`, `paypalIleOde()` (tutarsızlık)

---

## 🟢 İyi Tasarım — SOLID Uyumlu

```
iyi/
├── IOdemeYontemi.java     ← Interface (Strategy Pattern)
├── OdemeSonucu.java       ← Sonuç modeli
├── KrediKartiOdeme.java   ← implements IOdemeYontemi (mevcut yöntem)
├── PayPalOdeme.java       ← implements IOdemeYontemi (yeni yöntem 1)
├── KriptoOdeme.java       ← implements IOdemeYontemi (yeni yöntem 2)
├── OdemeYoneticisi.java   ← Sadece IOdemeYontemi'ne bağımlı
└── Test.java
```

---

## 📐 Uygulanan SOLID Prensipleri

### 1. Single Responsibility Principle (SRP)
Her sınıfın tek bir sorumluluğu var:
- `KrediKartiOdeme` → Sadece kredi kartı işlemi
- `PayPalOdeme` → Sadece PayPal işlemi  
- `OdemeYoneticisi` → Sadece ödemeyi tetikleme (nasıl yapıldığını bilmiyor)
- `OdemeSonucu` → Sadece sonuç bilgisini tutma

### 2. Open/Closed Principle (OCP)
Sisteme yeni ödeme yöntemi eklemek için **sadece yeni bir sınıf** yazmak yeterli:
```java
public class ApplePayOdeme implements IOdemeYontemi {
    @Override
    public OdemeSonucu odemeYap(double tutar) { ... }
}
```
`OdemeYoneticisi` sınıfına **HİÇ DOKUNMAYA GEREK YOK.**

### 3. Dependency Inversion Principle (DIP)
`OdemeYoneticisi` (üst seviye modül), `KrediKartiOdeme` veya `PayPalOdeme`'ye (alt seviye modüller) doğrudan bağımlı değil. Her iki taraf da `IOdemeYontemi` soyutlamasına bağımlı.

### 4. Liskov Substitution Principle (LSP)
Tüm ödeme sınıfları `IOdemeYontemi` interface'ini implement ettiği için birbirleriyle yer değiştirebilir. `OdemeYoneticisi`'ne hangi implementasyon verilirse verilsin, doğru çalışır.

---

## 🎯 Strategy Design Pattern

Bu projede **Strategy Pattern** kullanılmıştır:
- **Strategy (Strateji):** `IOdemeYontemi` — tüm ödeme algoritmalarının ortak sözleşmesi
- **Concrete Strategies:** `KrediKartiOdeme`, `PayPalOdeme`, `KriptoOdeme` — her birinin kendi implementasyonu
- **Context:** `OdemeYoneticisi` — stratejiyi çalıştıran, ama stratejinin detayını bilmeyen sınıf

---

## 📊 UML Class Diyagramları

### 🔴 Kötü Tasarım — UML

```mermaid
classDiagram
    class OdemeTipi {
        <<enumeration>>
        KrediKarti
        PayPal
    }

    class KrediKartiOdeme {
        +krediKartiIleOde(tutar: double) boolean
    }

    class PayPalOdeme {
        +paypalIleOde(tutar: double) boolean
    }

    class OdemeYoneticisi {
        -krediKartiOdeme: KrediKartiOdeme
        -payPalOdeme: PayPalOdeme
        +odemeYap(tip: OdemeTipi, tutar: double) void
    }

    OdemeYoneticisi --> KrediKartiOdeme : doğrudan bağımlı ❌
    OdemeYoneticisi --> PayPalOdeme : doğrudan bağımlı ❌
    OdemeYoneticisi --> OdemeTipi : switch-case ❌
```

> ⚠️ `OdemeYoneticisi` her concrete sınıfa doğrudan bağımlı. Yeni yöntem = her yeri değiştirmek.

### 🟢 İyi Tasarım — UML

```mermaid
classDiagram
    class IOdemeYontemi {
        <<interface>>
        +odemeYap(tutar: double) OdemeSonucu
    }

    class OdemeSonucu {
        -basarili: boolean
        -mesaj: String
        -tutar: double
        -tarih: LocalDateTime
        +isBasarili() boolean
        +getMesaj() String
        +getTutar() double
        +getTarih() LocalDateTime
    }

    class KrediKartiOdeme {
        +odemeYap(tutar: double) OdemeSonucu
    }

    class PayPalOdeme {
        +odemeYap(tutar: double) OdemeSonucu
    }

    class KriptoOdeme {
        +odemeYap(tutar: double) OdemeSonucu
    }

    class OdemeYoneticisi {
        -odemeYontemi: IOdemeYontemi
        +odemeIslemiYap(tutar: double) OdemeSonucu
    }

    IOdemeYontemi <|.. KrediKartiOdeme : implements
    IOdemeYontemi <|.. PayPalOdeme : implements
    IOdemeYontemi <|.. KriptoOdeme : implements
    OdemeYoneticisi --> IOdemeYontemi : soyutlamaya bağımlı ✅
    IOdemeYontemi ..> OdemeSonucu : returns
```

> ✅ `OdemeYoneticisi` sadece `IOdemeYontemi` interface'ine bağımlı. Yeni yöntem = sadece yeni sınıf.

---

## ⚙️ Çalıştırma

```bash
# Kötü tasarımı çalıştır:
com.n11.odev1.kotu.Test

# İyi tasarımı çalıştır:
com.n11.odev1.iyi.Test
```

### 🔴 Kötü Tasarım Çıktısı

```
=== KÖTÜ TASARIM ===
(Switch-case ile, OCP'ye aykırı)

150.0 TL kredi kartı ile ödendi.
200.0 TL PayPal ile ödendi.

→ Yeni bir ödeme yöntemi (ör: Kripto) eklemek istesek
  OdemeYoneticisi sınıfını değiştirmek zorundayız!
  Bu, Open/Closed Principle'a aykırıdır.
```

### 🟢 İyi Tasarım Çıktısı

```
=== İYİ TASARIM ===
(Interface + Polimorfizm ile, SOLID'e uygun)

Kredi kartı ile ödeme işlemi başlatıldı...
[BAŞARILI] Kredi kartı ile 150.0 TL ödeme yapıldı. | Tutar: 150.0 TL | Tarih: 2026-04-18T19:59:49

PayPal ile ödeme işlemi başlatıldı...
[BAŞARILI] PayPal ile 200.0 TL ödeme yapıldı. | Tutar: 200.0 TL | Tarih: 2026-04-18T19:59:49

Kripto cüzdan ile ödeme işlemi başlatıldı...
[BAŞARILI] Kripto (BTC) ile 500.0 TL ödeme yapıldı. | Tutar: 500.0 TL | Tarih: 2026-04-18T19:59:49

[BAŞARISIZ] Tutar 0'dan büyük olmalıdır! | Tutar: -50.0 TL | Tarih: 2026-04-18T19:59:49

========================================
Kötü tasarımdaki sorunlar burada YOK:
✓ Switch-case yok → Polimorfizm var
✓ OdemeYoneticisi sadece IOdemeYontemi'ne bağımlı
✓ Yeni yöntem eklemek = Sadece yeni sınıf yazmak
✓ Mevcut kodlara dokunmaya gerek yok
========================================
```

---

## 🆕 Yeni Ödeme Yöntemi Nasıl Eklenir?

1. `IOdemeYontemi` interface'ini implement eden yeni bir sınıf oluştur
2. `odemeYap()` metodunu yaz
3. Kullan!

```java
// Örnek: Apple Pay eklemek
public class ApplePayOdeme implements IOdemeYontemi {
    @Override
    public OdemeSonucu odemeYap(double tutar) {
        return new OdemeSonucu(true, "Apple Pay ile " + tutar + " TL ödendi.", tutar);
    }
}

// Kullanımı — mevcut kodlara dokunmadan:
IOdemeYontemi applePay = new ApplePayOdeme();
OdemeYoneticisi yonetici = new OdemeYoneticisi(applePay);
yonetici.odemeIslemiYap(100.0);
```
