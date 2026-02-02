
public class SimpleStartupTestDrive {
    public static void main(String[] args) {
        int numOfGuesses = 0; //contar quantidade de palpites

        GameHelper helper = new GameHelper(); //classe criada para obter entrada do usuario;

        SimpleStartup theStartup = new SimpleStartup(); //Intância objeto SimpleStartup e nome de theStartup

        int randomNum = (int) (Math.random() * 5); //cira um número aleatório para primeira celula

        //Array int para o local da startup
        int [] locations = {randomNum, randomNum + 1, randomNum + 2};

        //chama o metodo setter na Startup
        theStartup.setLocationCells(locations);

        boolean isAlive = true; // validar se o jogo esta ativo

        while(isAlive){
            //Palpite usuario
            int guess = helper.getUserInput("Insira um número");

            //Chama metodo checkYourself no objeto Startup e passe a ele o palpite
            String result = theStartup.checkYourself(guess);

            numOfGuesses++;

            if(result.equals("kill")){
                isAlive = false;

                System.out.println("Voce atirou "+ numOfGuesses + " vezes");
            } //fim da estrutura condicional if
        } //fim do loop while

    }
}
