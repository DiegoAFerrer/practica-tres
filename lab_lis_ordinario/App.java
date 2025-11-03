package lab_lis_ordinario;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception{
        ArrayList<Computer> computers = new ArrayList<>();

        Computer ilo1 = new Desktop("2020", "IBM", "Linux", 2.00);
        Computer ilo2 = new Laptop("2024", "HP", "Windows", 2, 2.50);
        Computer ilo3 = new Notebook("2022", "Apple", "MacOS", 3, 2.00);

        computers.add(ilo1);
        computers.add(ilo2);
        computers.add(ilo3);

        System.out.println("No. \t Modelo \t Marca \t SO \t Tipo");
        int i = 1;
        for (Computer computer : computers) {
            System.out.println(i + "\t" + computer.toString());
            i++;
        }
    }
}
