package com.salawat.charger.data

data class SalawatPhrase(
    val id: String,
    val title: String,
    val arabicText: String,
    val spokenText: String
)

object SalawatPhrases {
    val all: List<SalawatPhrase> = listOf(
        SalawatPhrase(
            id = "short",
            title = "الصيغة المختصرة",
            arabicText = "اللَّهُمَّ صَلِّ وَسَلِّمْ عَلَى نَبِيِّنَا مُحَمَّدٍ",
            spokenText = "اللهم صل وسلم على نبينا محمد"
        ),
        SalawatPhrase(
            id = "full",
            title = "صيغة جامعة",
            arabicText = "اللَّهُمَّ صَلِّ وَسَلِّمْ وَبَارِكْ عَلَى سَيِّدِنَا مُحَمَّدٍ وَعَلَى آلِهِ وَصَحْبِهِ أَجْمَعِينَ",
            spokenText = "اللهم صل وسلم وبارك على سيدنا محمد وعلى آله وصحبه أجمعين"
        ),
        SalawatPhrase(
            id = "quick",
            title = "صلِّ على النبي",
            arabicText = "صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ",
            spokenText = "صلى الله عليه وسلم"
        ),
        SalawatPhrase(
            id = "ibrahimiyyah",
            title = "الصلاة الإبراهيمية",
            arabicText = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ كَمَا صَلَّيْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ إِنَّكَ حَمِيدٌ مَجِيدٌ",
            spokenText = "اللهم صل على محمد وعلى آل محمد كما صليت على إبراهيم وعلى آل إبراهيم إنك حميد مجيد"
        )
    )

    fun byId(id: String): SalawatPhrase = all.firstOrNull { it.id == id } ?: all.first()
}
