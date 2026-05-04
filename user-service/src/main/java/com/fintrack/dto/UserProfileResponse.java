package com.fintrack.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserProfileResponse {
    private Long userId;
    private String name;
    private String email;
    private boolean active;
}
