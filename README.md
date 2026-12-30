# HospitalManagementSystem

Java console application for managing patients, doctors, departments and appointments.

## Run
IntelliJ IDEA: open the project, set a JDK (17+), run `Main`.

Terminal:

    javac -d out src/*.java
    java -cp out Main

On startup patients have IDs 1-3 and doctors 4-6.

## Design
- `Person` is the direct superclass of `Patient` and `Doctor`; `Object` is their indirect superclass. `toString()` overrides the `Object` method.
- `Patient` implements `Billable`.
- Aggregation: `Department` holds existing `Doctor` objects.
- Association: `Appointment` references an existing `Patient` and `Doctor`.
- Composition: `Appointment` creates and owns `AppointmentDetails`.
- Access: subclasses use the protected `id` and read private fields through getters; `Doctor.shortLabel()` is package-private and called by `Department`.
- Overriding: menu option 5 calls `displayInfo()` through a `Person` reference.

UML: [docs/uml.png](docs/uml.png). Test evidence: [tests/TESTS.md](tests/TESTS.md).