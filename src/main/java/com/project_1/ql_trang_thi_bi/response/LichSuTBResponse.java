package com.project_1.ql_trang_thi_bi.response;

import com.project_1.ql_trang_thi_bi.dtos.LichSuThietBiDTO;
import com.project_1.ql_trang_thi_bi.enums.TrangThaiLichSu;
import com.project_1.ql_trang_thi_bi.models.LichSuThietBi;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LichSuTBResponse {

    private String maLichSu;
    private String thietBi;
    private TrangThaiLichSu loaiSuKien;
    private LocalDateTime ngaySuKien;
    private String nguoiThucHien;
    private String tuDonVi;
    private String denDonVi;
    private String tuNguoiDung;
    private String denNguoiDung;
    private String tuKho;
    private String denKho;
    private String soPhieu;
    private BigDecimal chiPhi;
    private String moTa;

    public static LichSuTBResponse fromLichSu(LichSuThietBi lichSuThietBi){
        return LichSuTBResponse.builder()
                .maLichSu(lichSuThietBi.getMaLichSu())
                .thietBi(lichSuThietBi.getThietBi().getTenThietBi())
                .loaiSuKien(lichSuThietBi.getLoaiSuKien())
                .ngaySuKien(lichSuThietBi.getNgaySuKien())
                .nguoiThucHien(lichSuThietBi.getNguoiThucHien().getHoTen())
                .tuDonVi(lichSuThietBi.getTuDonVi().getTenDonVi())
                .denDonVi(lichSuThietBi.getDenDonVi().getMaDonVi())
                .tuNguoiDung(lichSuThietBi.getTuNguoiDung().getHoTen())
                .denNguoiDung(lichSuThietBi.getDenNguoiDung().getHoTen())
                .tuKho(lichSuThietBi.getTuKho().getTenKho())
                .denKho(lichSuThietBi.getDenKho().getTenKho())
                .chiPhi(lichSuThietBi.getChiPhi())
                .moTa(lichSuThietBi.getMoTa())

                .build();
    }



}
