/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medicarejodyst10533111;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import com.mycompany.medicarejodyst10533111.MedicarejodyST10533111.Bed;
import com.mycompany.medicarejodyst10533111.MedicarejodyST10533111.HospitalSystem;
import com.mycompany.medicarejodyst10533111.MedicarejodyST10533111.InPatient;
import com.mycompany.medicarejodyst10533111.MedicarejodyST10533111.InvalidPatientDataException;
import com.mycompany.medicarejodyst10533111.MedicarejodyST10533111.Patient;
import com.mycompany.medicarejodyst10533111.MedicarejodyST10533111.PatientCategory;
import com.mycompany.medicarejodyst10533111.MedicarejodyST10533111.PatientNotFoundException;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 *
 * @author Student
 */
//jody ST10533111 MEDICAL SYSTEM

public class MedicarejodyST10533111Test {
/**
 * JUnit 5 test suite for MedicarejodyST10533111.
 *
 * Since most HospitalSystem methods communicate results via console output
 * rather than return values, System.out / System.err are redirected to an
 * in-memory buffer for each test so the printed output can be asserted on.
 */


    private final ByteArrayOutputStream outBuffer = new ByteArrayOutputStream();
    private final ByteArrayOutputStream errBuffer = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;

    private HospitalSystem hospital;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outBuffer));
        System.setErr(new PrintStream(errBuffer));
        hospital = new HospitalSystem();
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    private String out() {
        return outBuffer.toString();
    }

    private String err() {
        return errBuffer.toString();
    }

    // Convenience factories 
//jody ST10533111 MEDICAL SYSTEM

    private Patient outpatient(int id) throws InvalidPatientDataException {
        return new Patient(id, "Jane", "Doe", 30, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now());
    }

    private InPatient inpatient(int id) throws InvalidPatientDataException {
        return new InPatient(id, "John", "Smith", 45, "M", "Fracture", LocalDate.now(), 2, 0);
    }
