
package com.library_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.library_management.entity.BookCopy;

@Repository
public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {

    boolean existsByCopyIdIgnoreCase(String copyId);

    boolean existsByCopyIdIgnoreCaseAndIdNot(String copyId, Long id);

}

