import java.util.Scanner

data class HotWheelsData(val sku: String, var namaModel: String, var seri: String)

class HotWheels(val data: HotWheelsData) {
    var kondisiKemasan: Int = 10
        get() {
            return field
        }
        set(value) {
            field = when {
                value < 1 -> 1
                value > 10 -> 10
                else -> value
            }
        }
}

val databaseHotWheels = ArrayList<HotWheels>()

fun main() {
    val scanner = Scanner(System.`in`)
    var isRunning = true

    while (isRunning) {
        println("\n=== INVENTARIS KOLEKSI HOT WHEELS ===")
        println("1. Tambah Data Hot Wheels")
        println("2. List Semua Koleksi")
        println("3. Edit Data Hot Wheels")
        println("4. Hapus Data Hot Wheels")
        println("5. Show Data")
        println("0. Keluar")
        print("Pilih menu: ")

        val inputMenu: String? = readLine()

        when (inputMenu?.trim()) {
            "1" -> tambahData(scanner)
            "2" -> listData()
            "3" -> editData(scanner)
            "4" -> hapusData(scanner)
            "5" -> showData(scanner)
            "0" -> {
                println("Program selesai.")
                isRunning = false
            }
            else -> println("Pilihan tidak valid, silakan coba lagi.")
        }
    }
}

fun tambahData(scanner: Scanner) {
    println("\n-- Tambah Koleksi Hot Wheels --")
    print("Masukkan Kode SKU (Key) : ")
    val sku: String = readLine()?.trim() ?: ""

    print("Masukkan Nama Model   : ")
    val nama: String = readLine()?.trim() ?: ""

    print("Masukkan Nama Seri    : ")
    val seri: String = readLine()?.trim() ?: ""

    print("Kondisi Kemasan (1-10): ")
    val kondisiInput: Int = readLine()?.toIntOrNull() ?: 10

    if (sku.isNotEmpty() && nama.isNotEmpty()) {
        val dataBaru = HotWheelsData(sku, nama, seri)
        val mobilBaru = HotWheels(dataBaru)
        mobilBaru.kondisiKemasan = kondisiInput

        databaseHotWheels.add(mobilBaru)
        println("Berhasil! [$nama] ditambahkan ke garasi.")
    } else {
        println("Gagal! Kode SKU dan Nama Model tidak boleh kosong.")
    }
}

fun listData() {
    println("\n-- List Koleksi Hot Wheels --")
    if (databaseHotWheels.isEmpty()) {
        println("Garasi kosong.")
        return
    }

    val readOnlyList: List<HotWheels> = databaseHotWheels.toList()

    for ((index, mobil) in readOnlyList.withIndex()) {
        println("${index + 1}. SKU: ${mobil.data.sku} | Model: ${mobil.data.namaModel} | Seri: ${mobil.data.seri} | Kondisi: ${mobil.kondisiKemasan}/10")
    }
}

fun editData(scanner: Scanner) {
    println("\n-- Edit Data Koleksi --")
    print("Masukkan SKU yang ingin diedit: ")
    val skuEdit: String = readLine()?.trim() ?: ""

    val mobilTarget: HotWheels? = databaseHotWheels.find { it.data.sku == skuEdit }

    if (mobilTarget != null) {
        print("Masukkan Nama Model Baru (Kosongkan jika tidak ubah): ")
        val namaBaru = readLine()?.trim() ?: ""
        if (namaBaru.isNotEmpty()) {
            mobilTarget.data.namaModel = namaBaru
        }

        print("Masukkan Seri Baru (Kosongkan jika tidak ubah): ")
        val seriBaru = readLine()?.trim() ?: ""
        if (seriBaru.isNotEmpty()) {
            mobilTarget.data.seri = seriBaru
        }

        print("Masukkan Kondisi Baru 1-10 (-1 jika tidak ubah): ")
        val kondisiBaru = readLine()?.toIntOrNull() ?: -1
        if (kondisiBaru != -1) {
            mobilTarget.kondisiKemasan = kondisiBaru
        }
        println("Data koleksi berhasil diperbarui!")
    } else {
        println("Gagal! Mobil dengan SKU $skuEdit tidak ditemukan.")
    }
}

fun hapusData(scanner: Scanner) {
    println("\n-- Hapus Data Koleksi --")
    print("Masukkan SKU yang ingin dihapus: ")
    val skuHapus: String = readLine()?.trim() ?: ""

    val isRemoved = databaseHotWheels.removeIf { it.data.sku == skuHapus }

    if (isRemoved) {
        println("Mobil dengan SKU $skuHapus berhasil dikeluarkan dari garasi.")
    } else {
        println("Gagal! Mobil tidak ditemukan.")
    }
}

fun showData(scanner: Scanner) {
    println("\n-- Show Data (Key & Value) --")
    print("Masukkan SKU (sebagai Key) untuk dicari: ")
    val skuCari: String = readLine()?.trim() ?: ""

    val mobilTarget: HotWheels? = databaseHotWheels.find { it.data.sku == skuCari }

    if (mobilTarget != null) {
        println("Koleksi Ditemukan!")
        println("[KEY]   SKU     : ${mobilTarget.data.sku}")
        println("[VALUE] Model   : ${mobilTarget.data.namaModel}")
        println("[VALUE] Seri    : ${mobilTarget.data.seri}")
        println("[VALUE] Kondisi : ${mobilTarget.kondisiKemasan}/10")
    } else {
        println("Gagal! Tidak ada value untuk Key (SKU): $skuCari")
    }
}