package IR;

import java.io.*;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        InvertedIndex index = new InvertedIndex();
        Indexer indexer = new Indexer(index);

        String pathKoleksi = "Koleksi";
        File folder = new File(pathKoleksi);
        Map<String, String> corpus = new HashMap<>();

        if (folder.exists() && folder.isDirectory()) {
            String[] fileNames = folder.list();
            System.out.println("Membaca berkas dari direktori '" + pathKoleksi + "':");

            for (String fileName : fileNames) {
                if (fileName.endsWith(".txt")) {
                    try {
                        File fileDoc = new File(folder.getAbsolutePath() + File.separator + fileName);
                        Scanner input = new Scanner(fileDoc);

                        StringBuilder contentBuilder = new StringBuilder();
                        while (input.hasNextLine()) {
                            contentBuilder.append(input.nextLine()).append(" ");
                        }
                        input.close();

                        corpus.put(fileName, contentBuilder.toString());
                        System.out.println("- Sukses memuat: " + fileName);

                    } catch (FileNotFoundException e) {
                        System.err.println("Gagal membaca berkas: " + fileName);
                    }
                }
            }
        } else {
            System.out.printf("Folder '%s' tidak ditemukan di root project.\n", pathKoleksi);
            System.out.println("Mengaktifkan data tiruan internal untuk kebutuhan simulasi...");

            // Fallback otomatis data 12 dokumen jika folder fisik belum siap
            corpus.put("doc1.txt", "pembelajaran mesin dan kecerdasan buatan sangat populer");
            corpus.put("doc2.txt", "sistem pemerolehan informasi menggunakan struktur data inverted index");
            corpus.put("doc3.txt", "algoritma pencarian kata kunci pada indeks terurut sangat cepat");
            corpus.put("doc4.txt", "struktur data linkedlist dan arraylist digunakan dalam pemrograman java");
            corpus.put("doc5.txt", "pemrosesan teks meliputi tokenisasi stemming dan stopword removal");
            corpus.put("doc6.txt", "kecerdasan buatan diterapkan pada sistem pencarian informasi modern");
            corpus.put("doc7.txt", "belajar pemrograman java berorientasi objek itu seru dan menantang");
            corpus.put("doc8.txt", "indeks terurut memudahkan pencarian data berskala besar");
            corpus.put("doc9.txt", "aplikasi sistem informasi manajemen berbasis web menggunakan framework");
            corpus.put("doc10.txt", "tokenisasi adalah proses memotong teks menjadi kata kata tunggal");
            corpus.put("doc11.txt", "analisis algoritma pencarian biner pada array terurut");
            corpus.put("doc12.txt", "pengembangan sistem informasi membutuhkan perancangan basis data yang matang");
        }

        System.out.println("\n=================================================");
        System.out.println("Memulai Pembuatan Inverted Index...");
        System.out.println("=================================================");
        indexer.createIndex(corpus);
        System.out.println("Proses indexing selesai!");

        SearchEngine engine = new SearchEngine(index);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n-------------------------------------------------");
            System.out.print("Masukkan kata kunci pencarian (atau ketik 'keluar'): ");
            String query = scanner.nextLine();

            if (query.equalsIgnoreCase("keluar")) {
                System.out.println("Sistem ditutup. Terima kasih!");
                break;
            }

            engine.search(query);
        }

        scanner.close();
    }
}