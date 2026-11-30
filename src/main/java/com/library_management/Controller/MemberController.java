
package com.library_management.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.library_management.entity.Member;
import com.library_management.Service.MemberService;

@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "http://localhost:4200")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    // GET ALL MEMBERS
    @GetMapping
    public List<Member> getAllMembers() {
        return service.getAllMembers();
    }

    // GET MEMBER BY ID
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return service.getMemberById(id);
    }

    // ADD NEW MEMBER
    @PostMapping
    public ResponseEntity<Member> addMember(
            @RequestBody Member member) {

        Member savedMember = service.addMember(member);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedMember);
    }

    // UPDATE MEMBER
    @PutMapping("/{id}")
    public Member updateMember(
            @PathVariable Long id,
            @RequestBody Member member) {

        return service.updateMember(id, member);
    }

    // DELETE MEMBER
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMember(
            @PathVariable Long id) {

        service.deleteMember(id);

        return ResponseEntity.ok("Member deleted successfully");
    }
}
