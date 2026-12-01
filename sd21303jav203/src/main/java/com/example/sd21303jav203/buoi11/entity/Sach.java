package com.example.sd21303jav203.buoi11.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "Sach")
@Entity
public class Sach {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="MaSach")
    private String maSach;

    @Column(name= "TenSach")
    private String tenSach;

    @Column(name="NamXuatBan")
    private Integer namXuatBan;

    @Column(name= "TheLoai")
    private String theLoai;

    @ManyToOne
    @JoinColumn(name="tacGiaID")
    private TacGia tacGiaID;

}
