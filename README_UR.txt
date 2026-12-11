FS WhatsApp — Online starter project

یہ آن لائن میسنجر کا ابتدائی سورس کوڈ ہے، تیار شدہ APK نہیں۔

اس میں:
- Firebase Phone Authentication کے ذریعے SMS OTP لاگ اِن
- Cloud Firestore میں پیغام محفوظ کرنا
- Snapshot listener کے ذریعے لائیو چیٹ اپ ڈیٹ
- دو فون نمبروں کے درمیان چیٹ ID بنانا

ضروری Firebase سیٹ اپ:
1) https://console.firebase.google.com کھولیں اور Google اکاؤنٹ سے لاگ اِن کریں۔
2) Add project دبائیں، نام FS WhatsApp رکھیں۔
3) Android app شامل کریں، package name بالکل: com.fswhatsapp
4) google-services.json ڈاؤن لوڈ کرکے اس پروجیکٹ کے app/ فولڈر میں رکھیں۔
5) Authentication > Sign-in method میں Phone فعال کریں۔
6) Firestore Database بنائیں، پھر اس فولڈر کی firestore.rules فائل کے قواعد Firebase Console میں شائع کریں۔
7) Code on the Go میں پروجیکٹ کھول کر Gradle sync/build کریں۔

اہم حدود اور سیکیورٹی:
- یہ starter ہے؛ ابھی چار بیک وقت لاگ اِن اکاؤنٹس، مکمل contacts، گروپس، میڈیا، کالز، push notifications، end-to-end encryption اور مضبوط چیٹ PIN UI مکمل نہیں۔
- متعدد اکاؤنٹس بدلنے کے لیے محفوظ credential/session management درکار ہے؛ ہر اکاؤنٹ پر OTP دوبارہ درکار ہو سکتا ہے۔
- Firestore rules کو production سے پہلے سخت جانچیں۔ اس نمونے کے chatId membership rule کو production میں قابلِ اعتماد authorization نہ سمجھیں۔
- OTP کے لیے Firebase Console میں ملک/فون نمبر کی ترتیبات، SMS limits اور billing/verification requirements لاگو ہو سکتی ہیں۔
- google-services.json ہر Firebase project کے لیے منفرد ہوتا ہے؛ اسے فرضی بنا کر آن لائن کنکشن نہیں چل سکتا۔
