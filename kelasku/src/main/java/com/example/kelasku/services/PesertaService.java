package com.example.kelasku.services;

import com.example.kelasku.models.Peserta;
import com.example.kelasku.repositories.KelasRepository;
import com.example.kelasku.repositories.PesertaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PesertaService {

    private final PesertaRepository pesertaRepo;
    private final KelasRepository kelasRepo;

    public PesertaService(PesertaRepository pesertaRepo, KelasRepository kelasRepo) {
        this.pesertaRepo = pesertaRepo;
        this.kelasRepo = kelasRepo;
    }

    public String addPeserta(String kodeKelas, Peserta peserta) {
        if (peserta.getNama().isEmpty() || peserta.getEmail().isEmpty() || peserta.getHp().isEmpty()) {
            return "Semua field wajib diisi!";
        }

        if (!peserta.getEmail().contains("@")) {
            return "Email tidak valid!";
        }

        List<Peserta> list = pesertaRepo.getPeserta(kodeKelas);
        if (kelasRepo.findByKode(kodeKelas).getKapasitas() <= list.size()) {
            return "Kuota penuh!";
        }

        if (pesertaRepo.isEmailExists(kodeKelas, peserta.getEmail())) {
            return "Email sudah terdaftar dalam kelas ini!";
        }

        pesertaRepo.addPeserta(kodeKelas, peserta);
        return "OK";
    }

    public void deletePeserta(String kodeKelas, String email) {
        pesertaRepo.deletePeserta(kodeKelas, email);
    }

    public List<Peserta> getPeserta(String kode) {
        return pesertaRepo.getPeserta(kode);
    }
}
