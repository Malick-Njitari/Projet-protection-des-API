# Guide du Système d'Audit

## Vue d'ensemble

Le système d'audit enregistre automatiquement toutes les modifications (création, mise à jour, suppression) de livres. Chaque action est tracée avec :
- **Date et heure** : Moment exact de l'action
- **Utilisateur** : Extrait du JWT token
- **Action** : Type d'opération (CREATE, UPDATE, DELETE)
- **Entité** : Type de ressource modifiée (LIVRE)
- **ID** : Identifiant de la ressource
- **Adresse IP** : Adresse IP du client
- **Détails** : Données complètes de l'action

## Architecture

### 1. Entité AuditLog
Stocke les informations d'audit dans la base de données.

### 2. Service AuditService
Enregistre les actions dans :
- La base de données (table `audit_logs`)
- Le fichier de log (`logs/audit.log`)

### 3. Aspect AOP (AuditAspect)
Intercepte automatiquement les appels aux méthodes du service LivreService et enregistre les actions.

### 4. Contrôleur AuditController
Fournit des endpoints pour consulter les logs d'audit.

## Fichier de log

**Localisation** : `logs/audit.log`

**Format** :
```
[2026-03-06 01:30:45] USER: admin | ACTION: CREATE | ENTITY: LIVRE | ID: 1 | IP: 127.0.0.1 | DETAILS: {"id":1,"titre":"Le Seigneur des Anneaux",...}
[2026-03-06 01:35:20] USER: admin | ACTION: UPDATE | ENTITY: LIVRE | ID: 1 | IP: 127.0.0.1 | DETAILS: {"id":1,"titre":"Le Seigneur des Anneaux - Édition Spéciale",...}
[2026-03-06 01:40:10] USER: admin | ACTION: DELETE | ENTITY: LIVRE | ID: 1 | IP: 127.0.0.1 | DETAILS: Livre supprimé
```

## Endpoints d'audit

### 1. Récupérer tous les logs d'audit

**Endpoint** : `GET /api/audit`

**Headers** :
```
Authorization: Bearer <token>
```

**Réponse (200 OK)** :
```json
[
  {
    "id": 1,
    "username": "admin",
    "action": "CREATE",
    "entityType": "LIVRE",
    "entityId": 1,
    "details": "{\"id\":1,\"titre\":\"Le Seigneur des Anneaux\",...}",
    "timestamp": "2026-03-06T01:30:45",
    "ipAddress": "127.0.0.1"
  },
  {
    "id": 2,
    "username": "admin",
    "action": "UPDATE",
    "entityType": "LIVRE",
    "entityId": 1,
    "details": "{\"id\":1,\"titre\":\"Le Seigneur des Anneaux - Édition Spéciale\",...}",
    "timestamp": "2026-03-06T01:35:20",
    "ipAddress": "127.0.0.1"
  }
]
```

### 2. Récupérer les logs d'un utilisateur

**Endpoint** : `GET /api/audit/user/{username}`

**Exemple** : `GET /api/audit/user/admin`

**Réponse (200 OK)** :
```json
[
  {
    "id": 1,
    "username": "admin",
    "action": "CREATE",
    "entityType": "LIVRE",
    "entityId": 1,
    "details": "{...}",
    "timestamp": "2026-03-06T01:30:45",
    "ipAddress": "127.0.0.1"
  }
]
```

### 3. Récupérer les logs par action

**Endpoint** : `GET /api/audit/action/{action}`

**Exemple** : `GET /api/audit/action/CREATE`

**Actions disponibles** :
- `CREATE` : Création de livre
- `UPDATE` : Mise à jour de livre
- `DELETE` : Suppression de livre

**Réponse (200 OK)** :
```json
[
  {
    "id": 1,
    "username": "admin",
    "action": "CREATE",
    "entityType": "LIVRE",
    "entityId": 1,
    "details": "{...}",
    "timestamp": "2026-03-06T01:30:45",
    "ipAddress": "127.0.0.1"
  }
]
```

### 4. Récupérer les logs par type d'entité

**Endpoint** : `GET /api/audit/entity/{entityType}`

**Exemple** : `GET /api/audit/entity/LIVRE`

