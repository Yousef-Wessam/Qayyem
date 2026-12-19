# قيّم (Qayyem) — تطبيق أندرويد لتقييم المطاعم والكافيهات

تطبيق Native مكتوب بـ **Kotlin + Jetpack Compose**، شغّال بالكامل على الجهاز من غير أي باك إند أو REST API أو Firebase، ومن غير قاعدة بيانات: كل البيانات في الذاكرة.

المشروع ده إعادة بناء لنفس التطبيق اللي كان مكتوب بـ XML Layouts و ViewBinding، بس المرة دي الواجهة كلها Compose (كود Kotlin بدل ملفات XML). الشكل والمميزات والنصوص والألوان والبيانات التجريبية كلها زي ما هي.

## التشغيل

1. افتح فولدر المشروع في Android Studio (Open → اختار فولدر `Qayyem`).
2. استنى Gradle Sync يخلص (محتاج إنترنت أول مرة بس لتحميل المكتبات).
3. اختار جهاز أو Emulator واضغط Run.

فيه كمان APK جاهز للتجربة السريعة على أي موبايل أندرويد من غير ما تفتح Android Studio:

```
apk/Qayyem-debug.apk
```

(ده APK debug، للتجربة بس — للنشر على Play لازم تعمل Signed Release Build.)

### المتطلبات

| الحاجة | الإصدار |
|---|---|
| Android Studio | Giraffe أو أحدث |
| Android Gradle Plugin | 7.4.2 |
| Gradle | 7.6.3 (بيتحمّل لوحده من الـ wrapper) |
| Kotlin | 1.8.22 |
| Compose Compiler | 1.4.8 |
| JDK | 11 أو أحدث (بنينا بـ 17) |
| compileSdk / targetSdk | 33 |
| minSdk | 24 (أندرويد 7.0) |

## المميزات

- **تسجيل دخول وإنشاء حساب محلي** + دخول سريع للتجربة (`@demo`) من غير حساب.
- **الرئيسية**: صورة كبيرة فيها المدينة وزرار البحث، اختيار مطاعم/كافيهات، وكروت الأماكن.
- **التريند**: ترتيب تنازلي حسب التقييم، منصة تتويج لأول 3، وبعدها القايمة المرتّبة.
- **البحث**: بحث لحظي بالاسم أو العنوان + فلترة بالنوع والمدينة والتقييم والوسوم.
- **تفاصيل المكان**: صورة غلاف، تقييم، عنوان، وسوم، فتح خرائط جوجل، مشاركة، قايمة التقييمات، وإضافة تقييم.
- **إضافة مكان**: نوع، مدينة، عنوان، لينك خرائط، وسوم، صورة من الجهاز أو من الصور المرفقة، وحفظ فوري.
- **حسابي**: بيانات المستخدم، تبديل المدينة، عدد التقييمات والأماكن، الشارات، تقييماتي، أماكني المفضلة، تغيير كلمة المرور، تسجيل الخروج.
- **الإشعارات**، **المكافآت**، و**عن التطبيق والدعم**.
- واجهة RTL بالكامل، خط Cairo، أرقام لاتينية (4.9 مش ٤.٩).

## الملفات — كل ملف ووظيفته

الشاشة الواحدة = ملف واحد. أي حد في الفريق يفتح الملف يلاقي الشاشة كلها في مكان واحد.

