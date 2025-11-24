Kütüphane Yönetim Sistemi - Sistem Analizi ve Tasarımı Projesi
=============================================================

Kısa açıklama
-
Bu proje, "Sistem Analizi ve Tasarımı" dersi için yazılmış küçük bir konsol tabanlı Kütüphane Yönetim Sistemi'dir. Aşağıdaki temel iş akışlarını sağlar:
- Üye kaydı ve giriş
- Kitap bağışı
- Kitap kiralama ve iade
- Çalışma odası rezervasyonu ve iptali
- Yönetici (admin) işlemleri ve kullanım raporları

Çalıştırma (PowerShell)
-
Proje kök dizininde (`EnnnGuncelSistemAnalizi4`) PowerShell açıp şu komutları çalıştırın:

```powershell
javac -d bin src/enGuncelSistemAnalizi3/*.java
java -cp bin enGuncelSistemAnalizi3.Main
```


Proje yapısı
-
- `src/enGuncelSistemAnalizi3/` : Java kaynak dosyaları (`Main.java`, `Library.java`, `Book.java`, `User.java`, `StudyRoom.java`)
- Metin dosyaları: çalışma zamanı verileri için kullanılan txt dosyaları