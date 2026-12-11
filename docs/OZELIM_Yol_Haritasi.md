# ÖZELİM – Uygulama Kapsamı ve Yol Haritası

## 1. Bu ortamda yapılabilecekler ve yapılamayacaklar
- Kotlin/Compose kodu yazılabilir, içerik JSON'ları üretilebilir, zip olarak teslim edilebilir.
- APK derleme, gerçek cihaz testi ve TV kumanda testi bu ortamda yapılamaz (Android SDK, Gradle dağıtımı ve cihaz erişimi yok). Derleme GitHub Actions üzerinden yapılır; cihaz testi sizin tarafınızda yapılmalıdır.
- Spesifikasyondaki tüm modüller (11 grup, TV arayüzü, telefon–TV eşleşmesi, AI asistanı) tek seferde doğrulanmış bir sürüm olarak teslim edilemez. Aşağıdaki fazlara bölünmesi gerekir.

## 2. Karar gereken konular (önce bunlar netleşmeli)
1. **Yön:** Önceki konuşmada uygulamanın "normal bir eğitim uygulaması" olması istenmişti. Bu spesifikasyon özel eğitim platformu tanımlıyor. Hangisi geçerli?
2. **Yapay zekâ asistanı:** Asistan bir model servisine bağlanmayı gerektirir. Bu, "internet olmadan çalışma" ve "veri paylaşılmasın" maddeleriyle çelişir. Asistan çevrimdışı mı (kural tabanlı öneriler) yoksa bulut tabanlı mı olacak?
3. **Telefon–TV eşleşmesi:** Aynı yerel ağ üzerinden senkronizasyon, ayrı bir sunucu ya da ağ protokolü gerektirir. Bu ilk sürüme dahil mi?
4. **Bulut yedekleme:** İsteğe bağlı olarak tanımlanmış. Ertelenebilir.
5. **İçerik uzmanları:** Disleksi, DEHB, SP, otizm ve dini içerikler için uzman onayı gerekir. Onay olmadan içerik yayına alınmamalıdır.

## 3. Spesifikasyonda dikkat edilmesi gerekenler
- **Fiziksel egzersiz/rehabilitasyon:** Spesifikasyon yalnızca uzman planıyla desteklenmesini istiyor. Uygulamada egzersiz programı yer almamalı; yalnızca bilişsel ve el-göz koordinasyonu etkinlikleri olmalı.
- **Tıbbi içerik:** Teşhis, tedavi ya da ilaç bilgisi bulunmamalı.
- **Dini içerik:** Doğru kaynaklı ve uzman onaylı olmalı.
- **Yasal:** Engel ve sağlık verisi KVKK kapsamında özel nitelikli veridir; açık rıza ve silme akışı zorunludur.

## 4. Önerilen fazlar

### Faz 1 – Telefon ve tablet temel sürümü (ilk teslim)
- Çoklu öğrenci profili, seviye (Başlangıç/Kolay/Orta/İleri) ve ebeveyn/öğretmen paneli
- Disleksi modülü (harf, ses, hece, kelime, okuma anlama; yazı tipi ve renk ayarları)
- Down sendromu ve otizm modüllerinin temel kısmı (renk, şekil, hayvan, sayı, görsel rutin)
- Oyun türleri: eşleştirme, hafıza kartları, doğru resmi bul, sayı sırala
- Yıldız ve rozet ödül sistemi, veri kalıcılığı
- Çevrimdışı çalışma, KVKK açık rıza ekranı
- **Mevcut projede zaten olanlar:** Profil, ebeveyn PIN paneli, ödüller, çevrimdışı çalışma, matematik/Türkçe/İngilizce/hayat bilgisi içerikleri, okuma anlama ve disleksi alıştırmaları.

### Faz 2 – Erişilebilirlik ve diğer modüller
- SP için büyük dokunma ve switch tarama, alternatif iletişim kartları (AAC)
- Konuşma modülü (kart ve sembol tabanlı iletişim)
- Günlük yaşam becerileri (adım adım görsel anlatım)
- Duygu tanıma, sosyal hikâyeler
- İslami ve ahlaki eğitim (uzman onaylı içerikle)
- Görme ve işitme desteği (metin karşılığı, yüksek kontrast, TalkBack)

### Faz 3 – Android TV / TV Box
- Ayrı, D-pad ile tam kullanılabilen TV arayüzü (telefon arayüzünün büyütülmüş hali değil)
- Ana ekran kategorileri, OK ile başlatma, Geri ile dönüş
- Android TV Launcher girişi ve ayrı APK
- Gerçek Android TV / TV Box cihazında test

### Faz 4 – Telefon–TV eşleşmesi ve yapay zekâ asistanı
- Yerel ağ üzerinden eşleşme ve sonuç senkronizasyonu
- Asistan (kural tabanlı ya da onaylı bulut servisi; karara bağlı)
- Öğretmen için etkinlik atama ve otomatik rapor

## 5. Teslim kriterleri (her faz için)
- Derleme GitHub Actions'ta başarılı.
- Her menü ve etkinlik açılıyor, tamamlanabiliyor.
- Uygulama kapatılıp açıldığında veriler korunuyor.
- Gerçek cihazda test edilmiş (telefon, tablet, Android TV) ve bulgular yazılmış.
- Uzman onayı alınmış içerik listesi.

## 6. Sonraki adım
Faz 1 için ayrıntılı bir görev listesi ve modül bazlı kabul kriterleri hazırlanabilir. Yukarıdaki beş karar netleştiğinde Faz 1 kodu mevcut projeye eklenebilir.
