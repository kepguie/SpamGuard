package com.supptic.spamguard.network;

import com.supptic.spamguard.model.RequeteAnalyse;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.model.MetriquesModele;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    // Vérifier l'état du serveur
    @GET("api/sante")
    Call<Object> verifierSante();

    // Récupérer les statistiques du modèle
    @GET("api/modele")
    Call<MetriquesModele> obtenirModele();

    // Analyser un SMS
    @POST("api/analyser")
    Call<ReponseAnalyse> analyserSMS(
        @Body RequeteAnalyse requete
    );
}