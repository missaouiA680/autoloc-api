# Atelier 5 — API REST AutoLoc : notes techniques

## A. Endpoints

| Contrôleur | Verbe | Route | Service appelé | Succès | Erreurs |
|---|---|---|---|---|---|
| AgenceController | GET | /api/agences | findAll() | 200 | — |
| AgenceController | GET | /api/agences/{id} | findById(id) | 200 | 404 |
| AgenceController | POST | /api/agences | create(agence) | 201 | 400 |
| AgenceController | PUT | /api/agences/{id} | update(id, agence) | 200 | 404, 400 |
| AgenceController | DELETE | /api/agences/{id} | deleteById(id) | 204 | 404 |
| ClientController | GET | /api/clients | findAll() | 200 | — |
| ClientController | GET | /api/clients/{id} | findById(id) | 200 | 404 |
| ClientController | POST | /api/clients | create(client) | 201 | 400 |
| ClientController | PUT | /api/clients/{id} | update(id, client) | 200 | 404, 400 |
| ClientController | DELETE | /api/clients/{id} | deleteById(id) | 204 | 404 |
| EmployeController | GET | /api/employes | findAll() | 200 | — |
| EmployeController | GET | /api/employes/{id} | findById(id) | 200 | 404 |
| EmployeController | POST | /api/employes | create(employe) | 201 | 400 |
| EmployeController | PUT | /api/employes/{id} | update(id, employe) | 200 | 404, 400 |
| EmployeController | DELETE | /api/employes/{id} | deleteById(id) | 204 | 404 |
| VehiculeController | GET | /api/vehicules | findAll() | 200 | — |
| VehiculeController | GET | /api/vehicules/{id} | findById(id) | 200 | 404 |
| VehiculeController | POST | /api/vehicules | create(vehicule) | 201 | 400 |
| VehiculeController | PUT | /api/vehicules/{id} | update(id, vehicule) | 200 | 404, 400 |
| VehiculeController | DELETE | /api/vehicules/{id} | deleteById(id) | 204 | 404 |
| EquipementController | GET | /api/equipements | findAll() | 200 | — |
| EquipementController | GET | /api/equipements/{id} | findById(id) | 200 | 404 |
| EquipementController | POST | /api/equipements | create(equipement) | 201 | 400 |
| EquipementController | PUT | /api/equipements/{id} | update(id, equipement) | 200 | 404, 400 |
| EquipementController | DELETE | /api/equipements/{id} | deleteById(id) | 204 | 404 |
| ReservationController | GET | /api/reservations | findAll() | 200 | — |
| ReservationController | GET | /api/reservations/{id} | findById(id) | 200 | 404 |
| ReservationController | POST | /api/reservations | create(reservation) | 201 | 400 |
| ReservationController | PUT | /api/reservations/{id} | update(id, reservation) | 200 | 404, 400 |
| ReservationController | DELETE | /api/reservations/{id} | deleteById(id) | 204 | 404 |
| ContratController | GET | /api/contrats | findAll() | 200 | — |
| ContratController | GET | /api/contrats/{id} | findById(id) | 200 | 404 |
| ContratController | POST | /api/contrats | create(contrat) | 201 | 400 |
| ContratController | PUT | /api/contrats/{id} | update(id, contrat) | 200 | 404, 400 |
| ContratController | DELETE | /api/contrats/{id} | deleteById(id) | 204 | 404 |
| PaiementController | GET | /api/paiements | findAll() | 200 | — |
| PaiementController | GET | /api/paiements/{id} | findById(id) | 200 | 404 |
| MaintenanceController | GET | /api/maintenances | findAll() | 200 | — |
| MaintenanceController | GET | /api/maintenances/{id} | findById(id) | 200 | 404 |
| MaintenanceController | POST | /api/maintenances | create(maintenance) | 201 | 400 |
| MaintenanceController | PUT | /api/maintenances/{id} | update(id, maintenance) | 200 | 404, 400 |
| MaintenanceController | DELETE | /api/maintenances/{id} | deleteById(id) | 204 | 404 |

---

## B. Annotations Jackson

### Associations traitées

| Association | Annotation retenue | Justification |
|---|---|---|
| Contrat → Paiements (OneToMany) | `@JsonManagedReference("contrat-paiements")` | Composition : les paiements sont créés dans le JSON du contrat (cascade ALL). Jackson sérialise la liste normalement. |
| Paiement → Contrat (ManyToOne) | `@JsonBackReference("contrat-paiements")` | Côté enfant de la composition : Jackson ignore ce champ à la sérialisation pour éviter la boucle infinie. |
| Reservation → Contrat (OneToOne inverse) | `@JsonIgnore` | Enfant créé seul qui désigne son parent par identifiant ; la liste inverse n'est pas utile dans la réponse. |
| Vehicule → Maintenances (OneToMany) | `@JsonIgnore` | Liste inverse non nécessaire dans la réponse véhicule ; la maintenance référence le véhicule. |
| Vehicule → Equipements (ManyToMany) | `@JsonIgnore` | Liste inverse non nécessaire ; évite une boucle Vehicule→Equipement→Vehicule. |

### Différence entre @JsonBackReference et @JsonIgnore

- **`@JsonBackReference`** fait partie d'une paire avec `@JsonManagedReference`. Il indique le côté « enfant » d'une relation de composition : le champ n'est pas sérialisé, mais **peut être désérialisé** si nécessaire lors d'un POST. Il est lié à un nom de référence explicite.
- **`@JsonIgnore`** ignore le champ **dans les deux sens** (sérialisation et désérialisation). À utiliser quand on ne veut jamais exposer ni lire ce champ via JSON (ex. liste inverse d'une association où l'enfant est créé séparément).

