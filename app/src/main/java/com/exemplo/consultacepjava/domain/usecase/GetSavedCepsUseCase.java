package com.exemplo.consultacepjava.domain.usecase;

import com.exemplo.consultacepjava.domain.model.Cep;
import com.exemplo.consultacepjava.domain.repository.CepRepository;

import java.util.List;

public class GetSavedCepsUseCase {

    private final CepRepository repository;

    public GetSavedCepsUseCase(CepRepository repository) {
        this.repository = repository;
    }

    public List<Cep> execute() {
        return repository.getSavedCeps();
    }
}