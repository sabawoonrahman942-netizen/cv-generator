# CV Generator

Java ve iText kullanarak A4 boyutunda bir PDF özgeçmiş oluşturan eğitim projesidir.

## Özellikler

- Kişisel bilgiler, kariyer, eğitim, beceriler ve ilgi alanları bölümleri
- İsteğe bağlı profil fotoğrafı
- PDF dosyası oluşturma
- Maven tabanlı bağımlılık ve test yönetimi

## Gereksinimler

- JDK 21 (Maven compiler yapılandırması 21'i hedefler)
- Maven
- iText 8.0.5 (bağımlılıklar `pom.xml` içinde tanımlıdır)

## Kurulum ve çalıştırma

```bash
git clone https://github.com/sabawoonrahman942-netizen/cv-generator.git
cd cv-generator
mvn clean test
```

IntelliJ IDEA'da `pom.xml` dosyasını Maven projesi olarak açın. `CVGenerator` sınıfının main metodunu çalıştırın. Varsayılan çıktı dosyası `CV_Output.pdf` olur. İsteğe bağlı ilk program argümanı ile çıktı dosyasının adı değiştirilebilir.

## İsteğe bağlı profil fotoğrafı

Fotoğraf yolu `CV_PHOTO_PATH` ortam değişkeninden okunur. Örneğin IDE'nin Run Configuration bölümünde bu değişkeni kendi yerel fotoğrafınızın yoluna ayarlayabilirsiniz. Değişkeni tanımlamazsanız CV fotoğrafsız oluşturulur.

## Örnek bilgiler ve gizlilik

Kaynak koddaki tüm kişisel, kariyer ve eğitim alanları kurgusal örnek verilerle doldurulmuştur. Gerçek ad, telefon, adres, doğum tarihi, e-posta, fotoğraf yolu veya özgeçmiş dosyası gibi kişisel bilgileri herkese açık Git deposuna yüklemeyin.

## Proje yapısı

- `src/main/java/org/example/CVGenerator.java`: PDF oluşturma sınıfı
- `src/test/java/`: test kaynakları
- `pom.xml`: Maven ve iText yapılandırması

Bu uygulama eğitim amaçlıdır. iText kullanım koşulları projenin dağıtım şekline göre ayrıca değerlendirilmelidir.
