abstract class Visit implements Reportable{
  private String visitDate;
  private String symptoms;
  private String diagnosis;

  public abstract String generateReport();

  public Visit(String visitDate, String symptoms, String diagnosis) {
    this.visitDate = visitDate;
    this.symptoms = symptoms;
    this.diagnosis = diagnosis;
  }

  public String getVisitDate() {
    return visitDate;
  }

  public String getSymptoms() {
    return symptoms;
  }

  public String getDiagnosis() {
    return diagnosis;
  }

  public void setVisitDate(String visitDate) {
    this.visitDate = visitDate;
  }

  public void setSymptoms(String symptoms) {
    this.symptoms = symptoms;
  }

  public void setDiagnosis(String diagnosis) {
    this.diagnosis = diagnosis;
  }

  @Override
  public String toString() {
    return "Visit Date: " + visitDate + ", Symptoms: " + symptoms +
        ", Diagnosis: " + diagnosis;
  }
}
