void main() {
    //9- Try Catch

    try{
        simulaErro();
    } catch (Throwable t) {
        System.out.println("erro capturado: " + t.getMessage());
        t.printStackTrace();
    }
}
void simulaErro() throws Throwable{
    throw new Throwable("Erro simulado");
}