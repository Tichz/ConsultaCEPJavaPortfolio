package com.exemplo.consultacepjava.presentation.ui.saved;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.exemplo.consultacepjava.R;
import com.exemplo.consultacepjava.data.local.dao.CepDao;
import com.exemplo.consultacepjava.data.local.database.AppDatabase;
import com.exemplo.consultacepjava.data.remote.api.CepApiService;
import com.exemplo.consultacepjava.data.repository.CepRepositoryImpl;
import com.exemplo.consultacepjava.domain.repository.CepRepository;
import com.exemplo.consultacepjava.domain.usecase.DeleteCepUseCase;
import com.exemplo.consultacepjava.domain.usecase.GetSavedCepsUseCase;
import com.exemplo.consultacepjava.util.UrlsConstants;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class SavedCepsFragment extends Fragment {

    private SavedCepsViewModel viewModel;
    private SavedCepsAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_saved_ceps, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.saved_ceps_recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new SavedCepsAdapter(cep -> {
            viewModel.deleteCep(cep);
            Toast.makeText(getContext(), "CEP removido", Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(adapter);


        CepDao cepDao = AppDatabase.getInstance(requireContext()).cepDao();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(UrlsConstants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        CepApiService apiService = retrofit.create(CepApiService.class);

        CepRepository repository = new CepRepositoryImpl(apiService, cepDao);

        GetSavedCepsUseCase getSavedCepsUseCase = new GetSavedCepsUseCase(repository);
        DeleteCepUseCase deleteCepUseCase = new DeleteCepUseCase(repository);


        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() {
            @NonNull
            @Override
            public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
                if (modelClass.isAssignableFrom(SavedCepsViewModel.class)) {
                    return (T) new SavedCepsViewModel(getSavedCepsUseCase, deleteCepUseCase);
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }
        };

        this.viewModel = new ViewModelProvider(this, factory).get(SavedCepsViewModel.class);


        viewModel.savedCeps.observe(getViewLifecycleOwner(), ceps -> {
            adapter.setCeps(ceps);
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.loadSavedCeps();
    }
}