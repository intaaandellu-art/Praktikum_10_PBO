/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_5;

import java.util.ArrayList;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        tampilkanHeader();
        
        // ArrayList untuk menyimpan semua produk
        ArrayList<Produk3> daftarProduk = new ArrayList<>();
        
        boolean running = true;
        while (running) {
            tampilkanMenu();
            System.out.print("Pilih menu (1-6): ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (pilihan) {
                case 1:
                    buatKomik(scanner, daftarProduk);
                    break;
                case 2:
                    buatGame(scanner, daftarProduk);
                    break;
                case 3:
                    tampilkanSemuaProduk(daftarProduk);
                    break;
                case 4:
                    demoSoal5();
                    break;
                case 5:
                    demoSoal6();
                    break;
                case 6:
                    running = false;
                    System.out.println("\n Terima kasih telah menggunakan program!");
                    break;
                default:
                    System.out.println(" Pilihan tidak valid!");
            }
            
            System.out.println();
        }
        
        scanner.close();
    }
    
    private static void tampilkanHeader() {
        System.out.println("=".repeat(60));
        System.out.println("       PROGRAM INHERITANCE PRODUK, KOMIK, DAN GAMES");
        System.out.println("=".repeat(60));
        System.out.println();
    }
    
    private static void tampilkanMenu() {
        System.out.println(" MENU UTAMA:");
        System.out.println("1. Buat Komik Baru");
        System.out.println("2. Buat Game Baru");
        System.out.println("3. Tampilkan Semua Produk");
        System.out.println("4. Demo Soal No. 5");
        System.out.println("5. Demo Soal No. 6");
        System.out.println("6. Keluar");
    }
    
    private static void buatKomik(Scanner scanner, ArrayList<Produk3> daftarProduk) {
        System.out.println("\n BUAT KOMIK BARU");
        System.out.println("-".repeat(30));
        
        System.out.print("Masukkan judul komik: ");
        String judul = scanner.nextLine();
        
        System.out.print("Masukkan penulis komik: ");
        String penulis = scanner.nextLine();
        
        System.out.print("Masukkan jumlah halaman (0 jika tidak tahu): ");
        int halaman = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Komik3 komik;
        if (halaman > 0) {
            komik = new Komik3(judul, penulis, halaman);
        } else {
            komik = new Komik3(judul, penulis);
        }
        
        daftarProduk.add(komik);
        System.out.println("\n Komik berhasil dibuat!");
        System.out.println("\n Informasi Komik:");
        System.out.println(komik.getInfoProduk());
    }
    
    private static void buatGame(Scanner scanner, ArrayList<Produk3> daftarProduk) {
        System.out.println("\n BUAT GAME BARU");
        System.out.println("-".repeat(30));
        
        System.out.print("Masukkan judul game: ");
        String judul = scanner.nextLine();
        
        System.out.print("Masukkan developer/publisher: ");
        String penulis = scanner.nextLine();
        
        System.out.print("Masukkan perkiraan waktu main (jam, 0 jika tidak tahu): ");
        int waktu = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Games3 game;
        if (waktu > 0) {
            game = new Games3(judul, penulis, waktu);
        } else {
            game = new Games3(judul, penulis);
        }
        
        daftarProduk.add(game);
        System.out.println("\n Game berhasil dibuat!");
        System.out.println("\n Informasi Game:");
        System.out.println(game.getInfoProduk());
    }
    
    private static void tampilkanSemuaProduk(ArrayList<Produk3> daftarProduk) {
        System.out.println("\n DAFTAR SEMUA PRODUK");
        System.out.println("=".repeat(40));
        
        if (daftarProduk.isEmpty()) {
            System.out.println(" Belum ada produk yang dibuat.");
            return;
        }
        
        for (int i = 0; i < daftarProduk.size(); i++) {
            Produk3 produk = daftarProduk.get(i);
            System.out.println("\n[" + (i + 1) + "] " + 
                (produk instanceof Komik3 ? " KOMIK" : "GAME"));
            System.out.println("-".repeat(30));
            System.out.println(produk.getInfoProduk());
        }
    }
    
    // =========== SOAL NO. 5 ===========
    private static void demoSoal5() {
        System.out.println("\n SOAL NO. 5:");
        System.out.println("Membuat kelas Komik dan Games yang mewarisi Produk");
        System.out.println("dan memiliki method getInfoProduk()");
        System.out.println("=".repeat(50));
        
        // Membuat objek Komik (constructor hanya judul dan penulis)
        System.out.println("\n1. MEMBUAT OBJEK KOMIK:");
        Komik3 komik1 = new Komik3("One Piece", "Eiichiro Oda");
        System.out.println("Komik komik1 = new Komik(\"One Piece\", \"Eiichiro Oda\");");
        
        System.out.println("\n2. MEMANGGIL METHOD getInfoProduk():");
        System.out.println("komik1.getInfoProduk()");
        System.out.println("Output:");
        System.out.println(komik1.getInfoProduk());
        
        // Membuat objek Games
        System.out.println("\n3. MEMBUAT OBJEK GAMES:");
        Games3 game1 = new Games3("The Legend of Zelda", "Nintendo");
        System.out.println("Games game1 = new Games(\"The Legend of Zelda\", \"Nintendo\");");
        
        System.out.println("\n4. MEMANGGIL METHOD getInfoProduk():");
        System.out.println("game1.getInfoProduk()");
        System.out.println("Output:");
        System.out.println(game1.getInfoProduk());
        
        // Demonstrasi polymorphism
        System.out.println("\n5. POLIMORFISME:");
        System.out.println("Produk produk1 = new Komik(\"Naruto\", \"Masashi Kishimoto\");");
        System.out.println("Produk produk2 = new Games(\"Minecraft\", \"Mojang\");");
        
        Produk3 produk1 = new Komik3("Naruto", "Masashi Kishimoto");
        Produk3 produk2 = new Games3("Minecraft", "Mojang");
        
        System.out.println("\nproduk1.getInfoProduk():");
        System.out.println(produk1.getInfoProduk());
        
        System.out.println("\nproduk2.getInfoProduk():");
        System.out.println(produk2.getInfoProduk());
    }
    
    // =========== SOAL NO. 6 ===========
    private static void demoSoal6() {
        System.out.println("\n SOAL NO. 6:");
        System.out.println("Menambahkan property khusus dan constructor");
        System.out.println("=".repeat(50));
        
        // Membuat objek Komik dengan jumlah halaman
        System.out.println("\n1. KOMIK DENGAN JUMLAH HALAMAN:");
        Komik3 komik2 = new Komik3("Attack on Titan", "Hajime Isayama", 180);
        System.out.println("Komik komik2 = new Komik(\"Attack on Titan\", \"Hajime Isayama\", 180);");
        
        System.out.println("\nkomik2.getInfoProduk():");
        System.out.println(komik2.getInfoProduk());
        
        System.out.println("\nMethod khusus Komik:");
        System.out.println("komik2.getPerkiraanWaktuBaca(): " + 
                          komik2.getPerkiraanWaktuBaca() + " menit");
        System.out.println("komik2.getSinopsisSingkat(): " + komik2.getSinopsisSingkat());
        
        // Membuat objek Games dengan waktu main
        System.out.println("\n2. GAMES DENGAN WAKTU MAIN:");
        Games3 game2 = new Games3("The Witcher 3", "CD Projekt Red", 50);
        System.out.println("Games game2 = new Games(\"The Witcher 3\", \"CD Projekt Red\", 50);");
        
        System.out.println("\ngame2.getInfoProduk():");
        System.out.println(game2.getInfoProduk());
        
        System.out.println("\nMethod khusus Games:");
        System.out.println("game2.getWaktuMainMenit(): " + game2.getWaktuMainMenit() + " menit");
        System.out.println("game2.isGamePanjang(): " + game2.isGamePanjang());
        System.out.println("game2.getRatingWaktu(): " + game2.getRatingWaktu());
        
        // Demonstrasi menggunakan setter
        System.out.println("\n3. MENGGUNAKAN SETTER:");
        Games3 game3 = new Games3("Stardew Valley", "ConcernedApe", 0);
        System.out.println("Games game3 = new Games(\"Stardew Valley\", \"ConcernedApe\", 0);");
        System.out.println("\nSebelum diubah:");
        System.out.println(game3.getInfoProduk());
        
        game3.setWaktuMain(15);
        System.out.println("\ngame3.setWaktuMain(15);");
        System.out.println("\nSetelah diubah:");
        System.out.println(game3.getInfoProduk());
        
        // Array of produk
        System.out.println("\n4. ARRAY OF PRODUK:");
        Produk3[] produkArray = {
            new Komik3("Dragon Ball", "Akira Toriyama", 192),
            new Games3("God of War", "Santa Monica Studio", 25),
            new Komik3("Demon Slayer", "Koyoharu Gotouge", 205),
            new Games3("Portal 2", "Valve", 8)
        };
        
        System.out.println("\nMenampilkan semua produk dalam array:");
        for (int i = 0; i < produkArray.length; i++) {
            System.out.println("\nProduk " + (i + 1) + ":");
            System.out.println(produkArray[i].getInfoProduk());
        }
    }
    
    private static void demoMethodOverride() {
        System.out.println("\n DEMO METHOD OVERRIDE getAllProperties():");
        System.out.println("Menampilkan semua property dari superclass dan subclass");
        System.out.println("=".repeat(60));

        // Membuat objek Komik
        System.out.println("\n1. KOMIK - MENAMPILKAN SEMUA PROPERTY:");
        Komik3 komikDemo = new Komik3("One Piece", "Eiichiro Oda", 200);
        System.out.println("Komik komikDemo = new Komik(\"One Piece\", \"Eiichiro Oda\", 200);");

        System.out.println("\nkomikDemo.getAllProperties():");
        System.out.println("Output:");
        System.out.println(komikDemo.getAllProperties());

        // Membuat objek Games
        System.out.println("\n\n2. GAMES - MENAMPILKAN SEMUA PROPERTY:");
        Games3 gameDemo = new Games3("The Witcher 3", "CD Projekt Red", 50);
        System.out.println("Games gameDemo = new Games(\"The Witcher 3\", \"CD Projekt Red\", 50);");

        System.out.println("\ngameDemo.getAllProperties():");
        System.out.println("Output:");
        System.out.println(gameDemo.getAllProperties());

        // Demonstrasi polymorphism dengan method override
        System.out.println("\n\n3. POLIMORFISME DENGAN METHOD OVERRIDE:");
        System.out.println("Produk produk1 = new Komik(\"Naruto\", \"Masashi Kishimoto\", 180);");
        System.out.println("Produk produk2 = new Games(\"Minecraft\", \"Mojang\", 100);");

        Produk3 produk1 = new Komik3("Naruto", "Masashi Kishimoto", 180);
        Produk3 produk2 = new Games3("Minecraft", "Mojang", 100);

        System.out.println("\nproduk1.getAllProperties():");
        System.out.println(produk1.getAllProperties());

        System.out.println("\nproduk2.getAllProperties():");
        System.out.println(produk2.getAllProperties());
    }  
    
    // =========== DEMO HAK AKSES PRIVATE ===========
    private static void demoHakAksesPrivate() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("\n DEMO HAK AKSES PRIVATE PADA SUPERCLASS: ");
        System.out.println("Property judul dan penulis di Produk sekarang PRIVATE");
        System.out.println("Hanya bisa diakses melalui getter/setter");
        System.out.println("=".repeat(60));
        
        // Membuat objek Komik
        System.out.println("\n1. 📚 MEMBUAT OBJEK KOMIK:");
        Komik3 komikPrivate = new Komik3("Attack on Titan", "Hajime Isayama", 180);
        
        System.out.println("\n🔍 Mengakses property melalui getter:");
        System.out.println("komikPrivate.getJudul(): " + komikPrivate.getJudul());
        System.out.println("komikPrivate.getPenulis(): " + komikPrivate.getPenulis());
        System.out.println("komikPrivate.getJumlahHalaman(): " + komikPrivate.getJumlahHalaman());
        
        // Menggunakan setter untuk mengubah nilai
        System.out.println("\n🛠️ Mengubah nilai melalui setter:");
        komikPrivate.setJudul("Attack on Titan: Final Season");
        komikPrivate.setJumlahHalaman(200);
        
        System.out.println("\n📋 Setelah diubah:");
        System.out.println(komikPrivate.getInfoProduk());
        
        // Membuat objek Games
        System.out.println("\n\n2. MEMBUAT OBJEK GAMES:");
        Games3 gamePrivate = new Games3("Cyberpunk 2077", "CD Projekt Red", 60);
        
        System.out.println("\n Mengakses property melalui getter:");
        System.out.println("gamePrivate.getJudul(): " + gamePrivate.getJudul());
        System.out.println("gamePrivate.getPenulis(): " + gamePrivate.getPenulis());
        System.out.println("gamePrivate.getWaktuMain(): " + gamePrivate.getWaktuMain());
        
        // Demonstrasi bahwa property tidak bisa diakses langsung
        System.out.println("\n\n3. ⚠️ DEMONSTRASI HAK AKSES:");
        System.out.println("Kode berikut akan menyebabkan ERROR jika di-uncomment:");
        System.out.println("// komikPrivate.judul = \"Judul Baru\";  // ERROR: judul is private");
        System.out.println("// komikPrivate.penulis = \"Penulis Baru\";  // ERROR: penulis is private");
        System.out.println("// gamePrivate.waktuMain = 100;  // ERROR: waktuMain is private");
        
        System.out.println("\n Harus menggunakan setter:");
        gamePrivate.setJudul("Cyberpunk 2077: Phantom Liberty");
        gamePrivate.setWaktuMain(80);
        
        System.out.println("\n Hasil setelah menggunakan setter:");
        System.out.println(gamePrivate.getInfoProduk());
        
        // Demonstrasi polymorphism
        System.out.println("\n\n4.  POLIMORFISME DENGAN HAK AKSES PRIVATE:");
        Produk3 produk1 = new Komik3("Demon Slayer", "Koyoharu Gotouge", 205);
        Produk3 produk2 = new Games3("Elden Ring", "FromSoftware", 100);
        
        System.out.println("\n Menggunakan getter melalui referensi Produk:");
        System.out.println("produk1.getJudul(): " + produk1.getJudul());
        System.out.println("produk1.getPenulis(): " + produk1.getPenulis());
        
        System.out.println("\n produk2.getJudul(): " + produk2.getJudul());
        System.out.println("produk2.getPenulis(): " + produk2.getPenulis());
        
        // Demonstrasi bahwa kita tidak bisa mengakses property subclass melalui referensi superclass
        System.out.println("\n\n5.️ BATASAN AKSES:");
        System.out.println("Tidak bisa mengakses property subclass melalui referensi superclass:");
        System.out.println("// produk1.getJumlahHalaman();  // ERROR: getJumlahHalaman() tidak ada di Produk");
        System.out.println("// produk2.getWaktuMain();  // ERROR: getWaktuMain() tidak ada di Produk");
        
        // Casting untuk mengakses method subclass
        System.out.println("\n✅ Harus melakukan casting:");
        if (produk1 instanceof Komik3) {
            Komik3 komikCast = (Komik3) produk1;
            System.out.println("Setelah casting ke Komik:");
            System.out.println("komikCast.getJumlahHalaman(): " + komikCast.getJumlahHalaman());
            System.out.println("komikCast.getSinopsisSingkat(): " + komikCast.getSinopsisSingkat());
        }
        
        if (produk2 instanceof Games3) {
            Games3 gameCast = (Games3) produk2;
            System.out.println("\nSetelah casting ke Games:");
            System.out.println("gameCast.getWaktuMain(): " + gameCast.getWaktuMain());
            System.out.println("gameCast.isGamePanjang(): " + gameCast.isGamePanjang());
        }
        
        // Demonstrasi validasi di setter
        System.out.println("\n\n6. VALIDASI DI SETTER:");
        System.out.println("Mencoba set nilai negatif:");
        
        Games3 gameValidasi = new Games3("Test Game", "Test Dev", 10);
        System.out.println("\nSebelum: gameValidasi.getWaktuMain() = " + gameValidasi.getWaktuMain());
        
        gameValidasi.setWaktuMain(-5); // Tidak akan berubah karena validasi
        System.out.println("Setelah setWaktuMain(-5): gameValidasi.getWaktuMain() = " + gameValidasi.getWaktuMain());
        
        gameValidasi.setWaktuMain(20); // Akan berubah
        System.out.println("Setelah setWaktuMain(20): gameValidasi.getWaktuMain() = " + gameValidasi.getWaktuMain());
        
        // Demonstrasi method khusus
        System.out.println("\n\n7. METHOD KHUSUS SETELAH PRIVATE:");
        System.out.println("Method khusus tetap bisa mengakses property melalui getter:");
        
        Komik3 komikSpesial = new Komik3("Jujutsu Kaisen", "Gege Akutami", 190);
        System.out.println("\nKomik: " + komikSpesial.getJudul());
        System.out.println("Sinopsis: " + komikSpesial.getSinopsisSingkat());
        System.out.println("Method khusus tetap berfungsi dengan baik!");
    }
    
    private static void demoSetterGetter() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" DEMO SETTER DAN GETTER PADA SUPERCLASS:");
        System.out.println("Mengakses dan memodifikasi property melalui setter/getter");
        System.out.println("=".repeat(60));

        // Demonstrasi setter/getter di Produk
        System.out.println("\n1. 📋 SETTER/GETTER DI SUPERCLASS (Produk):");

        Produk3 produkDemo = new Produk3("Produk Demo", "Penulis Demo");
        System.out.println("\n📌 Informasi awal:");
        System.out.println(produkDemo.getInfoProduk());

        System.out.println("\n🔄 Menggunakan setter:");
        produkDemo.setJudul("Produk Demo (Revisi)");
        produkDemo.setPenulis("Penulis Baru");
        produkDemo.setHarga(150000);

        System.out.println("\n📌 Setelah diubah:");
        System.out.println(produkDemo.getInfoProduk());

        System.out.println("\n🎁 Memberikan diskon:");
        produkDemo.beriDiskon(20);

        // Demonstrasi setter/getter di Komik
        System.out.println("\n\n2. 📚 SETTER/GETTER DI SUBCLASS (Komik):");

        Komik3 komikDemo = new Komik3("Komik Demo", "Komikus Demo", 150);
        komikDemo.setHarga(75000);

        System.out.println("\n📌 Informasi awal komik:");
        System.out.println(komikDemo.getInfoProduk());

        System.out.println("\n🔄 Mengubah property:");
        komikDemo.setJudul("Komik Demo (Edisi Baru)");
        komikDemo.setJumlahHalaman(200);

        // Coba set harga lebih dari batas (akan ditolak)
        System.out.println("\n❌ Coba set harga lebih dari batas:");
        komikDemo.setHarga(1500000);

        System.out.println("\n📌 Setelah perubahan:");
        System.out.println(komikDemo.getInfoProduk());

        System.out.println("\n💰 Harga per halaman: Rp " + 
                          String.format("%,.2f", komikDemo.getHargaPerHalaman()));

        // Demonstrasi setter/getter di Games
        System.out.println("\n\n3. 🎮 SETTER/GETTER DI SUBCLASS (Games):");

        Games3 gameDemo = new Games3("Game Demo", "Developer Demo", 25);
        gameDemo.setHarga(500000);
        gameDemo.setPlatform("PC & PlayStation");

        System.out.println("\n📌 Informasi awal game:");
        System.out.println(gameDemo.getInfoProduk());

        System.out.println("\n🔄 Mengubah property:");
        gameDemo.setJudul("Game Demo: Deluxe Edition");
        gameDemo.setWaktuMain(35);

        // Demonstrasi overloading setter
        System.out.println("\n📝 Menggunakan setter overloading:");
        gameDemo.setHarga("750000"); // Menggunakan parameter String

        System.out.println("\n📌 Setelah perubahan:");
        System.out.println(gameDemo.getInfoProduk());

        System.out.println("\n💰 Harga per jam: Rp " + 
                          String.format("%,.2f", gameDemo.getHargaPerJam()));

        // Demonstrasi validasi setter
        System.out.println("\n\n4. 🔒 VALIDASI DI SETTER:");

        System.out.println("\n❌ Coba set nilai tidak valid:");
        produkDemo.setJudul(""); // Judul kosong
        produkDemo.setHarga(-1000); // Harga negatif

        komikDemo.setJumlahHalaman(-50); // Jumlah halaman negatif
        gameDemo.setWaktuMain(-10); // Waktu main negatif

        // Demonstrasi getter yang kompleks
        System.out.println("\n\n5. 🎯 GETTER YANG KOMPLEKS:");

        System.out.println("\n🔍 Getter khusus:");
        System.out.println("produkDemo.isGratis(): " + produkDemo.isGratis());
        System.out.println("komikDemo.getKategoriBerdasarkanHalaman(): " + 
                          komikDemo.getKategoriBerdasarkanHalaman());
        System.out.println("gameDemo.getRekomendasiBerdasarkanWaktu(): " + 
                          gameDemo.getRekomendasiBerdasarkanWaktu());

        // Demonstrasi clone menggunakan setter/getter
        System.out.println("\n\n6. 🧬 CLONE PRODUK:");

        Produk3 cloneProduk = produkDemo.cloneProduk();
        System.out.println("\n📋 Produk asli:");
        System.out.println(produkDemo.getInfoProduk());

        System.out.println("\n📋 Produk clone:");
        System.out.println(cloneProduk.getInfoProduk());

        System.out.println("\n🔄 Mengubah clone:");
        cloneProduk.setJudul("Clone (Dimodifikasi)");
        cloneProduk.setHarga(200000);

        System.out.println("\n📋 Setelah modifikasi:");
        System.out.println("Produk asli masih: " + produkDemo.getJudul() + 
                          " - " + produkDemo.getHargaFormatted());
        System.out.println("Produk clone sekarang: " + cloneProduk.getJudul() + 
                          " - " + cloneProduk.getHargaFormatted());

        // Demonstrasi polymorphism dengan setter/getter
        System.out.println("\n\n7. 🔄 POLIMORFISME DENGAN SETTER/GETTER:");

        Produk3[] produkArray = new Produk3[3];
        produkArray[0] = new Komik3("Polymorphism Komik", "Author A", 180);
        produkArray[1] = new Games3("Polymorphism Game", "Developer B", 40);
        produkArray[2] = new Produk3("Polymorphism Produk", "Creator C");

        for (int i = 0; i < produkArray.length; i++) {
            System.out.println("\n📋 Produk " + (i+1) + " (sebelum):");
            System.out.println(produkArray[i].getInfoProduk());

            // Setter umum yang ada di semua Produk
            produkArray[i].setHarga(100000 + (i * 50000));

            System.out.println("\n📋 Produk " + (i+1) + " (sesudah):");
            System.out.println(produkArray[i].getInfoProduk());
        }
    }
}