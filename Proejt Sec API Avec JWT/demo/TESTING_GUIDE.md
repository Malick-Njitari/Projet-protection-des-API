# Guide de Test de l'API Livre

## Prérequis

- Java 17 ou supérieur installé
- Postman ou un client REST (curl, Insomnia, etc.)
- L'application Spring Boot en cours d'exécution sur `http://localhost:8080`

## Démarrer l'application

```bash
cd demo/demo
./gradlew bootRun
```

L'application démarre sur `http://localhost:8080`

## Endpoints disponibles

### 1. GET - Récupérer tous les livres

**URL:** `GET http://localhost:8080/api/livres`

**Réponse (200 OK):**
```json
[
  {
    "id": 1,
    "titre": "Le Seigneur des Anneaux",
    "auteur": "J.R.R. Tolkien",
    "isbn": "978-2-253-04940-9",
    "description": "Une épopée fantastique incontournable",
    "prix": 25.99,
    "anneePublication": 1954
  }
]
```

---

### 2. POST - Créer un nouveau livre

**URL:** `POST http://localhost:8080/api/livres`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
  "titre": "Le Seigneur des Anneaux",
  "auteur": "J.R.R. Tolkien",
  "isbn": "978-2-253-04940-9",
  "description": "Une épopée fantastique incontournable",
  "prix": 25.99,
  "anneePublication": 1954
}
```

**Réponse (201 Created):**
```json
{
  "id": 1,
  "titre": "Le Seigneur des Anneaux",
  "auteur": "J.R.R. Tolkien",
  "isbn": "978-2-253-04940-9",
  "description": "Une épopée fantastique incontournable",
  "prix": 25.99,
  "anneePublication": 1954
}
```

---

### 3. GET - Récupérer un livre par ID

**URL:** `GET http://localhost:8080/api/livres/1`

**Réponse (200 OK):**
```json
{
  "id": 1,
  "titre": "Le Seigneur des Anneaux",
  "auteur": "J.R.R. Tolkien",
  "isbn": "978-2-253-04940-9",
  "description": "Une épopée fantastique incontournable",
  "prix": 25.99,
  "anneePublication": 1954
}
```

**Réponse (404 Not Found) - si le livre n'existe pas:**
```json
{
  "status": 404,
  "message": "Livre non trouvé avec l'id: 999",
  "path": "/api/livres/999",
  "timestamp": "2026-03-05T10:30:45.123456"
}
```

---

### 4. PUT - Mettre à jour un livre

**URL:** `PUT http://localhost:8080/api/livres/1`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
  "titre": "Le Seigneur des Anneaux - Édition Spéciale",
  "auteur": "J.R.R. Tolkien",
  "isbn": "978-2-253-04940-9",
  "description": "Une épopée fantastique incontournable - Édition révisée",
  "prix": 29.99,
  "anneePublication": 1954
}
```

**Réponse (200 OK):**
```json
{
  "id": 1,
  "titre": "Le Seigneur des Anneaux - Édition Spéciale",
  "auteur": "J.R.R. Tolkien",
  "isbn": "978-2-253-04940-9",
  "description": "Une épopée fantastique incontournable - Édition révisée",
  "prix": 29.99,
  "anneePublication": 1954
}
```

**Réponse (404 Not Found) - si le livre n'existe pas:**
```json
{
  "status": 404,
  "message": "Livre non trouvé avec l'id: 999",
  "path": "/api/livres/999",
  "timestamp": "2026-03-05T10:30:45.123456"
}
```

---

### 5. DELETE - Supprimer un livre

**URL:** `DELETE http://localhost:8080/api/livres/1`

**Réponse (204 No Content)** - Pas de body

**Réponse (404 Not Found) - si le livre n'existe pas:**
```json
{
  "status": 404,
  "message": "Livre non trouvé avec l'id: 999",
  "path": "/api/livres/999",
  "timestamp": "2026-03-05T10:30:45.123456"
}
```

---

## Scénario de test complet

1. **Créer 2 livres** avec POST
2. **Récupérer tous les livres** avec GET (devrait retourner 2 livres)
3. **Récupérer un livre spécifique** avec GET /api/livres/1
4. **Mettre à jour le livre 1** avec PUT
5. **Supprimer le livre 2** avec DELETE
6. **Récupérer tous les livres** avec GET (devrait retourner 1 livre)
7. **Tenter de récupérer un livre inexistant** avec GET /api/livres/999 (devrait retourner 404)

---

## Importer la collection Postman

1. Ouvrir Postman
2. Cliquer sur "Import"
3. Sélectionner le fichier `postman_collection.json`
4. Exécuter les requêtes dans l'ordre

---

## Codes HTTP retournés

| Code | Signification |
|------|---------------|
| 200 | OK - Requête réussie |
| 201 | Created - Ressource créée |
| 204 | No Content - Suppression réussie |
| 404 | Not Found - Ressource non trouvée |
| 500 | Internal Server Error - Erreur serveur |

---

## Console H2

Vous pouvez accéder à la console H2 pour visualiser les données :

**URL:** `http://localhost:8080/h2-console`

**Paramètres de connexion:**
- JDBC URL: `jdbc:h2:mem:testdb`
- User Name: `sa`
- Password: (laisser vide)
