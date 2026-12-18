/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * - @author ACER
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotspotLinkedList list = new HotspotLinkedList();
        HotspotBST bst = new HotspotBST();
        ReguCircularList regu = new ReguCircularList();
        VerifikasiQueue antrean = new VerifikasiQueue(50);
        UndoStack undoStack = new UndoStack(50);
        JaringanGraf graf = new JaringanGraf();

        regu.insert("Regu Alpha (Manggala Agni)");
        regu.insert("Regu Bravo (BPBD)");
        regu.insert("Regu Charlie (MPA)");

        String[] posDanLokasi = {"Pos_Utama", "Lahan_A", "Lahan_B", "Lahan_C", "Desa_Makmur", "Simpang_Gambut"};
        for (String n : posDanLokasi) {
            graf.tambahNode(n, false);
        }
        graf.tambahNode("Embung_1", true);
        graf.tambahNode("Kanal_2", true);

        graf.tambahSisi("Pos_Utama", "Desa_Makmur", 10);
        graf.tambahSisi("Pos_Utama", "Simpang_Gambut", 12);
        graf.tambahSisi("Desa_Makmur", "Lahan_A", 8);
        graf.tambahSisi("Desa_Makmur", "Embung_1", 6);
        graf.tambahSisi("Simpang_Gambut", "Lahan_B", 9);
        graf.tambahSisi("Simpang_Gambut", "Kanal_2", 7);
        graf.tambahSisi("Lahan_A", "Lahan_B", 11);
        graf.tambahSisi("Lahan_A", "Embung_1", 5);
        graf.tambahSisi("Lahan_B", "Lahan_C", 6);
        graf.tambahSisi("Lahan_B", "Kanal_2", 4);
        graf.tambahSisi("Lahan_C", "Kanal_2", 8);
        graf.tambahSisi("Embung_1", "Kanal_2", 14);

        int pilihan;
        do {
            System.out.println("\n=== SIAGAKARHUTLA ===");
            System.out.println("1. Muat Data Titik Api (CSV)");
            System.out.println("2. Tampilkan Semua Titik Api");
            System.out.println("3. Antrean & Verifikasi Titik Api");
            System.out.println("4. Tugaskan Regu Bergiliran");
            System.out.println("5. Cari Rute & Sumber Air Terdekat");
            System.out.println("6. Hitung Luas Lahan Terbakar");
            System.out.println("7. Laporan Terurut & Statistik Status");
            System.out.println("8. Batalkan Perubahan Status (Undo)");
            System.out.println("9. Simpan Data ke CSV");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            try {
                pilihan = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka (0-9)!");
                pilihan = -1;
                continue;
            }

            switch (pilihan) {
                case 1 -> {
                    int n = list.muatDariCSV("hotspot.csv", bst);
                    System.out.println("Berhasil memuat " + n + " titik api.");
                }
                case 2 ->
                    list.tampil();

                case 3 -> {
                    System.out.print("Masukkan ID titik api masuk antrean: ");
                    String id = sc.nextLine().trim();
                    TitikApi t = list.cari(id);
                    if (t != null) {
                        if (t.status.equalsIgnoreCase("Terverifikasi")) {
                            System.out.println(t.id + " sudah berstatus Terverifikasi.");
                        } else if (antrean.contains(t.id)) {
                            System.out.println(t.id + " sudah berada di dalam antrean!");
                        } else {
                            antrean.enqueue(t);
                        }
                        antrean.print();

                        TitikApi depan = antrean.peek();
                        if (depan != null) {
                            if (depan.kepercayaan >= 80) {
                                System.out.println("[Info] Titik terdepan " + depan.id + ": Kepercayaan TINGGI (" + depan.kepercayaan + "%). Disarankan: VERIFIKASI (y).");
                            } else {
                                System.out.println("[Info] Titik terdepan " + depan.id + ": Kepercayaan RENDAH (" + depan.kepercayaan + "%). Disarankan: TUNDA (n) untuk cek ulang.");
                            }

                            System.out.print("Verifikasi titik paling depan (" + depan.id + ") sekarang? (y/n): ");
                            String jawab = sc.nextLine().trim();
                            if (jawab.equalsIgnoreCase("y")) {
                                TitikApi v = antrean.dequeue();
                                if (v != null) {
                                    String lama = v.status;
                                    v.status = "Terverifikasi";
                                    undoStack.push(new UndoStack.AksiStatus(v.id, lama, v.status));
                                    System.out.println(v.id + " telah DIVERIFIKASI.");
                                }
                            } else if (jawab.equalsIgnoreCase("n")) {
                                TitikApi tunda = antrean.dequeue();
                                antrean.enqueue(tunda);
                                System.out.println("Verifikasi ditunda. " + tunda.id + " dipindah ke belakang antrean.");
                            } else {
                                System.out.println("Input tidak valid. Verifikasi dibatalkan, data tetap di antrean.");
                            }
                        }
                    } else {
                        System.out.println("ID tidak ditemukan.");
                    }
                }

                case 4 -> {
                    regu.tampil();
                    String r = regu.putarBerikutnya();
                    System.out.println("Regu yang ditugaskan sekarang: " + r);
                }
                case 5 -> {
                    graf.tampilPohonGraf();
                    System.out.print("Masukkan node lokasi titik api (misal Lahan_A / Lahan_B / Lahan_C): ");
                    String target = sc.nextLine();
                    graf.bfs("Pos_Utama");
                    graf.dijkstra("Pos_Utama", target);
                    graf.cariSumberAirTerdekat(target);
                }
                case 6 -> {
                    System.out.print("Masukkan ID titik api untuk update luas: ");
                    String id = sc.nextLine();
                    TitikApi t = bst.search(id);
                    if (t == null) {
                        System.out.println("ID titik api tidak ditemukan.");
                    } else {
                        int[][] gridDipilih;
                        int startR, startC;

                        switch (t.lokasiNode) {
                            case "Lahan_A" -> {
                                gridDipilih = new int[][]{
                                    {0, 1, 1, 0, 0},
                                    {0, 1, 1, 1, 0},
                                    {0, 0, 1, 0, 0},
                                    {0, 0, 0, 1, 1},
                                    {0, 0, 0, 0, 0}
                                };
                                startR = 1;
                                startC = 1;
                            }
                            case "Lahan_B" -> {
                                gridDipilih = new int[][]{
                                    {1, 1, 0, 0, 0},
                                    {1, 1, 1, 0, 0},
                                    {0, 1, 1, 1, 0},
                                    {0, 0, 1, 0, 0},
                                    {0, 0, 0, 0, 1}
                                };
                                startR = 1;
                                startC = 1;
                            }
                            default -> {
                                gridDipilih = new int[][]{
                                    {0, 0, 0, 0, 0},
                                    {0, 1, 1, 0, 0},
                                    {0, 1, 0, 0, 1},
                                    {0, 0, 0, 0, 0},
                                    {0, 0, 0, 0, 0}
                                };
                                startR = 1;
                                startC = 1;
                            }
                        }
                        PetaKarhutla petaLokasi = new PetaKarhutla(gridDipilih, 0.25);
                        double luas = petaLokasi.hitungLuasHektar(startR, startC);
                        int jumlahSel = (int) Math.round(luas / 0.25);
                        int sisaSel = petaLokasi.hitungSelTerpisah();
                        t.luasTerbakarHa = luas;

                        petaLokasi.tampilGrid();
                        System.out.println("\nRingkasan Perhitungan untuk " + t.id + ":");
                        System.out.printf("  - Sel terhubung (X) : %d sel (%.2f hektare)%n", jumlahSel, luas);
                        System.out.printf("  - Sel terpisah (#)  : %d sel (area api lain di luar klaster)%n", sisaSel);
                        System.out.println("  - Data luas " + t.id + " berhasil diperbarui!");
                    }
                }

                case 7 -> {
                    System.out.println("--- Laporan Terurut (Inorder) ---");
                    bst.inorder();
                    System.out.println("ID Terkecil: " + (bst.min() != null ? bst.min().id : "-"));
                    System.out.println("ID Terbesar: " + (bst.max() != null ? bst.max().id : "-"));
                    System.out.println("Total Dilaporkan: " + bst.hitungByStatus("Dilaporkan"));
                    System.out.println("Total Terverifikasi: " + bst.hitungByStatus("Terverifikasi"));
                }
                case 8 -> {
                    UndoStack.AksiStatus aksi = undoStack.pop();
                    if (aksi != null) {
                        TitikApi t = list.cari(aksi.idTitik);
                        if (t != null) {
                            t.status = aksi.statusLama;
                            System.out.println("UNDO berhasil! Status " + t.id + " kembali ke: " + t.status);
                        }
                    } else {
                        System.out.println("Tidak ada aksi untuk dibatalkan.");
                    }
                }
                case 9 ->
                    bst.simpanKeCSV("hotspot_updated.csv");
                case 0 ->
                    System.out.println("Program selesai.");
                default ->
                    System.out.println("Pilihan tidak valid.");

            }
        } while (pilihan != 0);
        sc.close();
    }
}
