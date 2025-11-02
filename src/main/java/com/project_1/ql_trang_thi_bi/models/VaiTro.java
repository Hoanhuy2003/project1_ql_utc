package com.project_1.ql_trang_thi_bi.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "vai_tro")
public class VaiTro {

    @Id
    @Column(name = "ma_vai_tro")
    private String maVaiTro;

    @Column(name = "ma_code", unique = true, nullable = false)
    private String maCode;

    @Column(name = "ten_vai_tro", nullable = false)
    private String tenVaiTro;

    @Column(name = "mo_ta")
    private String moTa;


}
