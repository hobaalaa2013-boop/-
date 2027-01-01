package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mosque
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.WaterDrop
import com.example.model.CharityIdea
import com.example.model.DhikrPhrase
import com.example.model.DuaCategory
import com.example.model.DuaItem

object SadaqaContent {

    val duas: List<DuaItem> = listOf(
        DuaItem(
            id = "dua_deceased_personal",
            title = "دعاء خاص لعبدالوهاب عبدالهادي العيسوي",
            text = "اللَّهُمَّ اغْفِرْ لِعَبْدِكَ عَبْدِ الْوَهَّابِ عَبْدِ الْهَادِي الْعِيسَوِي وَارْحَمْهُ، وَعَافِهِ وَاعْفُ عَنْهُ، وَأَكْرِمْ نُزُلَهُ، وَوَسِّعْ مُدْخَلَهُ، وَاغْسِلْهُ بِالْمَاءِ وَالثَّلْجِ وَالْبَرَدِ، وَنَقِّهِ مِنَ الْخَطَايَا كَمَا نَقَّيْتَ الثَّوْبَ الأَبْيَضَ مِنَ الدَّنَسِ.",
            reference = "دعاء مأثور من صحيح مسلم",
            category = DuaCategory.DECEASED,
            targetCount = 3,
        ),
        DuaItem(
            id = "dua_deceased_grave",
            title = "اللهم آنِس وحشته ونوّر قبره",
            text = "اللَّهُمَّ أَنْزِلْهُ مَنَازِلَ الصِّدِّيقِينَ وَالشُّهَدَاءِ وَالصَّالِحِينَ وَحَسُنَ أُولَئِكَ رَفِيقًا. اللَّهُمَّ اجْعَلْ قَبْرَهُ رَوْضَةً مِنْ رِيَاضِ الْجَنَّةِ، وَلَا تَجْعَلْهُ حُفْرَةً مِنْ حُفَرِ النَّارِ، وَافْسَحْ لَهُ فِي قَبْرِهِ مَدَّ بَصَرِهِ.",
            reference = "دعاء بالرحمة والمغفرة",
            category = DuaCategory.DECEASED,
            targetCount = 3,
        ),
        DuaItem(
            id = "dua_deceased_family",
            title = "اللهم اربط على قلوب أهله",
            text = "اللَّهُمَّ أَبْدِلْهُ دَارًا خَيْرًا مِنْ دَارِهِ، وَأَهْلًا خَيْرًا مِنْ أَهْلِهِ، وَأَدْخِلْهُ الْجَنَّةَ، وَأَعِذْهُ مِنْ عَذَابِ الْقَبْرِ وَمِنْ عَذَابِ النَّارِ. اللَّهُمَّ ارْبِطْ عَلَى قُلُوبِ أَهْلِهِ وَأَحِبَّائِهِ بِالصَّبْرِ وَالسُّلْوَانِ.",
            reference = "صحيح مسلم",
            category = DuaCategory.DECEASED,
            targetCount = 1,
        ),
        DuaItem(
            id = "dua_all_muslims",
            title = "دعاء لجميع أموات المسلمين",
            text = "اللَّهُمَّ اغْفِرْ لِحَيِّنَا وَمَيِّتِنَا، وَشَاهِدِنَا وَغَائِبِنَا، وَصَغِيرِنَا وَكَبِيرِنَا، وَذَكَرِنَا وَأُنْثَانَا. اللَّهُمَّ مَنْ أَحْيَيْتَهُ مِنَّا فَأَحْيِهِ عَلَى الإِسْلَامِ، وَمَنْ تَوَفَّيْتَهُ مِنَّا فَتَوَفَّهُ عَلَى الإِيمَانِ.",
            reference = "سنن الترمذي وأبو داود",
            category = DuaCategory.DECEASED,
            targetCount = 1,
        ),
        DuaItem(
            id = "dua_quran_rabbana",
            title = "رَبَّنَا اغْفِرْ لَنَا وَلِإِخْوَانِنَا",
            text = "رَبَّنَا اغْفِرْ لَنَا وَلِإِخْوَانِنَا الَّذِينَ سَبَقُونَا بِالْإِيمَانِ وَلَا تَجْعَلْ فِي قُلُوبِنَا غِلًّا لِلَّذِينَ آمَنُوا رَبَّنَا إِنَّكَ رَءُوفٌ رَحِيمٌ.",
            reference = "سورة الحشر — الآية 10",
            category = DuaCategory.REMEMBRANCE,
            targetCount = 3,
        ),
        DuaItem(
            id = "dua_subhanallah_wabihamdih",
            title = "كلمتان خفيفتان على اللسان",
            text = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، سُبْحَانَ اللَّهِ الْعَظِيمِ.",
            reference = "متفق عليه",
            category = DuaCategory.REMEMBRANCE,
            targetCount = 10,
        ),
        DuaItem(
            id = "dua_baqiyat",
            title = "الباقيات الصالحات",
            text = "سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَلَا إِلَهَ إِلَّا اللَّهُ، وَاللَّهُ أَكْبَرُ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ الْعَلِيِّ الْعَظِيمِ.",
            reference = "من أحب الكلام إلى الله",
            category = DuaCategory.REMEMBRANCE,
            targetCount = 7,
        ),
        DuaItem(
            id = "dua_sayyid_istighfar",
            title = "سيد الاستغفار",
            text = "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ.",
            reference = "صحيح البخاري",
            category = DuaCategory.ISTIGHFAR,
            targetCount = 1,
        ),
        DuaItem(
            id = "dua_istighfar_general",
            title = "أستغفر الله العظيم وأتوب إليه",
            text = "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ الَّذِي لَا إِلَهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ وَأَتُوبُ إِلَيْهِ، وَلِوَالِدَيَّ وَلِعَبْدِ الْوَهَّابِ الْعِيسَوِي وَلِجَمِيعِ الْمُسْلِمِينَ.",
            reference = "استغفار وتوبة",
            category = DuaCategory.ISTIGHFAR,
            targetCount = 10,
        ),
        DuaItem(
            id = "dua_salawat",
            title = "الصلاة على النبي ﷺ",
            text = "اللَّهُمَّ صَلِّ وَسَلِّمْ وَبَارِكْ عَلَى نَبِيِّنَا مُحَمَّدٍ وَعَلَى آلِهِ وَصَحْبِهِ أَجْمَعِينَ.",
            reference = "من صلى عليّ صلاة صلى الله عليه بها عشراً",
            category = DuaCategory.ISTIGHFAR,
            targetCount = 10,
        ),
    )

