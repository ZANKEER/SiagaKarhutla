/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author ACER
 */

public class VerifikasiQueue {
    private final TitikApi[] data;
    private int front = 0, rear = -1, size = 0;

    public VerifikasiQueue(int kapasitas) {
        this.data = new TitikApi[kapasitas];
    }

    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == data.length; }

    public void enqueue(TitikApi t) {
        if (isFull()) {
            System.out.println("Antrean verifikasi penuh!");
            return;
        }
        rear = (rear + 1) % data.length;
        data[rear] = t;
        size++;
    }

    public TitikApi dequeue() {
        if (isEmpty()) return null;
        TitikApi t = data[front];
        front = (front + 1) % data.length;
        size--;
        return t;
    }

    // --- TAMBAHAN BARU (letakkan di sini) ---
    public TitikApi peek() {
        if (isEmpty()) return null;
        return data[front];
    }

    public boolean contains(String id) {
        for (int i = 0; i < size; i++) {
            TitikApi t = data[(front + i) % data.length];
            if (t.id.equalsIgnoreCase(id)) return true;
        }
        return false;
    }
    // --- AKHIR TAMBAHAN ---

    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Antrean verifikasi kosong.");
            return;
        }
        System.out.println("=== Antrean Verifikasi (" + size + ") ===");
        for (int i = 0; i < size; i++) {
            TitikApi t = data[(front + i) % data.length];
            System.out.println((i + 1) + ". " + t.id + " (Conf: " + t.kepercayaan + "%, Node: " + t.lokasiNode + ")");
        }
    }
}
