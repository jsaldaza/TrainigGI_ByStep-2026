# Entrenamiento de Automatizacion con Serenity Screenplay + Cucumber (Java 17)

Este proyecto es **100% educativo**. El objetivo es que, cuando alguien lo abra por primera vez, encuentre aqui:
- el **codigo completo** (tal como esta en el repo),
- una **explicacion clara** de que hace cada archivo,
- y consejos de tutoria para empezar en automatizacion sin perderse.

Si estas empezando desde cero, leelo en orden y ejecuta los comandos tal cual. Si ya tienes experiencia, usalo como referencia rapida.

---

## 0) Quick Start (si ya tienes el repo listo)

1) Ejecuta los tests y genera el reporte de Serenity:
```powershell
.\gradlew.bat clean test aggregate
```

2) Abre el reporte principal de Serenity:
```
target/site/serenity/index.html
```

3) (Opcional) Abre el reporte de Gradle/JUnit:
```
build/reports/tests/test/index.html
```

**Cambiaste algo y el reporte no se actualiza?**
Usa este comando para forzar la ejecucion aunque Gradle piense que todo esta "up-to-date":
```powershell
.\gradlew.bat test --rerun-tasks
```

---

## 1) Requisitos minimos

- **Java 17** (verifica con `java -version`).
- **IntelliJ IDEA** (o el IDE que prefieras con soporte Gradle).
- **Chrome instalado** (porque el driver es Chrome por defecto).

**Tip de tutor:** si el navegador no abre o falla el driver, revisa primero la consola. En Serenity puedes configurar el driver en `serenity.conf` o por propiedad del sistema.

---

## 2) Que hay en este repo?

Estructura real del proyecto (resumen):
```
src/
  test/
    java/
      co/com/trainingGI_byStep/
        runners/
        stepdefinitions/
        tasks/
        questions/
        userinterfaces/
    resources/
      features/
      serenity.conf
build.gradle
settings.gradle
AGENTS.md
```

No hay codigo en `src/main/java` porque este repo es **solo de automatizacion** (tests y ejemplos).

---

## 2.1) AGENTS.md (reglas locales del repo)

Este archivo define **reglas de trabajo locales** para asistentes o colaboradores (por ejemplo, convenciones de paquetes, comandos de test y estilo de trabajo).

Por que es util:
- Alinea a todo el equipo con la misma forma de trabajar.
- Reduce errores cuando alguien nuevo entra al proyecto.
- Evita decisiones repetidas (por ejemplo, donde van los archivos, que comando usar para reportes).

Cuando NO es obligatorio:
- En proyectos muy pequenos o personales puede ser opcional.
- Si ya existe un proceso formal documentado en otro lugar, puede ser redundante.

**En este repo** es importante porque define la estructura Screenplay, el uso de Gradle Wrapper y el comando de reportes de Serenity.

---

## 2.1.1) AGENTS.md + IA (por que vale la pena)

Piensalo como un **contrato local** para humanos y asistentes IA: define **como** trabajar en este repo (estructura, comandos, limites).

**Por que es util cuando usas IA:**
- Reduce alucinaciones: la IA sabe donde estan las cosas y que comandos usar.
- Evita cambios fuera de scope: acota lo que se puede tocar y lo que no.
- Alinea estilo y convenciones: menos retrabajo y menos "sorpresas".

**Pros**
- Onboarding rapido: un colaborador (humano o IA) entiende el flujo en minutos.
- Consistencia tecnica: misma estructura y mismos comandos en todos los cambios.
- Menos errores: reglas claras para dependencias, reportes y carpetas.

**Contras**
- Puede quedar desactualizado si no se mantiene.
- Si es muy largo, la gente (y la IA) lo ignora.
- Puede volverse rigido si el proyecto cambia mucho.

**Tips PRO**
- Mantenlo corto: lo "critico del repo" en 1 pagina.
- Pon ejemplos reales (comandos exactos y rutas).
- Actualizalo cuando un error se repita: eso es oro para el equipo.
- Separa reglas "obligatorias" de "recomendadas".
- Agrega un mini checklist para IA: "que tocar / que no tocar".

---

## 2.2) Otros archivos base del repo (y para que sirven)

- `gradlew` / `gradlew.bat`: wrapper de Gradle para usar la misma version en todos los equipos.
- `settings.gradle`: define el nombre del proyecto (`rootProject.name`).
- `.gitignore`: evita versionar carpetas generadas (`build/`, `target/`, `.gradle/`, `.idea/`, etc.).
- `history/`: carpeta opcional para conservar historico de reportes de Serenity si decides versionarlo.

