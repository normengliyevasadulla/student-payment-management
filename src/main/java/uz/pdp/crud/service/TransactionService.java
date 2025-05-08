package uz.pdp.crud.service;

import org.springframework.data.domain.Page;
import uz.pdp.crud.controller.dto.ReportResponse;
import uz.pdp.crud.controller.dto.TransactionRequest;
import uz.pdp.crud.controller.dto.TransactionResponse;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface TransactionService {
    TransactionResponse addTransaction(int studentId, TransactionRequest dto);
    Page<TransactionResponse> getAllTransactions(LocalDate from, LocalDate to, BigDecimal minAmount, int page, int size);
    TransactionResponse getById(int id);
    TransactionResponse update(int id, TransactionRequest dto);
    void delete(int id);
    Page<TransactionResponse> getTransactionsByStudentId(int studentId, int page, int size);
    ReportResponse getSummaryReport(LocalDate from, LocalDate to);
}
