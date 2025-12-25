public class Incident extends Visit implements Reportable {
  private String severity;
  private String bodyPart;

  public Incident(String visitDate, String symptoms, String diagnosis,
      String severity, String bodyPart) {
    super(visitDate, symptoms, diagnosis);
    this.severity = severity;
    this.bodyPart = bodyPart;
  }

  public Incident(Visit visit, String severity, String bodyPart) {
    super(visit.getVisitDate(), visit.getSymptoms(), visit.getDiagnosis());
    this.severity = severity;
    this.bodyPart = bodyPart;
  }

  public String getSeverity() {
    return severity;
  }

  public String getBodyPart() {
    return bodyPart;
  }

  public void setSeverity(final String severity) {
    this.severity = severity;
  }

  public void setBodyPart(final String bodyPart) {
    this.bodyPart = bodyPart;
  }

  @Override
  public String generateReport() {
    return "-------- Incident Report -------:\n" + super.toString() + "\n"
        + "Severity: " + severity + "\n"
        + "Body Part: " + bodyPart + "\n"
        + "-------------------------------\n";
  }
}
