public class Main {
    public static void main(String[] args){

        int zbrojParnihBrojeva = 0;
        int zbrojNeparnihBrojeva = 0;

        for(int i = 0; i < 100; i++){
            if( i % 2 == 0){
                zbrojParnihBrojeva += i;
            }else {
                zbrojNeparnihBrojeva += i;
            }
            System.out.println( "Zbroj parnih brojeva je " + zbrojParnihBrojeva);
            System.out.println("Zbroj neparanih brojeva je " +  zbrojNeparnihBrojeva);
        }
    }
}
