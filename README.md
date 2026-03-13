# Compte Rendu - TP 2 : Interface Métier & Formulaire JavaFX

## Les règles de validation implémentées

Dans ce projet, j’ai mis en place un système de validation via la classe `TicketValidator`, avec les règles suivantes pour garantir l’exactitude des données saisies :

- **Titre :** obligatoire et contenant au moins 5 caractères.
- **Client :** le champ ne doit pas être vide.
- **Priorité :** une valeur doit être sélectionnée depuis le `ComboBox`.
- **Date :** le `DatePicker` doit retourner une date valide.
- **Description :** obligatoire et contenant au moins 10 caractères pour que le problème soit explicite.

Si l’une de ces règles n’est pas respectée, un objet `ValidationResult` est retourné, encapsulant l’échec et emportant avec lui l’ensemble des messages d’erreur, qui seront ensuite affichés clairement à l’utilisateur via l’interface.

## Le rôle de `ObservableList`

Dans JavaFX, la classe `ObservableList` permet de notifier de façon transparente les composants visuels (comme notre `TableView`) à chaque fois qu’un élément de la liste est modifié (ajouté, ou supprimé). Ce couplage réactif permet de s’assurer que l’interface (UI) reflète toujours exactement la source de données du métier, sans avoir à la rafraîchir manuellement ou parcourir des éléments.

## L'intérêt de la séparation vue / validation / service

Dans une architecture desktop propre, il est crucial de séparer les logiques :

1. **La Vue (les divers `...App.java` ou FXML) :** se concentre uniquement sur la partie visuelle, l’ergonomie, le paramétrage des contrôles et de la structure de l’interface, et l’attente des événements utilisateurs.
2. **La Validation (`TicketValidator.java`) :** est agnostique visuellement et se charge de l’analyse sémantique des données pour contrôler l'intégrité de l’information.
3. **Le Service (`TicketService.java`) :** exécute les règles métier pures (ajout de ticket, auto-incrémentation des IDs, logique de suppression), manipulant sa collection de données en tant que « source de la vérité ».

**Avantages :** 
- Un code beaucoup plus modulaire.
- S'il faut migrer vers JavaFX FXML (comme c'est le cas avec `TicketManagerFxmlApp` en fin de TP), la validation et le service restent intacts et peuvent être réutilisés sans modification.
- Testabilité facile des classes isolées, comme le prouvent mes tests `TicketValidatorTests` et `TicketServiceTests` qui ne nécessitent pas de lancer l'interface utilisateur.

## Difficultés rencontrées

La prise en main des contraintes de l'UI en JavaFX pur de façon fluide (comme positionner correctement un `BorderPane` avec un `GridPane` et ses `Constraints`) a pu nécessiter un temps d'adaptation, d’autant plus qu'il fallait prévoir une interface qui gère correctement les agrandissements de fenêtres.
La manipulation des styles (`CSS` JavaFX très spécifique) peut également amener quelques moments de doutes afin de rendre l'UI plus attrayante.

## Améliorations possibles

Pour aller plus loin, nous pourrions :
- Sauvegarder et charger les données de façon asynchrone dans un fichier `.json` grâce à `Gson` ou `Jackson` ou encore dans une base de données avec `JDBC`.
- Ajouter des fonctionnalités d'édition sur double-clic dans la `TableView` pour modifier un `SupportTicket` post-création.
- Créer un formulaire modulaire et de nouveaux écrans dédiés, le tout orchestré par des contrôleurs FXML de façon plus complète.
- Intégrer de la validation au moment de la frappe de l'utilisateur sur le clavier (listener en temps réel !).
