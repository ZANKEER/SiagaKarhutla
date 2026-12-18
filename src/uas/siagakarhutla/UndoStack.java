/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author ACER
 */
public class UndoStack {

    public static class AksiStatus {

        public String idTitik;
        public String statusLama;
        public String statusBaru;

        public AksiStatus(String idTitik, String statusLama, String statusBaru) {
            this.idTitik = idTitik;
            this.statusLama = statusLama;
            this.statusBaru = statusBaru;
        }
    }

    private final AksiStatus[] data;
    private int top = -1;

    public UndoStack(int kapasitas) {
        this.data = new AksiStatus[kapasitas];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == data.length - 1;
    }

    public void push(AksiStatus aksi) {
        if (isFull()) {
            System.out.println("Stack undo penuh!");
            return;
        }
        data[++top] = aksi;
    }

    public AksiStatus pop() {
        if (isEmpty()) {
            return null;
        }
        return data[top--];
    }

    public AksiStatus peek() {
        if (isEmpty()) {
            return null;
        }
        return data[top];
    }

    public void clear() {
        top = -1;
    }
}
