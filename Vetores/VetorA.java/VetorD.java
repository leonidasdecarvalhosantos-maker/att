void main() {
    var num = new int[5];

    for (int i = 0; i < num.length; i++) {
        num[i] = Integer.parseInt(IO.readln("Digite o " + (i + 1) + "o número: "));
    }

    String resp = IO.readln("Deseja pesquisar (S/N)?: ");

    while (resp.equalsIgnoreCase("S")) {
        int pesq = Integer.parseInt(IO.readln("Digite o número procurado: "));
        int posEncontrada = -1;

        for (int i = 0; i < num.length; i++) {
            if (num[i] == pesq) {
                posEncontrada = i;
                break; // Interrompe a busca assim que encontra o primeiro
            }
        }

        if (posEncontrada != -1) {
            IO.println(pesq + " encontrado na " + (posEncontrada + 1) + "a posição");
        } else {
            IO.println(pesq + " não foi encontrado");
        }

        resp = IO.readln("Deseja continuar a pesquisa (S/N)?: ");
    }
}