---

## C. Postman et Swagger UI

### Postman
Postman sert à **tester** l'API : on envoie des requêtes HTTP et on vérifie les réponses (statut, corps JSON). Les requêtes sont rejouables et organisées en collections/dossiers. Par exemple, pour tester la cascade Contrat→Paiement, on a créé un POST `/api/contrats` avec des paiements imbriqués et vérifié que le GET `/api/paiements` les retournait sans création séparée.

### Swagger UI
Swagger UI sert à **documenter et explorer** l'API : il génère une interface web interactive synchronisée avec le code grâce à SpringDoc. Par exemple, en ouvrant `http://localhost:8081/api/swagger-ui.html`, on voit tous les endpoints groupés par `@Tag`, avec leurs paramètres, corps d'exemple et codes de réponse documentés par `@Operation` et `@ApiResponse`.

**Ils sont complémentaires** : Postman pour les tests et les scénarios d'erreur, Swagger UI pour la documentation vivante.

---

## D. Anomalies SonarQube for IDE

| # | Règle SonarQube | Explication | Correction apportée |
|---|---|---|---|
| 1 | `java:S6813` — Injection par attribut (`@Autowired` sur champ) | L'injection par champ (`@Autowired private IService service`) rend la classe difficile à tester unitairement et crée une dépendance cachée. SonarQube recommande l'injection par constructeur. | Remplacement par un constructeur explicite annoté `@Autowired` dans tous les contrôleurs : `private final IAgence agenceService; @Autowired public AgenceController(IAgence agenceService) { this.agenceService = agenceService; }` |
| 2 | `java:S1130` — Exception `RuntimeException` trop générique dans `throws` | Déclarer `throws RuntimeException` dans la signature est redondant et peu informatif. | Création de `ResourceNotFoundException extends RuntimeException` avec un message précis, traduite en 404 par le `GlobalExceptionHandler`. |
| 3 | `java:S1135` — TODO/FIXME laissés dans le code | Les commentaires `// TODO` oubliés polluent le code livré. | Suppression de tous les commentaires de ce type avant commit. |
| 4 | `java:S2095` — Entité JPA exposée directement dans l'API | Exposer les entités JPA révèle la structure interne de la base (champs techniques, associations Hibernate) et couple l'API au modèle de persistance. | Noté comme dette technique provisoire ; les DTO (Chapitre 10) élimineront ce couplage. |

---

## E. Questions de compréhension

**1. Quel composant reçoit toutes les requêtes, et comment retrouve-t-il la méthode du contrôleur à appeler ?**

Le `DispatcherServlet` reçoit toutes les requêtes HTTP. Il délègue à `HandlerMapping` (en particulier `RequestMappingHandlerMapping`) qui analyse les annotations `@RequestMapping`, `@GetMapping`, etc. sur les contrôleurs pour identifier la méthode à invoquer selon le verbe HTTP et l'URL.

**2. Pourquoi ContratController dépend-il de IContratService et non de ContratRepository ni de ContratServiceImpl ?**

Dépendre de l'interface `IContratService` respecte le principe d'inversion de dépendance (DIP) : le contrôleur ne connaît que le contrat (l'interface), pas l'implémentation. Cela permet de changer l'implémentation sans modifier le contrôleur, et facilite les tests unitaires par injection d'un mock. Dépendre de `ContratRepository` court-circuiterait la couche service (logique métier perdue) ; dépendre de `ContratServiceImpl` créerait un couplage fort à une classe concrète.

**3. Pourquoi un POST renvoie-t-il 201 et un DELETE 204 ? Pourquoi une ressource absente donne-t-elle 404 et non 500 ?**

- `201 Created` indique qu'une nouvelle ressource a été créée — sémantiquement plus précis que `200 OK`.
- `204 No Content` indique que l'opération a réussi mais qu'il n'y a rien à retourner dans le corps.
- `404 Not Found` est une erreur **client** (la ressource demandée n'existe pas) ; `500` est une erreur **serveur** non gérée. Le `GlobalExceptionHandler` intercepte `ResourceNotFoundException` et renvoie un 404 structuré au lieu de laisser Spring générer un 500 par défaut.

**4. Pourquoi PaiementController n'expose-t-il que des GET ? Quelle réponse reçoit un POST /api/paiements ?**

Les paiements sont une composition du contrat (`cascade = ALL`) : ils sont créés, modifiés et supprimés via le contrat. Exposer un POST `/api/paiements` créerait un paiement orphelin sans contrat. Un POST sur `/api/paiements` reçoit `405 Method Not Allowed` car aucune méthode POST n'est mappée sur ce contrôleur.

**5. Quels risques présente l'exposition directe des entités JPA ? Pourquoi Contrat.paiements utilise-t-il @JsonManagedReference alors que Agence.vehicules utilise @JsonIgnore ?**

Exposer les entités JPA directement révèle la structure interne de la base, les champs techniques Hibernate, et peut provoquer des boucles de sérialisation infinies (StackOverflowError). De plus, toute modification du modèle de données impacte l'API publique.

- `Contrat.paiements` utilise `@JsonManagedReference` car c'est une **composition** : les paiements sont créés dans le JSON du contrat (cascade ALL) et doivent apparaître dans la réponse du contrat. La paire Managed/Back évite la boucle tout en gardant la liste sérialisable.
- `Agence.vehicules` utilise `@JsonIgnore` car les véhicules sont des **entités indépendantes** créées séparément, qui référencent leur agence. La liste inverse côté agence n'est pas utile dans la réponse et provoquerait une boucle Agence→Vehicule→Agence.
