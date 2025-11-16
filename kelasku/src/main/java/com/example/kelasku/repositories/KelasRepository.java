package com.example.kelasku.repositories;

import com.example.kelasku.models.Kelas;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class KelasRepository {

    private List<Kelas> data = new ArrayList<>();

    public List<Kelas> findAll() {
        return data;
    }

    public Kelas findByKode(String kode) {
        return data.stream()
                .filter(k -> k.getKode().equalsIgnoreCase(kode))
                .findFirst()
                .orElse(null);
    }

    public void save(Kelas kelas) {
        data.add(kelas);
    }

    public void delete(String kode) {
        data.removeIf(k -> k.getKode().equalsIgnoreCase(kode));
    }

    public boolean exists(String kode) {
        return data.stream().anyMatch(k -> k.getKode().equalsIgnoreCase(kode));
    }
}