    val dhikrPhrases: List<DhikrPhrase> = listOf(
        DhikrPhrase(
            id = "subhanallah",
            arabic = "سُبْحَانَ اللَّهِ",
            virtue = "تنزيه الله تعالى عمّا لا يليق به",
        ),
        DhikrPhrase(
            id = "alhamdulillah",
            arabic = "الْحَمْدُ لِلَّهِ",
            virtue = "الحمد لله تملأ الميزان",
        ),
        DhikrPhrase(
            id = "allahuakbar",
            arabic = "اللَّهُ أَكْبَرُ",
            virtue = "تعظيم الله جل جلاله",
        ),
        DhikrPhrase(
            id = "lailahaillallah",
            arabic = "لَا إِلَهَ إِلَّا اللَّهُ",
            virtue = "أفضل الذكر لا إله إلا الله",
        ),
        DhikrPhrase(
            id = "astaghfirullah",
            arabic = "أَسْتَغْفِرُ اللَّهَ",
            virtue = "باب للمغفرة وتفريج الهموم",
        ),
        DhikrPhrase(
            id = "subhanallah_wabihamdih",
            arabic = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
            virtue = "حُطّت خطاياه وإن كانت مثل زبد البحر",
        ),
        DhikrPhrase(
            id = "salawat",
            arabic = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ",
            virtue = "صلى الله عليه بها عشراً",
        ),
    )

