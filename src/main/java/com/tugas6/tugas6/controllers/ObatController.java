package com.tugas6.tugas6.controllers;

import com.tugas6.tugas6.models.Obat;
import com.tugas6.tugas6.services.ApotekService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/obat")
public class ObatController {

    @Autowired
    private ApotekService apotekService;

    @GetMapping("/list")
    public String showObatList(Model model) {
        model.addAttribute("daftarObat", apotekService.tampilSemuaObat());
        return "list-obat"; 
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        Obat obatBaru = new Obat();
        model.addAttribute("obat", obatBaru);
        model.addAttribute("pageTitle", "Tambah Data Obat");
        return "form-obat"; 
    }

    @PostMapping("/save")
    public String saveObat(@ModelAttribute("obat") Obat obat) {
        apotekService.saveObat(obat);
        return "redirect:/obat/list";
    }

    @GetMapping("/edit/{kode}")
    public String showEditForm(@PathVariable("kode") String kodeObat, Model model) {
        Obat obat = apotekService.cariObat(kodeObat)
                .orElseThrow(() -> new IllegalArgumentException("Kode Obat tidak valid:" + kodeObat));

        model.addAttribute("obat", obat);
        model.addAttribute("pageTitle", "Edit Data Obat");
        return "form-obat"; 
    }

    @GetMapping("/delete/{kode}")
    public String deleteObat(@PathVariable("kode") String kodeObat) {
        apotekService.hapusObat(kodeObat);
        return "redirect:/obat/list";
    }
}