```
Qayyem/
├── build.gradle                    # إصدارات الأدوات (AGP + Kotlin) مرة واحدة
├── settings.gradle                 # اسم المشروع ومكان تحميل المكتبات
├── gradle.properties               # إعدادات الذاكرة و AndroidX
├── apk/Qayyem-debug.apk            # نسخة جاهزة للتجربة
└── app/
    ├── build.gradle                # إعدادات الوحدة + قايمة مكتبات Compose
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml # نشاط واحد (MainActivity) من غير أي صلاحيات
        │   ├── java/com/qayyem/app/
        │   │   ├── MainActivity.kt          # النشاط الوحيد: بيشغّل الثيم ويثبّت اتجاه RTL
        │   │   ├── QayyemApp.kt             # التنقل بين الشاشات + الشريط السفلي + زرار الإضافة + أسماء الشاشات (Routes)
        │   │   ├── QayyemState.kt           # الحالة الواحدة: المستخدم، المدينة، الحسابات، وكل عمليات القراءة والفلترة
        │   │   ├── AppConstants.kt          # المدن، الوسوم، حساب التجربة، ورقم الدعم
        │   │   ├── data/
        │   │   │   ├── Place.kt             # شكل المكان (اسم، نوع، مدينة، عنوان، وسوم، صورة، تقييم)
        │   │   │   ├── Review.kt            # شكل التقييم (صاحب التقييم، النجوم، النص، التاريخ)
        │   │   │   ├── QayyemRepository.kt  # المكان الوحيد للبيانات: قوايم في الذاكرة + إضافة مكان/تقييم + المفضلة
        │   │   │   └── SeedData.kt          # البيانات التجريبية: 37 مكان و67 تقييم على 6 مدن
        │   │   ├── util/
        │   │   │   └── Formats.kt           # تنسيق التقييم (4.9) والتواريخ ("15 نوفمبر 2026"، "منذ 4 ساعات")
        │   │   └── ui/
        │   │       ├── theme/
        │   │       │   └── Theme.kt         # الألوان + المقاسات (18/8/6/5/70) + خط Cairo + الثيم
        │   │       ├── components/
        │   │       │   ├── Common.kt        # الشريط العلوي، الأزرار، خانات الكتابة، الشرائح، النجوم، الصور، الأفاتار
        │   │       │   ├── Cards.kt         # كروت المكان (3 أشكال) وكروت التقييم
        │   │       │   └── Sheets.kt        # شيت اختيار المدينة وشيت كتابة التقييم
        │   │       └── screens/
        │   │           ├── LoginScreen.kt        # تسجيل الدخول وإنشاء الحساب + الدخول السريع
        │   │           ├── HomeScreen.kt         # الرئيسية
        │   │           ├── TrendingScreen.kt     # التريند + منصة التتويج
        │   │           ├── SearchScreen.kt       # البحث والفلترة
        │   │           ├── PlaceDetailsScreen.kt # تفاصيل المكان + إضافة تقييم
        │   │           ├── AddPlaceScreen.kt     # إضافة مكان جديد
        │   │           ├── ProfileScreen.kt      # حسابي
        │   │           ├── NotificationsScreen.kt# الإشعارات
        │   │           ├── RewardsScreen.kt      # المكافآت
        │   │           └── AboutScreen.kt        # عن التطبيق والدعم
        │   └── res/
        │       ├── values/strings.xml   # كل النصوص العربية في مكان واحد
        │       ├── values/themes.xml    # ثيم الأندرويد (شريط الحالة وخلفية النافذة)
        │       ├── values/colors.xml    # الألوان اللي بيستخدمها الثيم والأيقونات
        │       ├── drawable/ic_*.xml    # الأيقونات (Vector)
        │       ├── drawable-nodpi/cover_*.jpg # صور الأماكن
        │       ├── font/cairo_*.ttf     # خط Cairo بثلاث أوزان
        │       └── mipmap-*/            # أيقونة التطبيق
        └── test/java/com/qayyem/app/
            └── QayyemStateTest.kt       # 7 اختبارات للحالة والبيانات
```

## إزاي التطبيق بيشتغل (الكلام اللي تقوله للدكتور)

فيه **3 أفكار بس** بتمسك المشروع كله:

### 1) البيانات في مكان واحد: `QayyemRepository`

قايمتين في الذاكرة (`places` و `reviews`) وقايمة أرقام للأماكن المفضلة. مفيش قاعدة بيانات ومفيش حفظ على الجهاز. أول ما التطبيق يفتح بيتقوا من `SeedData`، وأول ما يتقفل بيرجع زي ما كان.

القوايم دي من نوع Compose (Snapshot State List) — يعني أي شاشة بتقرا منها بتتحدث لوحدها لما نضيف مكان أو تقييم. مفيش أي كود زيادة للربط.

### 2) الحالة في مكان واحد: `QayyemState`

فيه المستخدم اللي مسجل دخول، والمدينة المختارة، والحسابات المسجلة (في الذاكرة). وفيه كل عمليات القراءة:

```
placesOfCity(type)  → أماكن المدينة المختارة من نوع معين
trending(filter)    → ترتيب التريند
search(text, tags, type, minRating) → نتايج البحث
reviewsOf(placeId)  → تقييمات مكان
myReviews() / favoritePlaces() / myReviewCount() / myPlaceCount()
```

