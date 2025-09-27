package patterns;

import java.sql.ResultSet;
import java.util.*;
import javax.swing.JOptionPane;
import model.MySQL;

interface AppointmentMediatorInterface {

    boolean bookAppointment(String patientId, int staffId, Date date, int serviceId, int locationId);

    List<Appointment> getAppointmentsByStaffAndDate(String staffId, Date date);

}

public class AppointmentScheduler implements AppointmentMediatorInterface {

    private final Map<Integer, List<Appointment>> staffAppointments = new HashMap<>();

    @Override
    public boolean bookAppointment(String patientId, int staffId, Date date, int serviceId, int locationId) {
        try {
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);

            java.sql.Date sqlDate = new java.sql.Date(cal.getTimeInMillis());

            java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm:ss");
            String formattedTime = timeFormat.format(date);

            String availabilitySql = "SELECT COUNT(*) AS cnt FROM `staff_availability` "
                    + "WHERE `staff_id` = " + staffId
                    + " AND `location_id` = " + locationId
                    + " AND `date` = '" + sqlDate + "'"
                    + " AND `start_time` <= '" + formattedTime + "'"
                    + " AND `end_time` >= '" + formattedTime + "'";

            System.out.println("Date" + sqlDate);
            System.out.println("Time" + formattedTime);
            System.out.println("Availability SQL: " + availabilitySql);

            ResultSet availabilityRs = MySQL.excute(availabilitySql);
            if (availabilityRs.next() && availabilityRs.getInt("cnt") == 0) {
                JOptionPane.showMessageDialog(null, "Error: Doctor is not available at this location and time.", "Booking Failed", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // --- STEP 2: Time Conflict Check ---
            java.sql.Timestamp newAppointmentTimestamp = new java.sql.Timestamp(date.getTime());
            String sql = "SELECT COUNT(*) AS cnt FROM `appointments` "
                    + "WHERE `staff_id` = " + staffId
                    + " AND `location_id` = " + locationId
                    + " AND `date` >= TIMESTAMP('" + newAppointmentTimestamp + "') - INTERVAL 9 MINUTE "
                    + " AND `date` <= TIMESTAMP('" + newAppointmentTimestamp + "') + INTERVAL 9 MINUTE ";

            ResultSet rs = MySQL.excute(sql);
            if (rs.next() && rs.getInt("cnt") > 0) {
                JOptionPane.showMessageDialog(null, "Conflict: Staff already has an appointment at this time.", "Booking Failed", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            List<Appointment> existing = staffAppointments.getOrDefault(staffId, new ArrayList<>());
            Appointment newAppt = new Appointment(UUID.randomUUID().toString(), patientId, staffId, date, serviceId);
            existing.add(newAppt);
            staffAppointments.put(staffId, existing);

            MySQL.excute("INSERT INTO `appointments`(`patient_id`,`staff_id`,`date`,`service_id`,`location_id`)"
                    + "VALUES('" + patientId + "'," + staffId + ",'" + new java.sql.Timestamp(date.getTime()) + "'," + serviceId + "," + locationId + ") ");

            JOptionPane.showMessageDialog(null, "Appointment booked successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error on GUI side: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Failed to book appointment due to an error.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    @Override
    public List<Appointment> getAppointmentsByStaffAndDate(String staffId, Date date) {
        List<Appointment> appointments = new ArrayList<>();
        try {
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
            java.sql.Date sqlDate = new java.sql.Date(cal.getTimeInMillis());

            String sql = "SELECT * FROM `appointments` WHERE `staff_id` = '" + staffId + "' AND DATE(`date`) = '" + sqlDate + "'";
            ResultSet rs = MySQL.excute(sql);

            while (rs.next()) {
                String appointmentId = rs.getString("appointment_id");
                String patientId = rs.getString("patient_id");
                int staffIdInt = rs.getInt("staff_id");
                Date appointmentDate = rs.getTimestamp("date");
                int serviceId = rs.getInt("service_id");

                Appointment appt = new Appointment(appointmentId, patientId, staffIdInt, appointmentDate, serviceId);
                appointments.add(appt);
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error fetching appointments from the database.");
        }
        return appointments;
    }

    private boolean isSameDay(Date d1, Date d2) {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        c1.setTime(d1);
        c2.setTime(d2);
        return c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR)
                && c1.get(Calendar.DAY_OF_YEAR) == c2.get(Calendar.DAY_OF_YEAR);
    }
}

class Appointment {

    private final String appointmentId;
    private final String patientId;
    private final int staffId;
    private final Date date;
    private final int serviceId;

    public Appointment(String appointmentId, String patientId, int staffId, Date date, int serviceId) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.staffId = staffId;
        this.date = date;
        this.serviceId = serviceId;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public int getStaffId() {
        return staffId;
    }

    public Date getDate() {
        return date;
    }

    public int getServiceId() {
        return serviceId;
    }

    @Override
    public String toString() {
        return "[Appointment: " + appointmentId + ", Patient=" + patientId
                + ", Staff=" + staffId + ", Date=" + date + ", Service=" + serviceId + "]";
    }
}
