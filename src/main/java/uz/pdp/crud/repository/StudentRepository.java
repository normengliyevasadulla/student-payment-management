package uz.pdp.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uz.pdp.crud.entity.StudentEntity;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
   Optional<StudentEntity> findByUsername(String username);
   boolean existsByUsername(String username);
   @Query("SELECT s FROM StudentEntity s JOIN FETCH s.roles WHERE s.username = :username")
   Optional<StudentEntity> findByUsernameFetchRoles(@Param("username") String username);

}
