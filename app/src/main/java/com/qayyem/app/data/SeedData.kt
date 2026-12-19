package com.qayyem.app.data

/**
 * Demo content. The repository copies this list into memory on every app start, so
 * every screen has restaurants, cafes and reviews without a database or a network.
 */
object SeedData {

    const val SEED_AUTHOR_EMAIL = "team@qayyem.app"

    data class SeedReview(
        val userName: String,
        val userEmail: String,
        val rating: Float,
        val text: String,
        val daysAgo: Int
    )

    data class SeedPlace(
        val name: String,
        val type: String,
        val city: String,
        val address: String,
        val mapsUrl: String,
        val tags: List<String>,
        val cover: String,
        val ratingAvg: Float,
        val ratingCount: Int,
        val reviews: List<SeedReview>
    )

    private fun review(name: String, email: String, rating: Float, daysAgo: Int, text: String) =
        SeedReview(name, email, rating, text, daysAgo)

    private const val RESTAURANT = Place.TYPE_RESTAURANT
    private const val CAFE = Place.TYPE_CAFE

    private const val MANSOURA = "المنصورة"
    private const val CAIRO = "القاهرة"
    private const val ALEX = "الإسكندرية"
    private const val TANTA = "طنطا"
    private const val DAMIETTA = "دمياط"
    private const val ZAGAZIG = "الزقازيق"

    private const val FAMILY = "عائلي"
    private const val QUIET = "مكان هادي"
    private const val CHEAP = "أسعار اقتصادية"
    private const val COUPLES = "كابلز"
    private const val STUDY = "مناسب للمذاكرة والشغل"
    private const val NILE = "قعدة خارجية / ع النيل"

