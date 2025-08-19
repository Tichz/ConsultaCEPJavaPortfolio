package com.exemplo.consultacepjava.data.repository;

import android.util.Log;

import com.exemplo.consultacepjava.data.local.dao.CepDao;
import com.exemplo.consultacepjava.data.local.model.CepEntity;
import com.exemplo.consultacepjava.data.remote.api.CepApiService;
import com.exemplo.consultacepjava.data.remote.model.CepResponse;
import com.exemplo.consultacepjava.domain.model.Cep;
import com.exemplo.consultacepjava.domain.repository.CepRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Response;

public class CepRepositoryImpl implements CepRepository {

    private final CepApiService cepApiService;
    private final CepDao cepDao;

    public CepRepositoryImpl(CepApiService cepApiService, CepDao cepDao) {
        this.cepApiService = cepApiService;
        this.cepDao = cepDao;
    }

    @Override
    public Cep getCep(String cep) throws Exception {
        // Faz a chamada à API
        Response<CepResponse> response = cepApiService.getCepInfo(cep).execute();

        if (response.isSuccessful() && response.body() != null) {
            CepResponse cepResponse = response.body();
            // Mapeia o objeto de resposta da API para o objeto de domínio
            return new Cep(
                    cepResponse.getCep(),
                    cepResponse.getLogradouro(),
                    cepResponse.getComplemento(),
                    cepResponse.getBairro(),
                    cepResponse.getLocalidade(),
                    cepResponse.getUf(),
                    cepResponse.getIbge(),
                    cepResponse.getGia(),
                    cepResponse.getDdd(),
                    cepResponse.getSiafi()
            );
        } else {
            // Se a busca falhar, lança uma exceção
            throw new IOException("Erro ao buscar CEP: " + response.code());
        }
    }

    @Override
    public void saveCep(Cep cep) {
        CepEntity cepEntity = new CepEntity(
                cep.getCep(),
                cep.getLogradouro(),
                cep.getComplemento(),
                cep.getBairro(),
                cep.getLocalidade(),
                cep.getUf(),
                cep.getIbge(),
                cep.getGia(),
                cep.getDdd(),
                cep.getSiafi()
        );

        long rowId = cepDao.insertCep(cepEntity);

        // Adiciona um log para sabermos no Logcat o que aconteceu
        if (rowId > 0) {
            Log.d("CepRepository", "CEP inserido com sucesso! Row ID: " + rowId);
        } else {
            Log.e("CepRepository", "Falha ao inserir o CEP no banco de dados.");
        }
    }

    @Override
    public List<Cep> getSavedCeps() {
        List<CepEntity> cepEntities = cepDao.getAllCeps();
        List<Cep> ceps = new ArrayList<>();
        // Mapeia de entidade de banco de dados para modelo de domínio
        for (CepEntity entity : cepEntities) {
            ceps.add(new Cep(
                    entity.getCep(),
                    entity.getLogradouro(),
                    entity.getComplemento(),
                    entity.getBairro(),
                    entity.getLocalidade(),
                    entity.getUf(),
                    entity.getIbge(),
                    entity.getGia(),
                    entity.getDdd(),
                    entity.getSiafi()
            ));
        }
        return ceps;
    }

    @Override
    public void deleteCep(Cep cep) {
        // Mapeia do objeto de domínio para o de entidade
        CepEntity cepEntity = new CepEntity(
                cep.getCep(),
                cep.getLogradouro(),
                cep.getComplemento(),
                cep.getBairro(),
                cep.getLocalidade(),
                cep.getUf(),
                cep.getIbge(),
                cep.getGia(),
                cep.getDdd(),
                cep.getSiafi()
        );
        cepDao.deleteCep(cepEntity);
    }
}