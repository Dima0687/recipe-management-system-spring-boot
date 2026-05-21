<div align=center>

# Recipe Management System (Spring Boot)

</div>

<p align=center>
<img src="./recipe_management_system.png" style="align: center; height: 350px; width: 350px" alt="Recipe Management System API Layout">
</p>

#

<details>
<summary>German</summary>

###

Ein robustes, voll funktionsfähiges REST-API-Backend für ein Rezeptverwaltungssystem. Die Anwendung wurde mit modernen Spring-Boot-4.x- und Spring-Security-7.x-Konzepten umgesetzt und ermöglicht das Registrieren von Benutzern, das kollaborative Verwalten von Rezepten sowie eine performante, datenbankgestützte Suche.
Dieses Projekt wurde als fortgeschrittenes Abschlussprojekt auf Hyperskill (JetBrains Academy) entwickelt, um die Enterprise-Anwendungsentwicklung in Java zu vertiefen.

<div align=center>

## Zu der App & Features
</div>

- **Vollständige CRUD-Architektur:** Erstellen, Lesen, Aktualisieren und Löschen von komplexen Rezeptstrukturen.
- **Datenbankgestützte Persistenz:** Alle Daten werden permanent über ein relationales Modell mittels **Spring Data JPA** in einer H2-File-Datenbank gesichert.
- **Erweiterte Validierung (Jakarta Validation):** Automatische Prüfung aller eingehenden payloads (z. B. dürfen Zutaten/Anweisungen nicht leer sein, E-Mails müssen syntaktisch korrekt sein und Passwörter mindestens 8 Zeichen lang).
- **Automatisches JPA-Auditing:** Rezepte tracken über `@LastModifiedDate` vollautomatisch ihren Erstellungs- bzw. Aktualisierungszeitpunkt.
- **Smarte Such-Endpunkte:** Case-insensitive Suche nach Rezepten anhand von Kategorien oder Namensfragmenten, sortiert nach Aktualität (neueste zuerst).
- **Effiziente DTO-Projektionen:** Über Spring Data JPA-Projektionen (`RecipeDTO` Interface) werden bei Such- und Abrufanfragen nur die benötigten Daten aus der Datenbank geladen - die Autoren-ID bleibt intern geschützt.

<div align=center>

## Die Evolution des Projekts (Phasen 1-5)
</div>

Das Projekt wurde inkrementell über 5 Stufen hinweg von einer simplen In-Memory-Struktur zu einer sicheren Enterprise-Anwendung ausgebaut:
1. **Phase 1 (Single Recipe):** Implementierung einer einfachen REST-In-Memory-Struktur, die nur ein einziges Rezept gleichzeitig halten und überschreiben konnte.
2. **Phase 2 (Multiple Recipes):** Umstellung des Modells auf Arrays für Zutaten und Schritte sowie Zuweisung von dynamischen, eindeutigen IDs.
3. **Phase 3 (Persistent Store & Validation):** Anbindung der H2-Datenbank (`jdbc:h2:file:../recipes_db`) und Integration von `@NotBlank` und `@NotEmpty` Validierungsketten.
4. **Phase 4 (Sort & Update):** Implementierung des `PUT`-Updates sowie komplexer JPQL-Query-Methoden zur relationalen Suche und Sortierung.
5. **Phase 5 (Security & Multi-User):** Integration von **Spring Security**. Registrierungsprozess mit passwortverschlüsselnden `BCryptPasswordEncoder`-Verfahren und Absicherung aller Endpunkte via HTTP Basic Auth.

<div align=center>

## Das Sicherheitskonzept: Ownership & Authentifizierung
</div>

Das Herzstück der finalen Version ist das Rechtemanagement:

1. **Rollen & Zugriff:** Nicht-registrierte Nutzer haben ausschließlich Zugriff auf den Registrierungs-Endpunkt (`/api/register`). Alle Rezept-Operationen erfordern eine HTTP-Basic-Authentifizierung.
2. **Der User-Details-Adapter:** Über das `AccountDetailsService` und den `UserDetailsAdapter` dockt das System direkt an die JPA-Datenbank an, um User-Entitäten (`Account`) zur Laufzeit in Security-Prinzipale umzuwandeln.
3. **Autoren-Schutz (Ownership):** Rezepte sind über eine `@ManyToOne`-Beziehung fest an ihren Ersteller gebunden. Beim Versuch eines Updates (`PUT`) oder einer Löschung (`DELETE`) prüft das System den aktuell authentifizierten Nutzer (`@AuthenticationPrincipal`) gegen den Autor des Rezepts. Stimmen diese nicht überein, blockiert die Business-Logik das Vorhaben und wirft über eine `ResponseStatusException` sofort einen **403 Forbidden**-Fehler.

