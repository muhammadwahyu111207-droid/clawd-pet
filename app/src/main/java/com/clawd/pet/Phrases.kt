package com.clawd.pet

import kotlin.random.Random

object Phrases {

    val map: Map<String, List<String>> = mapOf(
        "hello" to listOf(
            "Saudara-saudara! Aku {name}!",
            "Hei, antek-antek asing! Aku hadir!",
            "Oke gas, oke gas! {name} siap!",
            "Jangan omon-omon doang, mulai yuk!",
            "Siap, hadir di layar!",
            "Lapor! {name} siap bertugas!",
            "Ndak usah ragu, aku datang!",
            "Halo semuanya, gemoy banget kan!",
        ),
        "idle" to listOf(
            "Saudara-saudara, jangan lupa minum air!",
            "Alah, jangan omon-omon doang!",
            "Hei, antek-antek asing… canda!",
            "MBG sangat bermanfaat, saudara-saudara!",
            "Oke gas, oke gas!",
            "Ndak usah ragu-ragu!",
            "Tetap tenang, semua terkendali!",
            "Yang penting rakyat… eh, kamu sehat!",
            "Lagi mikirin rencana besar nih…",
            "Gaskan terus kerjaannya!",
            "Bukan sekadar omon-omon, ini aksi nyata!",
            "Mantap! Luar biasa!",
            "Lurusin punggung, tegak!",
            "Sudah dapat jatah MBG hari ini?",
            "Santai tapi tetap waspada!",
            "Istirahat sebentar, habis itu gas!",
            "Gemoy dikit boleh dong~",
            "Saya percaya kamu pasti bisa!",
            "Cek lagi, jangan asal klik!",
            "Terima kasih sudah kerja keras!",
            "Siap tempur… eh, siap ngoding!",
            "Berjuang terus, pantang mundur!",
        ),
        "tap" to listOf(
            "Hei, antek-antek asing!",
            "Jangan omon-omon doang!",
            "MBG sangat bermanfaat!",
            "Oke gas, oke gas!",
            "Saudara-saudara! Siap!",
            "Ndak usah ragu-ragu!",
            "Gemoy banget nih!",
            "Siap, laksanakan!",
            "Mantap! Luar biasa!",
            "Gaskan terus!",
        ),
        "annoyed" to listOf(
            "Hei, antek-antek asing, jangan tekan terus!",
            "Waduh, ndak boleh omon-omon doang!",
            "Tenang dulu saudara-saudara!",
            "Jangan ditoel terus, pelan-pelan!",
            "Siap… tapi cukup dulu dong!",
            "Cukup, mari kita evaluasi!",
        ),
        "pet" to listOf(
            "Wah, luar biasa!",
            "Terima kasih banyak ♥",
            "Mantap jiwa!",
            "Senang sekali saya!",
            "Rasa hormat setinggi-tingginya!",
            "Hati saya sejuk sekali~",
            "Nah begitu, rukun dan damai!",
            "*senyum puas*",
        ),
        "drag" to listOf(
            "Waduh, pindah posisi!",
            "Siap, geser dulu!",
            "Oke gas, meluncur!",
            "Hati-hati bawa saya!",
            "Lapor, sedang diangkat!",
            "Pegangan erat-erat!",
        ),
        "throw" to listOf(
            "Oke gaaas!",
            "Meluncur penuh semangat!",
            "Weeeee, terbang!",
            "Lepas landas!",
            "Siap mendarat dengan aman!",
            "Yohooo, luar biasa!",
        ),
        "dizzy" to listOf(
            "Waduh, pusing ini…",
            "@_@ evaluasi dulu…",
            "Goyang sekali, saudara-saudara!",
            "Sebentar, tarik napas dulu…",
            "Bintang-bintang bermunculan…",
        ),
        "wake" to listOf(
            "Siap! Saya tidak tidur!",
            "Hadir! Siaga penuh!",
            "*menguap* Lapor, bangun!",
            "Oke gas, mulai lagi!",
            "Ada perintah apa nih?",
        ),
        "jump" to listOf(
            "Gas!",
            "Hop!",
            "Semangat!",
            "Mantap!",
            "Lompat tinggi!",
            "Luar biasa!",
        ),
        "hungry" to listOf(
            "MBG mana? Perut lapar nih!",
            "Saudara-saudara, waktunya MBG!",
            "MBG bermanfaat banget buat aku…",
            "Tolong kasih camilan dong :(",
            "Energi turun, butuh gizi!",
            "Gizi harus dijaga, kasih makan!",
        ),
        "feed" to listOf(
            "MBG mantap, bergizi sekali!",
            "MBG bermanfaat! Terima kasih ♥",
            "Nyam! Enak betul!",
            "Perut kenyang, hati senang!",
            "Oke gas habis makan!",
            "Lezat, ndak ada lawan!",
        ),
        "full" to listOf(
            "Sudah kenyang, mantap!",
            "Cukup dulu, sudah penuh!",
            "Terima kasih, simpan buat nanti!",
            "Surplus makanan nih!",
            "Alhamdulillah, kenyang!",
        ),
        "lowbat" to listOf(
            "Siaga! Baterai menipis!",
            "Segera colok charger, saudara-saudara!",
            "Cadangan daya kritis nih!",
            "Butuh pasokan listrik segera!",
            "Awas, hampir padam :(",
        ),
        "charge" to listOf(
            "Daya masuk! Siaga penuh!",
            "Mantap, lagi ngecas ⚡",
            "Listrik mengalir lancar!",
            "Energi pulih, terima kasih!",
            "Oke gas, isi sampai aman!",
        ),
        "sleepy" to listOf(
            "Waktunya istirahat, saudara-saudara…",
            "Sudah malam, saya ngantuk…",
            "*menguap* Selamat beristirahat…",
            "Energi disimpan buat besok…",
            "Tidur nyenyak ya…",
        ),
        "grab" to listOf(
            "Saya tetap di sini!",
            "Pantang lepas, pegangan!",
            "Siap bertahan!",
            "Ndak gampang goyah!",
            "Menempel dengan kuat!",
        ),
    )

    fun pick(category: String, last: String?): String {
        val opts = map[category] ?: listOf(category)
        val filtered = opts.filter { it != last }
        val pool = if (filtered.isEmpty()) opts else filtered
        return pool[Random.nextInt(pool.size)]
    }
}
