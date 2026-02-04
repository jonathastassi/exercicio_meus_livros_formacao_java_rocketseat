import data.LibraryRepository;
import models.Book;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    LibraryRepository library = new LibraryRepository();
    Scanner scanner = new Scanner(System.in);

    String answer;
    do {
        System.out.println("Bem vindo ao My Books ");
        System.out.println("---------------------------------------------------------------------");
        System.out.println("Deseja ver os livros disponíveis? (SIM ou NAO)");

        answer = scanner.next();

        if (Objects.equals(answer, "SIM")) {

            var booksAvailable = library.getBooks().stream().filter(Book::getAvailable).toList();
            var booksNotAvailable = library.getBooks().stream().filter(Predicate.not(Book::getAvailable)).toList();

            System.out.println("Cadastro de Livros");
            System.out.println("---------------------------------------------------------------------");
            System.out.printf("Total de livros disponíveis: %d%n", booksAvailable.size());
            System.out.printf("Total de livros emprestados: %d%n", booksNotAvailable.size());
            System.out.println();

            for (Book book : booksAvailable) {
                System.out.printf("  ID: %s", book.getId());
                System.out.printf("  Title: %s", book.getTitle());
                System.out.printf("  Author: %s", book.getAuthor().getName());
                System.out.printf("  Available: %s", book.getAvailable() ? "Yes" : "No");
                System.out.println("---------------------------------------------------------------------");
            }

            System.out.println("Deseja pegar algum livro? Se sim, informe o ID");

            String bookId = scanner.next();

            if (!bookId.isEmpty()) {
                processarEmprestimo(bookId, scanner, library);
            }
        }
    } while (!Objects.equals(answer, "NAO"));

    System.out.println("Até breve!");
}

private void processarEmprestimo(String bookId, Scanner scanner, LibraryRepository library) {
    System.out.println("Qual seu nome?");

    String name = scanner.next();

    library.saveLoan(
            bookId,
            name
    );

    System.out.println("Empréstimo realizado com sucesso! ");
}

