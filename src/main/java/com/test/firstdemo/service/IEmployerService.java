package com.test.firstdemo.service;

import com.test.firstdemo.dtos.CreateEmployeRequest;
import com.test.firstdemo.dtos.EmployerResponse;
import com.test.firstdemo.dtos.UpdateEmployeRequest;
import com.test.firstdemo.entity.Employer;
import jakarta.validation.Valid;

import java.io.IOException;
import java.util.List;

public interface IEmployerService {
    List<EmployerResponse> getAll();
    EmployerResponse getById(Long id);
    EmployerResponse  create(@Valid CreateEmployeRequest request);
    EmployerResponse update(Long id, @Valid UpdateEmployeRequest request);
    void delete(Long id);
    byte[] generateSivpContract(Long id) throws IOException,InterruptedException;
}
