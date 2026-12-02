# SpamGuard - Contrat de l'API

## 1. Vérifier l'état de l'API

GET /api/sante

Réponse :
{
  "statut": "ok"
}

## 2. Récupérer les informations du modèle

GET /api/modele

Réponse :
{
  "algorithme": "...",
  "exactitude": 0.0,
  "precision_spam": 0.0,
  "rappel_spam": 0.0,
  "f1_spam": 0.0,
  "nb_entrainement": 0,
  "nb_test": 0,
  "date_entrainement": "..."
}

## 3. Analyser un SMS

POST /api/analyser

Corps de la requête :
{
  "texte": "Votre message à analyser"
}

Réponse :
{
  "spam": false,
  "label": "ham",
  "probabilite_spam": 0.0
}