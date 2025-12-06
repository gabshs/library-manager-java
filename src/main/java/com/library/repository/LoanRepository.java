package main.java.com.library.repository;

import main.java.com.library.model.Loan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class LoanRepository {
    private final Map<Long, Loan> loans = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public void save(Loan loan) {
        if (loan.getId() == null) {
            loan.setId(idGenerator.getAndIncrement());
        }
        loans.put(loan.getId(), loan);
    }

    public Loan findById(Long id) {
        return loans.get(id);
    }

    public List<Loan> findByClientId(Long clientId) {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans.values()) {
            if (loan.getClient() != null && loan.getClient().getId().equals(clientId)) {
                result.add(loan);
            }
        }
        return result;
    }

    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }

    public Loan update(Loan loan) {
        if (loan.getId() == null || !loans.containsKey(loan.getId())) {
            return null;
        }
        loans.put(loan.getId(), loan);
        return loan;
    }

    public Loan delete(Long id) {
        return loans.remove(id);
    }
}
