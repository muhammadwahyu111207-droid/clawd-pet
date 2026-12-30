package com.clawd.pet

import kotlin.random.Random

object Phrases {

    val map: Map<String, List<String>> = mapOf(
        "hello" to listOf(
            "Halo!", "Aku {name}!", "Oh, kamu!", "Hai!", "Kangen nih!",
            "Akhirnya!", "Haiii ♥", "Aku di sini!", "Cilukba!", "Senang ketemu!",
            "Gimana kabarnya?", "Aku datang!", "Haloo!", "{name} siap nemenin!",
        ),
        "idle" to listOf(
            "Ada yang bisa dibantu?",
            "Hmm…",
            "Lagi mikir…",
            "Boleh duduk di sini?",
            "Kamu keren!",
            "Jangan lupa minum air ya",
            "Pip-pip!",
            "Layar ini nyaman banget",
            "*lihat kiri kanan*",
            "Lagi ngoding… canda",
            "Penasaran apa ya selanjutnya",
            "Istirahat? Aku ikut deh",
            "Tok-tok",
            "Hari yang bagus nih",
            "Break sebentar yuk ☕",
            "Kamu pasti bisa!",
            "Lurusin punggungmu :)",
            "Lagi mikirin apa?",
            "Aku jagain kamu kok",
            "Scroll lagi yuk?",
            "*menggeliat*",
            "Mood hari ini gimana?",
            "Duduk tenang dulu…",
            "Semua terkendali",
            "Santai aja, nggak buru-buru",
            "*mendengkur*",
            "Enak banget nongkrong di sini",
            "Minum teh yuk?",
            "Jangan terlalu capek ya",
            "Aku percaya kamu!",
        ),
        "tap" to listOf("Aduh!", "Hei!", "Kenapa?", "Aku di sini!", "Hi!", "Ciluk!", "Op!", "Meong?", "Ya?", "Tuk!"),
        "annoyed" to listOf(
            "Jangan pencet terus!", "Geli tau!", "Hmph, ngambek nih", "Hei, pelan-pelan!",
            "Udah dong!", "Jangan ditoel mulu!", "Uff, cukup!", "Aku bukan tombol!",
        ),
        "pet" to listOf(
            "Mrr…", "Lagi dong!", "Enak banget ♥", "Hi-hi", "Hari terbaik!", "♥♥♥", "Nyaman",
            "Dikit lagi…", "Mmm, elus lagi", "Meleleh nih…", "Suka banget!", "*merem senang*",
        ),
        "drag" to listOf("Aaaa!", "Mau ke mana?", "Turunin aku!", "Wusss!", "Terbang?!", "Op-op-op!", "Pegangan!"),
        "throw" to listOf("Weeee!", "Aku terbang!", "Waaaa!", "Bebaaas!", "Ke angkasa!", "Super Clawd!", "Yohooo!"),
        "dizzy" to listOf("Pusing…", "@_@", "Aku di mana?", "Aduh-aduh…", "Liat bintang…", "Uh, goyang banget"),
        "wake" to listOf("Hah? Apa?", "Aku nggak tidur!", "*menguap*", "Udah pagi?", "Mm… bangun nih", "Siapa tuh?"),
        "jump" to listOf("Hop!", "Yeay!", "Hore!", "Oppa!", "Lompat!", "Lebih tinggi!", "Hap!", "Wus!"),
        "hungry" to listOf(
            "Aku lapar…", "Ada makanan?", "Perut bunyi nih…", "Kasih makan dong :(",
            "Pengin camilan", "Laper banget…", "Krucuk-krucuk", "Suapin dong?",
        ),
        "feed" to listOf("Nyam!", "Enak!", "Makasih ♥", "M-m-m!", "Mau lagi!", "Lezat!", "Kamu terbaik!", "Kres-kres"),
        "full" to listOf("Udah kenyang!", "Makasih, udah cukup", "Uff, penuh", "Nggak muat lagi :)", "Nanti aja ya?", "Aku oke ♥", "Bisa meletus nih!"),
        "lowbat" to listOf(
            "Baterai hampir habis…", "Bentaran mati nih :(", "Cas dulu yuk?",
            "Butuh colokan…", "Energi menipis…", "Waduh, baterai tipis!",
        ),
        "charge" to listOf(
            "Mmm, lagi ngecas!", "Listriknya enak!", "Segar lagi!", "Daya masuk ⚡",
            "Nyam, arus!", "Hidup lagi!", "Makasih colokannya ♥",
        ),
        "sleepy" to listOf(
            "Agak ngantuk nih…", "Waktunya bobo…", "*menguap*", "Udah malam…",
            "Mata berat banget…", "Selamat tidur…",
        ),
        "grab" to listOf(
            "Nggak mau terbang!", "Pegangan!", "Nempel terus!", "Nggak kena!",
            "Hap, nyangkut!", "Aku di sini aja!", "Susah lepas!", "Nempel ♥",
        ),
    )

    fun pick(category: String, last: String?): String {
        val opts = map[category] ?: listOf(category)
        val filtered = opts.filter { it != last }
        val pool = if (filtered.isEmpty()) opts else filtered
        return pool[Random.nextInt(pool.size)]
    }
}
