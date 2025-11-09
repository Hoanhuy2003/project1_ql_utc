package com.project_1.ql_trang_thi_bi.controllers;

import com.project_1.ql_trang_thi_bi.dtos.PhieuBaoTriDTO;
import com.project_1.ql_trang_thi_bi.exceptions.DataNotFoundException;
import com.project_1.ql_trang_thi_bi.iservices.IPhieuBaoTriService;
import com.project_1.ql_trang_thi_bi.models.PhieuBaoTri;
import com.project_1.ql_trang_thi_bi.response.BaoTriResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bao_tri")
@RequiredArgsConstructor
public class PhieuBaoTriController {
    private final IPhieuBaoTriService phieuBaoTriService;

    @PostMapping("")
    public ResponseEntity<?> createBaoTri(@RequestBody PhieuBaoTriDTO phieuBaoTriDTO){
        try{
            PhieuBaoTri phieuBaoTri = phieuBaoTriService.createBaoTri(phieuBaoTriDTO);
            return ResponseEntity.ok().body(BaoTriResponse.fromPhieuBaoTri(phieuBaoTri));

        }catch (DataNotFoundException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("")
    public ResponseEntity<List<BaoTriResponse>> getAll(){
        List<BaoTriResponse> responses = phieuBaoTriService.getAll()
                .stream()
                .map(BaoTriResponse::fromPhieuBaoTri)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{maBT}")
    public ResponseEntity<?> getBaoTriById(@PathVariable("maBT") String maBT){
        try {
            PhieuBaoTri phieuBaoTri = phieuBaoTriService.getBaoTriByID(maBT);
            return ResponseEntity.ok(BaoTriResponse.fromPhieuBaoTri(phieuBaoTri));
        }catch (DataNotFoundException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
