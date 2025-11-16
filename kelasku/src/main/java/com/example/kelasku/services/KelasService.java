package com.example.kelasku.services;

import com.example.kelasku.models.Kelas;
import com.example.kelasku.repositories.KelasRepository;
import com.example.kelasku.repositories.PesertaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KelasService {

    private final KelasRepository kelasRepo;
    private final PesertaRepository pesertaRepo;

    public KelasService(KelasRepository kelasRepo, PesertaRepository pesertaRepo) {
        this.kelasRepo = kelasRepo;
        this.pesertaRepo = pesertaRepo;
    }

    public List<Kelas> getAll() {
        return kelasRepo.findAll();
    }

    public Kelas getByKode(String kode) {
        return kelasRepo.findByKode(kode);
    }

    public String addKelas(Kelas kelas) {
        if (kelas.getKode().isEmpty() || kelas.getNama().isEmpty() || kelas.getDeskripsi().isEmpty()) {
            return "Semua field wajib diisi!";
        }
        if (kelas.getKapasitas() <= 0) {
            return "Kapasitas harus positif!";
        }
        if (kelas.getHarga() <= 0) {
            return "Harga harus positif!";
        }
        if (kelasRepo.exists(kelas.getKode())) {
            return "Kode kelas sudah ada!";
        }

        kelasRepo.save(kelas);
        return "OK";
    }

    public void deleteKelas(String kode) {
        kelasRepo.delete(kode);
        pesertaRepo.deleteKelas(kode);
    }
}
