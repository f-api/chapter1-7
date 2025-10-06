package com.member.controller;

import com.member.dto.*;
import com.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/members")
    public ResponseEntity<CreateMemberResponse> createMember(
            @RequestBody CreateMemberRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.createMember(request));
    }

    @GetMapping("/members/{memberId}")
    public ResponseEntity<GetMemberResponse> getMember(
            @PathVariable Long memberId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(memberService.findOne(memberId));
    }

    @GetMapping("/members")
    public ResponseEntity<List<GetMemberResponse>> getMembers() {
        return ResponseEntity.status(HttpStatus.OK).body(memberService.findAll());
    }

    @PutMapping("/members/{memberId}")
    public ResponseEntity<UpdateMemberResponse> updateMemberNickname(
            @PathVariable Long memberId,
            @RequestBody UpdateMemberRequest request
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(memberService.updateNickname(memberId, request));
    }

    @DeleteMapping("/members/{memberId}")
    public ResponseEntity<Void> deleteMember(
            @PathVariable Long memberId
    ) {
        memberService.delete(memberId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

//    @ExceptionHandler(IllegalStateException.class)
//    public ResponseEntity<String> handleIllegalStateException(IllegalStateException e) {
//        return ResponseEntity
//                .status(HttpStatus.BAD_REQUEST)
//                .body("요청 오류: " + e.getMessage());
//    }
}
