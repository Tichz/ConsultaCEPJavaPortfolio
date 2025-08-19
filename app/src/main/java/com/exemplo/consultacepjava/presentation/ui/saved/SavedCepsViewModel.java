package com.exemplo.consultacepjava.presentation.ui.saved;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.exemplo.consultacepjava.domain.model.Cep;
import com.exemplo.consultacepjava.domain.usecase.DeleteCepUseCase;
import com.exemplo.consultacepjava.domain.usecase.GetSavedCepsUseCase;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SavedCepsViewModel extends ViewModel {

    private final GetSavedCepsUseCase getSavedCepsUseCase;
    private final DeleteCepUseCase deleteCepUseCase;
    private final ExecutorService executor;

    private final MutableLiveData<List<Cep>> _savedCeps = new MutableLiveData<>();
    public LiveData<List<Cep>> savedCeps = _savedCeps;

    public SavedCepsViewModel(GetSavedCepsUseCase get, DeleteCepUseCase delete) {
        this.getSavedCepsUseCase = get;
        this.deleteCepUseCase = delete;
        this.executor = Executors.newSingleThreadExecutor();
    }

    public void loadSavedCeps() {
        executor.execute(() -> {
            List<Cep> ceps = getSavedCepsUseCase.execute();
            _savedCeps.postValue(ceps);
        });
    }

    public void deleteCep(Cep cep) {
        executor.execute(() -> {
            deleteCepUseCase.execute(cep);
            loadSavedCeps(); // Recarrega a lista após deletar
        });
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        executor.shutdown();
    }
}