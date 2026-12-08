package com.example.sd21303jav203.buoi11.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
    @NotEmpty(message = "ma sach khong duoc de trong")
    private String maSach;

    @Column(name= "TenSach")
    @NotEmpty(message = "ten sach khong duoc de trong")
    private String tenSach;

    @Column(name="NamXuatBan")
    @NotNull(message = "nam xuat ban khong duoc de trong")
    @Min(value = 2000, message = "nam xuat ban khong duoc duoi 2000")
    private Integer namXuatBan;

    @Column(name= "TheLoai")
    private String theLoai;

    @NotNull(message = "tac gia khong duoc de trong")
    @ManyToOne
    @JoinColumn(name="tacGiaID")
    private TacGia tacGiaID;

}
