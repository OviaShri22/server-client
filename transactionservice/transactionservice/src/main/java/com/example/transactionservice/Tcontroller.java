package com.example.transactionservice;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
 
import com.example.transactionservice.DAO.TransactionDAO;
import com.example.transactionservice.Entity.TransactionEntity;
 
 
@RestController
@RequestMapping("transactions")
public class Tcontroller {
	    @Autowired
	    private TransactionDAO dao;
 
	    @PostMapping("/t1")
	    public TransactionEntity addTransaction(@RequestBody TransactionEntity transaction) {
	        return dao.save(transaction);
	    }
 
	    // GET: Fetch all transactions
	    @GetMapping("/t2")
	    public List<TransactionEntity> getAllTransactions() {
	        return dao.findAll();
	    }
	    @GetMapping("/weekly-statement") 
	    public Map<LocalDate, Double> getWeeklyStatement() 
	    { 
	    	LocalDate today = LocalDate.now(); 
	    	LocalDate startOfWeek = today.minusDays(6); 
	    	List<Object[]> results = dao.getDayWiseTotals(startOfWeek, today); 
	    	Map<LocalDate, Double> totals = new HashMap<>(); 
	    	for (Object[] row : results) 
	    	{ 
	    		totals.put((LocalDate) row[0], (Double) row[1]); 
	    	} 
	    	return totals; 
	    }
	    //@Scheduled(cron = "0 0 18 ? * FRI")
	    @Scheduled(cron = "0/100 * * * * ?")
	    public void autoGenerateWeeklyStatement() 
	    { 
	    	Map<LocalDate, Double> totals = getWeeklyStatement(); 
	    	System.out.println("Weekly Statement (Auto):"); 
	    	totals.forEach((date, total) -> System.out.println(date + " -> " + total) ); 
	    }
	    @GetMapping("/day-statement")
	    public Map<LocalDate, Double> getDayStatement(@RequestParam("date") String dateStr) {
	        LocalDate date = LocalDate.parse(dateStr);
	        List<Object[]> results = dao.getDayWiseTotals(date, date);

	        Map<LocalDate, Double> totals = new HashMap<>();
	        for (Object[] row : results) {
	            totals.put((LocalDate) row[0], (Double) row[1]);
	        }
	        return totals;
	    }


 
}