package com.exemplo.consultacepjava.domain.usecase;

import com.exemplo.consultacepjava.domain.model.Cep;
import com.exemplo.consultacepjava.domain.repository.CepRepository;

public class DeleteCepUseCase {

    private final CepRepository repository;

    public DeleteCepUseCase(CepRepository repository) {
        this.repository = repository;
    }

    public void execute(Cep cep) {
        repository.deleteCep(cep);
    }
}