
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(5);
        nums.add(15);
        nums.add(25);
        nums.add(35);
        nums.add(-28);
        nums.add(12);

        int sum= 0;

        for (int num : nums) {
            sum += num;

        }
        System.out.println("Resultado: " + sum);

        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Majo");
        nombres.add("Valentina");
        nombres.add("Ana");
        nombres.add("Sofia");
        nombres.add("Camila");
        nombres.add("Lucia");

        for (int i = 0; i < nombres.size(); i++) {

            String nombre = nombres.get(i);
            System.out.println(nombre);
        }

        for (String nombre : nombres){
            System.out.println(nombre);
        }

        int i = 0;
        while (i < nombres.size()){

            System.out.println(nombres.get(i));
            i++;

        }


    }
}