وكمان عمليات الكتابة: `signUp`, `login`, `demoLogin`, `changePassword`, `logout`, `addPlace`, `addReview`, `toggleFavorite`.

`QayyemState` بتتعمل مرة واحدة في `QayyemApp` وبتتبعت لكل شاشة كـ parameter. عشان كده مفيش ViewModel ولا Hilt ولا Koin — الشاشة بتاخد الحالة وبتقرا منها وبتنادي عليها، وخلاص.

### 3) التنقل: `QayyemApp.kt`

`NavHost` فيه شاشة لكل `composable`، والأسماء في `object Routes`. الشريط السفلي وزرار الإضافة بيظهروا في 4 شاشات بس (`TABS`)، وباقي الشاشات (تفاصيل، إضافة مكان، إشعارات، مكافآت، عن التطبيق) بتفتح لوحدها وبترجع بزر الرجوع.

### إزاي تضيف شاشة جديدة؟

1. اعمل ملف في `ui/screens/` فيه `@Composable fun XxxScreen(...)`.
2. ضيف اسم الشاشة في `object Routes`.
3. ضيف `composable(Routes.XXX) { XxxScreen(...) }` جوه `NavHost`.

## البيانات

- **مفيش قاعدة بيانات ومفيش تخزين على الجهاز**: `QayyemRepository` نسخة واحدة جواها قايمتين في الذاكرة.
- أول ما التطبيق يفتح بيتملى **37 مكان و67 تقييم** في المنصورة، القاهرة، الإسكندرية، طنطا، دمياط، الزقازيق — كل مدينة فيها مطاعم وكافيهات.
- كل الشاشات بتقرأ من نفس القوايم، فأي مكان جديد أو تقييم جديد بيظهر في الرئيسية/التريند/البحث/التفاصيل/الحساب على طول.
- عدّاد التقييمات بيبدأ من الأرقام الحقيقية (مثال: كافيه على المشاية 4.9 من 210 تقييم)، وكل تقييم جديد بيحدّث المتوسط والعدد.
- **أي حاجة تضيفها بتضيع لما التطبيق يتقفل وتفتح تاني** — وكمان الحساب والمدينة: مفيش أي حفظ على الجهاز خالص، والتطبيق بيرجع لشاشة الدخول في كل تشغيل. ده مقصود لأن المشروع واجهة استخدام مش تطبيق إنتاجي.

## الاختبارات

```
./gradlew testDebugUnitTest
```

7 اختبارات بتشتغل على الكمبيوتر من غير محاكي (JUnit عادي، مفيش Robolectric):

- البيانات التجريبية فيها 37 مكان و67 تقييم.
- كل مدينة فيها مطاعم وكافيهات، فمفيش شاشة فاضية لما تبدّل المدينة.
- تقييم جديد بيحدّث متوسط المكان وعدد التقييمات.
- المكان الجديد بيظهر في مدينته وبيتحسب لصاحبه.
- البحث بيفلتر بالاسم والوسوم والنجوم والنوع.
- إنشاء حساب: رفض الحقول الفاضية والإيميل الغلط والباسورد القصير وكلمتين مش متطابقتين والإيميل المكرر، وبعدها دخول وخروج وتغيير كلمة مرور.
- الدخول السريع بيبقى حساب تجربة من غير كلمة مرور.

الاختبارات في `app/src/test/java/com/qayyem/app/QayyemStateTest.kt`.

## توزيع المهام على الفريق

| العضو | الشاشات/الملفات |
|---|---|
| بهاء وائل عبدالعال (Team Lead) | `LoginScreen.kt`, `HomeScreen.kt`, `QayyemApp.kt` (التنقل), `QayyemState.kt`, `Theme.kt` |
| يوسف وسام عبدالغني (Discovery & Search) | `TrendingScreen.kt`, `SearchScreen.kt`, `Cards.kt` (كارت المكان وصف الترتيب) |
| محمود وليد النادي (Reviews & Maps) | `PlaceDetailsScreen.kt`, `Sheets.kt` (شيت التقييم), فتح الخرائط والمشاركة |
| خالد عبدالعظيم البيومي (Content & Profile) | `AddPlaceScreen.kt`, `ProfileScreen.kt`, `AboutScreen.kt`, `NotificationsScreen.kt`, `RewardsScreen.kt` |

