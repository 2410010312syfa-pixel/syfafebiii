package penyewaanalatpancing;

import java.util.ArrayList;

public class DataPancing {

    private ArrayList<AlatPancing> daftarAlat;
    private ArrayList<Penyewaan> daftarSewa;

    public DataPancing() {

        daftarAlat = new ArrayList<>();
        daftarSewa = new ArrayList<>();

        daftarAlat.add(new Joran("Joran Shimano", 50000, 5));
        daftarAlat.add(new Reel("Reel Daiwa", 40000, 4));
        daftarAlat.add(new AlatPancing("Kotak Pancing", 20000, 6));
        daftarAlat.add(new AlatPancing("Jaring Ikan", 15000, 3));
        daftarAlat.add(new AlatPancing("Kursi Lipat", 10000, 8));

    }

    public void tampilkanAlat() {

        System.out.println("\n=========================================");
        System.out.println("      DAFTAR ALAT PANCING");
        System.out.println("=========================================");

        for (AlatPancing alat : daftarAlat) {
            alat.tampilkanInfo();
        }

        System.out.println("=========================================");

    }

    public AlatPancing cariAlat(String nama) {

        for (AlatPancing alat : daftarAlat) {

            if (alat.getNama().equalsIgnoreCase(nama)) {
                return alat;
            }

        }

        return null;

    }

    public void tambahPenyewaan(String namaPenyewa, String namaAlat, int lama) {

        AlatPancing alat = cariAlat(namaAlat);

        if (alat == null) {

            System.out.println("Alat tidak ditemukan.");
            return;

        }

        if (alat.getStok() <= 0) {

            System.out.println("Stok alat habis.");
            return;

        }

        Penyewaan sewa = new Penyewaan(namaPenyewa, alat, lama);

        daftarSewa.add(sewa);

        alat.setStok(alat.getStok() - 1);

        System.out.println("Penyewaan berhasil.");
        System.out.println("Total Bayar : Rp" + sewa.getTotalBayar());

    }

    public void tampilkanPenyewaan() {

        if (daftarSewa.isEmpty()) {

            System.out.println("Belum ada data penyewaan.");
            return;

        }

        for (Penyewaan p : daftarSewa) {
            p.tampilkanPenyewaan();
        }

    }

    public void kembalikanAlat(String namaPenyewa) {

        for (int i = 0; i < daftarSewa.size(); i++) {

            Penyewaan p = daftarSewa.get(i);

            if (p.getNamaPenyewa().equalsIgnoreCase(namaPenyewa)) {

                AlatPancing alat = p.getAlat();
                alat.setStok(alat.getStok() + 1);

                daftarSewa.remove(i);

                System.out.println("Pengembalian berhasil.");

                return;

            }

        }

        System.out.println("Data penyewa tidak ditemukan.");

    }

}