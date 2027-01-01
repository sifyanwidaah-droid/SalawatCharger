# صلِّ على النبي ﷺ (SalawatCharger)

تطبيق أندرويد مبني بلغة **Kotlin** وواجهة **Jetpack Compose (Material 3)** باللغة العربية (RTL)، يعمل في الخلفية ليذكّرك بالصلاة على النبي ﷺ كلما قمت بتوصيل الشاحن.

## المميزات
- تشغيل تلقائي عند توصيل الشاحن (`Intent.ACTION_POWER_CONNECTED`) عبر خدمة خلفية (`Foreground Service`).
- إعادة التشغيل التلقائي بعد إعادة تشغيل الهاتف (`BootReceiver`).
- 4 صيغ مختارة للصلاة على النبي ﷺ مع إمكانية التبديل بينها.
- خيارات تحكم كاملة: قراءة صوتية عربية (`TextToSpeech`)، اهتزاز لطيف، إشعار على الشاشة.
- عداد يومي وإجمالي للصلوات مع زر للتجربة الفورية.

## تحميل التطبيق (APK)
يمكنك تحميل ملف التطبيق الجاهز للتثبيت مباشرة من هنا:
- [تحميل SalawatCharger-v1.0.0.apk](https://github.com/sifyanwidaah-droid/SalawatCharger/raw/main/release/SalawatCharger-v1.0.0.apk)

## البناء محليًا
افتح المشروع في **Android Studio** أو نفّذ الأمر:
```bash
gradle assembleDebug
```
