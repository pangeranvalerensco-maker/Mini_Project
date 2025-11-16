package com.example.kelasku.controllers;

import com.example.kelasku.models.Peserta;
import com.example.kelasku.services.PesertaService;
import com.example.kelasku.services.KelasService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/peserta")
public class PesertaController {

    private final PesertaService pesertaService;
    private final KelasService kelasService;

    public PesertaController(PesertaService pesertaService, KelasService kelasService) {
        this.pesertaService = pesertaService;
        this.kelasService = kelasService;
    }

    @GetMapping("/daftar/{kode}")
    public String formDaftar(@PathVariable String kode, Model model) {
        model.addAttribute("kode", kode);
        model.addAttribute("peserta", new Peserta("", "", ""));
        return "peserta-form";
    }

    @PostMapping("/simpan")
    public String simpan(@RequestParam String kodeKelas,
                         @ModelAttribute Peserta peserta,
                         Model model) {

        String status = pesertaService.addPeserta(kodeKelas, peserta);

        if (!status.equals("OK")) {
            model.addAttribute("error", status);
            model.addAttribute("peserta", peserta);
            model.addAttribute("kode", kodeKelas);
            return "peserta-form";
        }

        return "redirect:/kelas/detail/" + kodeKelas;
    }

    @PostMapping("/hapus/{kode}/{email}")
    public String hapus(@PathVariable String kode,
                        @PathVariable String email) {

        pesertaService.deletePeserta(kode, email);
        return "redirect:/kelas/detail/" + kode;
    }
}
