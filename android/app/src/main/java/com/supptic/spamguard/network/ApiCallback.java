package com.supptic.spamguard.network;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public abstract class ApiCallback<T> implements Callback<T> {

    public abstract void onSuccess(T data);

    public abstract void onError(String message);

    @Override
    public final void onResponse(
            Call<T> call,
            Response<T> response) {

        if (response.isSuccessful()) {

            if (response.body() != null) {
                onSuccess(response.body());
            } else {
                onError("Le serveur a renvoyé une réponse vide.");
            }

        } else {
            onError("Erreur du serveur : HTTP "
                    + response.code());
        }
    }

    @Override
    public final void onFailure(
            Call<T> call,
            Throwable throwable) {

        onError("Erreur de connexion : "
                + throwable.getMessage());
    }
}