import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<deportistas>listdeportistas = new ArrayList<>();

        corredor corredor = new corredor("Juan", 23, "colombia", 76, 14, 15.0);
        ciclista ciclista = new ciclista("Ana", 24, "Peru", 75, 123.5, 80,5.9);
        nadador nadador = new nadador("Pedro", 34, "Francia", 45, 33.89, 90.5, "libre");

        listdeportistas.add(corredor);
        listdeportistas.add(ciclista);
        listdeportistas.add(nadador);

        for (deportistas c1 : listdeportistas){
            System.out.println(c1);
        }
    }

}