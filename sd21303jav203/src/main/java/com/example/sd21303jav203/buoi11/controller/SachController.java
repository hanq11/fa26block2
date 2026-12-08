package com.example.sd21303jav203.buoi11.controller;

import com.example.sd21303jav203.buoi11.entity.Sach;
import com.example.sd21303jav203.buoi11.repository.SachRepository;
import com.example.sd21303jav203.buoi11.repository.TacGiaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/buoi11")
public class SachController {

    @Autowired
    private SachRepository sachRepo;

    @Autowired
    private TacGiaRepository tacGiaRepo;

    @GetMapping("/hien-thi")
    public String hienThiDuLieu(Model model, @ModelAttribute("sach") Sach sach) {
        model.addAttribute("listTacGia", tacGiaRepo.findAll());
        model.addAttribute("listSach", sachRepo.findAll());
        return "/buoi11/sach";
    }

    @PostMapping("/them")
    public String themSach(Model model, @ModelAttribute("sach") @Valid Sach sach, Errors errors) {
        if(errors.hasErrors()) {
            model.addAttribute("listTacGia", tacGiaRepo.findAll());
            model.addAttribute("listSach", sachRepo.findAll());
            return "/buoi11/sach";
        }
        sachRepo.save(sach);
        return "redirect:/buoi11/hien-thi";
    }

    @GetMapping("/{id}")
    public String viewUpdate(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("sach", sachRepo.findById(id).get());
        model.addAttribute("listTacGia", tacGiaRepo.findAll());
        return "/buoi11/view-update";
    }

    @PostMapping("/sua")
    public String suaSach(Sach sach) {
        sachRepo.save(sach);
        return "redirect:/buoi11/hien-thi";
    }

    @GetMapping("/xoa")
    public String xoaSach(@RequestParam("id") Integer id) {
        sachRepo.deleteById(id);
        return "redirect:/buoi11/hien-thi";
    }
}
