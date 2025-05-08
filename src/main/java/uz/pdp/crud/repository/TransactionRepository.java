package uz.pdp.crud.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uz.pdp.crud.entity.StudentEntity;
import uz.pdp.crud.entity.TransactionEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Integer> {

    Page<TransactionEntity> findAll(Specification<TransactionEntity> spec, Pageable pageable);

    Page<TransactionEntity> findByStudent(StudentEntity student, Pageable pageable);

    @Query("SELECT SUM(t.amount) FROM TransactionEntity t WHERE t.date BETWEEN :from AND :to")
    BigDecimal sumAmountByDateRange(@Param("from") LocalDate from, @Param("to") LocalDate to);

    @Query("SELECT COUNT(t) FROM TransactionEntity t WHERE t.date BETWEEN :from AND :to")
    long countByDateRange(@Param("from") LocalDate from, @Param("to") LocalDate to);
}

