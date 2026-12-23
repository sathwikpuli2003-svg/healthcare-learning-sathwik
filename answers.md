# Day 2 Assignment — sathwikpuli

## Environment and Synthea evidence

- ## Synthea Setup and Patient Data

- Java version: Java 17
- Synthea: Standalone JAR file
- Git revision: N/A (used the JAR file)

### Command used

java -jar synthea-with-dependencies.jar -p 2 --exporter.fhir.export=true --exporter.ccda.export=true

I used the existing Synthea output files instead of
generating eight new patients with the assignment seed.

### Patient files

FHIR:
Harley673_Jakubowski832_68b52839-4ea3-3436-bc45-7c9dc4050ce1.json

C-CDA:
Harley673_Jakubowski832_68b52839-4ea3-3436-bc45-7c9dc4050ce1.xml

### Patient details

- Name: Harley673 Jakubowski832
- Patient ID: 68b52839-4ea3-3436-bc45-7c9dc4050ce1
- Date of birth: 1962-12-06

The patient ID and date of birth match in both files.

### FHIR Resource Counts

- Patient: 1
- Encounter: 33
- Observation: 277
- Condition: 39
- Procedure: 54
- MedicationRequest: 2
- ServiceRequest: 35
- DiagnosticReport: 75
- Claim: 35
- ExplanationOfBenefit: 35
- Coverage: 35
- Immunization: 13

### C-CDA Sections

Total sections: 11

1. Allergies
2. Medications
3. Diagnostic Results
4. Problems
5. Surgeries
6. Encounters
7. Vital Signs
8. Immunizations
9. Plan of Care
10. Imaging Studies
11. Social History

The Java inspector counts FHIR resourceType
occurrences and reads C-CDA section titles.
It does not perform full FHIR validation.


## MCQ Answers

| Q | Answer | Reason | Evidence |
|---|---|---|---|
| 1 | B | MRN, member ID and subscriber ID are different identifiers used for different purposes. | — |
| 2 | B | ServiceRequest represents the order, while Observation, Procedure and DiagnosticReport represent the test or its results. | — |
| 3 | A | Organization represents the network, Location represents the clinic, Practitioner represents the doctor and PractitionerRole explains their role. | — |
| 4 | B | We need to check patient matching and data exchange before assuming the report is missing. | — |
| 5 | C | Clearinghouse acceptance does not mean the insurance claim is approved for payment. | — |
| 6 | D | We need the complete payment breakdown to understand the remaining $60. | — |
| 7 | B | Active insurance does not mean every service is covered or authorized. | — |
| 8 | C | C-CDA and FHIR are used to exchange clinical data, while X12 837 is used to submit insurance claims. | — |
| 9 | C | We need to verify additional patient identifiers before selecting the correct patient. | — |
| 10 | B | A MedicationRequest shows that medicine was ordered, not that it was given to the patient. | — |
| 11 | B | The practitioner information may be available outside the Bundle, so we need to check the reference. | — |
| 12 | A | C-CDA provides a clinical document, while FHIR Observation stores individual measurements. | — |
| 13 | C | HTTP 200 means the request was successful, but the report was linked to the wrong patient. | — |
| 14 | B | An HL7 implementation guide is a technical standard. Legal requirements depend on the applicable government regulations. | — |
| 15 | B | The FHIR Bundle contains patient information, encounters and other clinical resources. | Patient=1, Encounter=33, Observation=277, Procedure=54. |
| 16 | A | The Encounter contains the patient reference and visit start and end times. | Bundle.entry[1].resource has subject.reference and period.start/end. Start: 1976-01-01T11:19:49-05:00. End: 1976-01-01T11:34:49-05:00. |
| 17 | A | The presence of an order and results does not confirm that a particular order was completed. | ServiceRequest=35, Procedure=54, Observation=277, DiagnosticReport=75. |
| 18 | A | C-CDA organizes clinical data into different sections, but some sections may be empty. | Medications=2 entries, Encounters=33 entries, Allergies=0 entries. |
| 19 | B | MedicationRequest shows a medication order, while MedicationAdministration records medication being given. | MedicationRequest=2, MedicationAdministration=0, MedicationStatement=0. |
| 20 | C | A submitted claim amount does not mean the insurance company paid that amount. | Claim=35, ExplanationOfBenefit=35, Coverage=35. EOB submitted amount=$1202.80. |


## Part B — Synthea Practical Assignment

### B1. Environment Details
- Java version: OpenJDK 17.0.21.1
- Git revision: Not available because I used the standalone Synthea JAR file.

### B2. Patient Selection
- Patient name: Harley673 Jakubowski832
- Patient ID: 68b52839-4ea3-3436-bc45-7c9dc4050ce1
- FHIR file: Harley673_Jakubowski832_68b52839-4ea3-3436-bc45-7c9dc4050ce1.json
- C-CDA file: Harley673_Jakubowski832_68b52839-4ea3-3436-bc45-7c9dc4050ce1.xml
- Both files contain the same patient identifier.

### B3. Java Inspector Output

FHIR resourceType occurrences:
```
{Bundle=1, CarePlan=3, CareTeam=3, Claim=35, Condition=39, Coverage=35, DiagnosticReport=75, DocumentReference=33, Encounter=33, ExplanationOfBenefit=35, Immunization=13, MedicationRequest=2, Observation=277, Patient=1, Procedure=54, Provenance=1, ServiceRequest=35}
```

C-CDA sections found: 11
- Allergies
- Medications
- Diagnostic Results
- Problems
- Surgeries
- Encounters
- Vital Signs
- Immunizations
- Plan of Care
- Imaging Studies
- Social History

### Inspector Limitation
The program counts resource types and extracts XML section titles, but it does not validate the complete FHIR structure or clinical accuracy.

### Real-world Issue Discovered
The patient record contains two MedicationRequest resources but no MedicationAdministration resources. A medication order alone does not confirm that the patient received or consumed the medication.
