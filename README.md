# subs

Kişisel aboneliklerinizi tek bir yerden takip etmenizi, aylık harcamalarınızı görmenizi ve geçmiş ödeme durumlarını yönetmenizi sağlayan masaüstü abonelik takip uygulaması.

## Özellikler

- **Kullanıcı Girişi ve Kayıt:** Her kullanıcı kendi hesabıyla giriş yaparak yalnızca kendi aboneliklerini görüntüler ve yönetir.
- **40+ Hazır Platform ve Özel Ekleme:** TV, müzik, oyun, yapay zeka, bulut ve tasarım kategorilerinde hazır platformların yanı sıra özel platform adı ve görsel ekleyebilme.
- **Ödeme Durumu ve Geçmiş Takibi:** Abonelikleri tek tıkla `Ödendi` / `Ödenmedi` olarak işaretleme ve başlangıç tarihinden itibaren geçmiş ayların ödeme kayıtlarını düzenleme.
- **Kategori Dağılımı ve Özet:** Toplam aylık gideri, ödenen/kalan tutar oranını ve harcamaların kategorilere göre dağılımını anlık görüntüleme.
- **Yaklaşan Ödeme Hatırlatıcısı:** Fatura kesim gününe 0–3 gün kalan ödenmemiş abonelikler için otomatik uyarı.
- **Açık ve Koyu Tema:** Tek tıkla aydınlık ve karanlık mod arasında geçiş.

## Proje Yapısı

- `GirisEkrani.java` — Uygulama başlangıç noktası, giriş ve kayıt ekranı.
- `AnaEkran.java` — Abonelik listesi, özet grafikler, kategori dağılımı, hatırlatıcı ve geçmiş ödeme penceresi.
- `Platformlar.java` — Hazır platform kataloğu, kategoriler ve vektörel ikon çizimleri.
- `Veritabani.java` — Kullanıcı, abonelik ve aylık ödeme geçmişi tablolarının yönetimi (`subs_abonelik.db`).

## Kurulum ve Çalıştırma

1. Projeyi **VS Code** (Extension Pack for Java kurulu) veya Maven destekli bir IDE ile açın.
2. `pom.xml` üzerinden bağımlılıkların yüklenmesini bekleyin.
3. `src/main/java/subs/GirisEkrani.java` dosyasını açıp **Run** butonuna tıklayın.
