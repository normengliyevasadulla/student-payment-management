package uz.pdp.crud.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ReportResponse {
    private BigDecimal totalAmount;
    private long transactionCount;
}
