package com.blametech.api_nida.controller.impl;

import com.blametech.api_nida.controller.IUserController;
import com.blametech.api_nida.model.dto.req.UserCreateDtoReq;
import com.blametech.api_nida.model.dto.req.UserUpdateDtoReq;
import com.blametech.api_nida.model.dto.res.UserFindDtoRes;
import com.blametech.api_nida.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController implements IUserController {

    private final UserService userService;

    @Override
    @PostMapping
    public void createUser(@RequestBody UserCreateDtoReq userCreateReq) {
        userService.create(userCreateReq);
    }

    @Override
    @PutMapping("/{id}")
    public void updateUser(@PathVariable UUID id, @RequestBody UserUpdateDtoReq userUpdateDtoReq) {
        userService.update(id, userUpdateDtoReq);
    }

    @Override
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable UUID id) {
        userService.delete(id);
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<UserFindDtoRes> findUser(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.getById(id));
    }


}
