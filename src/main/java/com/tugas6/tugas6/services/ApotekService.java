package com.tugas6.tugas6.services;

import com.tugas6.tugas6.models.Obat;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ApotekService {

    private final List<Obat> daftarObat = new ArrayList<>();

    public ApotekService() {
        daftarObat.add(new Obat("OB001", "Paracetamol", "Analgesik", 50, 2000.0, "Obat penurun panas dan pereda nyeri",
                "PT Kimia Farma", "08123456789"));
        daftarObat.add(new Obat("OB002", "Amoxicillin", "Antibiotik", 30, 5000.0, "Obat infeksi bakteri",
                "PT Indofarma", "08987654321"));
    }

    public List<Obat> tampilSemuaObat() {
        return daftarObat;
    }

    public Optional<Obat> cariObat(String kodeObat) {
        return daftarObat.stream()
                .filter(obat -> obat.getKodeObat().equals(kodeObat))
                .findFirst();
    }

    public void saveObat(Obat obat) {
        Optional<Obat> obatLama = cariObat(obat.getKodeObat());

        if (obatLama.isPresent()) {
            // Ini adalah proses EDIT
            Obat o = obatLama.get();
            o.setNamaObat(obat.getNamaObat());
            o.setKategori(obat.getKategori());
            o.setStok(obat.getStok());
            o.setHarga(obat.getHarga());
            o.setDeskripsi(obat.getDeskripsi());
            o.setNamaSupplier(obat.getNamaSupplier());
            o.setNoSupplier(obat.getNoSupplier());
        } else {
            daftarObat.add(obat);
        }
    }

    public void hapusObat(String kodeObat) {
        daftarObat.removeIf(obat -> obat.getKodeObat().equals(kodeObat));
    }
}