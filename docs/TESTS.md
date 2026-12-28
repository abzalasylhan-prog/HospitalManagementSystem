# Test evidence

## Class tests (TestRunner)

| Input | Expected | Actual | Status |
|---|---|---|---|
| Create patient, then doctor | true | true | PASS |
| Constructor: blank name | Unknown | Unknown | PASS |
| Constructor: age 121 | 0 | 0 | PASS |
| Constructor: salary -1 | 0.0 | 0.0 | PASS |
| setAge(-5) on age 40 | 40 | 40 | PASS |
| setName(null) | Doc | Doc | PASS |
| setSalary(NaN) | 100.0 | 100.0 | PASS |
| Charge 2000 to 5000 | 7000.0 | 7000.0 | PASS |
| Pay 3000 from 7000 | 4000.0 | 4000.0 | PASS |
| Pay 5000 from 4000 accepted? | false | false | PASS |
| Charge or pay 0.0 accepted? | false | false | PASS |
| Charge or pay -1.0 accepted? | false | false | PASS |
| Charge or pay NaN accepted? | false | false | PASS |
| Charge or pay Infinity accepted? | false | false | PASS |
| Balance after rejections | 4000.0 | 4000.0 | PASS |

## Menu tests (Main)

Input, one entry per line: `1 3 4 5 999 abc 6 1 2000 7 1 3000 7 1 5000 8 4 Dermatology 4 0 `

Expected: patients, departments and appointments are listed; ID 999 gives "person not found"; "abc" gives "invalid menu option"; balance 5000 becomes 7000, then 4000; paying 5000 is rejected; appointment 1 shows Dermatology; 0 exits normally.

Actual output (exit code 0):

```
All people (polymorphism):
Patient #1 | ID: 1, Name: Aruzhan Sadykova, Age: 24, Diagnosis: Migraine, Balance: 5000.0
Patient #2 | ID: 2, Name: Daniyar Akhmetov, Age: 41, Diagnosis: Hypertension, Balance: 12000.0
Patient #3 | ID: 3, Name: Madina Omarova, Age: 33, Diagnosis: Asthma, Balance: 3000.0
Doctor #4 | ID: 4, Name: Aigerim Nurlanova, Age: 38, Specialization: Neurology, Salary: 650000.0
Doctor #5 | ID: 5, Name: Timur Kassymov, Age: 50, Specialization: Cardiology, Salary: 720000.0
Doctor #6 | ID: 6, Name: Yerlan Seitov, Age: 45, Specialization: Pulmonology, Salary: 600000.0

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: Patient #1 | ID: 1, Name: Aruzhan Sadykova, Age: 24, Diagnosis: Migraine, Balance: 5000.0
Patient #2 | ID: 2, Name: Daniyar Akhmetov, Age: 41, Diagnosis: Hypertension, Balance: 12000.0
Patient #3 | ID: 3, Name: Madina Omarova, Age: 33, Diagnosis: Asthma, Balance: 3000.0

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: Department: Neurology
  Aigerim Nurlanova (ID 4) - Neurology
Department: Internal Medicine
  Timur Kassymov (ID 5) - Cardiology
  Yerlan Seitov (ID 6) - Pulmonology

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: Appointment: Aruzhan Sadykova (ID 1) with Aigerim Nurlanova (ID 4)
  Patient: ID: 1, Name: Aruzhan Sadykova, Age: 24, Diagnosis: Migraine, Balance: 5000.0
  Doctor:  ID: 4, Name: Aigerim Nurlanova, Age: 38, Specialization: Neurology, Salary: 650000.0
  Date: 2027-01-11, Time: 09:00, Room: 101
Appointment: Daniyar Akhmetov (ID 2) with Timur Kassymov (ID 5)
  Patient: ID: 2, Name: Daniyar Akhmetov, Age: 41, Diagnosis: Hypertension, Balance: 12000.0
  Doctor:  ID: 5, Name: Timur Kassymov, Age: 50, Specialization: Cardiology, Salary: 720000.0
  Date: 2027-01-11, Time: 10:30, Room: 205
Appointment: Madina Omarova (ID 3) with Yerlan Seitov (ID 6)
  Patient: ID: 3, Name: Madina Omarova, Age: 33, Diagnosis: Asthma, Balance: 3000.0
  Doctor:  ID: 6, Name: Yerlan Seitov, Age: 45, Specialization: Pulmonology, Salary: 600000.0
  Date: 2027-01-12, Time: 14:00, Room: 110

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: ID: Error: person not found.

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: Error: invalid menu option.

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: ID: Amount: Success. Balance: 7000.0

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: ID: Amount: Success. Balance: 4000.0

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: ID: Amount: Error: rejected. Balance: 4000.0

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: ID: New specialization: Success: specialization updated.

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: Appointment: Aruzhan Sadykova (ID 1) with Aigerim Nurlanova (ID 4)
  Patient: ID: 1, Name: Aruzhan Sadykova, Age: 24, Diagnosis: Migraine, Balance: 4000.0
  Doctor:  ID: 4, Name: Aigerim Nurlanova, Age: 38, Specialization: Dermatology, Salary: 650000.0
  Date: 2027-01-11, Time: 09:00, Room: 101
Appointment: Daniyar Akhmetov (ID 2) with Timur Kassymov (ID 5)
  Patient: ID: 2, Name: Daniyar Akhmetov, Age: 41, Diagnosis: Hypertension, Balance: 12000.0
  Doctor:  ID: 5, Name: Timur Kassymov, Age: 50, Specialization: Cardiology, Salary: 720000.0
  Date: 2027-01-11, Time: 10:30, Room: 205
Appointment: Madina Omarova (ID 3) with Yerlan Seitov (ID 6)
  Patient: ID: 3, Name: Madina Omarova, Age: 33, Diagnosis: Asthma, Balance: 3000.0
  Doctor:  ID: 6, Name: Yerlan Seitov, Age: 45, Specialization: Pulmonology, Salary: 600000.0
  Date: 2027-01-12, Time: 14:00, Room: 110

1 Patients  2 Doctors  3 Departments  4 Appointments
5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit
Choice: Goodbye!
```
