package com.blametech.api_nida.service;

import com.blametech.api_nida.model.dto.req.UserFileDtoReq;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserFileService implements CrudService<UserFileDtoReq, Object, Object, Object> {

    @Override
    public void create(UserFileDtoReq dto) {

        throw new UnsupportedOperationException("create method is not implemented yet");
    }

    @Override
    public void update(Object id, Object dto) {
        throw new UnsupportedOperationException("update method is not implemented yet");
    }

    @Override
    public Object getById(Object id) {
        throw new UnsupportedOperationException("getById method is not implemented yet");
    }

    @Override
    public void delete(Object id) {
        throw new UnsupportedOperationException("delete method is not implemented yet");
    }

    @Override
    public java.util.List<Object> listAll() {
        throw new UnsupportedOperationException("listAll method is not implemented yet");
    }
}
