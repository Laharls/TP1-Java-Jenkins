# Mini Boîte à Outils - TP1

## Description

Projet Java contenant une collection d'utilitaires simples développés dans le cadre du TP1. Ce projet implémente plusieurs classes utilitaires de base avec leurs tests unitaires.

## Structure du Projet

Mini_boite_a_outils/
├── src/
│   ├── main/java/edu/tp1/simple/
│   │   ├── CalculatorLite.java    # Calculatrice basique
│   │   ├── Rectangle.java          # Gestion de rectangles
│   │   ├── StringHelper.java       # Utilitaires de chaînes
│   │   └── Main.java               # Point d'entrée avec tests
│   └── test/java/edu/tp1/simple/
│       └── CalculatorLiteTest.java # Tests unitaires JUnit
├── .gitignore
├── pom.xml
└── README.md

## Fonctionnalités

### 1. CalculatorLite
Calculatrice simple avec opérations de base :
- Addition (add)
- Soustraction (subtract)
- Multiplication (multiply)
- Division (divide) avec gestion de la division par zéro

### 2. Rectangle
Gestion de rectangles avec :
- Calcul de l'aire (area)
- Calcul du périmètre (perimeter)
- Mise à l'échelle (scale)
- Validation des dimensions (pas de valeurs négatives)

### 3. StringHelper
Utilitaires de manipulation de chaînes :
- isBlank(String) - Vérifie si une chaîne est vide ou ne contient que des espaces
- reverse(String) - Inverse une chaîne
- isPalindrome(String) - Vérifie si une chaîne est un palindrome
- repeat(String, int) - Répète une chaîne n fois
- capitalize(String) - Met en majuscules
- splitWords(String) - Découpe en mots

## Technologies

- Java 21+
- JUnit 5 (Jupiter) pour les tests unitaires
- Maven pour la gestion des dépendances

## Installation

### Prérequis
- Java JDK 21 ou supérieur
- Maven 3.6+

### Cloner le projet
git clone [<url-du-repo>](https://github.com/Laharls/TP1-Java-Jenkins)
cd Mini_boite_a_outils

### Compiler le projet
mvn clean compile

### Exécuter les tests
mvn test

### Exécuter le programme principal
mvn exec:java -Dexec.mainClass="edu.tp1.simple.Main"

## Exemples d'utilisation

### CalculatorLite
CalculatorLite calc = new CalculatorLite();

System.out.println(calc.add(5, 3));        // 8
System.out.println(calc.subtract(10, 4));  // 6
System.out.println(calc.multiply(7, 3));   // 21
System.out.println(calc.divide(15, 3));    // 5

// Gestion d'erreur
try {
    calc.divide(10, 0);
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage()); // "Cannot divide by zero"
}

### Rectangle
Rectangle rect = new Rectangle(5, 10);

System.out.println(rect.area());       // 50.0
System.out.println(rect.perimeter());  // 30.0

Rectangle scaled = rect.scale(2);
System.out.println(scaled.getWidth()); // 10.0
System.out.println(scaled.getHeight()); // 20.0

### StringHelper
StringHelper helper = new StringHelper();

System.out.println(helper.reverse("hello"));           // "olleh"
System.out.println(helper.isPalindrome("radar"));      // true
System.out.println(helper.repeat("ab", 3));            // "ababab"
System.out.println(helper.capitalize("hello"));        // "HELLO"

String[] words = helper.splitWords("  bon  jour  ");
// ["bon", "jour"]

## Tests

Les tests unitaires sont implémentés avec JUnit 5 et couvrent :
- Cas nominaux
- Cas limites (valeurs nulles, zéro, négatives)
- Gestion des exceptions

Exécuter les tests :
mvn test

## License

Projet éducatif - EPSI