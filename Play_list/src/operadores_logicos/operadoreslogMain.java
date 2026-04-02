void main() {
    //6- Operadores Lógicos
    int idade = 20;
    String nome= "Tailon";

    if (nome== "Tailon" || idade == 20){
        System.out.println("Ola Tailon");
    } else {
        System.out.println(" Não caiu na condição");
    }

    if (idade >= 18) {
        IO.println("Voce e maior de idade");
    } else if (idade <=3 ){
        IO.println("Voce e um bebe");
    } else {
        IO.println("Voce e menor de idade");
    }
}