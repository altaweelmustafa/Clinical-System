public class BloodTest extends Visit implements Reportable {
  private String RBC;
  private String WBC;
  private String Platelets;

  public BloodTest(String visitDate, String symptoms, String diagnosis,
      String RBC, String WBC, String Platelets) {
    super(visitDate, symptoms, diagnosis);
    this.RBC = RBC;
    this.WBC = WBC;
    this.Platelets = Platelets;
  }

  public BloodTest(Visit visit, String RBC, String WBC, String Platelets) {
    super(visit.getVisitDate(), visit.getSymptoms(), visit.getDiagnosis());
    this.RBC = RBC;
    this.WBC = WBC;
    this.Platelets = Platelets;
  }

  public String getRBC() {
    return RBC;
  }

  public String getWBC() {
    return WBC;
  }

  public String getPlatelets() {
    return Platelets;
  }

  public void setRBC(final String RBC) {
    this.RBC = RBC;
  }

  public void setWBC(final String WBC) {
    this.WBC = WBC;
  }

  public void setPlatelets(final String Platelets) {
    this.Platelets = Platelets;
  }

  @Override
  public String generateReport() {
    return "------- Blood Test Report ------\n" + super.toString() + "\n"
        + "RBC: " + RBC + "\n"
        + "WBC: " + WBC + "\n"
        + "Platelets: " + Platelets + "\n"
        + "-------------------------------\n";
  }
}
