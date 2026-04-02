void main() {
    //switch case
    int numeroDia = 0;
    if ( numeroDia == 0) {
        IO.println("Domingo");
    } else if (numeroDia == 1 ){
        IO.println("Segunda");
    } else if (numeroDia == 2) {
        IO.println("Terça");
    } else if (numeroDia == 3) {
        IO.println("Quarta");
    } else if (numeroDia == 4) {
        IO.println("Quinta");
    } else if (numeroDia == 5) {
        IO.println("Sexta");
    }else if (numeroDia == 6) {
        IO.println("Sabado");
    }

    switch (numeroDia){
        case 0:
            IO.println("Domingo");
            break;
        case 1:
            IO.println("Segunda");
            break;
        case 2:
            IO.println("Terça");
            break;
        case 3:
            IO.println("Quarta");
            break;
        case 4:
            IO.println("Quinta");
            break;
        case 5:
            IO.println("Sexta");
            break;
        case 6:
            IO.println("Sábado");
            break;
        default:
            IO.println("Dia da semana invalido");
    }
}