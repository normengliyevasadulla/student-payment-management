package uz.pdp.crud.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import uz.pdp.crud.controller.dto.ReportResponse;
import uz.pdp.crud.controller.dto.TransactionRequest;
import uz.pdp.crud.controller.dto.TransactionResponse;
import uz.pdp.crud.entity.StudentEntity;
import uz.pdp.crud.entity.TransactionEntity;
import uz.pdp.crud.exception.RecordNotFoundException;
import uz.pdp.crud.repository.StudentRepository;
import uz.pdp.crud.repository.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final StudentRepository studentRepository;

    @Override
    public TransactionResponse addTransaction(int studentId, TransactionRequest dto) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RecordNotFoundException("Student not found"));

        TransactionEntity entity = TransactionEntity.builder()
                .amount(dto.getAmount())
                .date(dto.getDate())
                .description(dto.getDescription())
                .student(student)
                .build();

        TransactionEntity saved = transactionRepository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public Page<TransactionResponse> getAllTransactions(LocalDate from, LocalDate to, BigDecimal minAmount, int page, int size) {
        Specification<TransactionEntity> spec = Specification.where(null);
        if (from != null)
            spec = spec.and((root, query, cb) -> cb.greaterThanOrEqualTo(root.get("date"), from));
        if (to != null)
            spec = spec.and((root, query, cb) -> cb.lessThanOrEqualTo(root.get("date"), to));
        if (minAmount != null)
            spec = spec.and((root, query, cb) -> cb.greaterThanOrEqualTo(root.get("amount"), minAmount));

        return transactionRepository.findAll(spec, PageRequest.of(page, size))
                .map(this::mapToResponse);
    }


    @Override
    public TransactionResponse getById(int id) {
        TransactionEntity entity = transactionRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Transaction not found"));
        return mapToResponse(entity);
    }

    @Override
    public TransactionResponse update(int id, TransactionRequest dto) {
        TransactionEntity entity = transactionRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Transaction not found"));
        entity.setAmount(dto.getAmount());
        entity.setDate(dto.getDate());
        entity.setDescription(dto.getDescription());
        return mapToResponse(transactionRepository.save(entity));
    }

    @Override
    public void delete(int id) {
        transactionRepository.deleteById(id);
    }

    @Override
    public Page<TransactionResponse> getTransactionsByStudentId(int studentId, int page, int size) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RecordNotFoundException("Student not found"));
        return transactionRepository.findByStudent(student, PageRequest.of(page, size))
                .map(this::mapToResponse);
    }

    @Override
    public ReportResponse getSummaryReport(LocalDate from, LocalDate to) {
        BigDecimal totalAmount = transactionRepository.sumAmountByDateRange(from, to);
        long transactionCount = transactionRepository.countByDateRange(from, to);
        return new ReportResponse(totalAmount, transactionCount);
    }

    private TransactionResponse mapToResponse(TransactionEntity entity) {
        return TransactionResponse.builder()
                .id(entity.getId())
                .amount(entity.getAmount())
                .date(entity.getDate())
                .description(entity.getDescription())
                .studentId(entity.getStudent().getId())
                .build();
    }
}
