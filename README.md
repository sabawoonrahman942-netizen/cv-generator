# CV Generator

PDF formatında profesyonel CV (Özgeçmiş) oluşturan Java uygulaması.

## Özellikler

- PDF formatında CV oluşturma
- Profil fotoğrafı ekleme desteği
- Kişisel bilgiler bölümü
- Kariyer geçmişi
- Eğitim bilgileri
- Beceriler ve ilgi alanları
- Profesyonel görünüm ve düzen

## Gereksinimler

- Java 8 veya üzeri
- iText 7 kütüphanesi

## Bağımlılıklar

### Maven

```xml
<dependencies>
    <dependency>
        <groupId>com.itextpdf</groupId>
        <artifactId>itext7-core</artifactId>
        <version>7.2.5</version>
        <type>pom</type>
    </dependency>
</dependencies>
```

### Gradle

```gradle
dependencies {
    implementation 'com.itextpdf:itext7-core:7.2.5'
}
```

## Kurulum

1. Projeyi klonlayın veya indirin
2. Maven/Gradle ile bağımlılıkları yükleyin
3. Profil fotoğrafınızın yolunu güncelleyin (opsiyonel)

## Kullanım

### Temel Kullanım

```java
public static void main(String[] args) {
    String dest = "CV_Output.pdf";
    try {
        new CVGenerator().createPdf(dest);
        System.out.println("CV başarıyla oluşturuldu: " + dest);
    } catch (IOException e) {
        e.printStackTrace();
    }
}
```

### Profil Fotoğrafı Ekleme

Kod içinde 57. satırda bulunan fotoğraf yolunu kendi fotoğrafınızın yolu ile değiştirin:

```java
Image img = new Image(ImageDataFactory.create("FOTOGRAF_YOLUNUZ"));
```

**Not:** Fotoğraf eklenmesi zorunlu değildir. Fotoğraf bulunamazsa program uyarı verir ve devam eder.

## CV Yapısı

Oluşturulan CV aşağıdaki bölümleri içerir:

### 1. Personal Data (Kişisel Bilgiler)
- Ad Soyad
- Doğum Tarihi
- Adres
- Telefon
- E-posta

### 2. Career (Kariyer)
- Çalışma tarihleri
- Şirket adı
- Pozisyon
- Sorumluluklar ve başarılar

### 3. Education (Eğitim)
- Eğitim tarihleri
- Kurum adı
- Derece/Program
- Detaylar

### 4. Skills and Interests (Beceriler ve İlgi Alanları)
- Dil becerileri
- Bilgisayar becerileri
- İlgi alanları

## Özelleştirme

### Bilgileri Güncelleme

`createPdf()` metodu içindeki ilgili metodları kullanarak bilgilerinizi güncelleyin:

```java
addPersonalDataRow(document, "Name", "Adınız Soyadınız", bold, regular);
addPersonalDataRow(document, "Email", "email@example.com", bold, regular);
```

### Yeni Kariyer Girişi Ekleme

```java
addCareerEntry(document, "01/2020 - 12/2022", "Şirket Adı", "Pozisyon",
    "• Sorumluluklar\n• Başarılar", bold, regular);
```

### Yeni Eğitim Girişi Ekleme

```java
addEducationEntry(document, "09/2015 - 06/2019", "Üniversite Adı", "Bölüm",
    "• Detaylar", bold, regular);
```

## Çıktı

Program çalıştırıldığında proje dizininde `CV_Output.pdf` adında bir dosya oluşturulur.

## Sayfa Özellikleri

- Sayfa boyutu: A4
- Kenar boşlukları: 40-50 piksel
- Font: Helvetica (Regular ve Bold)
- Başlık boyutu: 28pt
- Bölüm başlıkları: 16pt
- Normal metin: 10-11pt

## Hata Yönetimi

- Fotoğraf yüklenemezse: Uyarı mesajı gösterilir, program devam eder
- PDF oluşturma hatası: IOException yakalanır ve hata mesajı gösterilir

## Lisans

Bu proje örnek bir uygulamadır ve serbestçe kullanılabilir.

## Katkıda Bulunma

Projeyi geliştirmek için pull request gönderebilir veya issue açabilirsiniz.

## İletişim

Sorularınız için issue açabilirsiniz.

---

**Not:** Bu uygulama iText 7 kütüphanesini kullanmaktadır. Ticari kullanım için iText lisans koşullarını kontrol ediniz.