## صور الأماكن

الصور الحقيقية في `res/drawable-nodpi` (cover_1..cover_16 و cover_default) متحمّلة من ويكيميديا كومنز،
وكلها تحت رخصة حرة تسمح بالاستخدام وإعادة التوزيع مع ذكر المصدر. الصور مقصوصة 1200×800 وJPEG مضغوطة.

| الملف | المصدر على كومنز | الرخصة | صاحب العمل |
|---|---|---|---|
| cover_1.jpg | Hideout Theater and Coffeehouse interior, Austin, Texas, 2009.jpg | CC BY 2.0 | wanderingYew2 (thanks for 7M total views!) |
| cover_2.jpg | Dhoon Glen - Shop with pastries, coffee, tea, soda - geograph.org.uk - 1712535.jpg | CC BY-SA 2.0 | Joseph Mischyshyn |
| cover_3.jpg | Serpentine Gallery Pavilion 2023, interior with cafe table - geograph.org.uk - 7539535.jpg | CC BY-SA 2.0 | David Hawgood |
| cover_4.jpg | RoadRunner Cafe interior Seligman AZ 2026-04-07 14-56-49 1.jpg | CC BY 4.0 | G. Edward Johnson |
| cover_5.jpg | Matcha tea latte with rosetta latte art.jpg | CC BY-SA 4.0 | Irvan Ary Maulana |
| cover_6.jpg | Cappuchino latte art.jpg | Public domain | Blanka Novotná |
| cover_7.jpg | Gray espresso cup with amaretto 1.jpg | CC BY-SA 4.0 | Friedrich Haag |
| cover_8.jpg | Roasted coffee beans.jpg | Public domain | MarkSweep |
| cover_9.jpg | County Clare - Ballyvaghan - Monk's Pub ^ Restaurant Interior - Dining Area - geograph.org.uk - 4010118.jpg | CC BY-SA 2.0 | Suzanne Mischyshyn |
| cover_10.jpg | St. Lawrence restaurant interior dining area view.jpg | CC BY-SA 4.0 | Premeditated Chaos |
| cover_11.jpg | Grilled Game Meat - Prawns - Calamari - Frites - on a white plate.jpg | CC BY-SA 4.0 | Wiki.cullin |
| cover_12.jpg | Iraqi Mixed Grill Platter with Traditional Accompaniments.jpg | CC BY-SA 4.0 | Abdulsalam Al Dabbagh |
| cover_13.jpg | Vegetarian Plate from Shish Kebab Hub at SM City Cebu (2026-02-14).jpg | CC BY 4.0 | Wide Awake! |
| cover_14.jpg | Döner Kebab plate with onions.jpg | CC BY-SA 4.0 | Almanta |
| cover_15.jpg | Vegetable biryani with beef roast.jpg | CC0 | 991joseph |
| cover_16.jpg | Burger + French Fries, Tamrah Restaurant (Voi), 2025 (01).jpg | CC BY-SA 4.0 | Bahnfrend |

## ملاحظات تقنية

- **مفيش أي backend ومفيش قاعدة بيانات**: البيانات والحسابات في الذاكرة بس.
- كلمات المرور محفوظة كنص في الذاكرة (مش على الجهاز) لأن المشروع تجريبي ومفيش تخزين أصلاً.
- **مفيش رقم موبايل شخصي في الكود**: زرار واتساب في شاشة الدعم بيظهر بس لو حطيت رقم في `AppConstants.SUPPORT_WHATSAPP`، غير كده بيختفي خالص.
- الأيقونات كلها Vector جاهزة في `res/drawable`، ومفيش أي مكتبة صور خارجية: الصور بتتحمّل من `res` أو من الجهاز بـ `BitmapFactory`.
- الواجهة RTL مثبتة في `MainActivity` بـ `LocalLayoutDirection`، والأرقام لاتينية لأننا بننسّقها في Kotlin (`String.format(Locale.US, "%.1f")`) مش بلغة الجهاز.
- البناء متأكد منه: `./gradlew assembleDebug` نجح وطلع APK، و`./gradlew testDebugUnitTest` بيعدّي الـ 7 اختبارات كلها.
