package com.example.transactionservice.DAO;
import java.time.LocalDate;
import java.util.List;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
 
import com.example.transactionservice.Entity.TransactionEntity;
@Repository
public interface TransactionDAO extends JpaRepository<TransactionEntity, Long>{
	@Query(name = "TransactionEntity.getDayWiseTotals")
	List<Object[]> getDayWiseTotals(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}