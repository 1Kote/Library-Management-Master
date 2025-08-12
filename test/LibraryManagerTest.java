import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LibraryManagerTest
{

    private LibraryManager libraryManager;
    private Book book1;
    private Book book2;
    private Client client1;
    private Client client2;

    // O @BeforeEach garante que este método seja executado antes de CADA teste.
    // Isso cria um ambiente limpo e previsível para cada teste.
    @BeforeEach
    void setUp()
    {
        libraryManager = new LibraryManager();

        book1 = new Book("Wind and Fire", "J. R. Martin", 530, "Fantasy", "3421234-1", LocalDate.of(2001, 10, 16), 10, 10);
        book2 = new Book("Java Essentials", "M. B. Gates", 800, "Programming", "9876543-2", LocalDate.of(2022, 5, 20), 5, 5);
        client1 = new Client("035.212.203-03", "Daniel Nascimento Araujo", "daniel@email.com", "(86) 9 8109-1806");
        client2 = new Client("111.111.111-11", "Joao da Silva", "joao@email.com", "(11) 9 9999-9999");

        libraryManager.addBook(book1);
        libraryManager.addBook(book2);
        libraryManager.addClient(client1);
        libraryManager.addClient(client2);
    }

    @Test
    void testSearchIsbn()
    {
        // Verifica se a busca por ISBN funciona para um livro que existe
        Book foundBook = libraryManager.searchIsbn("3421234-1");
        assertNotNull(foundBook, "O livro com ISBN 3421234-1 deveria ser encontrado.");
        assertEquals("Wind and Fire", foundBook.getTitle(), "O título do livro encontrado deve ser 'Wind and Fire'.");

        // Verifica se a busca retorna null para um livro que não existe
        Book notFoundBook = libraryManager.searchIsbn("0000000-0");
        assertNull(notFoundBook, "O livro com ISBN 0000000-0 não deveria ser encontrado.");
    }

    @Test
    void testSearchCpf()
    {
        // Verifica se a busca por CPF funciona para um cliente que existe
        Client foundClient = libraryManager.searchCpf("035.212.203-03");
        assertNotNull(foundClient, "O cliente com o CPF 035.212.203-03 deveria ser encontrado.");
        assertEquals("Daniel Nascimento Araujo", foundClient.getName(), "O nome do cliente encontrado deve ser 'Daniel Nascimento Araujo'.");

        // Verifica se a busca retorna null para um
    }
}