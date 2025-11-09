package com.project_1.ql_trang_thi_bi.iservices;

import com.project_1.ql_trang_thi_bi.dtos.PhieuBaoTriDTO;
import com.project_1.ql_trang_thi_bi.exceptions.DataNotFoundException;
import com.project_1.ql_trang_thi_bi.models.PhieuBaoTri;

import java.util.List;

public interface IPhieuBaoTriService {
    List<PhieuBaoTri> getAll();
    PhieuBaoTri createBaoTri(PhieuBaoTriDTO phieuBaoTriDTO) throws DataNotFoundException;
    PhieuBaoTri updateBaoTri(String maBT, PhieuBaoTriDTO phieuBaoTriDTO) throws  DataNotFoundException;
    PhieuBaoTri getBaoTriByID(String maBT) throws DataNotFoundException;
}
