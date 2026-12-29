NIVORA SMART ROUTINE — Android source project
================================================

यह Android 8.1 (API 26) या उससे ऊपर के लिए Java source project है।
यह APK नहीं है; GitHub Actions से APK build करने के लिए workflow नीचे दिया गया है।

मुख्य काम:
- रोज़ 10 निर्धारित समयों पर reminder
- High-priority notification
- Full-screen alert intent (Android/फोन की policy के अधीन)
- Android Text-to-Speech voice
- Reboot के बाद अगला reminder फिर से schedule
- 30 दिन का Electrical Engineering topic sequence

महत्वपूर्ण सीमाएँ:
1. Android 8.1 में notification दिखाने के लिए ऐप एक बार install और launch करना होगा।
2. Full-screen alert हर परिस्थिति में force नहीं किया जा सकता। Android/OEM lock-screen और notification settings इसे नियंत्रित कर सकती हैं।
3. Android 8.1 पर alarm exact है, लेकिन कुछ फोन की aggressive battery management reminders रोक सकती है। Battery optimization से ऐप को बाहर रखें।
4. Voice के लिए फोन में Hindi Text-to-Speech voice installed होना चाहिए। न हो तो Android Text-to-Speech settings में Hindi voice data install करें।
5. ऐप को uninstall या Force Stop करने पर reminders नहीं चलेंगे। Force Stop के बाद ऐप को फिर खोलें।
6. यह शैक्षणिक reminder है, emergency alert या guaranteed alarm clock नहीं।

BUILD APK — सिर्फ Android मोबाइल से:
1. GitHub पर account बनाएं / sign in करें।
2. इस ZIP کو extract करके GitHub में नया repository बनाएं और تمام files upload करें۔
3. नीचे दिए گئے .github/workflows/android.yml کو اسی path پر upload کریں۔
4. GitHub repository میں Actions tab کھولیں۔ اگر پوچھے تو workflows enable کریں۔
5. "Build NIVORA APK" workflow منتخب کریں اور Run workflow دبائیں۔
6. Build مکمل ہونے کے بعد Artifacts میں nivora-smart-routine-apk download کریں۔
7. ZIP extract کریں؛ app-debug.apk پر tap کرکے install کریں۔
8. اگر Android پوچھے تو صرف اپنے GitHub سے حاصل APK کے لیے "Install unknown apps" اجازت دیں۔
9. ایپ کھولیں، notifications allow کریں، battery optimization سے خارج کریں۔

पहले दिन:
- App open करें; उसी दिन से 30-day sequence शुरू होगा।
- Schedule times: 09:00, 10:15, 11:15, 12:00, 13:45, 15:00, 17:00, 18:00, 20:30, 21:15।