//jody ST10533111 MEDICAL SYSTEM

    // Patient construction / validation
    @Nested
    @DisplayName("Patient construction validation")
    class PatientValidationTests {

        @Test
        @DisplayName("Valid patient data constructs successfully")
        void validPatientConstructs() throws InvalidPatientDataException {
            Patient p = outpatient(1);
            assertEquals(1, p.getPatientId());
            assertEquals("Jane", p.getFirstName());
            assertEquals("Doe", p.getLastName());
            assertEquals(PatientCategory.OUTPATIENT, p.getCategory());
        }

        @Test
        @DisplayName("Non-positive patient ID throws InvalidPatientDataException")
        void nonPositiveIdThrows() {
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(0, "Jane", "Doe", 30, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(-5, "Jane", "Doe", 30, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
        }

        @Test
        @DisplayName("Empty or null first name throws InvalidPatientDataException")
        void invalidFirstNameThrows() {
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(1, "", "Doe", 30, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(1, "   ", "Doe", 30, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(1, null, "Doe", 30, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
        }

        @Test
        @DisplayName("Empty or null last name throws InvalidPatientDataException")
        void invalidLastNameThrows() {
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(1, "Jane", "", 30, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(1, "Jane", null, 30, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
        }

        @Test
        @DisplayName("Age outside 0-150 throws InvalidPatientDataException")
        void invalidAgeThrows() {
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(1, "Jane", "Doe", -1, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
            assertThrows(InvalidPatientDataException.class, () ->
                    new Patient(1, "Jane", "Doe", 151, "F", "Flu", PatientCategory.OUTPATIENT, LocalDate.now()));
        }

        @Test
        @DisplayName("Boundary ages 0 and 150 are accepted")
        void boundaryAgesAccepted() throws InvalidPatientDataException {
            Patient young = new Patient(1, "Baby", "Doe", 0, "F", "Checkup", PatientCategory.OUTPATIENT, LocalDate.now());
            Patient old = new Patient(2, "Old", "Doe", 150, "M", "Checkup", PatientCategory.OUTPATIENT, LocalDate.now());
            assertEquals(0, young.age);
            assertEquals(150, old.age);
        }
    }
//jody ST10533111 MEDICAL SYSTEM

    // InPatient specific behavior
    @Nested
    @DisplayName("InPatient behavior")
    class InPatientTests {

        @Test
        @DisplayName("New InPatient starts with no bed allocated")
        void newInPatientHasNoBed() throws InvalidPatientDataException {
            InPatient ip = inpatient(1);
            assertEquals(0, ip.getBedNumber());
            assertEquals(2, ip.getWardNumber());
            assertEquals(PatientCategory.INPATIENT, ip.getCategory());
        }

        @Test
        @DisplayName("setBedNumber updates the bed number")
        void setBedNumberUpdates() throws InvalidPatientDataException {
            InPatient ip = inpatient(1);
            ip.setBedNumber(5);
            assertEquals(5, ip.getBedNumber());
        }

        @Test
        @DisplayName("displayDetails shows 'Not Allocated' when no bed assigned")
        void displayDetailsShowsNotAllocated() throws InvalidPatientDataException {
            InPatient ip = inpatient(1);
            ip.displayDetails();
            assertTrue(out().contains("Not Allocated"));
        }

        @Test
        @DisplayName("displayDetails shows the bed code once a bed is assigned")
        void displayDetailsShowsBedCode() throws InvalidPatientDataException {
            InPatient ip = inpatient(1);
            ip.setBedNumber(7);
            ip.displayDetails();
            assertTrue(out().contains("Bed: BO7"));
        }
    }
//jody ST10533111 MEDICAL SYSTEM

    // Bed class
    @Nested
    @DisplayName("Bed behavior")
    class BedTests {

        @Test
        @DisplayName("New bed starts unoccupied")
        void newBedUnoccupied() {
            Bed bed = new Bed(3);
            assertFalse(bed.isOccupied());
            assertEquals(3, bed.getBedNumber());
            assertEquals(-1, bed.getPatientId());
        }

        @Test
        @DisplayName("occupy marks the bed occupied and records the patient id")
        void occupySetsState() {
            Bed bed = new Bed(3);
            bed.occupy(42);
            assertTrue(bed.isOccupied());
            assertEquals(42, bed.getPatientId());
        }

        @Test
        @DisplayName("vacate clears occupancy and patient id")
        void vacateClearsState() {
            Bed bed = new Bed(3);
            bed.occupy(42);
            bed.vacate();
            assertFalse(bed.isOccupied());
            assertEquals(-1, bed.getPatientId());
        }

        @Test
        @DisplayName("getDisplay reflects occupied vs available state")
        void getDisplayReflectsState() {
            Bed bed = new Bed(1);
            assertTrue(bed.getDisplay().startsWith("BO1"));
            bed.occupy(99);
            assertTrue(bed.getDisplay().startsWith("B1"));
            assertTrue(bed.getDisplay().contains("[X]"));
        }
    }
//jody ST10533111 MEDICAL SYSTEM

    // HospitalSystem: patient management
    @Nested
    @DisplayName("HospitalSystem patient management")
    class PatientManagementTests {

        @Test
        @DisplayName("registerPatient adds the patient and prints confirmation")
        void registerPatientAddsPatient() throws Exception {
            hospital.registerPatient(outpatient(1));
            assertTrue(out().contains("Patient registered successfully."));
            assertEquals(1, hospital.searchById(1).getPatientId());
        }

        @Test
        @DisplayName("searchById finds a registered patient")
        void searchByIdFindsPatient() throws Exception {
            hospital.registerPatient(outpatient(10));
            Patient found = hospital.searchById(10);
            assertEquals("Jane", found.getFirstName());
        }
//jody ST10533111 MEDICAL SYSTEM

        @Test
        @DisplayName("searchById throws PatientNotFoundException for unknown id")
        void searchByIdThrowsWhenMissing() {
            assertThrows(PatientNotFoundException.class, () -> hospital.searchById(999));
        }

        @Test
        @DisplayName("deletePatient removes an existing patient")
        void deletePatientRemovesPatient() throws Exception {
            hospital.registerPatient(outpatient(5));
            hospital.deletePatient(5);
            assertTrue(out().contains("Patient deleted."));
            assertThrows(PatientNotFoundException.class, () -> hospital.searchById(5));
        }

        @Test
        @DisplayName("deletePatient on unknown id prints an error and does not throw")
        void deleteUnknownPatientPrintsError() {
            hospital.deletePatient(123);
            assertTrue(err().contains("Patient with ID 123 not found."));
        }

        @Test
        @DisplayName("deletePatient releases the patient's bed if one was allocated")
        void deletePatientReleasesBed() throws Exception {
            hospital.registerPatient(inpatient(1));
            hospital.allocateBed(1);
            outBuffer.reset();

            hospital.deletePatient(1);

            assertTrue(out().contains("released"));
            hospital.displayAvailableBeds();
            assertTrue(out().contains("Total Available: 20"));
        }
//jody ST10533111 MEDICAL SYSTEM

        @Test
        @DisplayName("displayAllPatients reports when no patients are registered")
        void displayAllPatientsEmpty() {
            hospital.displayAllPatients();
            assertTrue(out().contains("No patients registered."));
        }

        @Test
        @DisplayName("displayAllPatients lists every registered patient")
        void displayAllPatientsListsPatients() throws Exception {
            hospital.registerPatient(outpatient(1));
            hospital.registerPatient(outpatient(2));
            outBuffer.reset();

            hospital.displayAllPatients();

            String output = out();
            assertTrue(output.contains("ID: 1"));
            assertTrue(output.contains("ID: 2"));
        }
    }
//jody ST10533111 MEDICAL SYSTEM

    // HospitalSystem: bed management
    @Nested
    @DisplayName("HospitalSystem bed management")
    class BedManagementTests {

        @Test
        @DisplayName("allocateBed assigns the first free bed to an InPatient")
        void allocateBedAssignsFirstFreeBed() throws Exception {
            hospital.registerPatient(inpatient(1));
            hospital.allocateBed(1);

            assertTrue(out().contains("Bed BO1 allocated to John Smith"));
            InPatient ip = (InPatient) hospital.searchById(1);
            assertEquals(1, ip.getBedNumber());
        }

        @Test
        @DisplayName("allocateBed refuses non-INPATIENT categories")
        void allocateBedRefusesNonInpatient() throws Exception {
            hospital.registerPatient(outpatient(1));
            hospital.allocateBed(1);
            assertTrue(err().contains("Only INPATIENTS can be allocated a bed."));
        }
//jody ST10533111 MEDICAL SYSTEM

        @Test
        @DisplayName("allocateBed refuses when the patient already has a bed")
        void allocateBedRefusesDuplicateAllocation() throws Exception {
            hospital.registerPatient(inpatient(1));
            hospital.allocateBed(1);
            errBuffer.reset();

            hospital.allocateBed(1);

            assertTrue(err().contains("already has bed BO1"));
        }

        @Test
        @DisplayName("allocateBed reports an error for an unknown patient id")
        void allocateBedUnknownPatient() {
            hospital.allocateBed(555);
            assertTrue(err().contains("not found"));
        }

        @Test
        @DisplayName("allocateBed reports no beds available once all 20 beds are full")
        void allocateBedNoBedsAvailable() throws Exception {
            for (int i = 1; i <= 20; i++) {
                hospital.registerPatient(new InPatient(i, "P" + i, "L" + i, 30, "M", "Cond", LocalDate.now(), 1, 0));
                hospital.allocateBed(i);
            }
            hospital.registerPatient(new InPatient(21, "Extra", "Patient", 30, "M", "Cond", LocalDate.now(), 1, 0));
            errBuffer.reset();

            hospital.allocateBed(21);

            assertTrue(err().contains("No beds available in the ward."));
        }
//jody ST10533111 MEDICAL SYSTEM

        @Test
        @DisplayName("releaseBed frees the bed and resets the patient's bed number")
        void releaseBedFreesBed() throws Exception {
            hospital.registerPatient(inpatient(1));
            hospital.allocateBed(1);

            hospital.releaseBed(1);

            assertTrue(out().contains("Bed BO1 released."));
            InPatient ip = (InPatient) hospital.searchById(1);
            assertEquals(0, ip.getBedNumber());
        }

        @Test
        @DisplayName("releaseBed rejects an out-of-range bed number")
        void releaseBedRejectsOutOfRange() {
            hospital.releaseBed(0);
            assertTrue(err().contains("Invalid bed number."));

            errBuffer.reset();
            hospital.releaseBed(21);
            assertTrue(err().contains("Invalid bed number."));
        }
//jody ST10533111 MEDICAL SYSTEM

        @Test
        @DisplayName("displayAvailableBeds reports all 20 beds free on a new system")
        void displayAvailableBedsInitially() {
            hospital.displayAvailableBeds();
            assertTrue(out().contains("Total Available: 20"));
        }

        @Test
        @DisplayName("displayOccupiedBeds reflects allocations")
        void displayOccupiedBedsReflectsAllocations() throws Exception {
            hospital.registerPatient(inpatient(1));
            hospital.allocateBed(1);
            outBuffer.reset();

            hospital.displayOccupiedBeds();

            assertTrue(out().contains("Total Occupied: 1"));
        }
//jody ST10533111 MEDICAL SYSTEM

        @Test
        @DisplayName("displayWardLayout prints a 4x5 grid with legend")
        void displayWardLayoutPrintsGrid() {
            hospital.displayWardLayout();
            String output = out();
            assertTrue(output.contains("WARD LAYOUT 4x5"));
            assertTrue(output.contains("Legend: BO# = Available | B#X = Occupied"));
        }
    }
//jody ST10533111 MEDICAL SYSTEM

    // HospitalSystem: reports
    @Nested
    @DisplayName("HospitalSystem reports")
    class ReportTests {

        @Test
        @DisplayName("generateReports computes correct occupancy percentage")
        void generateReportsComputesOccupancy() throws Exception {
            hospital.registerPatient(inpatient(1));
            hospital.registerPatient(inpatient(2));
            hospital.allocateBed(1);
            hospital.allocateBed(2);
            outBuffer.reset();

            hospital.generateReports();

            String output = out();
            assertTrue(output.contains("Total Registered Patients: 2"));
            assertTrue(output.contains("Occupied Beds: 2"));
            assertTrue(output.contains("Available Beds: 18"));
            assertTrue(output.contains("Ward Occupancy: 10.00%"));
        }
//jody ST10533111 MEDICAL SYSTEM

        @Test
        @DisplayName("generateReports on an empty system shows zero occupancy")
        void generateReportsEmptySystem() {
            hospital.generateReports();
            String output = out();
            assertTrue(output.contains("Total Registered Patients: 0"));
            assertTrue(output.contains("Ward Occupancy: 0.00%"));
        }
    }
}    

