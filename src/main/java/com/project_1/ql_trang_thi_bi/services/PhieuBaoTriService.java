package com.project_1.ql_trang_thi_bi.services;


import com.project_1.ql_trang_thi_bi.dtos.PhieuBaoTriDTO;
import com.project_1.ql_trang_thi_bi.exceptions.DataNotFoundException;
import com.project_1.ql_trang_thi_bi.iservices.IPhieuBaoTriService;
import com.project_1.ql_trang_thi_bi.models.DonVi;
import com.project_1.ql_trang_thi_bi.models.NguoiDung;
import com.project_1.ql_trang_thi_bi.models.PhieuBaoTri;
import com.project_1.ql_trang_thi_bi.models.ThietBi;
import com.project_1.ql_trang_thi_bi.repositorys.BaoTriRepository;
import com.project_1.ql_trang_thi_bi.repositorys.DonViRepository;
import com.project_1.ql_trang_thi_bi.repositorys.NguoiDungRepository;
import com.project_1.ql_trang_thi_bi.repositorys.ThietBiRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PhieuBaoTriService implements IPhieuBaoTriService {

    private final BaoTriRepository baoTriRepository;
    private final ThietBiRepository thietBiRepository;
    private final NguoiDungRepository nguoiDungRepository;
    private final DonViRepository donViRepository;

    @Override
    public List<PhieuBaoTri> getAll() {
        return baoTriRepository.findAll();
    }

    @Override
    public PhieuBaoTri createBaoTri(PhieuBaoTriDTO phieuBaoTriDTO) throws DataNotFoundException {
        ThietBi thietBi = thietBiRepository.findById(phieuBaoTriDTO.getMaThietBi())
                .orElseThrow(() -> new DataNotFoundException("Không tìm thấy thiết bị có mã: " + phieuBaoTriDTO.getMaThietBi()));

        NguoiDung nguoiDeXuat = nguoiDungRepository.findById(phieuBaoTriDTO.getNguoiDeXuat())
                .orElseThrow(() -> new DataNotFoundException("Không tìm thấy người đề xuất"));

        DonVi donVi = donViRepository.findById(phieuBaoTriDTO.getMaDonViDeXuat())
                .orElseThrow(() -> new DataNotFoundException("Không tìm thấy đơn vị đề xuất"));

        NguoiDung nguoiPhuTrach = nguoiDungRepository.findById(phieuBaoTriDTO.getNguoiPhuTrach())
                .orElseThrow(()-> new DataNotFoundException("Không tìm thấy người phụ trách"));

        PhieuBaoTri phieuBaoTri = PhieuBaoTri.builder()
                .maPhieuBT(phieuBaoTriDTO.getMaPhieuBT())
                .soPhieuBt(phieuBaoTriDTO.getSoPhieuBt())
                .thietBi(thietBi)
                .nguoiDeXuat(nguoiDeXuat)
                .donViDeXuat(donVi)
                .ngayDeXuat(phieuBaoTriDTO.getNgayDeXuat())
                .moTaSuCo(phieuBaoTriDTO.getMoTaSuCo())
                .nguoiPhuTrach(nguoiPhuTrach)
                .ngayHoanTat(phieuBaoTriDTO.getNgayHoanTat())
                .mucUuTien(phieuBaoTriDTO.getMucUuTien())
                .trangThai(phieuBaoTriDTO.getTrangThai())
                .chiPhi(phieuBaoTriDTO.getChiPhi())
                .ghiChu(phieuBaoTriDTO.getGhiChu())

                .build();
        return baoTriRepository.save(phieuBaoTri);
    }

    @Override
    public PhieuBaoTri updateBaoTri(String maBT, PhieuBaoTriDTO phieuBaoTriDTO) throws DataNotFoundException {
        return null;
    }

    @Override
    public PhieuBaoTri getBaoTriByID(String maBT) throws DataNotFoundException {


        return baoTriRepository.findById(maBT)
                .orElseThrow(()-> new DataNotFoundException("Không tìm thấy"));
    }
}
