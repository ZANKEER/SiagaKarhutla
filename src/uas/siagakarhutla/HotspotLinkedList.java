/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author ACER
 */
import java.io.*;

public class HotspotLinkedList {

    private static class Node {

        TitikApi data;
        Node next;

        Node(TitikApi data) {
            this.data = data;
        }
    }

    private Node head;

    public void insertDepan(TitikApi data) {
        Node baru = new Node(data);
        baru.next = head;
        head = baru;
    }

    public void insertBelakang(TitikApi data) {
        Node baru = new Node(data);
        if (head == null) {
            head = baru;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = baru;
    }

    public TitikApi cari(String id) {
        Node curr = head;
        while (curr != null) {
            if (curr.data.id.equalsIgnoreCase(id)) {
                return curr.data;
            }
            curr = curr.next;
        }
        return null;
    }

    public boolean hapus(String id) {
        if (head == null) {
            return false;
        }
        if (head.data.id.equalsIgnoreCase(id)) {
            head = head.next;
            return true;
        }
        Node curr = head;
        while (curr.next != null) {
            if (curr.next.data.id.equalsIgnoreCase(id)) {
                curr.next = curr.next.next;
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("Belum ada data titik api.");
            return;
        }
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }

    public int muatDariCSV(String path, HotspotBST bst) {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(",");
                TitikApi t = new TitikApi(
                        p[0].trim(), Double.parseDouble(p[1].trim()),
                        Double.parseDouble(p[2].trim()), p[3].trim(),
                        Integer.parseInt(p[4].trim()), p[5].trim(), p[6].trim()
                );
                insertBelakang(t);
                bst.insert(t);
                count++;
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca CSV: " + e.getMessage());
        }
        return count;
    }

    public void simpanKeCSV(String path) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            pw.println("id,lintang,bujur,waktu,kepercayaan,status,lokasiNode");
            Node curr = head;
            while (curr != null) {
                TitikApi t = curr.data;
                pw.printf("%s,%.4f,%.4f,%s,%d,%s,%s%n",
                        t.id, t.lintang, t.bujur, t.waktu, t.kepercayaan, t.status, t.lokasiNode);
                curr = curr.next;
            }
            System.out.println("Berhasil menyimpan data ke " + path);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan CSV: " + e.getMessage());
        }
    }
}
