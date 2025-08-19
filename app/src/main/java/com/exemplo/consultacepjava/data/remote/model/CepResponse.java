package com.exemplo.consultacepjava.data.remote.model;

import com.google.gson.annotations.SerializedName;

public class CepResponse {

    @SerializedName("cep")
    private final String cep;

    @SerializedName("logradouro")
    private final String logradouro;

    @SerializedName("complemento")
    private final String complemento;

    @SerializedName("bairro")
    private final String bairro;

    @SerializedName("localidade")
    private final String localidade;

    @SerializedName("uf")
    private final String uf;

    @SerializedName("ibge")
    private final String ibge;

    @SerializedName("gia")
    private final String gia;

    @SerializedName("ddd")
    private final String ddd;

    @SerializedName("siafi")
    private final String siafi;

    // Construtor
    public CepResponse(
            String cep,
            String logradouro,
            String complemento,
            String bairro,
            String localidade,
            String uf,
            String ibge,
            String gia,
            String ddd,
            String siafi
    ) {
        this.cep = cep;
        this.logradouro = logradouro;
        this.complemento = complemento;
        this.bairro = bairro;
        this.localidade = localidade;
        this.uf = uf;
        this.ibge = ibge;
        this.gia = gia;
        this.ddd = ddd;
        this.siafi = siafi;
    }

    public String getCep() {
        return cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public String getLocalidade() {
        return localidade;
    }

    public String getUf() {
        return uf;
    }

    public String getIbge() {
        return ibge;
    }

    public String getGia() {
        return gia;
    }

    public String getDdd() {
        return ddd;
    }

    public String getSiafi() {
        return siafi;
    }

}