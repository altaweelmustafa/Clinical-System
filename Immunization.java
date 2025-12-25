public class Immunization extends Visit implements Reportable {

  private String vaccineName;
  private String dose;

  public Immunization(String visitDate, String symptoms, String diagnosis,
      String vaccineName, String dose) {
    super(visitDate, symptoms, diagnosis);
    this.vaccineName = vaccineName;
    this.dose = dose;
  }

  public String getVaccineName() {
    return vaccineName;
  }

  public void setVaccineName(String vaccineName) {
    this.vaccineName = vaccineName;
  }

  public String getDose() {
    return dose;
  }

  public void setDose(String dose) {
    this.dose = dose;
  }

  @Override
  public String generateReport() {
    return "------- Immunization Report ------\n" + super.toString() + "\n"
        + "Vaccine Name: " + vaccineName + "\n"
        + "Dose: " + dose + "\n"
        + "-------------------------------\n";
  }
}
