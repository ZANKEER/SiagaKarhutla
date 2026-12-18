/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * - @author ACER
 */
public class HotspotBST {

    private static class Node {

        TitikApi data;
        Node left, right;

        Node(TitikApi data) {
            this.data = data;
        }
    }

    private Node root;

    public void insert(TitikApi data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node node, TitikApi data) {
        if (node == null) {
            return new Node(data);
        }
        int cmp = data.id.compareToIgnoreCase(node.data.id);
        if (cmp < 0) {
            node.left = insertRec(node.left, data);
        } else if (cmp > 0) {
            node.right = insertRec(node.right, data);
        }
        return node;
    }

    public TitikApi search(String id) {
        Node res = searchRec(root, id);
        return res != null ? res.data : null;
    }

    private Node searchRec(Node node, String id) {
        if (node == null) {
            return null;
        }
        int cmp = id.compareToIgnoreCase(node.data.id);
        if (cmp == 0) {
            return node;
        }
        return cmp < 0 ? searchRec(node.left, id) : searchRec(node.right, id);
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.println(node.data);
            inorderRec(node.right);
        }
    }

    public void preorder() {
        preorderRec(root);
    }

    private void preorderRec(Node node) {
        if (node != null) {
            System.out.println(node.data.id + " ");
            preorderRec(node.left);
            preorderRec(node.right);
        }
    }

    public void postorder() {
        postorderRec(root);
    }

    private void postorderRec(Node node) {
        if (node != null) {
            postorderRec(node.left);
            postorderRec(node.right);
            System.out.println(node.data.id + " ");
        }
    }

    public TitikApi min() {
        if (root == null) {
            return null;
        }
        Node curr = root;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr.data;
    }

    public TitikApi max() {
        if (root == null) {
            return null;
        }
        Node curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.data;
    }

    public int hitungByStatus(String status) {
        return hitungByStatusRec(root, status);
    }

    private int hitungByStatusRec(Node node, String status) {
        if (node == null) {
            return 0;
        }
        int cocok = node.data.status.equalsIgnoreCase(status) ? 1 : 0;
        return cocok + hitungByStatusRec(node.left, status) + hitungByStatusRec(node.right, status);
    }

    public void simpanKeCSV(String namaFile) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(new java.io.FileWriter(namaFile))) {
            pw.println("id,lintang,bujur,waktu,kepercayaan,status,lokasiNode,luasTerbakarHa");
            simpanInorderRec(root, pw);
            System.out.println("Berhasil menyimpan data terurut ke " + namaFile);
        } catch (java.io.IOException e) {
            System.out.println("Gagal menyimpan file CSV: " + e.getMessage());
        }
    }

    private void simpanInorderRec(Node node, java.io.PrintWriter pw) {
        if (node == null) {
            return;
        }
        simpanInorderRec(node.left, pw);
        TitikApi t = node.data;
        pw.printf(java.util.Locale.US, "%s,%.4f,%.4f,%s,%d,%s,%s,%.2f%n",
                t.id, t.lintang, t.bujur, t.waktu, t.kepercayaan, t.status, t.lokasiNode, t.luasTerbakarHa);
        simpanInorderRec(node.right, pw);
    }
}
