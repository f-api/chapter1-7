package com.member.dto;

import lombok.Getter;

@Getter
public class CreateMemberResponse {

    private final Long id;
    private final String nickname;

    public CreateMemberResponse(Long id, String nickname) {
        this.id = id;
        this.nickname = nickname;
    }
}
