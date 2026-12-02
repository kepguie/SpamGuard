package com.supptic.spamguard.repository;
import com.supptic.spamguard.model.MetriquesModele;
import com.supptic.spamguard.model.RequeteAnalyse;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.network.ApiService;
import com.supptic.spamguard.network.RetrofitClient;

import retrofit2.Call;

public class SpamRepository {

    private final ApiService apiService;

    public SpamRepository() {
        apiService = RetrofitClient.getApiService();
    }

    // Vérifier si le serveur est disponible
    public Call<Object> verifierSante() {
        return apiService.verifierSante();
    }

    // Récupérer les informations du modèle
    
    public Call<MetriquesModele> obtenirModele() {
    return apiService.obtenirModele();
}

    // Envoyer un SMS pour analyse
    public Call<ReponseAnalyse> analyserSMS(String texte) {

        RequeteAnalyse requete = new RequeteAnalyse(texte);

        return apiService.analyserSMS(requete);
    }
}