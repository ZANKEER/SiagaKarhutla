/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author ACER
 */
public class TitikApi {

    public String id;
    public double lintang;
    public double bujur;
    public String waktu;
    public int kepercayaan; 
    public String status;  
    public String lokasiNode;
    public double luasTerbakarHa;

    public TitikApi(String id, double lintang, double bujur, String waktu, int kepercayaan, String status, String lokasiNode) {
        this.id = id;
        this.lintang = lintang;
        this.bujur = bujur;
        this.waktu = waktu;
        this.kepercayaan = kepercayaan;
        this.status = status;
        this.lokasiNode = lokasiNode;
        this.luasTerbakarHa = 0.0;
    }

    @Override
    public String toString() {
        return String.format("[%s] (%.4f, %.4f) | %s | Conf: %d%% | Node: %s | Status: %s | Luas: %.2f ha",
                id, lintang, bujur, waktu, kepercayaan, lokasiNode, status, luasTerbakarHa);
    }
}