    val PLACES: List<SeedPlace> = listOf(
        SeedPlace(
            name = "كافيه على المشاية",
            type = CAFE,
            city = MANSOURA,
            address = "كورنيش المشاية، المنصورة",
            mapsUrl = "https://maps.google.com/?q=Mansoura+Corniche+Cafe",
            tags = listOf(NILE, QUIET, COUPLES),
            cover = "cover_1",
            ratingAvg = 4.9f,
            ratingCount = 210,
            reviews = listOf(
                review("محمد عبد الله", "mohamed.abdullah@example.com", 5f, 0, "القعدة على النيل وقت المغرب ملهاش حل، والقهوة ممتازة."),
                review("رنا مصطفى", "rana.mostafa@example.com", 5f, 3, "أجمل كافيه في المنصورة، هادي جدًا والصبح."),
                review("عمر خالد", "omar.khaled@example.com", 4f, 7, "المكان حلو بس يزحم بالليل.")
            )
        ),
        SeedPlace(
            name = "مطعم بريموس",
            type = RESTAURANT,
            city = MANSOURA,
            address = "شارع الجيش، المنصورة",
            mapsUrl = "https://maps.google.com/?q=Primos+Restaurant+Mansoura",
            tags = listOf(FAMILY, CHEAP),
            cover = "cover_9",
            ratingAvg = 4.7f,
            ratingCount = 128,
            reviews = listOf(
                review("محمد عبد الله", "mohamed.abdullah@example.com", 5f, 1, "المشويات عندهم تحفة والأسعار معقولة جدًا."),
                review("عائلة الشناوي", "shinawy.family@example.com", 4f, 5, "مكان عائلي محترم، الخدمة سريعة."),
                review("هبة مجدي", "heba.magdy@example.com", 5f, 12, "أحسن كشري ومشويات في المنصورة.")
            )
        ),
        SeedPlace(
            name = "ستيك أوت",
            type = RESTAURANT,
            city = MANSOURA,
            address = "شارع المشاية السفلية، المنصورة",
            mapsUrl = "https://maps.google.com/?q=Steak+Out+Mansoura",
            tags = listOf(COUPLES, QUIET),
            cover = "cover_10",
            ratingAvg = 4.6f,
            ratingCount = 94,
            reviews = listOf(
                review("رنا مصطفى", "rana.mostafa@example.com", 5f, 2, "الستيك متعوب عليه والجو رومانسي."),
                review("كريم مصطفى", "karim.mostafa@example.com", 4f, 9, "الأكل ممتاز بس الانتظار كان طويل شوية.")
            )
        ),
        SeedPlace(
            name = "ورك سيس وكافيه",
            type = CAFE,
            city = MANSOURA,
            address = "شارع عبد السلام عارف، المنصورة",
            mapsUrl = "https://maps.google.com/?q=Work+Session+Cafe+Mansoura",
            tags = listOf(STUDY, QUIET, CHEAP),
            cover = "cover_2",
            ratingAvg = 4.5f,
            ratingCount = 102,
            reviews = listOf(
                review("أحمد سمير", "ahmed.samir@example.com", 5f, 0, "الواي فاي سريع والكهربا في كل ترابيزة، مكان مثالي للمذاكرة."),
                review("نور عادل", "nour.adel@example.com", 4f, 4, "هادية جدًا وبتقعدي براحتك.")
            )
        ),
        SeedPlace(
            name = "كافيه حي الجامعة",
            type = CAFE,
            city = MANSOURA,
            address = "حي الجامعة، المنصورة",
            mapsUrl = "https://maps.google.com/?q=University+District+Cafe+Mansoura",
            tags = listOf(STUDY, CHEAP),
            cover = "cover_3",
            ratingAvg = 4.4f,
            ratingCount = 156,
            reviews = listOf(
                review("عمر خالد", "omar.khaled@example.com", 4f, 3, "قريب من الجامعة والأسعار على قد الإيد."),
                review("سارة أحمد", "sara.ahmed@example.com", 5f, 8, "أحلى مكان للقعدة بعد المحاضرات.")
            )
        ),
        SeedPlace(
            name = "مشويات عائلي",
            type = RESTAURANT,
            city = MANSOURA,
            address = "ميدان المحطة، المنصورة",
            mapsUrl = "https://maps.google.com/?q=Family+Grill+Mansoura",
            tags = listOf(FAMILY, CHEAP),
            cover = "cover_11",
            ratingAvg = 4.2f,
            ratingCount = 73,
            reviews = listOf(
                review("عائلة الشناوي", "shinawy.family@example.com", 4f, 6, "المكان حلو بس يزحم بالليل، الأكل يستاهل.")
            )
        ),
        SeedPlace(
            name = "مطعم أبو شقرا",
            type = RESTAURANT,
            city = CAIRO,
            address = "شارع الأزهر، القاهرة",
            mapsUrl = "https://maps.google.com/?q=Abou+Shakra+Cairo",
            tags = listOf(FAMILY, CHEAP),
            cover = "cover_12",
            ratingAvg = 4.8f,
            ratingCount = 320,
            reviews = listOf(
                review("محمد عبد الله", "mohamed.abdullah@example.com", 5f, 1, "الفول والطعمية بتاعهم أسطورة."),
                review("كريم مصطفى", "karim.mostafa@example.com", 5f, 10, "أسعار قديمة وجودة ثابتة.")
            )
        ),
        SeedPlace(
            name = "كافيه سيلانترو",
            type = CAFE,
            city = CAIRO,
            address = "المعادي، القاهرة",
            mapsUrl = "https://maps.google.com/?q=Cilantro+Maadi+Cairo",
            tags = listOf(QUIET, STUDY),
            cover = "cover_4",
            ratingAvg = 4.6f,
            ratingCount = 142,
            reviews = listOf(
                review("نور عادل", "nour.adel@example.com", 5f, 2, "قهوة ممتازة وهدوء نسبي في المعادي."),
                review("أحمد سمير", "ahmed.samir@example.com", 4f, 11, "مناسب جدًا للشغل.")
            )
        ),
        SeedPlace(
            name = "مطعم زيتون",
            type = RESTAURANT,
            city = CAIRO,
            address = "الزمالك، القاهرة",
            mapsUrl = "https://maps.google.com/?q=Zitoun+Restaurant+Zamalek",
            tags = listOf(COUPLES, QUIET),
            cover = "cover_13",
            ratingAvg = 4.5f,
            ratingCount = 88,
            reviews = listOf(
                review("رنا مصطفى", "rana.mostafa@example.com", 5f, 4, "أكل شرقي راقي وجو هادي جدًا.")
            )
        ),
        SeedPlace(
            name = "كافيه جريك كامب",
            type = CAFE,
            city = CAIRO,
            address = "مدينة نصر، القاهرة",
            mapsUrl = "https://maps.google.com/?q=Greek+Camp+Cafe+Cairo",
            tags = listOf(QUIET, STUDY, COUPLES),
            cover = "cover_5",
            ratingAvg = 4.3f,
            ratingCount = 120,
            reviews = listOf(
                review("سارة أحمد", "sara.ahmed@example.com", 4f, 5, "ديكور حلو وقهوة كويسة، الأسعار أعلى شوية.")
            )
        ),
        SeedPlace(
            name = "مطعم بحري",
            type = RESTAURANT,
            city = ALEX,
            address = "الأنفوشي، الإسكندرية",
            mapsUrl = "https://maps.google.com/?q=Bahary+Restaurant+Alexandria",
            tags = listOf(NILE, FAMILY),
            cover = "cover_14",
            ratingAvg = 4.7f,
            ratingCount = 190,
            reviews = listOf(
                review("عمر خالد", "omar.khaled@example.com", 5f, 0, "سمك طازة وإطلالة على البحر متتوصفش."),
                review("عائلة الشناوي", "shinawy.family@example.com", 4f, 7, "الأسعار عالية شوية بس الجودة تستاهل.")
            )
        ),
        SeedPlace(
            name = "كافيه دي كافيه",
            type = CAFE,
            city = ALEX,
            address = "سيدي جابر، الإسكندرية",
            mapsUrl = "https://maps.google.com/?q=De+Cafe+Alexandria",
            tags = listOf(QUIET, COUPLES),
            cover = "cover_6",
            ratingAvg = 4.6f,
            ratingCount = 165,
            reviews = listOf(
                review("هبة مجدي", "heba.magdy@example.com", 5f, 3, "حلوياتهم تحفة والخدمة ممتازة.")
            )
        ),
        SeedPlace(
            name = "ستانلي بلازا كافيه",
            type = CAFE,
            city = ALEX,
            address = "كورنيش ستانلي، الإسكندرية",
            mapsUrl = "https://maps.google.com/?q=Stanley+Plaza+Cafe+Alexandria",
            tags = listOf(NILE, FAMILY),
            cover = "cover_7",
            ratingAvg = 4.2f,
            ratingCount = 98,
            reviews = listOf(
                review("أحمد سمير", "ahmed.samir@example.com", 4f, 9, "المنظر حلو بس الزحمة عالية في الصيف.")
            )
        ),
        SeedPlace(
            name = "مشويات الشرق",
            type = RESTAURANT,
            city = TANTA,
            address = "شارع البحر، طنطا",
            mapsUrl = "https://maps.google.com/?q=El+Sharq+Grill+Tanta",
            tags = listOf(FAMILY, CHEAP),
            cover = "cover_15",
            ratingAvg = 4.4f,
            ratingCount = 76,
            reviews = listOf(
                review("كريم مصطفى", "karim.mostafa@example.com", 4f, 6, "أحسن مشويات في طنطا بأسعار كويسة.")
            )
        ),
        SeedPlace(
            name = "كافيه لافندر",
            type = CAFE,
            city = TANTA,
            address = "شارع الجيش، طنطا",
            mapsUrl = "https://maps.google.com/?q=Lavender+Cafe+Tanta",
            tags = listOf(QUIET, STUDY),
            cover = "cover_8",
            ratingAvg = 4.1f,
            ratingCount = 54,
            reviews = listOf(
                review("نور عادل", "nour.adel@example.com", 4f, 13, "مكان هادي ومناسب للمذاكرة.")
            )
        ),
        SeedPlace(
            name = "مطعم الأسماك",
            type = RESTAURANT,
            city = DAMIETTA,
            address = "كورنيش دمياط",
            mapsUrl = "https://maps.google.com/?q=Damietta+Fish+Restaurant",
            tags = listOf(NILE, FAMILY),
            cover = "cover_16",
            ratingAvg = 4.5f,
            ratingCount = 112,
            reviews = listOf(
                review("محمد عبد الله", "mohamed.abdullah@example.com", 5f, 4, "سمك دمياط معروف ومحل يستاهل الزيارة.")
            )
        ),
        SeedPlace(
            name = "كافيه النيل",
            type = CAFE,
            city = ZAGAZIG,
            address = "شارع المحطة، الزقازيق",
            mapsUrl = "https://maps.google.com/?q=Nile+Cafe+Zagazig",
            tags = listOf(STUDY, CHEAP),
            cover = "cover_1",
            ratingAvg = 4.0f,
            ratingCount = 47,
            reviews = listOf(
                review("سارة أحمد", "sara.ahmed@example.com", 4f, 15, "بسيط وسعره مناسب للطلبة.")
            )
        )
        ,
        SeedPlace(
            name = "مطعم الشرقاوي",
            type = RESTAURANT,
            city = CAIRO,
            address = "شارع 9، المعادي",
            mapsUrl = "https://maps.google.com/?q=El+Sharkawy+Maadi",
            tags = listOf(FAMILY, CHEAP),
            cover = "cover_9",
            ratingAvg = 4.4f,
            ratingCount = 156,
            reviews = listOf(
                review("هالة فؤاد", "hala.fouad@example.com", 5f, 2, "أكل بيتي بطعم البيت وأسعار معقولة جدًا."),
                review("مصطفى كامل", "mostafa.kamel@example.com", 4f, 9, "المكان بسيط بس الأكل نضيف والخدمة سريعة.")
            )
        ),
        SeedPlace(
            name = "كافيه وسط البلد",
            type = CAFE,
            city = CAIRO,
            address = "شارع طلعت حرب، وسط البلد",
            mapsUrl = "https://maps.google.com/?q=Downtown+Cafe+Cairo",
            tags = listOf(STUDY, QUIET),
            cover = "cover_2",
            ratingAvg = 4.2f,
            ratingCount = 88,
            reviews = listOf(
                review("ياسمين طارق", "yasmin.tarek@example.com", 4f, 1, "قعدة هادية في وسط البلد، مناسب للمذاكرة."),
                review("أحمد فتحي", "ahmed.fathy@example.com", 4f, 6, "القهوة حلوة والمكان محترم بس الزحمة حواليه كتير.")
            )
        ),
        SeedPlace(
            name = "مطعم قصر الحلواني",
            type = RESTAURANT,
            city = ALEX,
            address = "شارع صفية زغلول، محرم بك",
            mapsUrl = "https://maps.google.com/?q=Kasr+El+Halwany+Alexandria",
            tags = listOf(FAMILY),
            cover = "cover_10",
            ratingAvg = 4.3f,
            ratingCount = 140,
            reviews = listOf(
                review("سلمى محمود", "salma.mahmoud@example.com", 4f, 3, "مكان عائلي واسع والأكل الشرقي عندهم ممتاز."),
                review("كريم عز", "karim.ezz@example.com", 5f, 11, "الحواوشي عندهم أحسن حاجة جربتها في إسكندرية.")
            )
        ),
        SeedPlace(
            name = "مطعم أبو قير للأسماك",
            type = RESTAURANT,
            city = ALEX,
            address = "كورنيش أبو قير، الإسكندرية",
            mapsUrl = "https://maps.google.com/?q=Abu+Qir+Fish+Alexandria",
            tags = listOf(NILE, FAMILY),
            cover = "cover_11",
            ratingAvg = 4.6f,
            ratingCount = 205,
            reviews = listOf(
                review("منة الله سامي", "menna.samy@example.com", 5f, 0, "سمك طازة والقعدة على البحر تحفة."),
                review("عمر الشريف", "omar.sherif@example.com", 4f, 5, "الأكل ممتاز بس الأسعار أعلى شوية من المتوقع.")
            )
        ),
        SeedPlace(
            name = "كافيه رشدي",
            type = CAFE,
            city = ALEX,
            address = "شارع رشدي، الإسكندرية",
            mapsUrl = "https://maps.google.com/?q=Rushdy+Cafe+Alexandria",
            tags = listOf(QUIET, COUPLES),
            cover = "cover_3",
            ratingAvg = 4.0f,
            ratingCount = 62,
            reviews = listOf(
                review("نادين هشام", "nadine.hesham@example.com", 4f, 4, "مكان هادي وجو قديم حلو."),
                review("زياد فهمي", "ziad.fahmy@example.com", 4f, 8, "الخدمة بطيئة شوية بس القهوة تستاهل.")
            )
        ),
        SeedPlace(
            name = "مطعم الباشا",
            type = RESTAURANT,
            city = TANTA,
            address = "شارع البحر، طنطا",
            mapsUrl = "https://maps.google.com/?q=El+Basha+Restaurant+Tanta",
            tags = listOf(FAMILY, CHEAP),
            cover = "cover_12",
            ratingAvg = 4.2f,
            ratingCount = 95,
            reviews = listOf(
                review("إيمان صبري", "eman.sabry@example.com", 4f, 2, "أحسن مكان للغدا العائلي في طنطا."),
                review("حسام الدين", "hossam.eldin@example.com", 4f, 7, "الأكل كتير والسعر مناسب.")
            )
        ),
        SeedPlace(
            name = "كشري التحرير",
            type = RESTAURANT,
            city = TANTA,
            address = "ميدان التحرير، طنطا",
            mapsUrl = "https://maps.google.com/?q=Koshary+El+Tahrir+Tanta",
            tags = listOf(CHEAP, STUDY),
            cover = "cover_13",
            ratingAvg = 4.5f,
            ratingCount = 210,
            reviews = listOf(
                review("مريم عاطف", "mariam.atef@example.com", 5f, 1, "طعم الكشري زي البيت وأرخص حاجة في المدينة."),
                review("طارق سعيد", "tarek.saeed@example.com", 4f, 6, "زحمة على الغدا بس يستاهل.")
            )
        ),
        SeedPlace(
            name = "كافيه الساعاتي",
            type = CAFE,
            city = TANTA,
            address = "شارع سعيد، طنطا",
            mapsUrl = "https://maps.google.com/?q=El+Saati+Cafe+Tanta",
            tags = listOf(STUDY),
            cover = "cover_4",
            ratingAvg = 3.9f,
            ratingCount = 48,
            reviews = listOf(
                review("بسنت علاء", "basant.alaa@example.com", 4f, 3, "واي فاي كويس وكهربا في كل ترابيزة."),
                review("محمود راضي", "mahmoud.rady@example.com", 4f, 10, "المكان صغير بس هادي للمذاكرة.")
            )
        ),
        SeedPlace(
            name = "كافيه جاردن",
            type = CAFE,
            city = TANTA,
            address = "شارع الجيش، طنطا",
            mapsUrl = "https://maps.google.com/?q=Garden+Cafe+Tanta",
            tags = listOf(COUPLES, QUIET),
            cover = "cover_5",
            ratingAvg = 4.1f,
            ratingCount = 70,
            reviews = listOf(
                review("داليا منير", "dalia.mounir@example.com", 4f, 2, "قعدة خارجية جميلة بالليل."),
                review("شريف عادل", "sherif.adel@example.com", 4f, 9, "المكان مرتب والأسعار متوسطة.")
            )
        ),
        SeedPlace(
            name = "مطعم الشاطر",
            type = RESTAURANT,
            city = DAMIETTA,
            address = "كورنيش دمياط",
            mapsUrl = "https://maps.google.com/?q=El+Shater+Restaurant+Damietta",
            tags = listOf(NILE, FAMILY),
            cover = "cover_14",
            ratingAvg = 4.4f,
            ratingCount = 118,
            reviews = listOf(
                review("أميرة جمال", "amira.gamal@example.com", 5f, 0, "أحلى سمك في دمياط والقعدة على النيل."),
                review("إسلام ناصر", "islam.nasser@example.com", 4f, 5, "الأكل ممتاز والخدمة سريعة.")
            )
        ),
        SeedPlace(
            name = "مطعم البيت الدمياطي",
            type = RESTAURANT,
            city = DAMIETTA,
            address = "شارع الجلاء، دمياط",
            mapsUrl = "https://maps.google.com/?q=El+Beit+El+Damiati",
            tags = listOf(FAMILY, CHEAP),
            cover = "cover_15",
            ratingAvg = 4.0f,
            ratingCount = 76,
            reviews = listOf(
                review("نهى عبد الرحمن", "noha.abdelrahman@example.com", 4f, 3, "أكل بيتي بسيط وسعره على قد الإيد."),
                review("أيمن رفعت", "ayman.refaat@example.com", 4f, 8, "مكان هادي للغدا مع العيلة.")
            )
        ),
        SeedPlace(
            name = "كافيه الميناء",
            type = CAFE,
            city = DAMIETTA,
            address = "الميناء، دمياط",
            mapsUrl = "https://maps.google.com/?q=Port+Cafe+Damietta",
            tags = listOf(NILE),
            cover = "cover_6",
            ratingAvg = 3.8f,
            ratingCount = 41,
            reviews = listOf(
                review("سارة نبيل", "sara.nabil@example.com", 4f, 4, "المنظر على الميناء حلو وقت الغروب."),
                review("محمد الشامي", "mohamed.elshamy@example.com", 4f, 12, "المكان بسيط والقهوة عادية.")
            )
        ),
        SeedPlace(
            name = "كافيه لافيستا",
            type = CAFE,
            city = DAMIETTA,
            address = "شارع فاطمة الزهراء، دمياط",
            mapsUrl = "https://maps.google.com/?q=La+Vista+Cafe+Damietta",
            tags = listOf(STUDY, QUIET),
            cover = "cover_7",
            ratingAvg = 4.2f,
            ratingCount = 57,
            reviews = listOf(
                review("فرح مصطفى", "farah.mostafa@example.com", 4f, 1, "أحسن مكان للمذاكرة في دمياط."),
                review("خالد عبد الله", "khaled.abdullah@example.com", 4f, 7, "هادي ونضيف والواي فاي سريع.")
            )
        ),
        SeedPlace(
            name = "مطعم الكبابجي",
            type = RESTAURANT,
            city = ZAGAZIG,
            address = "شارع أحمد عرابي، الزقازيق",
            mapsUrl = "https://maps.google.com/?q=El+Kebabgy+Zagazig",
            tags = listOf(FAMILY),
            cover = "cover_16",
            ratingAvg = 4.1f,
            ratingCount = 83,
            reviews = listOf(
                review("ولاء سمير", "walaa.samir@example.com", 4f, 2, "مشويات حلوة ومكان عائلي محترم."),
                review("أحمد جابر", "ahmed.gaber@example.com", 4f, 9, "الأسعار متوسطة والخدمة كويسة.")
            )
        ),
        SeedPlace(
            name = "مطعم المدينة",
            type = RESTAURANT,
            city = ZAGAZIG,
            address = "ميدان القومية، الزقازيق",
            mapsUrl = "https://maps.google.com/?q=El+Madina+Restaurant+Zagazig",
            tags = listOf(CHEAP),
            cover = "cover_9",
            ratingAvg = 3.9f,
            ratingCount = 64,
            reviews = listOf(
                review("رضوى إبراهيم", "radwa.ibrahim@example.com", 4f, 3, "أكل بسيط وسعر مناسب للطلبة."),
                review("مصطفى حسن", "mostafa.hassan@example.com", 4f, 10, "المكان قديم شوية بس الأكل طيب.")
            )
        ),
        SeedPlace(
            name = "كافيه الجامعة",
            type = CAFE,
            city = ZAGAZIG,
            address = "شارع الجامعة، الزقازيق",
            mapsUrl = "https://maps.google.com/?q=University+Cafe+Zagazig",
            tags = listOf(STUDY, CHEAP),
            cover = "cover_8",
            ratingAvg = 4.3f,
            ratingCount = 91,
            reviews = listOf(
                review("هند عمرو", "hend.amr@example.com", 5f, 0, "أقرب كافيه للجامعة والأسعار رخيصة."),
                review("يوسف ماهر", "yousef.maher@example.com", 4f, 5, "واي فاي سريع وقعدة مريحة للمذاكرة.")
            )
        ),
        SeedPlace(
            name = "كافيه الروضة",
            type = CAFE,
            city = ZAGAZIG,
            address = "شارع الروضة، الزقازيق",
            mapsUrl = "https://maps.google.com/?q=El+Rawda+Cafe+Zagazig",
            tags = listOf(QUIET),
            cover = "cover_1",
            ratingAvg = 4.0f,
            ratingCount = 52,
            reviews = listOf(
                review("آية شعبان", "aya.shaban@example.com", 4f, 4, "مكان هادي للقعدة مع الأصحاب."),
                review("عبد الرحمن علي", "abdelrahman.ali@example.com", 4f, 11, "القهوة حلوة والمكان نضيف.")
            )
        )
        ,
        SeedPlace(
            name = "مطعم الطيبات",
            type = RESTAURANT,
            city = MANSOURA,
            address = "شارع الجمهورية، المنصورة",
            mapsUrl = "https://maps.google.com/?q=El+Tayebat+Mansoura",
            tags = listOf(FAMILY, CHEAP),
            cover = "cover_10",
            ratingAvg = 4.3f,
            ratingCount = 87,
            reviews = listOf(
                review("سماح إبراهيم", "samah.ibrahim@example.com", 4f, 2, "أكل بيتي طيب وكميات كبيرة."),
                review("عمرو جمال", "amr.gamal@example.com", 4f, 6, "مكان بسيط بس الأكل نضيف.")
            )
        ),
        SeedPlace(
            name = "مطعم البيت الشامي",
            type = RESTAURANT,
            city = MANSOURA,
            address = "شارع قناة السويس، المنصورة",
            mapsUrl = "https://maps.google.com/?q=El+Beit+El+Shami+Mansoura",
            tags = listOf(COUPLES, FAMILY),
            cover = "cover_11",
            ratingAvg = 4.6f,
            ratingCount = 132,
            reviews = listOf(
                review("لينا سامي", "lina.samy@example.com", 5f, 1, "الشاورما عندهم أحلى حاجة في المنصورة."),
                review("أحمد ياسر", "ahmed.yasser@example.com", 4f, 8, "الأكل ممتاز بس المكان بيزحم بالليل.")
            )
        ),
        SeedPlace(
            name = "كافيه المكتبة",
            type = CAFE,
            city = MANSOURA,
            address = "شارع أحمد ماهر، المنصورة",
            mapsUrl = "https://maps.google.com/?q=El+Maktaba+Cafe+Mansoura",
            tags = listOf(STUDY, QUIET),
            cover = "cover_2",
            ratingAvg = 4.1f,
            ratingCount = 64,
            reviews = listOf(
                review("مصطفى عادل", "mostafa.adel@example.com", 4f, 3, "هادي ومريح للمذاكرة والقهوة حلوة."),
                review("ندى شريف", "nada.sherif@example.com", 4f, 9, "قعدة حلوة وسط البلد."))
        )

    )
}
