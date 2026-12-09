# Réponses - Partie Finale (MBOUKEM KEPGUIE VANIEL IR )

## Partie A

Réponse de /api/sante ouverte dans le navigateur (PC et téléphone) : {"statut":"ok"}

| Méthode | URL | Corps envoyé (JSON) | Code HTTP | Réponse (JSON) |
|---|---|---|---|---|
| GET | /api/sante | aucun | 200 | {"statut": "ok"} |
| GET | /api/modele | aucun | 200 | {"algorithme": "Naive Bayes", "exactitude": 0.9874, "precision_spam": 0.9927, "rappel_spam": 0.9128, "f1_spam": 0.951, "nb_entrainement": 4459, "nb_test": 1115, "date_entrainement": "2026-11-11 19:17"} |
| POST | /api/analyser | {"texte": "Congratulations! You won a free iPhone. Click here to claim"} | 200 | (votre réponse : spam, label, probabilite_spam) |
| POST | /api/analyser (texte vide) | {"texte": " "} | (votre code) | (votre réponse) |

- Interface Java qui décrit les appels : ApiService (package network)
- Classe Java qui correspond à la réponse de /api/analyser : ReponseAnalyse (package model)


## Partie B

- Message d'erreur sans le / final dans BASE_URL :
  `java.lang.IllegalArgumentException: baseUrl must end in /: https://spamguard.sikapal.org`

  L'application plante dès le lancement : `MainActivity.onCreate` crée l'`AnalyseViewModel`, qui crée l'`AnalyseRepository`, qui appelle `RetrofitClient.getApi()`. Retrofit vérifie alors l'URL de base et refuse celle qui ne se termine pas par `/`. J'ai corrigé en écrivant `"https://spamguard.sikapal.org/"`.