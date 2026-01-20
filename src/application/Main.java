
void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o ID do cracha: ");
    String N = sc.nextLine();

    try{
        int idNumerico = Integer.parseInt(N);
        System.out.println();
        System.out.println("ID " + N + " validado com sucesso!");
    }
    catch (NumberFormatException e){
        System.out.println();
        System.out.println("Erro: O ID deve conter apenas numeros!");
    }

    System.out.println();
    System.out.println("Sistema de portaria encerrado!");

    sc.close();
}