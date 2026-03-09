#!/bin/bash

BASE_URL="http://localhost:8080/api/livres"

echo "=== Test 1: GET - Récupérer tous les livres (liste vide) ==="
curl -X GET "$BASE_URL" -H "Content-Type: application/json"
echo -e "\n\n"

echo "=== Test 2: POST - Créer le premier livre ==="
LIVRE1=$(curl -X POST "$BASE_URL" \
  -H "Content-Type: application/json" \
  -d '{
    "titre": "Le Seigneur des Anneaux",
    "auteur": "J.R.R. Tolkien",
    "isbn": "978-2-253-04940-9",
    "description": "Une épopée fantastique incontournable",
    "prix": 25.99,
    "anneePublication": 1954
  }')
echo "$LIVRE1"
echo -e "\n\n"

echo "=== Test 3: POST - Créer le deuxième livre ==="
LIVRE2=$(curl -X POST "$BASE_URL" \
  -H "Content-Type: application/json" \
  -d '{
    "titre": "1984",
    "auteur": "George Orwell",
    "isbn": "978-2-07-036822-8",
    "description": "Un roman dystopique sur un régime totalitaire",
    "prix": 18.50,
    "anneePublication": 1949
  }')
echo "$LIVRE2"
echo -e "\n\n"

echo "=== Test 4: GET - Récupérer tous les livres (2 livres) ==="
curl -X GET "$BASE_URL" -H "Content-Type: application/json"
echo -e "\n\n"

echo "=== Test 5: GET - Récupérer un livre par ID (ID: 1) ==="
curl -X GET "$BASE_URL/1" -H "Content-Type: application/json"
echo -e "\n\n"

echo "=== Test 6: GET - Récupérer un livre inexistant (404) ==="
curl -X GET "$BASE_URL/999" -H "Content-Type: application/json"
echo -e "\n\n"

echo "=== Test 7: PUT - Mettre à jour un livre (ID: 1) ==="
curl -X PUT "$BASE_URL/1" \
  -H "Content-Type: application/json" \
  -d '{
    "titre": "Le Seigneur des Anneaux - Édition Spéciale",
    "auteur": "J.R.R. Tolkien",
    "isbn": "978-2-253-04940-9",
    "description": "Une épopée fantastique incontournable - Édition révisée",
    "prix": 29.99,
    "anneePublication": 1954
  }'
echo -e "\n\n"

echo "=== Test 8: PUT - Mettre à jour un livre inexistant (404) ==="
curl -X PUT "$BASE_URL/999" \
  -H "Content-Type: application/json" \
  -d '{
    "titre": "Livre inexistant",
    "auteur": "Auteur inconnu",
    "isbn": "000-0-000-00000-0",
    "description": "Ce livre n'\''existe pas",
    "prix": 0.00,
    "anneePublication": 2000
  }'
echo -e "\n\n"

echo "=== Test 9: DELETE - Supprimer un livre (ID: 2) ==="
curl -X DELETE "$BASE_URL/2" -H "Content-Type: application/json"
echo -e "\n\n"

echo "=== Test 10: DELETE - Supprimer un livre inexistant (404) ==="
curl -X DELETE "$BASE_URL/999" -H "Content-Type: application/json"
echo -e "\n\n"

echo "=== Test 11: GET - Vérifier les livres restants ==="
curl -X GET "$BASE_URL" -H "Content-Type: application/json"
echo -e "\n\n"
