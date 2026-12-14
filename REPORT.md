### Assignment 02 - Synthea, C-CDA and FHIR

## 1. Setup and patient data

For this assignment, I installed Java 17 on my Mac and downloaded the Synthea JAR file. I checked the Java version using `java -version`. My installed version is 17.0.21.1.

I used the following command to generate patient data:

```bash
java -jar synthea-with-dependencies.jar -p 1 --exporter.ccda.export=true --exporter.fhir.export=true
```

I used the JAR file instead of cloning the repository as shown in the presentation. After running the command, I found the `ccda`, `fhir` and `metadata` folders inside `output`.

The patient name in my first output filename is Alberto639 Pfannerstill264. I got both an XML and a JSON file with the same filename apart from the extension:

`Alberto639_Pfannerstill264_200aad63-0a2e-7dd0-ac54-e71930fbe58f`

I still need to generate and inspect one or two more patients.

## 2. UUID

UUID stands for Universally Unique Identifier. It is used to identify records with a very low chance of duplication. I ran `uuidgen` in Terminal and got:

`34FA5A28-1349-401D-8F47-FF9292629CC4`

This is separate from the UUID in my patient filename. In FHIR, a resource ID identifies a resource, while an identifier can represent a medical record number (MRN). The identifier system tells us who assigns or manages that identifier.

## 3. FHIR resources

From the lesson, I learned the purpose of these resources. I still need to confirm the examples in my JSON files.

| Resource | What it represents | Example from my file |
|---|---|---|
| Patient | Patient details | To check |
| Encounter | Hospital or clinic visit | To check |
| Condition | Diagnosis or health condition | To check |
| Observation | Lab result or vital sign | To check |
| Bundle | Collection of FHIR resources | Bundle type to check |

A Bundle can be a transaction, document or searchset. The type tells us how the resources in the Bundle are meant to be used.

## 4. Resource references

I learned that resources are connected through references. These are the three relationships I need to check in my patient JSON file:

| Reference field | Points to | Actual reference and matching target ID or fullUrl |
|---|---|---|
| Encounter.subject | Patient | To check |
| Observation.subject | Patient | To check |
| Observation.encounter | Encounter | To check |

If a reference starts with `urn:uuid:`, I can look for the matching `fullUrl` in the Bundle. I also need to check that the target is the correct resource type and belongs to the same patient.

## 5. C-CDA and FHIR comparison

C-CDA stores clinical information in an XML document. FHIR represents the information using separate resources. The following table shows the concepts I will compare in my actual files.

| Clinical information | C-CDA XML | FHIR JSON | Matching data from my files |
|---|---|---|---|
| Patient details | recordTarget | Patient | To check |
| Diagnosis | Problem observation entries | Condition | To check |
| Lab result or vital sign | Result observation entries | Observation | To check |

The two formats do not always have an exact one-to-one mapping.

## 6. Possible support issue

One possible issue is that an Observation fails to import because its patient reference cannot be found. This is a practice scenario from the lesson, not an error I encountered.

Expected result: The Observation should be linked to the correct Patient.

If I receive this error, I would:

1. Check the `subject.reference` in the Observation.
2. Check whether the Patient resource exists and compare its ID or `fullUrl` with the reference.
3. Check the Bundle type and transaction request details.
4. Review the HTTP status, OperationOutcome and server logs, if available.
5. Validate the corrected data and try the import again in a test environment.

## 7. What I learned

I was able to install Java, run Synthea, generate synthetic patient files in both formats and generate a UUID. I learned the difference between C-CDA documents and FHIR resources. I also learned that a valid JSON file may still fail FHIR or US Core validation.

I still need to finish inspecting two to three patient records, verify the three references and compare actual clinical data before submitting this report.

## References

- Lesson 03 - Synthea, C-CDA and FHIR Hands-On
- https://github.com/synthetichealth/synthea
- https://hl7.org/fhir/R4/bundle.html
- https://hl7.org/fhir/us/core/STU9/StructureDefinition-us-core-patient.html
