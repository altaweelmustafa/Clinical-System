import java.util.ArrayList;

public class Clinic {

  private String clinicName;
  private String location;
  private String telephone;
  private ArrayList<Patient> patients;

  public Clinic(String clinicName, String location, String telephone) {
    this.clinicName = clinicName;
    this.location = location;
    this.telephone = telephone;
  }

  public String getClinicName() {
    return clinicName;
  }

  public String getLocation() {
    return location;
  }

  public String getTelephone() {
    return telephone;
  }

  public void setClinicName(String clinicName) {
    this.clinicName = clinicName;
  }

  public void setLocation(String location) {
    this.location = location;
  }

  public void setTelephone(String telephone) {
    this.telephone = telephone;
  }


  @Override
  public String toString() {
    return "Clinic Name: " + clinicName + ", Location: " + location +
        ", Telephone: " + telephone;
  }
}
