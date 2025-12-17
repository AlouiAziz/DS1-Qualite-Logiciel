# Projet de Test Automatisé E-commerce avec Selenium WebDriver

## 📋 Description

Ce projet contient des tests automatisés pour un site web d'e-commerce utilisant Selenium WebDriver en Java avec le framework TestNG. Les tests couvrent les principales fonctionnalités d'un site e-commerce : connexion, navigation, recherche de produits, gestion du panier et processus de paiement.

## 🎯 Fonctionnalités Testées

### 1. **Tests de Connexion (LoginTest)**
- ✅ Connexion avec identifiants valides
- ✅ Connexion avec mot de passe invalide
- ✅ Connexion avec nom d'utilisateur invalide
- ✅ Connexion avec champs vides

### 2. **Tests de Navigation et Produits (ProductTest)**
- ✅ Affichage de la page des produits
- ✅ Affichage des détails des produits
- ✅ Vérification de tous les produits affichés
- ✅ Navigation sur le site

### 3. **Tests du Panier (CartTest)**
- ✅ Ajout d'un produit au panier
- ✅ Ajout de plusieurs produits au panier
- ✅ Suppression d'un produit du panier
- ✅ Bouton "Continue Shopping"

### 4. **Tests de Checkout (CheckoutTest)**
- ✅ Processus de checkout complet
- ✅ Validation des champs obligatoires
- ✅ Annulation du processus de checkout
- ✅ Checkout avec plusieurs produits

## 🛠️ Technologies Utilisées

- **Java** 17
- **Selenium WebDriver** 4.15.0
- **TestNG** 7.8.0
- **Maven** (gestionnaire de dépendances)
- **WebDriverManager** 5.6.2 (gestion automatique des drivers)

## 📁 Structure du Projet

```
EcommerceSeleniumTest/
├── src/
│   ├── main/
│   │   └── java/
│   └── test/
│       └── java/
│           └── com/
│               └── ecommerce/
│                   ├── base/
│                   │   ├── BaseTest.java
│                   │   └── BasePage.java
│                   ├── pages/
│                   │   ├── LoginPage.java
│                   │   ├── ProductsPage.java
│                   │   ├── CartPage.java
│                   │   ├── CheckoutStepOnePage.java
│                   │   ├── CheckoutStepTwoPage.java
│                   │   └── CheckoutCompletePage.java
│                   └── tests/
│                       ├── LoginTest.java
│                       ├── ProductTest.java
│                       ├── CartTest.java
│                       └── CheckoutTest.java
├── pom.xml
├── testng.xml
└── README.md
```

## 🚀 Installation et Configuration

### Prérequis

1. **Java JDK 17** ou supérieur installé
2. **Maven 3.6+** installé
3. **Chrome** ou **Firefox** installé
4. **IntelliJ IDEA** ou **Eclipse** (recommandé)

### Vérification de l'installation

Ouvrez un terminal et exécutez :

```bash
java -version
mvn -version
```

## ▶️ Exécution des Tests

### Méthode 1 : Depuis IntelliJ IDEA

#### Exécuter tous les tests :
1. Ouvrez le fichier `testng.xml`
2. Clic droit sur le fichier
3. Sélectionnez **"Run 'testng.xml'"**

#### Exécuter une classe de test spécifique :
1. Ouvrez la classe de test (ex: `LoginTest.java`)
2. Clic droit sur le nom de la classe
3. Sélectionnez **"Run 'LoginTest'"**

#### Exécuter un test individuel :
1. Ouvrez la classe de test
2. Clic droit sur le nom de la méthode de test (ex: `testLoginWithValidCredentials`)
3. Sélectionnez **"Run 'testLoginWithValidCredentials()'"**

### Méthode 2 : Depuis le Terminal / Ligne de commande

#### Exécuter tous les tests :
```bash
mvn clean test
```

#### Exécuter une classe de test spécifique :
```bash
mvn test -Dtest=LoginTest
```

#### Exécuter avec un navigateur différent :
```bash
mvn test -Dbrowser=firefox
```

## 🌐 Site de Test Utilisé

Le projet utilise **SauceDemo** (https://www.saucedemo.com) comme site de démonstration pour les tests.

### Identifiants de test :
- **Username** : `standard_user`
- **Password** : `secret_sauce`

## 📊 Résultats des Tests

Après l'exécution, vous pouvez consulter les résultats :

### Dans IntelliJ :
- L'onglet **"Run"** affiche les résultats en temps réel
- ✅ Vert = Test réussi
- ❌ Rouge = Test échoué

### Rapports HTML :
Les rapports TestNG sont générés dans :
```
target/surefire-reports/index.html
```

## 🔧 Configuration des Navigateurs

Le projet supporte plusieurs navigateurs (configuré dans `BaseTest.java`) :
- **Chrome** (par défaut)
- **Firefox**
- **Edge**

Pour changer de navigateur, modifiez la valeur dans `testng.xml` :
```xml
<parameter name="browser" value="firefox"/>
```

## 📝 Pattern de Conception

Le projet utilise le **Page Object Model (POM)** :
- Séparation claire entre la logique de test et les éléments de la page
- Meilleure maintenabilité du code
- Réutilisabilité des méthodes
- Code plus lisible et organisé

## ⚙️ Personnalisation

### Changer le site de test :
Modifiez l'URL dans `BaseTest.java` :
```java
protected String baseUrl = "https://votre-site.com";
```

### Ajouter de nouveaux tests :
1. Créez une nouvelle classe dans `com.ecommerce.tests`
2. Étendez `BaseTest`
3. Ajoutez vos méthodes de test avec `@Test`
4. Ajoutez la classe dans `testng.xml`

## 🐛 Dépannage

### Problème : Les tests ne trouvent pas le driver
**Solution** : WebDriverManager gère automatiquement les drivers. Assurez-vous d'avoir une connexion internet lors de la première exécution.

### Problème : Timeout lors de l'exécution
**Solution** : Augmentez les timeouts dans `BaseTest.java` :
```java
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
```

### Problème : Échec aléatoire des tests
**Solution** : Ajoutez des attentes explicites dans vos Page Objects.

## 👥 Auteur

Projet créé pour démontrer les tests automatisés avec Selenium WebDriver et TestNG.

## 📄 Licence

Ce projet est à des fins éducatives et de démonstration.

## 🔗 Ressources

- [Documentation Selenium](https://www.selenium.dev/documentation/)
- [Documentation TestNG](https://testng.org/doc/documentation-main.html)
- [Maven Guide](https://maven.apache.org/guides/)
- [SauceDemo Site](https://www.saucedemo.com)