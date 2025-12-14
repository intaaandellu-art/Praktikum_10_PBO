/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_3;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        tampilkanHeader();
        
        // ArrayList untuk menyimpan semua produk
        ArrayList<Produk> daftarProduk = new ArrayList<>();
        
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
    
    private static void buatKomik(Scanner scanner, ArrayList<Produk> daftarProduk) {
        System.out.println("\n BUAT KOMIK BARU");
        System.out.println("-".repeat(30));
        
        System.out.print("Masukkan judul komik: ");
        String judul = scanner.nextLine();
        
        System.out.print("Masukkan penulis komik: ");
        String penulis = scanner.nextLine();
        
        System.out.print("Masukkan jumlah halaman (0 jika tidak tahu): ");
        int halaman = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Komik komik;
        if (halaman > 0) {
            komik = new Komik(judul, penulis, halaman);
        } else {
            komik = new Komik(judul, penulis);
        }
        
        daftarProduk.add(komik);
        System.out.println("\n Komik berhasil dibuat!");
        System.out.println("\n Informasi Komik:");
        System.out.println(komik.getInfoProduk());
    }
    
    private static void buatGame(Scanner scanner, ArrayList<Produk> daftarProduk) {
        System.out.println("\n BUAT GAME BARU");
        System.out.println("-".repeat(30));
        
        System.out.print("Masukkan judul game: ");
        String judul = scanner.nextLine();
        
        System.out.print("Masukkan developer/publisher: ");
        String penulis = scanner.nextLine();
        
        System.out.print("Masukkan perkiraan waktu main (jam, 0 jika tidak tahu): ");
        int waktu = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Games game;
        if (waktu > 0) {
            game = new Games(judul, penulis, waktu);
        } else {
            game = new Games(judul, penulis);
        }
        
        daftarProduk.add(game);
        System.out.println("\n Game berhasil dibuat!");
        System.out.println("\n Informasi Game:");
        System.out.println(game.getInfoProduk());
    }
    
    private static void tampilkanSemuaProduk(ArrayList<Produk> daftarProduk) {
        System.out.println("\n DAFTAR SEMUA PRODUK");
        System.out.println("=".repeat(40));
        
        if (daftarProduk.isEmpty()) {
            System.out.println(" Belum ada produk yang dibuat.");
            return;
        }
        
        for (int i = 0; i < daftarProduk.size(); i++) {
            Produk produk = daftarProduk.get(i);
            System.out.println("\n[" + (i + 1) + "] " + 
                (produk instanceof Komik ? " KOMIK" : "GAME"));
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
        Komik komik1 = new Komik("One Piece", "Eiichiro Oda");
        System.out.println("Komik komik1 = new Komik(\"One Piece\", \"Eiichiro Oda\");");
        
        System.out.println("\n2. MEMANGGIL METHOD getInfoProduk():");
        System.out.println("komik1.getInfoProduk()");
        System.out.println("Output:");
        System.out.println(komik1.getInfoProduk());
        
        // Membuat objek Games
        System.out.println("\n3. MEMBUAT OBJEK GAMES:");
        Games game1 = new Games("The Legend of Zelda", "Nintendo");
        System.out.println("Games game1 = new Games(\"The Legend of Zelda\", \"Nintendo\");");
        
        System.out.println("\n4. MEMANGGIL METHOD getInfoProduk():");
        System.out.println("game1.getInfoProduk()");
        System.out.println("Output:");
        System.out.println(game1.getInfoProduk());
        
        // Demonstrasi polymorphism
        System.out.println("\n5. POLIMORFISME:");
        System.out.println("Produk produk1 = new Komik(\"Naruto\", \"Masashi Kishimoto\");");
        System.out.println("Produk produk2 = new Games(\"Minecraft\", \"Mojang\");");
        
        Produk produk1 = new Komik("Naruto", "Masashi Kishimoto");
        Produk produk2 = new Games("Minecraft", "Mojang");
        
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
        Komik komik2 = new Komik("Attack on Titan", "Hajime Isayama", 180);
        System.out.println("Komik komik2 = new Komik(\"Attack on Titan\", \"Hajime Isayama\", 180);");
        
        System.out.println("\nkomik2.getInfoProduk():");
        System.out.println(komik2.getInfoProduk());
        
        System.out.println("\nMethod khusus Komik:");
        System.out.println("komik2.getPerkiraanWaktuBaca(): " + 
                          komik2.getPerkiraanWaktuBaca() + " menit");
        System.out.println("komik2.getSinopsisSingkat(): " + komik2.getSinopsisSingkat());
        
        // Membuat objek Games dengan waktu main
        System.out.println("\n2. GAMES DENGAN WAKTU MAIN:");
        Games game2 = new Games("The Witcher 3", "CD Projekt Red", 50);
        System.out.println("Games game2 = new Games(\"The Witcher 3\", \"CD Projekt Red\", 50);");
        
        System.out.println("\ngame2.getInfoProduk():");
        System.out.println(game2.getInfoProduk());
        
        System.out.println("\nMethod khusus Games:");
        System.out.println("game2.getWaktuMainMenit(): " + game2.getWaktuMainMenit() + " menit");
        System.out.println("game2.isGamePanjang(): " + game2.isGamePanjang());
        System.out.println("game2.getRatingWaktu(): " + game2.getRatingWaktu());
        
        // Demonstrasi menggunakan setter
        System.out.println("\n3. MENGGUNAKAN SETTER:");
        Games game3 = new Games("Stardew Valley", "ConcernedApe", 0);
        System.out.println("Games game3 = new Games(\"Stardew Valley\", \"ConcernedApe\", 0);");
        System.out.println("\nSebelum diubah:");
        System.out.println(game3.getInfoProduk());
        
        game3.setWaktuMain(15);
        System.out.println("\ngame3.setWaktuMain(15);");
        System.out.println("\nSetelah diubah:");
        System.out.println(game3.getInfoProduk());
        
        // Array of produk
        System.out.println("\n4. ARRAY OF PRODUK:");
        Produk[] produkArray = {
            new Komik("Dragon Ball", "Akira Toriyama", 192),
            new Games("God of War", "Santa Monica Studio", 25),
            new Komik("Demon Slayer", "Koyoharu Gotouge", 205),
            new Games("Portal 2", "Valve", 8)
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
        Komik komikDemo = new Komik("One Piece", "Eiichiro Oda", 200);
        System.out.println("Komik komikDemo = new Komik(\"One Piece\", \"Eiichiro Oda\", 200);");

        System.out.println("\nkomikDemo.getAllProperties():");
        System.out.println("Output:");
        System.out.println(komikDemo.getAllProperties());

        // Membuat objek Games
        System.out.println("\n\n2. GAMES - MENAMPILKAN SEMUA PROPERTY:");
        Games gameDemo = new Games("The Witcher 3", "CD Projekt Red", 50);
        System.out.println("Games gameDemo = new Games(\"The Witcher 3\", \"CD Projekt Red\", 50);");

        System.out.println("\ngameDemo.getAllProperties():");
        System.out.println("Output:");
        System.out.println(gameDemo.getAllProperties());

        // Demonstrasi polymorphism dengan method override
        System.out.println("\n\n3. POLIMORFISME DENGAN METHOD OVERRIDE:");
        System.out.println("Produk produk1 = new Komik(\"Naruto\", \"Masashi Kishimoto\", 180);");
        System.out.println("Produk produk2 = new Games(\"Minecraft\", \"Mojang\", 100);");

        Produk produk1 = new Komik("Naruto", "Masashi Kishimoto", 180);
        Produk produk2 = new Games("Minecraft", "Mojang", 100);

        System.out.println("\nproduk1.getAllProperties():");
        System.out.println(produk1.getAllProperties());

        System.out.println("\nproduk2.getAllProperties():");
        System.out.println(produk2.getAllProperties());
    }
}