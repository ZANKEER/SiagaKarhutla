/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author ACER
 */
public class ReguCircularList {

    private static class Node {

        String namaRegu;
        Node next;

        Node(String namaRegu) {
            this.namaRegu = namaRegu;
        }
    }

    private Node tail;
    private Node current;

    public void insert(String namaRegu) {
        Node baru = new Node(namaRegu);
        if (tail == null) {
            tail = baru;
            tail.next = tail;
            current = tail;
        } else {
            baru.next = tail.next;
            tail.next = baru;
            tail = baru;
        }
    }

    public boolean hapus(String namaRegu) {
        if (tail == null) {
            return false;
        }
        Node curr = tail.next, prev = tail;
        do {
            if (curr.namaRegu.equalsIgnoreCase(namaRegu)) {
                if (curr == tail && curr.next == tail) {
                    tail = null;
                    current = null;
                } else {
                    prev.next = curr.next;
                    if (curr == tail) {
                        tail = prev;
                    }
                    if (curr == current) {
                        current = curr.next;
                    }
                }
                return true;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != tail.next);
        return false;
    }

    public String putarBerikutnya() {
        if (current == null) {
            return null;
        }
        String ditugaskan = current.namaRegu;
        current = current.next;
        return ditugaskan;
    }

    public void tampil() {
        if (tail == null) {
            System.out.println("Tidak ada regu terdaftar.");
            return;
        }
        Node curr = tail.next;
        do {
            System.out.print(curr.namaRegu + (curr == current ? " [GILIRAN]" : "") + " -> ");
            curr = curr.next;
        } while (curr != tail.next);
        System.out.println("(kembali ke awal)");
    }
}
