package com.exemplo.consultacepjava.presentation.ui.cep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.exemplo.consultacepjava.domain.model.Cep;
import com.exemplo.consultacepjava.domain.usecase.SaveCepUseCase;
import com.exemplo.consultacepjava.domain.usecase.SearchCepUseCase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CepViewModel extends ViewModel {

    private final SearchCepUseCase searchCepUseCase;
    private final SaveCepUseCase saveCepUseCase;
    private final ExecutorService executorService;

    private final MutableLiveData<Cep> _cepData = new MutableLiveData<>();
    public LiveData<Cep> cepData = _cepData;

    private final MutableLiveData<Boolean> _isLoading = new MutableLiveData<>();
    public LiveData<Boolean> isLoading = _isLoading;

    private final MutableLiveData<String> _error = new MutableLiveData<>();
    public LiveData<String> error = _error;
    private final MutableLiveData<Boolean> _cepSavedEvent = new MutableLiveData<>();
    public LiveData<Boolean> cepSavedEvent = _cepSavedEvent;

    public CepViewModel(SearchCepUseCase searchCepUseCase, SaveCepUseCase saveCepUseCase) {
        this.searchCepUseCase = searchCepUseCase;
        this.saveCepUseCase = saveCepUseCase;
        this.executorService = Executors.newSingleThreadExecutor();
    }

    public void searchCep(String cep) {
        if (cep == null || cep.length() != 8) {
            _error.postValue("CEP inválido");
            return;
        }

        _isLoading.postValue(true);
        _error.postValue(null);

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    Cep result = searchCepUseCase.execute(cep);
                    _cepData.postValue(result);
                } catch (Exception e) {
                    _error.postValue(e.getMessage());
                } finally {
                    _isLoading.postValue(false);
                }
            }
        });
    }

    public void saveCurrentCep() {
        Cep cepToSave = _cepData.getValue();
        if (cepToSave != null) {
            executorService.execute(() -> {
                try {
                    saveCepUseCase.execute(cepToSave);
                    _cepSavedEvent.postValue(true);
                } catch (Exception e) {
                    _error.postValue("Erro ao salvar CEP.");
                }
            });
        }
    }

    public void onCepSavedEventConsumed() {
        _cepSavedEvent.setValue(null);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        executorService.shutdown();
    }
}