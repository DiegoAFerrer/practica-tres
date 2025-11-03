package lab_lis_ordinario;

public class Desktop extends Computer{
    private double caseHeight;

    public Desktop(String model, String manufacturer, String operatingSystem, double caseHeight){
        super(model, manufacturer, operatingSystem);
        this.caseHeight = caseHeight;
    }

    @Override
    public String getComputerType(){
        return "Computadora de escritorio";
    }

    @Override
    public int calculateProbabilityScore(){
        int x = (int) caseHeight;
        int y = 5 + x/20;
        return y;
    }

    public double getCaseHeight(){
        return this.caseHeight;
    }

    public void setCaseHeight(double caseHeight){
       this.caseHeight = caseHeight;
    }

    @Override
    public String toString(){
        return this.getModel() + "\t" + this.getManufacturer() + "\t" + this.getOperatingSystem() + "\t" + this.getComputerType();
    }
}
