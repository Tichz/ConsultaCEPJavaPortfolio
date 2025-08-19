package com.exemplo.consultacepjava.domain.usecase;

import com.exemplo.consultacepjava.domain.model.Cep;
import com.exemplo.consultacepjava.domain.repository.CepRepository;

public class SearchCepUseCase {

    private final CepRepository repository;

    public SearchCepUseCase(CepRepository repository) {
        this.repository = repository;
    }

    public Cep execute(String cep) throws Exception {
        return repository.getCep(cep);
    }
}