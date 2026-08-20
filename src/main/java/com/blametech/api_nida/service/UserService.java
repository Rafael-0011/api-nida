package com.blametech.api_nida.service;

import com.blametech.api_nida.model.PermissionEntity;
import com.blametech.api_nida.model.dto.req.UserCreateDtoReq;
import com.blametech.api_nida.model.dto.req.UserUpdateDtoReq;
import com.blametech.api_nida.model.dto.res.UserFindDtoRes;
import com.blametech.api_nida.repository.UserRepository;
import com.blametech.api_nida.shared.mapper.UserMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService implements CrudService<UserCreateDtoReq, UserUpdateDtoReq, UserFindDtoRes, UUID> {

    private final UserRepository userRepository;

    @Override
    public void create(UserCreateDtoReq dto) {
        userRepository.save(UserMapper.toUserEntity(dto));
    }

    @Override
    @Transactional
    public void update(UUID id, UserUpdateDtoReq userUpdateDtoReq) {
        var user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        UserMapper.toUserEntity(user, userUpdateDtoReq);
    }

    @Override
    public UserFindDtoRes getById(UUID id) {
        return userRepository.findById(id)
                .map(UserMapper::toUserFind)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }

    @Override
    public List<UserFindDtoRes> listAll() {
        throw new UnsupportedOperationException("listAll method is not implemented yet");
    }
}
