# HospitalManagementSystem
A Java console application for managing patients, doctors, departments and appointments.

## Run
In IntelliJ IDEA: open the folder, mark `src` as Sources Root, set a JDK (17+), run `Main`.

In a terminal:

    javac -d out src/*.java
    java -cp out Main
    java -cp out TestRunner

## Design
- **Inheritance:** `Person` is the direct superclass of `Patient` and `Doctor`. `Object` is their indirect superclass; `toString()` overrides an `Object` method.
- **Interface:** `Patient` implements `Billable`.
- **Aggregation:** `Department` holds doctors that are created outside it and exist independently.
- **Association:** `Appointment` references an existing `Patient` and `Doctor`.
- **Composition:** `Appointment` creates and owns its `AppointmentDetails`.
- **Access modifiers:** subclasses use the protected `id`; `shortLabel()` in `Person` is package-private and called by `Department` and `Appointment`.

UML diagram: `docs/uml.png`. Test evidence: `docs/TESTS.md`.
