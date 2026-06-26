package com.blametech.api_nida.service;

import java.util.List;

public interface CrudService<REQ, UPD,RES, ID> {
    void create(REQ dto);
    void update(ID id, UPD dto);
    RES getById(ID id);
    void delete(ID id);
    List<RES> listAll();
}
