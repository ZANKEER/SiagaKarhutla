/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * - @author ACER
 */
import java.util.*;

public class JaringanGraf {

    public static class Edge {

        int tujuan;
        int bobotMenit;

        Edge(int tujuan, int bobotMenit) {
            this.tujuan = tujuan;
            this.bobotMenit = bobotMenit;
        }
    }

    private final List<String> namaNode = new ArrayList<>();
    private final Map<String, Integer> indeksNode = new HashMap<>();
    private final List<List<Edge>> adj = new ArrayList<>();
    private final Set<String> sumberAir = new HashSet<>();

    public void tambahNode(String nama, boolean isSumberAir) {
        if (!indeksNode.containsKey(nama)) {
            indeksNode.put(nama, namaNode.size());
            namaNode.add(nama);
            adj.add(new ArrayList<>());
            if (isSumberAir) {
                sumberAir.add(nama);
            }
        }
    }

    public void tambahSisi(String dari, String ke, int menit) {
        Integer u = indeksNode.get(dari);
        Integer v = indeksNode.get(ke);
        if (u != null && v != null) {
            adj.get(u).add(new Edge(v, menit));
            adj.get(v).add(new Edge(u, menit));
        }
    }

    public void bfs(String start) {
        Integer s = indeksNode.get(start);
        if (s == null) {
            return;
        }
        boolean[] visited = new boolean[namaNode.size()];
        Queue<Integer> q = new LinkedList<>();
        visited[s] = true;
        q.add(s);

        System.out.print("BFS dari " + start + ": ");
        while (!q.isEmpty()) {
            int u = q.poll();
            System.out.print(namaNode.get(u) + " -> ");
            for (Edge e : adj.get(u)) {
                if (!visited[e.tujuan]) {
                    visited[e.tujuan] = true;
                    q.add(e.tujuan);
                }
            }
        }
        System.out.println("SELESAI");
    }

    public void dijkstra(String start, String target) {
        Integer s = indeksNode.get(start);
        Integer t = indeksNode.get(target);
        if (s == null || t == null) {
            System.out.println("Node tidak ditemukan di graf.");
            return;
        }

        int n = namaNode.size();
        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[s] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{s, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0], d = curr[1];
            if (d > dist[u]) {
                continue;
            }

            for (Edge e : adj.get(u)) {
                if (dist[u] + e.bobotMenit < dist[e.tujuan]) {
                    dist[e.tujuan] = dist[u] + e.bobotMenit;
                    parent[e.tujuan] = u;
                    pq.add(new int[]{e.tujuan, dist[e.tujuan]});
                }
            }
        }

        if (dist[t] == Integer.MAX_VALUE) {
            System.out.println("Tidak ada rute terhubung dari " + start + " ke " + target);
            return;
        }

        List<String> jalur = new ArrayList<>();
        for (int v = t; v != -1; v = parent[v]) {
            jalur.add(namaNode.get(v));
        }
        Collections.reverse(jalur);

        System.out.println("Rute tercepat: " + String.join(" -> ", jalur) + " (" + dist[t] + " menit)");
    }

    public void cariSumberAirTerdekat(String lokasiApi) {
        Integer s = indeksNode.get(lokasiApi);
        if (s == null) {
            return;
        }

        int n = namaNode.size();
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{s, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0], d = curr[1];
            if (d > dist[u]) {
                continue;
            }
            for (Edge e : adj.get(u)) {
                if (dist[u] + e.bobotMenit < dist[e.tujuan]) {
                    dist[e.tujuan] = dist[u] + e.bobotMenit;
                    pq.add(new int[]{e.tujuan, dist[e.tujuan]});
                }
            }
        }

        String terdekat = null;
        int minMenit = Integer.MAX_VALUE;
        for (String air : sumberAir) {
            int idx = indeksNode.get(air);
            if (dist[idx] < minMenit) {
                minMenit = dist[idx];
                terdekat = air;
            }
        }
        if (terdekat != null) {
            System.out.println("Sumber air terdekat dari " + lokasiApi + ": " + terdekat + " (" + minMenit + " menit)");
        }
    }

    public void tampilPohonGraf() {
        System.out.println("\n==================== PETA JARINGAN LOKASI (PIRAMIDA) ====================");
        System.out.println("                              [Pos_Utama]");
        System.out.println("                             /           \\");
        System.out.println("                        (10 mnt)       (12 mnt)");
        System.out.println("                          /                 \\");
        System.out.println("                  [Desa_Makmur]        [Simpang_Gambut]");
        System.out.println("                   /         \\            /          \\");
        System.out.println("              (8 mnt)     (6 mnt)     (9 mnt)      (7 mnt)");
        System.out.println("                /             \\          /              \\");
        System.out.println("           [Lahan_A]     [Embung_1*] [Lahan_B]      [Kanal_2*]");
        System.out.println("            /     \\                   /     \\");
        System.out.println("       (5 mnt)  (11 mnt)         (6 mnt)  (4 mnt)");
        System.out.println("         /           \\             /           \\");
        System.out.println("   [Embung_1*]    [Lahan_B]   [Lahan_C]     [Kanal_2*]");
        System.out.println("                                  |");
        System.out.println("                               (8 mnt)");
        System.out.println("                                  |");
        System.out.println("                              [Kanal_2*]");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Keterangan: Tanda (*) = Sumber Air terdekat (Embung_1 / Kanal_2)");
        System.out.println("=========================================================================\n");
    }
}
