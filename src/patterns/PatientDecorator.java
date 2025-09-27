
package patterns;


import gui.PatientsRecords1;


public class PatientDecorator {
    private PatientsRecords1 ui;

    abstract class RoleDecorator {
        protected PatientsRecords1 ui;
        public RoleDecorator(PatientsRecords1 ui) {
            this.ui = ui;
            applyDefaultRestrictions();
        }
        protected void applyDefaultRestrictions() {
            ui.jLabeldiagnisis.setVisible(false);
            ui.jLabelcare.setVisible(false);
            ui.jLabelmedhis.setVisible(false);
            ui.jLabelpres.setVisible(false);
            ui.jLabelvita.setVisible(false);

            ui.jLabelcare.setEditable(false);
            ui.jLabeldiagnisis.setEditable(false);
            ui.jLabelmedhis.setEditable(false);
            ui.jLabelpres.setEditable(false);
            ui.jLabelvita.setEditable(false);

            ui.addbtn.setEnabled(false);
            ui.updatebtn.setEnabled(false);
            ui.deletebtn.setEnabled(false);
            ui.clearbtn.setEnabled(false);
        }
        public abstract void applyRole();
    }

    // Doctor Decorator
    class DoctorDecorator extends RoleDecorator {
        public DoctorDecorator(PatientsRecords1 ui) { super(ui); }
        @Override
        public void applyRole() {
            ui.jLabeldiagnisis.setVisible(true);
            ui.jLabelcare.setVisible(true);
            ui.jLabelmedhis.setVisible(true);
            ui.jLabelvita.setVisible(true);
            ui.jLabelpres.setVisible(true);

            ui.jLabelcare.setEditable(true);
            ui.jLabeldiagnisis.setEditable(true);
            ui.jLabelmedhis.setEditable(true);
            ui.jLabelpres.setEditable(true);
            ui.jLabelvita.setEditable(true);

            ui.updatebtn.setEnabled(true);
        }
    }

    // Nurse Decorator
    class NurseDecorator extends RoleDecorator {
        public NurseDecorator(PatientsRecords1 ui) { super(ui); }
        @Override
        public void applyRole() {
            ui.jLabelcare.setVisible(true);
            ui.jLabelvita.setVisible(true);
        }
    }

    // Pharmacist Decorator
    class PharmacistDecorator extends RoleDecorator {
        public PharmacistDecorator(PatientsRecords1 ui) { super(ui); }
        @Override
        public void applyRole() {
            ui.jLabelmedhis.setVisible(true);
            ui.jLabelpres.setVisible(true);
        }
    }
    
    
class AdminDecorator extends RoleDecorator {
    public AdminDecorator(PatientsRecords1 ui) { super(ui); }
    @Override
    public void applyRole() {
        ui.jLabeldiagnisis.setVisible(true);
        ui.jLabelcare.setVisible(true);
        ui.jLabelmedhis.setVisible(true);
        ui.jLabelpres.setVisible(true);
        ui.jLabelvita.setVisible(true);

        ui.jLabelcare.setEditable(true);
        ui.jLabeldiagnisis.setEditable(true);
        ui.jLabelmedhis.setEditable(true);
        ui.jLabelpres.setEditable(true);
        ui.jLabelvita.setEditable(true);

        ui.addbtn.setEnabled(true);
        ui.updatebtn.setEnabled(true);
        ui.deletebtn.setEnabled(true);
        ui.clearbtn.setEnabled(true);
    }
    }

class ReceptionistDecorator extends RoleDecorator {
    public ReceptionistDecorator(PatientsRecords1 ui) { super(ui); }
    @Override
    public void applyRole() {
      
        ui.addbtn.setEnabled(true);
        ui.updatebtn.setEnabled(true);
        ui.deletebtn.setEnabled(true);
        ui.clearbtn.setEnabled(true);
    }
    }


    public PatientDecorator(String role) {
        ui = new PatientsRecords1(); 
        applyRole(role);
        ui.setTitle("GlobeMed - Patient Records (" + role + ")");
        ui.setVisible(true);
    }

    private void applyRole(String role) {
        RoleDecorator decorator;
        switch (role) {
            case "Doctor" -> decorator = new DoctorDecorator(ui);
            case "Nurse" -> decorator = new NurseDecorator(ui);
            case "Pharmasists" -> decorator = new PharmacistDecorator(ui);
            case "Admin" -> decorator = new AdminDecorator(ui); 
        case "Receptionist" -> decorator = new ReceptionistDecorator(ui); 
            default -> throw new RuntimeException("Unknown role");
        }
        decorator.applyRole();
    }

    // Main for testing
    public static void main(String[] args) {
        new PatientDecorator("Pharmasists"); 
    }
}



