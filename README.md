# Özel Bilge

Çevrimdışı, reklamsız, ilkokul (1-4. sınıf) eğitim uygulaması. Android telefon, tablet, Mi Box ve Android TV için tek APK.

## Gereksinimler
- Android Studio (Ladybug veya üstü), JDK 17
- Android SDK 35

## Kurulum
1. Projeyi açın.
2. Gradle wrapper'ı oluşturun (repo ile birlikte gelmez):
   ```bash
   gradle wrapper --gradle-version 8.10.2
   ```
3. Derleme ve test:
   ```bash
   ./gradlew testDebugUnitTest
   ./gradlew assembleDebug
   ```
4. Yayın APK'sı için `keystore.properties` ile imzalayın (dosyalar depoya eklenmez).

## Mimari
- `app/` giriş noktası, navigasyon, KVKK onayı
- `core/model` alan modelleri
- `core/data` Room, DataStore (PBKDF2 PIN), TTS, müfredat yükleyici, tekrar eden iş mantığı
- `core/ui` tema, TV odak desteği, maskot
- `feature/*` profil, ana ekran, ders, oyunlar, ödüller, ebeveyn paneli

## Müfredat
`app/src/main/assets/curriculum/grade_{1..4}.json` dosyalarında tutulur. Soru eklemek için kod değişikliği gerekmez.

## Gizlilik
İnternet izni yoktur. Çocuk verileri yalnızca cihazda saklanır. Reklam, satın alma ve harici bağlantı yoktur.

## APK Alma (GitHub Actions)
Depoya gönderdiğinizde `.github/workflows/build-apk.yml` APK'yı otomatik derler.
1. GitHub'da depoyu açın → **Actions** sekmesi.
2. "Build APK" çalışmasını seçin.
3. Sayfanın altındaki **Artifacts** bölümünden `OzelBilge-debug-apk` dosyasını indirin.

Bu APK test içindir (debug imzası). Mağaza yayını için imzalı release APK/AAB gerekir; imza anahtarını GitHub Secrets'ta saklayın, depoya eklemeyin.
