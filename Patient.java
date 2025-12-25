import java.util.ArrayList;
import java.util.Date;

public class Patient {
  private String name;
  private Date dateOfBirth;
  private String city;
  private boolean hasInsurance;
  private ArrayList<Visit> visits;

  public Patient(String name, Date dateOfBirth, String city,
      boolean hasInsurance) {
    this.name = name;
    this.dateOfBirth = dateOfBirth;
    this.city = city;
    this.hasInsurance = hasInsurance;
  }

  public String getName() {
    return name;
  }

  public Date getDateOfBirth() {
    return dateOfBirth;
  }

  public String getCity() {
    return city;
  }

  public ArrayList<Visit> getVisits() {
    return visits;
  }

  public boolean hasInsurance() {
    return hasInsurance;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setDateOfBirth(Date dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public void setHasInsurance(boolean hasInsurance) {
    this.hasInsurance = hasInsurance;
  }

  public void addVisit(Visit visit) {
    if (visits == null) {
      visits = new ArrayList<>();
    }
    visits.add(visit);
  }
}
