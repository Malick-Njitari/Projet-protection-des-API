# Guide de Sécurisation JWT de l'API Livre

## Vue d'ensemble

L'API est maintenant sécurisée avec JWT (JSON Web Token). Seuls les utilisateurs authentifiés peuvent créer, modifier ou supprimer des livres. La consultation reste publique.

## Architecture de sécurité

### 1. Authentification (Endpoint `/api/auth/login`)
- Les utilisateurs se connectent avec leurs identifiants
- Un JWT token est généré et retourné
- Le token expire après 24 heures

### 2. Validation JWT
- Chaque requête POST, PUT, DELETE doit inclure le header `Authorization: Bearer <token>`
- Le filtre JWT valide le token avant de traiter la requête
- Si le token est invalide ou manquant, une erreur 401 est retournée

### 3. Gestion des erreurs
- **401 Unauthorized** : Token manquant ou invalide
- **403 Forbidden** : Accès refusé (permissions insuffisantes)
- **404 Not Found** : Ressource non trouvée

## Flux de test complet

### Étape 1 : Créer un utilisateur (Inscription)

**Endpoint :** `POST /api/auth/register`

**Body :**
```json
{
  "username": "admin",
  "password": "password123",
  "email": "admin@example.com"
}
```

**Réponse (201 Created) :**
```
Utilisateur créé avec succès
```

### Étape 2 : Se connecter (Login)

**Endpoint :** `POST /api/auth/login`

**Body :**
```json
{
  "username": "admin",
  "password": "password123"
}
```

**Réponse (200 OK) :**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTY0NjU0MzIwMCwiZXhwIjoxNjQ2NjI5NjAwfQ.signature",
  "type": "Bearer",
  "expiresIn": 86400
}
```

**Copier le token pour les prochaines étapes**

### Étape 3 : Consulter les livres (Public - pas de token requis)

**Endpoint :** `GET /api/livres`

**Réponse (200 OK) :**
```json
[]
```

### Étape 4 : Créer un livre (Authentification requise)

**Endpoint :** `POST /api/livres`

**Headers :**
```
Authorization: Bearer <votre_token>
Content-Type: application/json
```

**Body :**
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

**Réponse (201 Created) :**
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

### Étape 5 : Tester sans token (Erreur 401)

**Endpoint :** `POST /api/livres` (sans header Authorization)

**Réponse (401 Unauthorized) :**
```json
{
  "status": 401,
  "message": "Accès non autorisé. JWT token manquant ou invalide.",
  "path": "/api/livres",
  "timestamp": "2026-03-06T01:15:30.123456"
}
```

### Étape 6 : Mettre à jour un livre (Authentification requise)

**Endpoint :** `PUT /api/livres/1`

**Headers :**
```
Authorization: Bearer <votre_token>
Content-Type: application/json
```

**Body :**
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

**Réponse (200 OK) :**
```json
{
  "id": 1,
  "titre": "Le Seigneur des Anneaux - Édition Spéciale",
  ...
}
```

### Étape 7 : Supprimer un livre (Authentification requise)

**Endpoint :** `DELETE /api/livres/1`

**Headers :**
```
Authorization: Bearer <votre_token>
```

**Réponse (204 No Content)**

## Codes HTTP retournés

| Code | Signification |
|------|---------------|
| 200 | OK - Requête réussie |
| 201 | Created - Ressource créée |
| 204 | No Content - Suppression réussie |
| 401 | Unauthorized - Token manquant ou invalide |
| 403 | Forbidden - Accès refusé |
| 404 | Not Found - Ressource non trouvée |
| 500 | Internal Server Error - Erreur serveur |

## Sécurité du JWT

### Génération du token
- Algorithme : HS256 (HMAC SHA-256)
- Durée de vie : 24 heures (86400 secondes)
- Clé secrète : Configurée dans `application.properties`

### Validation du token
- Vérification de la signature
- Vérification de l'expiration
- Extraction du username

### Bonnes pratiques
1. **Ne jamais exposer le token** dans les logs ou les URLs
2. **Utiliser HTTPS** en production
3. **Stocker le token** de manière sécurisée côté client
4. **Renouveler le token** avant expiration
5. **Révoquer le token** lors de la déconnexion

## Endpoints sécurisés

| Méthode | Endpoint | Authentification | Description |
|---------|----------|------------------|-------------|
| GET | /api/livres | ❌ Non | Récupérer tous les livres |
| GET | /api/livres/{id} | ❌ Non | Récupérer un livre |
| POST | /api/livres | ✅ Oui | Créer un livre |
| PUT | /api/livres/{id} | ✅ Oui | Mettre à jour un livre |
| DELETE | /api/livres/{id} | ✅ Oui | Supprimer un livre |
| POST | /api/auth/register | ❌ Non | Créer un compte |
| POST | /api/auth/login | ❌ Non | Se connecter |

## Dépannage

### "Token manquant ou invalide"
- Vérifiez que le header `Authorization` est présent
- Vérifiez que le format est `Bearer <token>`
- Vérifiez que le token n'a pas expiré

### "Accès refusé"
- Vérifiez que vous êtes authentifié
- Vérifiez que votre token est valide

### "Utilisateur non trouvé"
- Vérifiez que l'utilisateur existe
- Vérifiez l'orthographe du username
