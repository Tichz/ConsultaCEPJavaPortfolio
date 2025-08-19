package com.exemplo.consultacepjava.domain.repository;

import com.exemplo.consultacepjava.domain.model.Cep;

import java.util.List;

public interface CepRepository {

    Cep getCep(String cep) throws Exception;

    void saveCep(Cep cep);

    List<Cep> getSavedCeps();

    void deleteCep(Cep cep);
}