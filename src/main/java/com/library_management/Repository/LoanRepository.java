
package com.library_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library_management.entity.Loan;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    boolean existsByCopyIdAndStatus(String copyId, String status);

    boolean existsByCopyIdAndStatusAndIdNot(
            String copyId, String status, Long id);
}
