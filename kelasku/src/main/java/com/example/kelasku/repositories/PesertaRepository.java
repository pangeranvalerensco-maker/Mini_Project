package com.example.kelasku.repositories;

import com.example.kelasku.models.Peserta;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class PesertaRepository {

    private HashMap<String, List<Peserta>> pesertaPerKelas = new HashMap<>();

    public List<Peserta> getPeserta(String kodeKelas) {
        return pesertaPerKelas.getOrDefault(kodeKelas, new ArrayList<>());
    }

    public void addPeserta(String kode, Peserta peserta) {
        pesertaPerKelas.putIfAbsent(kode, new ArrayList<>());
        pesertaPerKelas.get(kode).add(peserta);
    }

    public void deletePeserta(String kode, String email) {
        pesertaPerKelas.get(kode).removeIf(p -> p.getEmail().equalsIgnoreCase(email));
    }

    public void deleteKelas(String kode) {
        pesertaPerKelas.remove(kode);
    }

    public boolean isEmailExists(String kode, String email) {
        return getPeserta(kode).stream()
                .anyMatch(p -> p.getEmail().equalsIgnoreCase(email));
    }
}
