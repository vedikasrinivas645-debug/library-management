
package com.library_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library_management.entity.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByMembershipIdIgnoreCase(String membershipId);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

    boolean existsByMembershipIdIgnoreCaseAndIdNot(
        String membershipId, Long id
    );
}
