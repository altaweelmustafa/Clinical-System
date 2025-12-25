public class AlcoholTest extends Visit implements Reportable {
  private String BAC;
  private boolean testResult;

  public AlcoholTest(String visitDate, String symptoms, String diagnosis,
      String BAC, boolean testResult) {
    super(visitDate, symptoms, diagnosis);
    this.BAC = BAC;
    this.testResult = testResult;
  }

  public AlcoholTest(Visit visit, String BAC, boolean testResult) {
    super(visit.getVisitDate(), visit.getSymptoms(), visit.getDiagnosis());
    this.BAC = BAC;
    this.testResult = testResult;
  }

  public String getBAC() {
    return BAC;
  }

  public boolean getTestResult() {
    return testResult;
  }

  public void setBAC(final String BAC) {
    this.BAC = BAC;
  }

  public void setTestResult(final boolean testResult) {
    this.testResult = testResult;
  }

  @Override
  public String generateReport() {
    return "-------- Alcohol Test Report -------:\n" + super.toString() + "\n"
        + "BAC: " + BAC + "\n"
        + "Test Result: " + testResult + "\n"
        + "------------------------------------\n";
  }
}
