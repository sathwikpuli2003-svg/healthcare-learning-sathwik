# Lesson 4 – FHIR R4 Resource Examples

Fictional healthcare scenarios for the first 50 resources.

## 1. Account

A patient stays in the hospital for three days. The billing department uses an Account to track the charges for the stay, lab tests and treatment.

## 2. ActivityDefinition

A clinic creates a reusable instruction for nurses to measure blood pressure during routine checkups. The instruction is stored as an ActivityDefinition.

## 3. AdverseEvent

A patient develops a rash after receiving a vaccine. The nurse records the event and its timing using AdverseEvent without assuming the vaccine caused it.

## 4. AllergyIntolerance

A patient tells the doctor that penicillin previously caused hives. The doctor records this in AllergyIntolerance so it is visible during future prescribing.

## 5. Appointment

A patient books a cardiology consultation for Tuesday at 10 AM. The clinic creates an Appointment with the patient, doctor and scheduled time.

## 6. AppointmentResponse

The cardiologist confirms availability for the Tuesday consultation. An AppointmentResponse records the doctor's acceptance.

## 7. AuditEvent

A nurse opens a patient's electronic chart at 10 AM. An AuditEvent records who accessed the chart and when for security monitoring.

## 8. Basic

A hospital needs to record a custom nonclinical patient support-program record that has no suitable dedicated R4 resource. It uses Basic with a defined code and extensions.

## 9. Binary

A hospital stores the actual bytes of a PDF discharge letter in a Binary resource so an authorized application can retrieve the file.

## 10. BiologicallyDerivedProduct

A blood bank prepares a unit of donated red blood cells. A BiologicallyDerivedProduct records its identity and collection details.

## 11. BodyStructure

A dermatologist identifies a lesion on a patient's left forearm. BodyStructure describes the specific anatomical location for follow-up.

## 12. Bundle

An application searches for a patient's lab results and receives three Observation records together in a searchset Bundle.

## 13. CapabilityStatement

Before connecting to a hospital API, a developer reads its CapabilityStatement to check whether Patient search is supported.

## 14. CarePlan

A doctor creates a diabetes management plan that includes glucose monitoring and a follow-up visit in three months. CarePlan records these planned activities and goals.

## 15. CareTeam

A patient with diabetes receives support from a nurse, dietitian and endocrinologist. CareTeam records the people involved and their roles.

## 16. CatalogEntry

A hospital pharmacy adds an oral medication to its electronic catalog. A CatalogEntry points to the medication record and indicates its availability in the catalog.

## 17. ChargeItem

A patient receives a CT scan during a hospital visit. A ChargeItem records the billable service and the patient associated with it.

## 18. ChargeItemDefinition

A hospital defines a standard MRI charge of $500 under specified billing conditions. ChargeItemDefinition stores the reusable charging rules.

## 19. Claim

A clinic submits a $200 claim to an insurer for an outpatient procedure. Claim records the requested payment and service details.

## 20. ClaimResponse

The insurer processes the $200 claim and determines that $150 is payable. ClaimResponse records the adjudication result.

## 21. ClinicalImpression

A doctor examines a patient with fever and cough and suspects pneumonia while awaiting test results. ClinicalImpression records the assessment and reasoning.

## 22. CodeSystem

A hospital defines local visit-reason codes such as FU for follow-up and NC for new consultation. CodeSystem records the codes and their meanings.

## 23. Communication

A nurse sends a secure portal message informing a patient that lab results are ready. Communication records the message that was sent.

## 24. CommunicationRequest

A clinic requests that its messaging system send a reminder one day before a patient's visit. CommunicationRequest records the requested communication.

## 25. CompartmentDefinition

A developer defines which resource types and reference paths associate records with a Patient compartment, such as Observation through its subject. CompartmentDefinition describes that scope, not access permissions by itself.

## 26. Composition

A doctor prepares a discharge summary with sections for diagnoses, medications and follow-up instructions. Composition organizes these sections into a clinical document.

## 27. ConceptMap

A hospital uses the local code LAB-HGB for a blood hemoglobin test. ConceptMap links it to the corresponding LOINC concept after the mapping is verified.

## 28. Condition

A doctor confirms that a patient has type 2 diabetes. Condition records the diagnosis and its clinical status.

## 29. Consent

A patient agrees to share specified medical records with a specialist for treatment. Consent records the permission and its limits.

## 30. Contract

A hospital and a partner clinic sign an agreement defining the terms of exchanging health information. Contract represents the agreement and its parties.

## 31. Coverage

A patient presents insurance policy POL-123 at registration. Coverage records the beneficiary, insurer and policy details.

## 32. CoverageEligibilityRequest

Before scheduling an MRI, a clinic sends a CoverageEligibilityRequest asking the insurer whether the patient's imaging benefit is active.

## 33. CoverageEligibilityResponse

The insurer returns a CoverageEligibilityResponse stating that imaging is covered and prior authorization is required. This response is not itself authorization.

## 34. DetectedIssue

A prescribing system identifies a possible interaction between two medications ordered for a patient. DetectedIssue records the concern for clinician review.

## 35. Device

A hospital assigns an insulin pump with serial number PUMP-102 to a patient. Device identifies that individual pump.

## 36. DeviceDefinition

A manufacturer describes an ECG monitor model, including its model number and specifications. DeviceDefinition represents the model rather than an individual unit.

## 37. DeviceMetric

A pulse oximeter has a metric for oxygen saturation measured as a percentage. DeviceMetric describes that measurement capability, while Observation holds an actual reading.

## 38. DeviceRequest

A doctor orders a home oxygen concentrator for a patient. DeviceRequest records the requested device and intended patient.

## 39. DeviceUseStatement

A patient reports using a blood glucose meter at home every morning. DeviceUseStatement records the reported device use.

## 40. DiagnosticReport

A laboratory completes a CBC test and issues a DiagnosticReport linking the hemoglobin, white blood cell and platelet results.

## 41. DocumentManifest

A hospital transfers a discharge summary and two lab reports to another facility. DocumentManifest lists the documents included in the transfer.

## 42. DocumentReference

A hospital receives a C-CDA XML discharge summary from another provider. DocumentReference records its document type, patient and a link to the content.

## 43. EffectEvidenceSynthesis

A research team combines results from several studies comparing two treatments. EffectEvidenceSynthesis summarizes the estimated treatment effect and its uncertainty.

## 44. Encounter

A patient arrives at a clinic for a scheduled checkup and is seen by a physician. Encounter records the actual visit, including its status and participants.

## 45. Endpoint

A hospital publishes the FHIR API address https://ehr.example.org/fhir for approved integrations. Endpoint describes the technical connection details.

## 46. EnrollmentRequest

A member applies to join a health insurance plan. EnrollmentRequest records the enrollment submission to the insurer.

## 47. EnrollmentResponse

The insurance company processes the enrollment application and confirms successful enrollment. EnrollmentResponse records the outcome of that request.

## 48. EpisodeOfCare

A maternity clinic manages a patient's pregnancy care over several months and multiple visits. EpisodeOfCare represents the ongoing period of care responsibility.

## 49. EventDefinition

A hospital defines a reusable event that occurs when a patient's discharge status changes. EventDefinition describes the trigger that another workflow can use to start follow-up activities.

## 50. Evidence

A researcher creates an Evidence record describing the population, exposure and outcomes studied in research on a diabetes treatment.

## Reference

https://hl7.org/fhir/R4/resourcelist.html
