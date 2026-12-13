# AGENTS.md — rules for an AI coding agent
Context: Java 21 / Maven / JUnit 6 learning project.
Goal: behavior-preserving refactoring of the legacy rental service.
- Keep Customer.statement() output exactly as before for supported inputs.
- Do not modify tariffs, reward points, or rounding/formatting rules.
- Movie pricing: REGULAR=2 for 1–2 days then +1.5/day;
  CHILDRENS=1.5 for 1–3 days then +1.25/day;
  NEW_RELEASE=3/day.
- Movie points: REGULAR=1; CHILDRENS=1; NEW_RELEASE=1 or 2 (2+ days).
- PS3: base=4 for <=4 days, then +1.25/day; console=+29.99+days;
  points=2 plus days beyond 4 when console rented.
- Xbox 360: base=3.5 for <=3 days, then +1.5/day;
  console=+29.99+days; points=2 plus days beyond 3 with console.
- Wii: base=3 for <=4 days, then +1.5/day;
  console=+0.75+29.99+days; points=1 plus days with console.
- Do not edit pom.xml, tests, or CI without explicit authorization.
- First suggest a plan and possible risks; then propose a minimal diff.
- Prefer semantic IDE refactorings; keep one change per step.
- Run tests after changes, if tools are available; never invent outcomes.
- Do not send credentials, personal records, or secret files to a model.