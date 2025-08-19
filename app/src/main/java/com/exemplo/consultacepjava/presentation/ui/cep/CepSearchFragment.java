package com.exemplo.consultacepjava.presentation.ui.cep;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull; // Padronizado para a anotação do AndroidX
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.exemplo.consultacepjava.R;
import com.exemplo.consultacepjava.data.local.dao.CepDao;
import com.exemplo.consultacepjava.data.local.database.AppDatabase;
import com.exemplo.consultacepjava.data.remote.api.CepApiService;
import com.exemplo.consultacepjava.data.repository.CepRepositoryImpl;
import com.exemplo.consultacepjava.domain.usecase.SaveCepUseCase;
import com.exemplo.consultacepjava.domain.usecase.SearchCepUseCase;
import com.exemplo.consultacepjava.util.UrlsConstants;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class CepSearchFragment extends Fragment {

    private CepViewModel cepViewModel;

    private EditText cepInput;
    private Button searchButton;
    private Button saveButton;
    private ProgressBar loadingIndicator;
    private TextView cepResult;
    private TextView cepError;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_cep_search, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        cepInput = view.findViewById(R.id.cep_input);
        searchButton = view.findViewById(R.id.search_button);
        saveButton = view.findViewById(R.id.save_button);
        loadingIndicator = view.findViewById(R.id.loading_indicator);
        cepResult = view.findViewById(R.id.cep_result);
        cepError = view.findViewById(R.id.cep_error);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(UrlsConstants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        CepApiService apiService = retrofit.create(CepApiService.class);
        CepDao cepDao = AppDatabase.getInstance(requireContext()).cepDao();
        CepRepositoryImpl repository = new CepRepositoryImpl(apiService, cepDao);
        SearchCepUseCase searchUseCase = new SearchCepUseCase(repository);
        SaveCepUseCase saveUseCase = new SaveCepUseCase(repository);

        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() {
            @NonNull
            @Override
            public <T extends androidx.lifecycle.ViewModel> T create(@NonNull Class<T> modelClass) {
                return (T) new CepViewModel(searchUseCase, saveUseCase);
            }
        };
        cepViewModel = new ViewModelProvider(this, factory).get(CepViewModel.class);

        setupObservers();

        setupClickListeners();
    }

    private void setupObservers() {
        cepViewModel.isLoading.observe(getViewLifecycleOwner(), isLoading -> {
            loadingIndicator.setVisibility(isLoading ? View.VISIBLE : View.GONE);
            searchButton.setEnabled(!isLoading);
        });

        cepViewModel.cepData.observe(getViewLifecycleOwner(), cep -> {
            if (cep != null) {
                String resultText = "\nCEP: " + cep.getCep()
                        + "\nLogradouro: " + cep.getLogradouro()
                        + "\nComplemento: " + cep.getComplemento()
                        + "\nLocalidade: " + cep.getLocalidade() + " - " + cep.getUf()
                        + "\nIBGE: " + cep.getIbge()
                        + "\nGIA: " + cep.getGia()
                        + "\nDDD: " + cep.getDdd()
                        + "\nSIAFI: " + cep.getSiafi();
                cepResult.setText(resultText);
                cepResult.setVisibility(View.VISIBLE);
                saveButton.setVisibility(View.VISIBLE);
                cepError.setVisibility(View.GONE);
            } else {
                saveButton.setVisibility(View.GONE);
            }
        });

        cepViewModel.error.observe(getViewLifecycleOwner(), error -> {
            if (error != null && !error.isEmpty()) {
                cepError.setText(error);
                cepError.setVisibility(View.VISIBLE);
                cepResult.setVisibility(View.GONE);
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            } else {
                cepError.setVisibility(View.GONE);
            }
        });

        // NOVO OBSERVER: Ouve o evento de sucesso ao salvar
        cepViewModel.cepSavedEvent.observe(getViewLifecycleOwner(), saved -> {
            if (saved != null && saved) {
                Toast.makeText(requireContext(), "CEP salvo com sucesso!", Toast.LENGTH_SHORT).show();
                saveButton.setEnabled(false); // Desabilita o botão após salvar
                cepViewModel.onCepSavedEventConsumed(); // Avisa o ViewModel que o evento foi consumido
            }
        });
    }

    private void setupClickListeners() {
        searchButton.setOnClickListener(v -> {
            cepResult.setVisibility(View.GONE);
            saveButton.setVisibility(View.GONE);
            saveButton.setEnabled(true); // Reabilita o botão para a próxima busca
            cepError.setVisibility(View.GONE);

            String cep = cepInput.getText().toString();
            cepViewModel.searchCep(cep);
        });

        // NOVO LISTENER: Adicionado para o botão salvar
        saveButton.setOnClickListener(v -> {
            cepViewModel.saveCurrentCep();
        });
    }
}