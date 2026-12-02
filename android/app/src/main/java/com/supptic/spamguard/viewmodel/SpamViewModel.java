package com.supptic.spamguard.viewmodel;

import com.supptic.spamguard.model.MetriquesModele;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.network.ApiCallback;
import com.supptic.spamguard.repository.SpamRepository;

public class SpamViewModel extends ViewModel {
    private final MutableLiveData<MetriquesModele> metriques = new MutableLiveData<>();
    private final MutableLiveData<Boolean> chargementMetriques = new MutableLiveData<>(false); 
    private final SpamRepository repository;

    private final MutableLiveData<ReponseAnalyse> resultat =
            new MutableLiveData<>();

    private final MutableLiveData<Boolean> chargement =
            new MutableLiveData<>(false);

    private final MutableLiveData<String> erreur =
            new MutableLiveData<>();

    public SpamViewModel() {
        repository = new SpamRepository();
    }

    public MutableLiveData<ReponseAnalyse> getResultat() {
        return resultat;
    }

    public MutableLiveData<Boolean> getChargement() {
        return chargement;
    }

    public MutableLiveData<String> getErreur() {
        return erreur;
    }

    public void analyserSMS(String texte) {

        if (texte == null || texte.trim().isEmpty()) {
            erreur.setValue("Veuillez saisir un SMS.");
            return;
        }
        public LiveData<MetriquesModele> getMetriques() {
    return metriques;
}

public LiveData<Boolean> getChargementMetriques() {
    return chargementMetriques;
}

public void chargerMetriques() {
    chargementMetriques.setValue(true);

    repository.obtenirModele().enqueue(new ApiCallback<MetriquesModele>() {
        @Override
        public void onSuccess(MetriquesModele data) {
            metriques.postValue(data);
            chargementMetriques.postValue(false);
        }

        @Override
        public void onError(String message) {
            erreur.postValue(message);
            chargementMetriques.postValue(false);
        }
    });
}
// Vérifier si le serveur est disponible
    public void verifierServeur() {

        repository.verifierSante().enqueue(
            new ApiCallback<Object>() {

                @Override
                public void onSuccess(Object data) {
                    erreur.postValue(null);
                }

                @Override
                public void onError(String message) {
                    erreur.postValue(message);
                }
            }
        );
    }
        if (texte.trim().length() > 1000) {
            erreur.setValue("Le SMS ne doit pas dépasser 1000 caractères.");
            return;
        }

        chargement.setValue(true);
        erreur.setValue(null);

        repository.analyserSMS(texte.trim()).enqueue(
            new ApiCallback<ReponseAnalyse>() {

                @Override
                public void onSuccess(ReponseAnalyse data) {
                    resultat.postValue(data);
                    chargement.postValue(false);
                }

                @Override
                public void onError(String message) {
                    erreur.postValue(message);
                    chargement.postValue(false);
                }
            }
        );
    }
}