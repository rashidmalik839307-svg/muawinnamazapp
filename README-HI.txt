मुआविन नमाज़ Android ऐप प्रोजेक्ट

मूल Muawin_Namaz_Complete.pdf ऐप में बिना टेक्स्ट बदलाव के शामिल है।
ऐप PDF के सभी पृष्ठ क्रम से दिखाती है और PDF देखने के लिए इंटरनेट की आवश्यकता नहीं है।

GitHub से APK पाने का तरीका:
1. ZIP Extract करें।
2. GitHub पर नया repository बनाएं।
3. MuawinNamazAndroid फ़ोल्डर के अंदर की सभी फ़ाइलें (छिपा हुआ .github फ़ोल्डर भी) repository में upload करें।
4. Commit changes करें।
5. GitHub में Actions tab खोलें और "Build Muawin Namaz APK" workflow देखें।
6. Build सफल होने पर workflow run के नीचे Artifacts में "Muawin-Namaz-APK" डाउनलोड करें।
7. डाउनलोड ZIP को Extract करें। app-debug.apk आपका install करने वाला APK है।

Android Studio से build करने पर APK:
app/build/outputs/apk/debug/app-debug.apk

ऐप का नाम: मुआविन नमाज़
Package: com.muawin.namaz
Minimum Android: 5.0 (API 21)