---

## 3) build/ y target/: que son y por que a veces conviene borrarlos?

- **`build/`**: lo genera **Gradle**. Aqui quedan clases compiladas, resultados de pruebas, y reportes de JUnit.
  - Es seguro borrarlo cuando quieras "empezar limpio".
  - `./gradlew.bat clean` borra `build/` automaticamente.

- **`target/`**: lo genera **Serenity BDD**. Aqui queda el **reporte HTML**, evidencias y screenshots:
  - `target/site/serenity/index.html` es tu reporte principal.
  - Borrar `target/` es util cuando quieres regenerar todo desde cero.
  - No lo borres si quieres conservar reportes antiguos como evidencia.

**Conclusion tutor:** ambos son *carpetas generadas*. Borrarlas no rompe el proyecto; solo borra resultados previos.

---

## 4) Gradle: que hace el build.gradle

Archivo real en este repo: `build.gradle`
```gradle
plugins {
    id 'java'
    id 'net.serenity-bdd.serenity-gradle-plugin' version '5.2.2'
}

group = 'co.com.training_GI'
version = '1.0-SNAPSHOT'

repositories {
    mavenCentral()
}

ext {
    serenityVersion = '5.2.2'
    junit5Version = '6.0.1'
    junit4Version = '4.13.2'
    cucumberVersion = '7.33.0'
}

dependencies {
    testImplementation platform("org.junit:junit-bom:${junit5Version}")

    // Serenity + Screenplay
    testImplementation "net.serenity-bdd:serenity-core:${serenityVersion}"
    testImplementation "net.serenity-bdd:serenity-screenplay:${serenityVersion}"
    testImplementation "net.serenity-bdd:serenity-screenplay-webdriver:${serenityVersion}"
    testImplementation "net.serenity-bdd:serenity-ensure:${serenityVersion}"

    // Cucumber + JUnit 5 (JUnit Platform)
    testImplementation "net.serenity-bdd:serenity-cucumber:${serenityVersion}"
    testImplementation "io.cucumber:cucumber-java:${cucumberVersion}"
    testImplementation "io.cucumber:cucumber-junit-platform-engine:${cucumberVersion}"
    testImplementation "org.junit.platform:junit-platform-suite"

    // Opcional: permite tener pruebas JUnit 5 clasicas tambien
    testImplementation "org.junit.jupiter:junit-jupiter"
    // Necesario para el plugin de Serenity en escenarios con Examples
    testImplementation "junit:junit:${junit4Version}"
    testRuntimeOnly "org.junit.platform:junit-platform-launcher"
}

test {
    useJUnitPlatform()
    include '**/*Suite.class'
}
```

**Puntos clave para beginners:**
- `serenity-gradle-plugin` es el plugin que genera el reporte y conecta Serenity con Gradle.
- `ext { ... }` centraliza versiones (buena practica).
- `include '**/*Suite.class'` significa que se ejecutan solo suites (el runner de Cucumber en este caso).

---

## 5) Configuracion de Serenity (serenity.conf)

Archivo real en `src/test/resources/serenity.conf`:
```hocon
webdriver {
  driver = "chrome"
  base.url = "https://www.wikipedia.org"
}

chrome {
  switches = [
    "--lang=en",
    "--window-size=1920,1080"
  ]
}

serenity {
  take.screenshots = AFTER_EACH_STEP
}

environments {
  ci {
    webdriver {
      driver = "chrome"
      base.url = "https://www.wikipedia.org"
    }
    chrome {
      switches = [
        "--headless=new",
        "--disable-gpu",
        "--window-size=1920,1080",
        "--lang=en"
      ]
    }
  }
}
```

**Que significa cada parte:**
- `webdriver.driver = chrome`: usa Chrome por defecto.
- `base.url`: se usa junto con `@DefaultUrl` en los Page Objects.
- `take.screenshots = AFTER_EACH_STEP`: evidencia por cada paso.
- `environments.ci`: configuracion para correr en modo headless.
  - Puedes activarlo asi:
    ```powershell
    .\gradlew.bat test -Denvironment=ci
    ```

---

## 6) Feature (Gherkin)

