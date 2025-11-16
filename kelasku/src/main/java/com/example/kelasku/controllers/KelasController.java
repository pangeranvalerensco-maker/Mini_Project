package com.example.kelasku.controllers;

import com.example.kelasku.models.Kelas;
import com.example.kelasku.services.KelasService;
import com.example.kelasku.services.PesertaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/kelas")
public class KelasController {

    private final KelasService kelasService;
    private final PesertaService pesertaService;

    public KelasController(KelasService kelasService, PesertaService pesertaService) {
        this.kelasService = kelasService;
        this.pesertaService = pesertaService;
    }

    @GetMapping("")
    public String list(Model model) {
        model.addAttribute("listKelas", kelasService.getAll());
        return "kelas-list";
    }

    @GetMapping("/tambah")
    public String formTambah(Model model) {
        model.addAttribute("kelas", new Kelas("", "", "", 0, 0));
        return "kelas-form";
    }

    @PostMapping("/simpan")
    public String simpan(@ModelAttribute Kelas kelas, Model model) {
        String status = kelasService.addKelas(kelas);

        if (!status.equals("OK")) {
            model.addAttribute("error", status);
            model.addAttribute("kelas", kelas);
            return "kelas-form";
        }

        return "redirect:/kelas";
    }

    @GetMapping("/detail/{kode}")
    public String detail(@PathVariable String kode, Model model) {

        model.addAttribute("kelas", kelasService.getByKode(kode));
        model.addAttribute("peserta", pesertaService.getPeserta(kode));

        return "kelas-detail";
    }

    @PostMapping("/hapus/{kode}")
    public String hapus(@PathVariable String kode) {
        kelasService.deleteKelas(kode);
        return "redirect:/kelas";
    }
}