    val charityIdeas: List<CharityIdea> = listOf(
        CharityIdea(
            id = "water",
            title = "سقيا الماء",
            category = "صدقة جارية",
            description = "المساهمة في توفير براد مياه، أو بئر، أو توزيع عبوات ماء باردة في الأماكن الحارة والمستشفيات عبر جهات موثوقة.",
            icon = Icons.Rounded.WaterDrop,
        ),
        CharityIdea(
            id = "mushaf",
            title = "وقف أو توزيع المصاحف",
            category = "صدقة جارية",
            description = "إهداء مصحف شريف إلى مسجد أو دار لتحفيظ القرآن الكريم؛ فكل حرف يُقرأ يكون في ميزان الحسنات بإذن الله.",
            icon = Icons.Rounded.MenuBook,
        ),
        CharityIdea(
            id = "teaching_quran",
            title = "المساعدة في تعليم القرآن والعلم النافع",
            category = "علم ينتفع به",
            description = "دعم حلقات التحفيظ أو مشاركة محتوى ديني وتعليمي موثوق ينفع الناس في دينهم ودنياهم.",
            icon = Icons.Rounded.School,
        ),
        CharityIdea(
            id = "trees",
            title = "غرس شجرة مثمرة أو ظليلة",
            category = "صدقة جارية",
            description = "ما من مسلم يغرس غرساً فيأكل منه طير أو إنسان أو بهيمة إلا كان له به صدقة مستمرة.",
            icon = Icons.Rounded.Park,
        ),
        CharityIdea(
            id = "mosque_care",
            title = "خدمة وتجهيز المساجد",
            category = "صدقة جارية",
            description = "المساهمة في إعمار المساجد أو صيانتها أو توفير السجاد والمصاحف ومستلزمات النظافة من خلال الأوقاف المعتمدة.",
            icon = Icons.Rounded.Mosque,
        ),
        CharityIdea(
            id = "feed_poor",
            title = "إطعام الطعام",
            category = "خير عاجل",
            description = "تجهيز وجبات ساخنة للمحتاجين أو إفطار صائم بنية أن يكتب الله أجرها للمتوفى.",
            icon = Icons.Rounded.Restaurant,
        ),
        CharityIdea(
            id = "orphan_care",
            title = "رعاية الأيتام وذوي الحاجة",
            category = "تكافل اجتماعي",
            description = "كفالة يتيم أو تفريج كربة أسرة متعففة عبر الجمعيات الرسمية المرخصة والشفافة.",
            icon = Icons.Rounded.Groups,
        ),
        CharityIdea(
            id = "share_dua",
            title = "نشر الدعاء والتذكير",
            category = "يسير ومبارك",
            description = "مشاركة هذا التطبيق أو إرسال دعاء قصير للأهل والأصدقاء ليُكثروا من الدعاء لعبدالوهاب العيسوي.",
            icon = Icons.Rounded.Favorite,
        ),
        CharityIdea(
            id = "knowledge_book",
            title = "إهداء كتب نافعة أو أذكار مطبوعة",
            category = "علم ينتفع به",
            description = "توزيع كتيبات أذكار الصباح والمساء أو كتب علم نافع موثوقة في أماكن الانتظار والمكتبات العامة.",
            icon = Icons.Rounded.AutoStories,
        ),
        CharityIdea(
            id = "secret_charity",
            title = "صدقة السر اليومية",
            category = "أجر عظيم",
            description = "تخصيص مبلغ يسير يومياً أو أسبوعياً يُتصدق به خفية لوجه الله تعالى بنية الرحمة والمغفرة.",
            icon = Icons.Rounded.Lightbulb,
        ),
    )
}
