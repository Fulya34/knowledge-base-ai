Bu proje, Metafonics A.Ş. tarafından verilen demo proje kapsamında geliştirilmiştir.
Knowledge Base AI

## 📌 Proje Hakkında

Bu proje, kullanıcı tarafından girilen bir web sitesini analiz ederek temel bir bilgi bankası oluşturan Spring Boot tabanlı bir REST API uygulamasıdır.

Sistem, girilen web sitesini Jsoup kütüphanesi ile analiz eder, sayfa içeriğini okur ve yapılandırılmış bir bilgi bankası oluşturur. Ayrıca analiz bilgileri PostgreSQL veritabanına kaydedilir.

---

##  Özellikler

- Web sitesi URL'sini analiz eder.
- Sayfa içeriğini Jsoup ile okur.
- Analiz bilgilerini PostgreSQL veritabanına kaydeder.
- Bilgi Bankası formatında JSON çıktısı üretir.
- Katmanlı mimari (Controller - Service - Repository) kullanır.
- REST API mimarisi ile geliştirilmiştir.

---

## 🛠 Kullanılan Teknolojiler

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Jsoup
- REST API

---

##  Proje Yapısı

```
controller
service
repository
entity
dto
scraper
```

---

## 📡 API Endpoint

### Analiz Oluştur

**POST**

```
/api/analysis
```

### Örnek İstek

```json
{
    "sourceType": "website",
    "source": "https://example.com"
}
```

### Örnek Cevap

```json
{
    "companyInfo": "Web sitesinden temel firma bilgileri oluşturuldu.",
    "about": "Example Domain This domain is for use in documentation examples...",
    "services": "Hizmet bilgileri analiz edildi.",
    "products": "Ürün bilgileri analiz edildi.",
    "contactInfo": "İletişim bilgileri analiz edildi.",
    "prices": "Fiyat bilgisi bulunamadı.",
    "faq": "Sık sorulan sorular oluşturuldu."
}
```

---

## 🗄 Veritabanı

Analiz edilen web siteleri PostgreSQL veritabanında saklanmaktadır.

Kaydedilen bilgiler:

- Source Type
- Source URL
- Website Content

---

## ▶️ Projeyi Çalıştırma

1. PostgreSQL veritabanını oluşturun.
2. `application.properties` dosyasındaki veritabanı bilgilerini düzenleyin.
3. Projeyi çalıştırın.
4. Postman üzerinden `/api/analysis` endpointine POST isteği gönderin.

---

##  Geliştirilebilir Özellikler

- PDF analizi
- Instagram içerik analizi
- Otomatik hizmet tespiti
- Otomatik ürün tespiti
- İletişim bilgilerinin otomatik çıkarılması
- Yapay zeka destekli SSS oluşturma

---

## 👩‍💻 Geliştirici

**Fulya Şişek**