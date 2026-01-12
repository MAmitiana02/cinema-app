# cinema-app

Projet Spring Boot minimal pour gestion d'un cinéma.

Prérequis :
- Java 17
- Maven
- PostgreSQL

Créer la base :
psql -U postgres -c "CREATE DATABASE cinema;"

Configuration : modifier src/main/resources/application.yml (user/password/url)

Lancer :
## Lancer l'application

Linux / macOS (si mvnw présent)
./mvnw spring-boot:run

Windows PowerShell
- Si le wrapper est présent :
  .\mvnw.cmd spring-boot:run
- Si le wrapper n'est pas présent mais que Maven est installé :
  mvn spring-boot:run
- Pour générer le wrapper (nécessite Maven installé) :
  mvn -N io.takari:maven:wrapper:wrapper
  Puis sous PowerShell : .\mvnw.cmd spring-boot:run

Important — emplacement du projet
- Assurez-vous d'exécuter les commandes dans le répertoire du projet :
  cd C:\Users\Mamitiana\Desktop\S5\S3S5\cinema-app
  mvn spring-boot:run

- Si vous êtes dans le dossier parent (erreur: "no POM in this directory"), utilisez :
  mvn -f cinema-app/pom.xml spring-boot:run

- Exemple complet avec override du mot de passe (depuis le dossier du projet) :
  cd C:\Users\Mamitiana\Desktop\S5\S3S5\cinema-app
  mvn -Dspring-boot.run.arguments="--spring.datasource.password=MON_MDP" spring-boot:run

- Même commande depuis le dossier parent (spécifier -f) :
  mvn -Dspring-boot.run.arguments="--spring.datasource.password=MON_MDP" -f cinema-app/pom.xml spring-boot:run

- Alternative PowerShell (quoter l'argument complet) :
  mvn spring-boot:run "--spring-boot.run.arguments=--spring.datasource.password=MON_MDP"

- Utiliser des variables d'environnement (PowerShell) :
  $env:SPRING_DATASOURCE_USERNAME='postgres'; $env:SPRING_DATASOURCE_PASSWORD='MON_MDP'; mvn spring-boot:run

4) Lancer rapidement l'application sans Postgres (H2 en mémoire) pour tests
- Commande (override des propriétés) :
  mvn spring-boot:run -Dspring-boot.run.arguments="--spring.datasource.url=jdbc:h2:mem:testdb --spring.datasource.username=sa --spring.datasource.password= --spring.jpa.hibernate.ddl-auto=create --spring.flyway.enabled=false"

5) Désactiver Flyway temporairement (si vous voulez démarrer sans migrations)
- mvn spring-boot:run -Dspring-boot.run.arguments="--spring.flyway.enabled=false --spring.datasource.password=MON_MDP"

6) Vérifier que la base `cinema` existe et l'utilisateur peut s'y connecter :
- psql -U postgres -h localhost -W -d cinema

Si le problème persiste, copiez l'erreur complète ici et je fournirai la commande exacte à exécuter.

## Résultat du lancement

- L'application démarre et écoute sur http://localhost:8080 (Flyway et Hibernate initialisés).
- Warnings vus dans les logs :
  - "SLF4J: Class path contains multiple SLF4J bindings" — provient généralement de votre installation Maven (pas du projet). Pour corriger, retirez une des bindings SLF4J dans le dossier d'installation de Maven ou ignorez-le (ne bloque pas l'exécution).
  - Dépréciations liées à Spring Security (authorizeHttpRequests, etc.) — ce sont des avertissements de compatibilité ; le comportement fonctionne. Vous pouvez refactorer SecurityConfig ultérieurement si vous souhaitez lever les dépréciations.
  - Avertissements Thymeleaf sur fragments non wrapper — corrigés en utilisant la syntaxe complète ~{fragments/… :: …} dans les templates.

Conseils rapides :
- Pour réduire le bruit Maven lors du démarrage :
  mvn -q spring-boot:run
- Pour démarrer en masquant Flyway (tests rapides sans Postgres) :
  mvn -Dspring-boot.run.arguments="--spring.flyway.enabled=false" spring-boot:run
- Pour corriger SLF4J multiple bindings : éditez votre installation Maven (supprimez l'une des copies de slf4j dans %MAVEN_HOME%/lib).
