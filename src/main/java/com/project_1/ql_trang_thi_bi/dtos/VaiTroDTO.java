package com.project_1.ql_trang_thi_bi.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VaiTroDTO {

    @JsonProperty("ma_vai_tro")
    private String maVaiTro;

    @JsonProperty("ten_vai_tro")
    private String tenVaiTro;

    @JsonProperty("mo_ta")
    private String moTa;
}