Archivo real en `src/test/resources/features/wikipedia_search.feature`:
```gherkin
Feature: Search on Wikipedia

  Scenario Outline: Search for a term
    Given Ana opens Wikipedia
    When Ana searches for "<term>"
    Then Ana should see a heading containing "<expected>"

    Examples:
      | term                       | expected |
      | Selenium (software)        | Selenium |
      | Java (programming language)| Java     |

  Scenario: Search for an unknown term
    Given Ana opens Wikipedia
    When Ana searches for "qazwsxedcrfvtgbyhnujmikolp"
    Then Ana should see a heading containing "Search results"
```

**Tutor tip:** Gherkin describe el **comportamiento**, no la implementacion. Aqui decides **que** se prueba; el **como** vive en las Step Definitions y las Tasks.

**Por que Scenario Outline:** te permite escalar escenarios sin duplicar pasos. Solo agregas filas en `Examples`.

**Escenario negativo:** cuando el termino no existe, esperamos ver la pagina de "Search results" en lugar de un articulo directo.

---

## 7) Codigo Screenplay (archivo por archivo)

A continuacion se muestra **el codigo real** de este repo y el rol de cada clase.

### 7.1 Runner (Cucumber + JUnit 5)
Archivo: `src/test/java/co/com/trainingGI_byStep/runners/CucumberTestSuite.java`
```java
package co.com.trainingGI_byStep.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "net.serenitybdd.cucumber.core.plugin.SerenityReporterParallel"
)
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "co.com.trainingGI_byStep.stepdefinitions"
)
public class CucumberTestSuite {
}
```

**Que hace:**
- Indica que se ejecutaran los features en `src/test/resources/features`.
- Configura el **plugin de Serenity** para generar el reporte.
- Define el paquete donde estan las Step Definitions.

---

### 7.2 User Interfaces (Targets / Page Objects)

**WikipediaHomePage**
Archivo: `src/test/java/co/com/trainingGI_byStep/userinterfaces/WikipediaHomePage.java`
```java
package co.com.trainingGI_byStep.userinterfaces;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("/")
public class WikipediaHomePage extends PageObject {
    public static final Target SEARCH_INPUT = Target.the("search input").located(By.id("searchInput"));
}
```

**Que hace:**
- `@DefaultUrl("/")` se combina con `base.url` de `serenity.conf`.
- `SEARCH_INPUT` define un **locator estable** (`By.id`).

**WikipediaResultPage**
Archivo: `src/test/java/co/com/trainingGI_byStep/userinterfaces/WikipediaResultPage.java`
```java
package co.com.trainingGI_byStep.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class WikipediaResultPage {
    public static final Target PAGE_HEADING = Target.the("page heading").located(By.id("firstHeading"));
}
```

**Que hace:**
- Define el Target del titulo principal en la pagina de resultados.

---

### 7.3 Tasks (acciones del actor)

**NavigateToWikipedia**
Archivo: `src/test/java/co/com/trainingGI_byStep/tasks/NavigateToWikipedia.java`
```java
package co.com.trainingGI_byStep.tasks;

import co.com.trainingGI_byStep.userinterfaces.WikipediaHomePage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.Actor;

public class NavigateToWikipedia implements Task {

    public static NavigateToWikipedia homePage() {
        return Tasks.instrumented(NavigateToWikipedia.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.browserOn().the(WikipediaHomePage.class));
    }
}
```

**Que hace:**
- Abre el navegador en la URL definida en `WikipediaHomePage`.
- Usar `Tasks.instrumented(...)` permite reportes mas limpios y escalables.

**SearchFor**
Archivo: `src/test/java/co/com/trainingGI_byStep/tasks/SearchFor.java`
```java
package co.com.trainingGI_byStep.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.Actor;
import org.openqa.selenium.Keys;

import static co.com.trainingGI_byStep.userinterfaces.WikipediaHomePage.SEARCH_INPUT;

public class SearchFor implements Task {

    private final String term;

    public SearchFor(String term) {
        this.term = term;
    }

    public static SearchFor term(String term) {
        return Tasks.instrumented(SearchFor.class, term);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(term).into(SEARCH_INPUT).thenHit(Keys.ENTER));
    }
}
```

**Que hace:**
- Escribe el termino en el input de busqueda y presiona ENTER.
- Se reutiliza en cualquier escenario donde se busque un termino.

---

### 7.4 Questions (validaciones)

**ThePageHeading**
Archivo: `src/test/java/co/com/trainingGI_byStep/questions/ThePageHeading.java`
```java
package co.com.trainingGI_byStep.questions;

import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Actor;

import static co.com.trainingGI_byStep.userinterfaces.WikipediaResultPage.PAGE_HEADING;

public class ThePageHeading implements Question<String> {

    public static ThePageHeading text() {
        return new ThePageHeading();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(PAGE_HEADING).answeredBy(actor);
    }
}
```

