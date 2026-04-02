void main() {
    //8- Ler inputs do Usuário

    IO.println("Qual é o seu nome?");
    String nome= IO.readln();

    IO.println("Qual é a sua idade?");
    int idade = Integer.parseInt(IO.readln());

    IO.println("Ola " + nome);
    IO.println("a sua idade é: " + idade);

    // segundo metado de fazer
    String nome= IO.readln(prompt,"Qual e o seu nome? ");
    int idade = Integer.parseInt(IO.readln(prompt, "Qual a sua idade"));

    IO.println("Ola " + nome);
    IO.println("a sua idade é: " + idade);
}