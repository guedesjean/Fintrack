package com.fintrack.service;

import com.fintrack.dto.UserProfileRequest;
import com.fintrack.dto.UserProfileResponse;
import com.fintrack.exception.ResourceNotFoundException;
import com.fintrack.exception.UnauthorizedException;
import com.fintrack.model.UserProfile;
import com.fintrack.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserProfileRepository repository;

    public UserProfileResponse create(Long userId, UserProfileRequest request) {
        UserProfile profile = UserProfile.builder()
                .userId(userId)
                .name(request.getName())
                .email(request.getEmail())
                .active(true)
                .build();

        return toResponse(repository.save(profile));
    }

    public UserProfileResponse findMe(Long userId) {
        return repository.findById(userId)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil não encontrado"));
    }

    public UserProfileResponse update(Long userId, Long pathUserId, UserProfileRequest request) {
        if (!userId.equals(pathUserId)) {
            throw new UnauthorizedException("Você só pode alterar seu próprio perfil");
        }

        UserProfile profile = repository.findById(pathUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil não encontrado"));

        profile.setName(request.getName());
        profile.setEmail(request.getEmail());

        return toResponse(repository.save(profile));
    }

    public void deactivate(Long userId, Long pathUserId) {
        if (!userId.equals(pathUserId)) {
            throw new UnauthorizedException("Você só pode desativar seu próprio perfil");
        }

        UserProfile profile = repository.findById(pathUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil não encontrado"));

        profile.setActive(false);
        repository.save(profile);
    }

    private UserProfileResponse toResponse(UserProfile profile) {
        return UserProfileResponse.builder()
                .userId(profile.getUserId())
                .name(profile.getName())
                .email(profile.getEmail())
                .active(profile.isActive())
                .build();
    }
}
