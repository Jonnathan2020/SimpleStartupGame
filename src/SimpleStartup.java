public class SimpleStartup {
    private int[] locationCells;
    private int numOfHits = 0;

    public void setLocationCells(int[] locs){
        locationCells = locs;
    }

    public String checkYourself(int guess){
        //variavel para armazerar resultado
        String result = "miss";


        for(int cell : locationCells){ //repete para cada celula do array (: significa "em")
            if(guess == cell){ //compara palpite com celula no array
                result= "hit";

                numOfHits++; //incrementa um no numero de hits

                break; //sai do loop
            } // fim if
        } //fim do for

        if(numOfHits == locationCells.length){ //se acertou 3 vezes muda mensagem string
            result = "kill";
        } // fim if

        System.out.println(result);
        return result;
    } // fim do metodo

}
