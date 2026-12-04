
void main() {
    var scanner = new Scanner(System.in);
    List<Double> numeros = new ArrayList<>(10);

    IO.println("Digite 10 números:");

    for (int i = 1; i <= 10; i++) {
        IO.print("Número " + i + ": ");
        while (!scanner.hasNextDouble()) {
            IO.print("Entrada inválida. Digite um número válido para o " + i + "º item: ");
            scanner.next();
        }
        numeros.add(scanner.nextDouble());
    }

    numeros.sort(Comparator.reverseOrder());

    IO.println("\nNúmeros em ordem decrescente:");
    numeros.forEach(IO::println);
}
// https://github.com/alunoalgoritmoseprogramacao/aula_java