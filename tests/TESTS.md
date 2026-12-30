# Test results

| Scenario | Input | Expected | Actual |
|---|---|---|---|
| Unique IDs | new Patient, then new Doctor | Different IDs | 1, 2 |
| Invalid constructor values | name " ", age 200, specialization "", salary -1 | Safe defaults | Unknown, 0, Not assigned, 0.0 |
| Invalid setters | name "", age -1, salary NaN | false, unchanged | false, false, false; unchanged |
| Charge | 6, ID 1, 2000 (balance 5000) | 7000 | Success, 7000.0 |
| Payment | 7, ID 1, 3000 | 4000 | Success, 4000.0 |
| Overpayment | 7, ID 1, 5000 | Rejected | Rejected, 4000.0 |
| Bad amounts | 0, -5, NaN, Infinity (balance 5000) | Rejected | All false, 5000.0 |
| Update specialization | 8, ID 4, Neurosurgery, then 4 | Appointment shows new value | Neurosurgery shown |
| Departments / appointments | 3, 4 | Correct linked objects and details | As expected |
| Unknown ID | 5, 99 | Error, menu continues | Error: no person with that ID. |
| Invalid menu input | abc | Error, menu continues | Error: invalid menu option. |
| Exit | 0 | Normal termination | Goodbye!, exit code 0 |