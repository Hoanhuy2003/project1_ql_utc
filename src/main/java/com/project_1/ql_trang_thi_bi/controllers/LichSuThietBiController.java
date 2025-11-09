package com.project_1.ql_trang_thi_bi.controllers;

import com.project_1.ql_trang_thi_bi.dtos.LichSuThietBiDTO;
import com.project_1.ql_trang_thi_bi.exceptions.DataNotFoundException;
import com.project_1.ql_trang_thi_bi.iservices.ILichSuTBSevice;
import com.project_1.ql_trang_thi_bi.models.LichSuThietBi;
import com.project_1.ql_trang_thi_bi.models.PhieuBaoTri;
import com.project_1.ql_trang_thi_bi.response.LichSuTBResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lich_su")
@RequiredArgsConstructor
public class LichSuThietBiController {

    private final ILichSuTBSevice lichSuTBSevice;

    @PostMapping("")
    public ResponseEntity<?> create(@Valid @RequestBody LichSuThietBiDTO lichSuThietBiDTO){
        try {
            LichSuThietBi lichSuThietBi = lichSuTBSevice.create(lichSuThietBiDTO);
            return ResponseEntity.ok().body(LichSuTBResponse.fromLichSu(lichSuThietBi));
        }catch (DataNotFoundException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("")
    public ResponseEntity<List<LichSuTBResponse>> getAll(){
        List<LichSuTBResponse> responses = lichSuTBSevice.getAll()
                .stream()
                .map(LichSuTBResponse::fromLichSu)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{maLS}")
    public ResponseEntity<?> getById(@PathVariable("maLS") String maLS) {
        try {
            LichSuThietBi lichSuThietBi = lichSuTBSevice.getById(maLS);
            return ResponseEntity.ok().body(LichSuTBResponse.fromLichSu(lichSuThietBi));
        }catch (DataNotFoundException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
