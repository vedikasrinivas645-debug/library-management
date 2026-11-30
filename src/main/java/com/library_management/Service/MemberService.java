
package com.library_management.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.library_management.entity.Member;
import com.library_management.Repository.MemberRepository;

@Service
public class MemberService {

    private final MemberRepository repository;

    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    // GET ALL MEMBERS
    public List<Member> getAllMembers() {
        return repository.findAll();
    }

    // GET MEMBER BY ID
    public Member getMemberById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Member not found"));
    }

    // ADD NEW MEMBER
    public Member addMember(Member member) {

        validateMember(member);

        String email = member.getEmail().trim();
        String membershipId = member.getMembershipId().trim();

        if (repository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        if (repository.existsByMembershipIdIgnoreCase(membershipId)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Membership ID already exists");
        }

        member.setId(null);
        member.setName(member.getName().trim());
        member.setEmail(email);
        member.setPhone(member.getPhone().trim());
        member.setMembershipId(membershipId);

        return repository.save(member);
    }

    // UPDATE MEMBER
    public Member updateMember(Long id, Member updatedMember) {

        Member existingMember = getMemberById(id);

        validateMember(updatedMember);

        String email = updatedMember.getEmail().trim();
        String membershipId = updatedMember.getMembershipId().trim();

        if (repository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        if (repository.existsByMembershipIdIgnoreCaseAndIdNot(
                membershipId, id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Membership ID already exists");
        }

        existingMember.setName(updatedMember.getName().trim());
        existingMember.setEmail(email);
        existingMember.setPhone(updatedMember.getPhone().trim());
        existingMember.setMembershipId(membershipId);

        return repository.save(existingMember);
    }

    // DELETE MEMBER
    public void deleteMember(Long id) {

        Member member = getMemberById(id);

        repository.delete(member);
    }

    // VALIDATION
    private void validateMember(Member member) {

        if (member.getName() == null || member.getName().isBlank()
            || member.getEmail() == null || member.getEmail().isBlank()
            || member.getPhone() == null || member.getPhone().isBlank()
            || member.getMembershipId() == null
            || member.getMembershipId().isBlank()) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "All fields are required");
        }

        if (!member.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid email address");
        }
    }
}