**Que hace:**
- Extrae el texto del heading de la pagina y lo devuelve como `Question<String>`.

---

### 7.5 Step Definitions (puente entre Gherkin y Screenplay)

**Hooks (preparar y cerrar el escenario)**
Archivo: `src/test/java/co/com/trainingGI_byStep/stepdefinitions/Hooks.java`
```java
package co.com.trainingGI_byStep.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class Hooks {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void tearDown() {
        OnStage.drawTheCurtain();
    }
}
```

**ParameterDefinitions (actor reusable)**
Archivo: `src/test/java/co/com/trainingGI_byStep/stepdefinitions/ParameterDefinitions.java`
```java
package co.com.trainingGI_byStep.stepdefinitions;

import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String actorName) {
        return OnStage.theActorCalled(actorName);
    }
}
```

**WikipediaStepDefinitions**
Archivo: `src/test/java/co/com/trainingGI_byStep/stepdefinitions/WikipediaStepDefinitions.java`
```java
package co.com.trainingGI_byStep.stepdefinitions;

import co.com.trainingGI_byStep.questions.ThePageHeading;
import co.com.trainingGI_byStep.tasks.NavigateToWikipedia;
import co.com.trainingGI_byStep.tasks.SearchFor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.trainingGI_byStep.userinterfaces.WikipediaResultPage.PAGE_HEADING;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class WikipediaStepDefinitions {

    @Given("{actor} opens Wikipedia")
    public void opensWikipedia(Actor actor) {
        actor.wasAbleTo(NavigateToWikipedia.homePage());
    }

    @When("{actor} searches for {string}")
    public void searchesFor(Actor actor, String term) {
        actor.attemptsTo(SearchFor.term(term));
    }

    @Then("{actor} should see a heading containing {string}")
    public void shouldSeeHeadingContaining(Actor actor, String expected) {
        actor.attemptsTo(
                WaitUntil.the(PAGE_HEADING, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(ThePageHeading.text()).contains(expected)
        );
    }
}
```

**Que hace:**
- Los Hooks preparan el escenario y liberan recursos al final.
- `@ParameterType` permite escribir en Gherkin `Given Ana ...` y convertirlo en un `Actor` real.
- `WaitUntil` evita flakiness por tiempos de carga.

---

## 8) Flujo completo (de Gherkin al navegador)

1) Cucumber lee el feature.
2) El Runner encuentra las Step Definitions y los Hooks.
3) Se crea el Actor.
4) El Actor ejecuta Tasks (`NavigateToWikipedia`, `SearchFor`).
5) Se valida con la Question (`ThePageHeading`).
6) Serenity genera reporte + evidencias en `target/`.

---

## 9) Comandos utiles de Gradle

- Ejecutar todo y crear reporte:
  ```powershell
  .\gradlew.bat clean test aggregate
  ```
- Solo correr tests:
  ```powershell
  .\gradlew.bat test
  ```
- Re-generar reporte si ya corriste desde el IDE:
  ```powershell
  .\gradlew.bat aggregate
  ```
- Forzar ejecucion aunque Gradle diga "up-to-date":
  ```powershell
  .\gradlew.bat test --rerun-tasks
  ```
- Ejecutar en modo headless (ambiente CI):
  ```powershell
  .\gradlew.bat test -Denvironment=ci
  ```

---

## 10) Checklist del beginner

1) Confirmo Java 17 (`java -version`).
2) Abro el proyecto en IntelliJ (Gradle importado).
3) Reviso `build.gradle` y `serenity.conf`.
4) Leo el feature y entiendo el comportamiento.
5) Ubico Targets, Tasks, Questions y Steps.
6) Ejecuto `clean test aggregate`.
7) Abro el reporte de Serenity en `target/site/serenity/index.html`.

---

## 11) Buenas practicas basicas (mentor mode)

- **Locators estables**: preferir `id` o `data-*` antes que XPaths largos.
- **Evita `Thread.sleep`**: Serenity gestiona sincronizacion; si algo falla, ajusta esperas explicitas.
- **Tasks pequenas**: una accion clara por Task -> mejor mantenibilidad.
- **Questions claras**: expresa lo que el usuario ve, no detalles tecnicos.
- **Escenarios legibles**: Gherkin debe parecer lenguaje humano.

---

Si quieres, en la siguiente sesion agregamos mas escenarios, manejo de datos y validaciones avanzadas.
