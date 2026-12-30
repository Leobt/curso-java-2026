public class UsoArrays {
    public static void main(String[] args) {
        /*int[] miArray = new int[5];
        miArray[0] = 5;
        miArray[1] = 15;
        miArray[2] = 51;
        miArray[3] = 53;
        miArray[4] = 94;*/

        /*System.out.println(miArray[0]);
        System.out.println(miArray[1]);
        System.out.println(miArray[2]);
        System.out.println(miArray[3]);
        System.out.println(miArray[4]);*/
        int[] miArray = {5,15,51,53,94,6,35,67,78,98,56,23};
        for (int i = 0; i < miArray.length; i++) {
            System.out.println("Valor del índice " + i + " igual a " + miArray[i]);
        }
    }
}
