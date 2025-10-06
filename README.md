# QABrains-Automate

This repository contains automated UI tests for the QABrains practice site. The tests are implemented in Java using JUnit 5 and Selenium WebDriver, and are designed to be run with the included Gradle wrapper.

## Tests included (what's actually in this repo)

- `src/test/java/loginPage.java`  
	- Uses JUnit 5 and Selenium ChromeDriver.  
	- Tests: login with valid credentials, then post a comment.  
	- Uses ordered tests via `@Order` to run login before the comment step.

- `src/test/java/formReg.java`  
	- Uses JUnit 5 and Selenium ChromeDriver.  
	- Test: open the registration page and fill the form (name, country, account, email, password) then submit.

These classes are the authoritative source for what the project runs. Nothing outside `src/test/java` is required to run the tests except the build files and a matching ChromeDriver.

## Prerequisites

- Java 11 or newer installed and available on your PATH.  
- Google Chrome browser installed (version should match your ChromeDriver).  
- ChromeDriver executable available on your PATH, or configured by your system so `new ChromeDriver()` works. (The tests currently create `new ChromeDriver()` directly.)
- Gradle is not required globally — use the included Gradle Wrapper (`gradlew` / `gradlew.bat`).

If you prefer not to manage ChromeDriver manually, consider adding WebDriverManager to the project and updating the tests to use it; I can assist with that change.

## Run tests (Windows PowerShell)

From the repository root run:

```powershell
.\gradlew.bat test
```

Run a single test class (example matching by class name):

```powershell
.\gradlew.bat test --tests "*loginPage*"
```

Where test reports appear after a run:

- HTML report: `build/reports/tests/test/index.html`  
- Raw results (XML): `build/test-results/`

## Project layout (quick)

- `build.gradle`, `settings.gradle`, `gradlew`, `gradlew.bat` — Gradle build files and wrapper  
- `src/test/java` — Selenium/JUnit test source files (see classes above)  
- `build/` — Gradle output (compiled classes, reports) — ignored by Git

## Git and repository hygiene

Only files required for the tests and build should be stored in the repository. The following are intentionally excluded via `.gitignore` (do not commit these):

- IDE metadata (e.g. `.idea/`, `.vscode/`)  
- Build outputs (`build/`, `out/`) and compiled classes (`*.class`)  
- Test reports and results (`build/reports/`, `build/test-results/`, `test-results/`)  
- Binary or temporary files (`*.bin`, `tmp/`, `temp/`, `*.log`)

If you have already committed any of those, you can remove them from the index and commit the removal so `.gitignore` takes effect.

## Next improvements I can make (optional)

- Add WebDriverManager and update tests so ChromeDriver is downloaded and managed automatically.  
- Add a small GitHub Actions workflow to run `gradlew test` on push/PR.  
- Add a `CONTRIBUTING.md` or `LICENSE` if you plan to publish this repository.

If you want one of those, tell me which and I will add it.
