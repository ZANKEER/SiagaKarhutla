/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author ACER
 */
public class PetaKarhutla {

    private final int[][] grid;
    private final double hektarPerSel;

    public PetaKarhutla(int[][] grid, double hektarPerSel) {
        this.grid = grid;
        this.hektarPerSel = hektarPerSel;
    }

    public int floodFill(int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return 0; 
        }
        if (grid[r][c] != 1) {
            return 0; 
        }
        grid[r][c] = 2; 
        return 1
                + floodFill(r + 1, c)
                + floodFill(r - 1, c)
                + floodFill(r, c + 1)
                + floodFill(r, c - 1);
    }

    public double hitungLuasHektar(int startRow, int startCol) {
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 2) {
                    grid[r][c] = 1;
                }
            }
        }
        int jumlahSel = floodFill(startRow, startCol);
        return jumlahSel * hektarPerSel;
    }

    public int hitungSelTerpisah() {
        int sisa = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == 1) {
                    sisa++;
                }
            }
        }
        return sisa;
    }

    public void tampilGrid() {
        for (int[] row : grid) {
            for (int cell : row) {
                System.out.print((cell == 2 ? "X" : (cell == 1 ? "#" : ".")) + " ");
            }
            System.out.println();
        }
        System.out.println("Keterangan Simbol:");
        System.out.println("  . = Lahan aman");
        System.out.println("  X = Lahan terbakar terhubung ");
        System.out.println("  # = Lahan terbakar di klaster terpisah ");
    }
}
