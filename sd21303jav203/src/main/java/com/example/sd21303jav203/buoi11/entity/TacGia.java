package com.example.sd21303jav203.buoi11.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "TacGia")
public class TacGia {

    // MAPPING K CO KHOA NGOAI TRUOC
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "MaTacGia")
    private String maTacGia;

    @Column(name = "TenTacGia")
    private String tenTacGia;

    @Column(name = "QuocTich")
    private String quocTich;

    @Column(name = "NgaySinh")
    private String ngaySinh;

    @Column(name = "GhiChu")
    private String ghiChu;

}