<div align=center>

## Endpunkt-Übersicht (API Spezifikation)
</div>

| Methode | Endpunkt | Authentifizierung | Beschreibung | Status-Codes |
|---|---|---|---|---|
| **POST** | `/api/register` | Nein | Registriert einen neuen Account (E-Mail & Passwort). Passwort wird via BCrypt gehasht. | `200 OK`, `400 Bad Request` |
| **POST** | `/api/recipe/new` | Ja (User) | Erstellt ein neues Rezept. Der eingeloggte User wird als Autor hinterlegt. | `200 OK`, `400 Bad Request` |
| **GET** | `/api/recipe/{id}` | Ja (User) | Gibt das Rezept mit der passenden ID zurück. | `200 OK`, `404 Not Found` |
| **PUT** | `/api/recipe/{id}` | Ja (Nur Autor) | Aktualisiert ein bestehendes Rezept und setzt das Update-Datum neu. | `204 No Content`, `400 BR`, `403 Forbidden`, `404 NF` |
| **DELETE**| `/api/recipe/{id}` | Ja (Nur Autor) | Löscht das Rezept dauerhaft aus der Datenbank. | `204 No Content`, `403 Forbidden`, `404 NF` |
| **GET** | `/api/recipe/search/`| Ja (User) | Sucht nach Rezepten. Parameter (exklusiv): `?category=...` oder `?name=...`. Sortiert nach Datum (absteigend). | `200 OK`, `400 Bad Request` |

<div align=center>

## Wie kann ich diese testen?
</div>

- `git clone git@github.com:Dima0687/recipe-management-system-spring-boot.git`
- Öffne das Projekt in deiner favorisierten IDE (z.B. IntelliJ IDEA).
- Stelle sicher, dass die `application.properties` die H2-Datenbankdatei korrekt referenziert.
- Führe die Hauptklasse `RecipeManagementSystemSpringBootApplication` aus.
- Nutze ein Tool wie **Postman**, um die Endpunkte zu testen. 
> **Wichtig für Postman:** Bei POST/PUT/DELETE-Anfragen an geschützte Endpunkte musst du im Reiter **Authorization** den Typ *Basic Auth* wählen und die E-Mail sowie das Passwort eines zuvor via `/api/register` registrierten Nutzers eintragen!

<div align=center>

## Fazit

</div>

Dieses Projekt bot eine exzellente Praxisübung, um die Brücke zwischen relationalen Datenbankbeziehungen und modernen Sicherheitsstandards zu schlagen. Die größte Herausforderung lag im feingranularen Zusammenspiel der Spring-Security-6-Filterketten mit den domänenspezifischen Validierungen der Business-Logik. Das Resultat ist eine saubere, testgetriebene und erweiterbare REST-Architektur.

</br>
</br>
</details>

<details open>
<summary>English</summary>

###

A robust, fully functional REST API backend for a Recipe Management System. The application is built using modern Spring Boot 4.x and Spring Security 7.x concepts, enabling user registration, collaborative recipe management, and high-performance database-driven searching.
This project was developed as an advanced capstone project on Hyperskill (JetBrains Academy) to deepen enterprise application development skills in Java.

<div align=center>

## About the app & Features
</div>

- **Full CRUD Architecture:** Create, read, update, and delete complex recipe structures.
- **Database-Driven Persistence:** All data is permanently secured via a relational model using **Spring Data JPA** within an H2 file-based database.
- **Advanced Validation (Jakarta Validation):** Automatic validation of incoming payloads (e.g., ingredients/directions cannot be empty, emails must be syntactically correct, and passwords must be at least 8 characters long).
- **Automated JPA Auditing:** Recipes automatically track their creation or update timestamps using `@LastModifiedDate`.
- **Smart Search Endpoints:** Case-insensitive searching for recipes by category or name fragments, sorted by latest update (newest first).
- **Efficient DTO Projections:** Leveraging Spring Data JPA projections (`RecipeDTO` interface) ensures only necessary data is fetched from the database, keeping the author ID internally protected.

