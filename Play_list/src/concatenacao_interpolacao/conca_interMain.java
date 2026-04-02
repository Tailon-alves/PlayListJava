//3- Concatenação e Interpolação
void main() {
    String nome = " Tailon";
    Integer idade = 25 ;

    // Concatenação
    IO. println(nome+ " " + idade);
    System.out.println(nome + " " + idade);

    // Interpolação
    IO.println(String.format("Meu nome é %s, e eu tenho %s anos", nome, idade));
    System.out.printf("Meu nome é %s, e eu tenho %s anos", nome, idade);
}