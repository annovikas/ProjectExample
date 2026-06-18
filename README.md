# Egzamino testavimo karkasas

Selenium + JUnit 5 + AssertJ + PageFactory karkasas, parašytas pagal kurso `03.30-03.31_Selenium_best_practices` POM stilių.

## Stack

- Java 21
- Maven
- Selenium 4.41.0
- JUnit 5 (Jupiter)
- AssertJ
- Datafaker

## Struktūra

```
exam-tests/
├── pom.xml
├── src/
│   ├── main/java/
│   │   ├── pageobjects/
│   │   │   ├── BasePage.java          # PageFactory + bendras error message
│   │   │   ├── HomePage.java          # Login/Register/Logout link'ai
│   │   │   ├── LoginPage.java
│   │   │   ├── RegistrationPage.java
│   │   │   └── RecordPage.java        # CRUD'ui
│   │   └── utils/
│   │       ├── Waiters.java           # waitForPageTitle ir kt.
│   │       └── DataGenerator.java     # Faker
│   └── test/java/
│       ├── BaseTest.java              # @BeforeEach setUp / @AfterEach tearDown
│       ├── LoginTest.java             # 2 testai (pos + neg)
│       ├── RegistrationTest.java      # 2 testai (pos + neg)
│       ├── LogoutTest.java            # 1 testas
│       └── RecordCrudTest.java        # 5 testai (Create/Edit/Delete/Search x2)
└── .gitignore
```

Iš viso **10 testų** paruošta.

## Ką daryti egzamine

### 1. Importuoti į IntelliJ
- `File → Open` → pasirinkti `pom.xml` → `Open as Project`
- Palaukti kol Maven atsisiųs priklausomybes

### 2. Pakeisti URL
Atidaryti `src/test/java/BaseTest.java` ir pakeisti šitą eilutę:
```java
driver.get("http://localhost:8080");
```
į egzamino aplikacijos URL.

### 3. Pakeisti locator'ius
Kiekvienoje `pageobjects/` klasėje yra `@FindBy` su placeholder locator'iais. Egzamine:
1. Atsidaryti aplikaciją naršyklėje
2. `F12` → `Inspect`
3. Surasti elemento `id` / `class` / etc.
4. Pakeisti `@FindBy(css = "...")` reikšmę

Pavyzdžiui, jei login formoje input'as turi `id="email"`, o ne `id="username"`:
```java
// Buvo:
@FindBy(css = "#username")
private WebElement usernameInput;

// Pakeičiam į:
@FindBy(css = "#email")
private WebElement usernameInput;
```

### 4. Pakeisti testinius duomenis
`LoginTest.java` ir `RecordCrudTest.java` naudoja:
```java
loginPage.typeUsername("testuser");
loginPage.typePassword("Test1234!");
```
Egzamine — pakeisti į tuos duomenis, kuriuos sukursi per `RegistrationTest` arba kuriuos pateiks egzaminuotojas.

### 5. Paleisti
- Vienas testas: dešiniu mygtuku ant `@Test` metodo → `Run`
- Visa klasė: dešiniu mygtuku ant klasės → `Run`
- Visi testai: dešiniu mygtuku ant `src/test/java` → `Run All Tests`

Iš terminalo: `mvn test`

## Komandos GitHub'ui

```bash
# Pirmą kartą - inicializacija
git init
git add .
git commit -m "Initial framework"
git branch -M main
git remote add origin https://github.com/TAVO_VARDAS/exam-tests.git
git push -u origin main

# Po kiekvieno veikiančio testo
git add .
git commit -m "LoginTest veikia"
git push
```

## Patarimai

- **Paleisk `mvn compile` namuose** prieš egzaminą, kad atsisiųstų visos priklausomybės — egzamine nepradėtum nuo Maven download'ų
- **Pradėk nuo `LoginTest`** — kai jis žalias, kiti testai eis greitai (visi naudoja login)
- **Jei elementas neranda** — patikrink ar puslapis dar krauna, naudok `Waiters.waitForVisible(driver, By.css(...))`
- **Jei testas per greitai veikia** ir neranda elementų — laikinai įdėk `Thread.sleep(1000)`, paskui pakeisk į WebDriverWait