**Réponse (200 OK)** :
```json
[
  {
    "id": 1,
    "username": "admin",
    "action": "CREATE",
    "entityType": "LIVRE",
    "entityId": 1,
    "details": "{...}",
    "timestamp": "2026-03-06T01:30:45",
    "ipAddress": "127.0.0.1"
  }
]
```

## Flux de test complet

### 1. Se connecter
```
POST /api/auth/login
Body: {"username":"admin","password":"password123"}
```
Copier le token reçu.

### 2. Créer un livre
```
POST /api/livres
Headers: Authorization: Bearer <token>
Body: {"titre":"Le Seigneur des Anneaux","auteur":"J.R.R. Tolkien","isbn":"978-2-253-04940-9","prix":25.99}
```
**Résultat** : Un log CREATE est enregistré.

### 3. Mettre à jour le livre
```
PUT /api/livres/1
Headers: Authorization: Bearer <token>
Body: {"titre":"Le Seigneur des Anneaux - Édition Spéciale","auteur":"J.R.R. Tolkien","isbn":"978-2-253-04940-9","prix":29.99}
```
**Résultat** : Un log UPDATE est enregistré.

### 4. Supprimer le livre
```
DELETE /api/livres/1
Headers: Authorization: Bearer <token>
```
**Résultat** : Un log DELETE est enregistré.

### 5. Consulter les logs
```
GET /api/audit
Headers: Authorization: Bearer <token>
```
**Résultat** : Vous verrez les 3 logs (CREATE, UPDATE, DELETE).

### 6. Consulter les logs de l'utilisateur
```
GET /api/audit/user/admin
Headers: Authorization: Bearer <token>
```
**Résultat** : Vous verrez tous les logs de l'utilisateur "admin".

### 7. Consulter les logs de création
```
GET /api/audit/action/CREATE
Headers: Authorization: Bearer <token>
```
**Résultat** : Vous verrez uniquement les logs de création.

## Fichier audit.log

Le fichier `logs/audit.log` contient tous les logs d'audit au format texte :

```
[2026-03-06 01:30:45] USER: admin | ACTION: CREATE | ENTITY: LIVRE | ID: 1 | IP: 127.0.0.1 | DETAILS: {"id":1,"titre":"Le Seigneur des Anneaux","auteur":"J.R.R. Tolkien","isbn":"978-2-253-04940-9","description":null,"prix":25.99,"anneePublication":null}

[2026-03-06 01:35:20] USER: admin | ACTION: UPDATE | ENTITY: LIVRE | ID: 1 | IP: 127.0.0.1 | DETAILS: {"id":1,"titre":"Le Seigneur des Anneaux - Édition Spéciale","auteur":"J.R.R. Tolkien","isbn":"978-2-253-04940-9","description":null,"prix":29.99,"anneePublication":null}

[2026-03-06 01:40:10] USER: admin | ACTION: DELETE | ENTITY: LIVRE | ID: 1 | IP: 127.0.0.1 | DETAILS: Livre supprimé
```

## Gestion des fichiers de log

### Rotation des logs
- **Taille maximale** : 10 MB
- **Historique** : 30 jours

Quand le fichier atteint 10 MB, il est archivé et un nouveau fichier est créé.

### Localisation des fichiers archivés
```
logs/audit.log.1
logs/audit.log.2
logs/audit.log.3
...
```

## Sécurité

### Authentification requise
Tous les endpoints d'audit nécessitent une authentification JWT valide.

### Traçabilité complète
Chaque action enregistre :
- L'utilisateur qui a effectué l'action
- L'adresse IP du client
- La date et l'heure exactes
- Les données complètes de l'action

### Immuabilité
Les logs d'audit ne peuvent pas être modifiés ou supprimés directement. Ils sont stockés dans la base de données et le fichier de log.

## Dépannage

### Le fichier audit.log n'existe pas
- Vérifiez que le dossier `logs/` existe
- Vérifiez les permissions d'écriture
- Effectuez une action (créer/modifier/supprimer un livre) pour générer un log

### Les logs ne s'affichent pas
- Vérifiez que vous êtes authentifié
- Vérifiez que le token JWT est valide
- Vérifiez que vous avez effectué une action

### Erreur lors de la consultation des logs
- Vérifiez que vous êtes authentifié
- Vérifiez que le token JWT n'a pas expiré
- Vérifiez que l'endpoint est correct