<div align=center>

## Project Evolution (Phases 1-5)
</div>

The project was built incrementally across 5 distinct stages, evolving from a simple in-memory structure to a secure enterprise application:
1. **Phase 1 (Single Recipe):** Implementation of a basic REST in-memory structure capable of holding and overwriting only one recipe at a time.
2. **Phase 2 (Multiple Recipes):** Migration of the data structure to arrays for ingredients and directions, alongside assigning dynamic, unique IDs.
3. **Phase 3 (Persistent Store & Validation):** Integration of the H2 database (`jdbc:h2:file:../recipes_db`) and setup of `@NotBlank` and `@NotEmpty` validation constraints.
4. **Phase 4 (Sort & Update):** Implementation of the `PUT` update operation as well as complex JPQL query methods for relational searching and sorting.
5. **Phase 5 (Security & Multi-User):** Integration of **Spring Security**. Secure registration with password hashing via `BCryptPasswordEncoder` and endpoint protection via HTTP Basic Auth.

<div align=center>

## Security Architecture: Ownership & Authentication
</div>

The core of the final version revolves around permission management:

1. **Roles & Access:** Unregistered users have access strictly to the registration endpoint (`/api/register`). All recipe operations require HTTP Basic authentication.
2. **User Details Adapter:** Through the `AccountDetailsService` and the `UserDetailsAdapter`, the system hooks directly into the JPA database to map user entities (`Account`) to security principals at runtime.
3. **Author Protection (Ownership):** Recipes are linked to their creator via a `@ManyToOne` relationship. When an update (`PUT`) or deletion (`DELETE`) is requested, the system verifies the currently authenticated user (`@AuthenticationPrincipal`) against the author of the recipe. If they do not match, the business logic blocks the request by throwing a `ResponseStatusException` yielding a **403 Forbidden** error.

<div align=center>

## Endpoint Overview (API Specification)
</div>

| Method | Endpoint | Authentication | Description | Status Codes |
|---|---|---|---|---|
| **POST** | `/api/register` | No | Registers a new account (Email & Password). The password is encrypted using BCrypt. | `200 OK`, `400 Bad Request` |
| **POST** | `/api/recipe/new` | Yes (User) | Creates a new recipe. The logged-in user is automatically assigned as the author. | `200 OK`, `400 Bad Request` |
| **GET** | `/api/recipe/{id}` | Yes (User) | Returns the recipe matching the specified ID. | `200 OK`, `404 Not Found` |
| **PUT** | `/api/recipe/{id}` | Yes (Author Only) | Updates an existing recipe and refreshes its modification timestamp. | `204 No Content`, `400 BR`, `403 Forbidden`, `404 NF` |
| **DELETE**| `/api/recipe/{id}` | Yes (Author Only) | Permanently deletes the recipe from the database. | `204 No Content`, `403 Forbidden`, `404 NF` |
| **GET** | `/api/recipe/search/`| Yes (User) | Searches for recipes. Exclusive params: `?category=...` or `?name=...`. Sorted descending by date. | `200 OK`, `400 Bad Request` |

<div align=center>

## How can I test it?
</div>

- `git clone git@github.com:Dima0687/recipe-management-system-spring-boot.git`
- Open the project in your preferred IDE (e.g., IntelliJ IDEA).
- Ensure that `application.properties` correctly references the path to the H2 database file.
- Run the main class `RecipeManagementSystemSpringBootApplication`.
- Use a tool like **Postman** to interact with the endpoints.
> **Important Postman Tip:** For POST/PUT/DELETE requests targeting protected endpoints, go to the **Authorization** tab, select *Basic Auth*, and provide the email and password of a user previously registered via `/api/register`!

<div align=center>

## Conclusion

</div>

This project provided an excellent hands-on opportunity to bridge relational database mappings with modern security standards. The main challenge was synchronizing the Spring Security 6 filter chains with domain-specific validation layers in the business logic. The final outcome is a clean, test-driven, and highly scalable REST architecture.
</details>