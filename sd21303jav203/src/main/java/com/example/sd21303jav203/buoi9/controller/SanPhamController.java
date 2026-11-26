package com.example.sd21303jav203.buoi9.controller;

import com.example.sd21303jav203.buoi9.entity.SanPham;
import com.example.sd21303jav203.buoi9.repository.SanPhamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/buoi9")
public class SanPhamController {
    @Autowired
    SanPhamRepository sanPhamRepository;

    @GetMapping("/hien-thi")
    public String hienThi(Model model) {
        model.addAttribute("listSanPham", sanPhamRepository.findAll());
        return "/buoi9/hien-thi";
    }

    // sanPhamRepository.save(sanPham) -- them va sua
    @PostMapping("/them")
    public String themSanPham(SanPham sanPham) {
        sanPhamRepository.save(sanPham);
        return "redirect:/buoi9/hien-thi";
    }

    @PostMapping("/sua")
    public String suaSanPham(SanPham sanPham) {
        sanPhamRepository.save(sanPham);
        return "redirect:/buoi9/hien-thi";
    }

    // sanPhamRepository.findById(id).get() -- tim kiem san pham theo id
    @GetMapping("/view-update/{id}")
    public String viewUpdate(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("sanPham", sanPhamRepository.findById(id).get());
        return "/buoi9/view-update";
    }

    // sanPhamRepository.deleteById(id) -- xoa theo id
    @GetMapping("/xoa")
    public String xoaSanPham(@RequestParam("id") Integer id) {
        sanPhamRepository.deleteById(id);
        return "redirect:/buoi9/hien-thi";
    }
}
