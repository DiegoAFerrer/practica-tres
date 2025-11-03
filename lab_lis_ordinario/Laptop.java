package lab_lis_ordinario;

public class Laptop extends Computer implements PortableDevice {
    private int batteryCapacity;
    private double weight;

    public Laptop(String model, String manufacturer, String operatingSystem, int batteryCapacity, double weight){
        super(model, manufacturer, operatingSystem);
        this.batteryCapacity = batteryCapacity;
        this.weight = weight;
    }

    @Override
    public String getComputerType(){
        return "Computadora portátil";
    }

    @Override
    public int calculateProbabilityScore(){
        int x = (int) weight;
        return x;
    }

    @Override
    public int getBatteryCapacity(){
        return batteryCapacity;
    }

    public double getWeight(){
        return this.weight;
    }

    public void setBatteryCapacity(int batteryCapacity){
        this.batteryCapacity = batteryCapacity;
    }

    public void setWeight(double weight){
        this.weight = weight;
    }

    @Override
    public String toString(){
        return this.getModel() + "\t" + this.getManufacturer() + "\t" + this.getOperatingSystem() + "\t" + this.getComputerType();
    }
}