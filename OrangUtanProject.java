/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.orangutanproject;

/**
 *
 * @author ASUS
 */

// Class ini tetap abstract
abstract class OrangUtan {
    private String nama;
    private char jenisKelamin;
    private int usia;
    private String ciriKhasRambut;

    public OrangUtan(String nama, char jenisKelamin, int usia, String ciriKhasRambut) {
        setNama(nama);
        setJenisKelamin(jenisKelamin);
        setUsia(usia);
        this.ciriKhasRambut = ciriKhasRambut;
    }

    public String getNama() { return nama; }
    
    public void setNama(String nama) {
        if (nama != null && !nama.isEmpty()) {
            this.nama = nama;
        } else {
            System.out.println("Data nama tidak boleh kosong");
        }
    }

    public char getJenisKelamin() { return jenisKelamin; }
    public void setJenisKelamin(char jenisKelamin) { this.jenisKelamin = jenisKelamin; }

    public int getUsia() { return usia; }
    
    public void setUsia(int usia) {
        if (usia < 0) {
            this.usia = 0;
            System.out.println("Data usia tidak valid"); 
        } else {
            this.usia = usia;
        }
    }

    public String getCiriKhasRambut() { return ciriKhasRambut; }
    public void setCiriKhasRambut(String ciriKhasRambut) { this.ciriKhasRambut = ciriKhasRambut; }

    // Polymorphism: Method Overloading
    public void identifikasi(String warnaRambut) {
        System.out.println("Identifikasi Fisik: Warna rambut " + warnaRambut);
    }

    public void identifikasi(String warnaRambut, String bentukWajah) {
        System.out.println("Identifikasi Fisik: Warna rambut " + warnaRambut + " dengan " + bentukWajah);
    }

    public abstract void tampilkanInfo();

    String getRambut() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

class SumatraOrangUtan extends OrangUtan {
    public SumatraOrangUtan(String nama, char jenisKelamin, int usia, String ciriKhasRambut) {
        super(nama, jenisKelamin, usia, ciriKhasRambut);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("=== Data OrangUtan Sumatera ===");
        System.out.println("Nama: " + getNama());
        System.out.println("Jenis Kelamin: " + (getJenisKelamin() == 'J' ? "Jantan" : "Betina"));
        System.out.println("Usia: " + getUsia() + " tahun");
        System.out.println("Ciri Rambut: " + getCiriKhasRambut());
    }
}

public class OrangUtanProject{ 
    public static void main(String[] args) {
        // Menggunakan Polimorfisme: Tipe data OrangUtan, objek SumatranOrangUtan
        OrangUtan[] daftarHaven = new OrangUtan[6];

        daftarHaven[0] = new SumatraOrangUtan("Dek Nong", 'B', 27, "Cokelat Terang Keriting Halus");
        daftarHaven[1] = new SumatraOrangUtan("Lewis", 'J', 34, "Keriting Tebal Berwarna Coklat Tua");
        daftarHaven[2] = new SumatraOrangUtan("Fazren", 'J', 27, "Berwarna Orange Cerah Sedikit Keriting");
        daftarHaven[3] = new SumatraOrangUtan("Dina", 'B', 11, "Coklat Kemerahan Halus Dan Lurus");
        daftarHaven[4] = new SumatraOrangUtan("Leuser", 'J', 27, "Orange Gelap Lebat Dan Lebih Panjang Di Bahu");
        daftarHaven[5] = new SumatraOrangUtan("Krismon", 'J', 29, "Coklat Kemerahan Panjang Lebat Di Sekitar Wajah");

        for (OrangUtan ou : daftarHaven) {
            ou.tampilkanInfo();
          
            // Sekarang identifikasi menampilkan berbagai ciri fisik sesuai nama
            switch (ou.getNama()) {
                case "Dek Nong":
                    ou.identifikasi("Lengan setengah lumpuh, menyebabkan tusah tergelantungan tinggi dan kepribadian nya cukup intraktif pada manusia");
                    break;
                case "Lewis":
                    ou.identifikasi("Beratnya 105kg dan pernah terkena tembakan 40x di sekujur tubuh, menjadi orang utan yang memiliki bobot paling besar di orang utan heaven");
                    break;
                case "Fazren":
                    ou.identifikasi("beratnya hampir 102kg no2 paling berat dari lewis, sifat nya agak membingungkan terkadang suka mencari perhatian namun sedikit sensitif/ngambek-an dulu dia pernah jadi barang selundupan dan juga pernah dijadikan badut sirkus yang membuatnya lebih interaktif dengan manusia");
                    break;
                case "Dina":
                    ou.identifikasi("Buta sekitar 80%, menyebabkan susah melihat dan mempunyai sakit keturunan, mengidam penyakit malaria sejak lahir");
                    break;
                case "Leuser":
                    ou.identifikasi("orang utan yang paling banyak mendapat tembakan di sekujur tubuhnya fotal mencapai 62 tembakan  di kulit serta paru-paru dan masi banyak yang tersisa dan masi terdapat beberapa peluru yang belum bisa diambil dari bagian tubuh nya");
                    break;
                case "Krismon":
                    ou.identifikasi("sangat sulit dilihat karna sejak kecil dia berada di kandang besi, otak nya lumpuh dan sulit berinteraksi baik ke sesama jenis nya maupun manusia, dikarenakan ia selalu terkurung membuat otot tubuhnya kaku dan tidak bisa bergerak");
                    break;
                default:
                    ou.identifikasi(ou.getRambut()); // fallback ke karakter rambut
            }
        }
    }
}