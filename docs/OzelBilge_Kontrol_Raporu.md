# OzelBilge – Kontrol Raporu (v17 paketi)

## Derleme öncesi kontroller (bu ortamda yapıldı)
- Room: entity tablo adları ve alan adları, DAO sorgularında kullanılan tablo/kolonlarla eşleşiyor (SQL derleme zamanında doğrulanır).
- Room veritabanı: 4 entity ve 3 DAO tanımlı, DI modülü her DAO'yu sağlıyor.
- DataStore tercihleri: PIN hash (PBKDF2, tuzlu) ve ayar anahtarları tutarlı.
- Kotlin dosyalarında parantez/süslü parantez dengesi: sorunsuz.
- XML dosyaları (manifest, kaynaklar, adaptive icon): ayrıştırılabilir.
- Müfredat JSON dosyaları: geçerli JSON; her soruda 4 benzersiz şık, geçerli doğru cevap indeksi, sınıf ve ders bilgisi var; soru metni ve şık kombinasyonu tekrarsız.
- Her soru dersi için sınıfta konu başlığı tanımlı.

## Yapılamayan kontroller
- Gradle derlemesi ve birim testleri (Android SDK ve Gradle indirme adresleri bu ortamda erişilemiyor). GitHub Actions'ta çalıştırılmalı.
- Gerçek cihazda çalıştırma (telefon, tablet, Mi Box, Android TV).
- Uzman içerik onayı (öğretmen, müfredat uzmanı).
- Görsel ve ses içeriği (eklenmedi).

## Bilinen sınırlar
- PIN doğrulaması ana iş parçacığında yapılıyor; eski cihazlarda kısa bir gecikme olabilir (100.000 iterasyon).
- Matematik ve İngilizce soruları kalıplardan üretilmiş; çeşitlilik sınırlı.
- Okuma anlama metinleri kısa ve kalıplı.
- Fen yalnızca 3. ve 4. sınıfta.
- Özel eğitim spesifikasyonunun kapsamı (OZELIM_Yol_Haritasi.md) bu pakette yok.
