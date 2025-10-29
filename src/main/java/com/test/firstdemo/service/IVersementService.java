package com.test.firstdemo.service;


import com.test.firstdemo.dtos.CreateVirementRequest;
import com.test.firstdemo.dtos.UpdateVirementRequest;
import com.test.firstdemo.dtos.VirementResponse;

import java.util.List;

public interface IVersementService {
    List<VirementResponse> getAll();
    VirementResponse getById(Long id);
    VirementResponse  create( CreateVirementRequest request);
    VirementResponse update(Long id, UpdateVirementRequest request);
    void delete(Long id);
    byte[] generateVirementOrder(List<Long> ids) throws Exception;
}
