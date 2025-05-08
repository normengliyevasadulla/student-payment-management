package uz.pdp.crud.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import uz.pdp.crud.controller.dto.ReportResponse;
import uz.pdp.crud.controller.dto.TransactionRequest;
import uz.pdp.crud.controller.dto.TransactionResponse;
import uz.pdp.crud.service.TransactionServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transaction")
public class TransactionController {
    private final TransactionServiceImpl transactionService;

    @PostMapping("/students/{studentId}/transactions")
    public TransactionResponse addTransaction(@PathVariable int studentId,
                                              @RequestBody TransactionRequest dto) {
        return transactionService.addTransaction(studentId, dto);
    }

    @GetMapping("/transactions")
    public Page<TransactionResponse> getAllTransactions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(required = false) BigDecimal minAmount,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return transactionService.getAllTransactions(from, to, minAmount, page, size);
    }

    @GetMapping("/transactions/{id}")
    public TransactionResponse getById(@PathVariable int id) {
        return transactionService.getById(id);
    }

    @PutMapping("/transactions/{id}")
    public TransactionResponse update(@PathVariable int id,
                                      @RequestBody TransactionRequest dto) {
        return transactionService.update(id, dto);
    }

    @DeleteMapping("/transactions/{id}")
    public void delete(@PathVariable int id) {
        transactionService.delete(id);
    }

    @GetMapping("/students/{studentId}/transactions")
    public Page<TransactionResponse> getTransactionsByStudentId(
            @PathVariable int studentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return transactionService.getTransactionsByStudentId(studentId, page, size);
    }

    @GetMapping("/reports/summary")
    public ReportResponse getSummaryReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
    ) {
        return transactionService.getSummaryReport(from, to);
    }

}
