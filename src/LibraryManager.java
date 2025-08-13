import java.lang.IllegalArgumentException;
import java.util.NoSuchElementException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.time.temporal.ChronoUnit;

public class LibraryManager
{
    //ArrayList armazenando os livros, clientes e empréstimos
    private ArrayList<Book> books;
    private ArrayList<Client> clients;
    private ArrayList<Loan> loans;

    //Construtor
    public LibraryManager()
    {
        this.books = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    //Método para adicionar um livro
    public void addBook(Book book)
    {
        this.books.add(book);
    }

    //Método para adicionar cliente
    public void addClient(Client client)
    {
        this.clients.add(client);
    }

    //Método para adicionar um empréstimo
    public void addLoan(Loan loan)
    {
        this.loans.add(loan);
    }

    //Método para procurar um livro pelo isbn
    public Book searchIsbn(String isbn)
    {
        //Percorrendo a lista de livros
        for(Book book : this.books)
        {
            //Se o isbn pesquisado existir na lista ele vai retornar o livro com o respectivo isbn
            if(book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        //Se o isbn não for equivalente a algum livro o codigo retorna null.
        return null;
    }

    //Método para procurar um cliente pelo cpf
    public Client searchCpf(String cpf)
    {
        //Percorrendo a lista de clientes
        for(Client client : this.clients)
        {
            //Se o existir um cliente com o cpf em questão ele vai retornar o cliente.
            if(client.getCpf().equals(cpf))
            {
                return client;
            }
        }
        //Se o cliente não existir com o determinado cpf ele retorna null
        return null;
    }

    //ArrayList dos livros do tipo Book
    public ArrayList<Book> listBooks()
    {
        return this.books;
    }

    //ArrayList dos Clientes do tipo Client
    public ArrayList<Client> listClients()
    {
        return this.clients;
    }

    //Método para realizar o empréstimo dos livros, ele recebe isbn, cpf e return date
    public void lendBook(String isbn, String cpf, int returnDate)
    {

            //Instancia do cliente que está alugando o livro baseado no seu cpf
            Client clientToLend = this.searchCpf(cpf);
            //Se o valor do cpf do cliente alugando o livro for null
            if(clientToLend == null)
            {
                //Lança um erro ao não conseguir localizar o cpf do cliente alugando o livro.
                throw new NoSuchElementException("Erro ao localizar o cpf " + cpf + " do cliente.");
            }
            //Instancia do livro que será alugado baseado no seu isbn
            Book bookToLend = this.searchIsbn(isbn);
            //Se o valor do isbn do livro sendo alugado for null
            if(bookToLend == null)
            {
                //Lança erro ao não localizar o isbn
                throw new NoSuchElementException("Erro ao localizar o ISBN. O ISBN " + isbn + " não foi encontrado.");
            }

            if(bookToLend.getCopiesAvailableInStock() <= 0)
            {
                //Lança erro informando que não há copias disponíveis no estoque
                throw new NoSuchElementException("Não há copias disponíveis do livro no estoque.");
            }

            //Instancia da data do empréstimo recebendo o tipo de dado LocalDate
            LocalDate loanDate = LocalDate.now();
            //Mesma coisa so que recebe a data de aluguel e adiciona o valor int de returnDate assim identificando a data esperada de devolução convertida para LocalDate
            LocalDate loanExpectedDate = loanDate.plusDays(returnDate);
            //Instancia de um novo empréstimo como newLoan recebendo os atributos criados anteriormente
            Loan newLoan = new Loan(bookToLend, clientToLend, loanDate, loanExpectedDate);


            //Se o livro não for nulo e o cliente que vai alugar não for nulo e o livro que vai ser alugado ainda tenha copias em estoque
           /* if(bookToLend != null && clientToLend != null && bookToLend.getCopiesAvailableInStock() > 0)
            {
                //Instancia da data do empréstimo recebendo o tipo de dado LocalDate
                LocalDate loanDate = LocalDate.now();
                //Mesma coisa so que recebe a data de aluguel e adiciona o valor int de returnDate assim identificando a data esperada de devolução convertida para LocalDate
                LocalDate loanExpectedDate = loanDate.plusDays(returnDate);
                //Instancia de um novo empréstimo como newLoan recebendo os atributos criados anteriormente
                Loan newLoan = new Loan(bookToLend, clientToLend, loanDate, loanExpectedDate);
                //Subtrai em 1 a quantidade disponivel no estoque do livro alugado
                bookToLend.setCopiesAvailableInStock(bookToLend.getCopiesAvailableInStock() - 1);
                //Cria o novo emprestimo
                this.addLoan(newLoan);
                return true;
            }
            //Caso a condicional não seja verdadeira o emprestimo não é feito e o metodo retorna falso
            return false;*/
    }

    //Método para fazer o retorno do livro alugado recebendo isbn e cpf
    public boolean returnBook(String isbn, String cpf)
    {
        //Percorrendo a lista de emprestamos
        for(Loan loan : this.loans)
        {
            //Condicional que verifica o isbn, o cpf do cliente e a se a data real de retorno do livro for vazia
            if(loan.getBook().getIsbn().equals(isbn) && loan.getClient().getCpf().equals(cpf) && loan.getRealReturnDate() == null)
            {
                //Instancia do livro a ser retornado com o tipo book
                Book returnedBook = loan.getBook();
                //Adiciona o livro retornado ao estoque de livros disponíveis
                returnedBook.setCopiesAvailableInStock(returnedBook.getCopiesAvailableInStock() + 1);
                //Seta a data real que o livro foi retornado para a hora em que o livro foi retornado
                loan.setRealReturnDate(LocalDate.now());

                //Condicional que verifica se o livro esta sendo retornado depois da data esperada de retorno
                if(loan.getRealReturnDate().isAfter(loan.getExpectedReturnDate()))
                {
                    //Criação de uma variavel long que utiliza a biblioteca ChronoUnit para definir o valor de dias entre a data esperada de devolução e a data real
                    long daysOverdue = ChronoUnit.DAYS.between(loan.getExpectedReturnDate(), loan.getRealReturnDate());
                    //Valor da multa por dia
                    double feePerDay = 1.50;
                    //Calculo da multa baseado no número de dias em atraso
                    loan.setDelayFee(daysOverdue * feePerDay);
                }
                //Se a condicional for real retorna verdadeiro
                return true;
            }
        }
        //Se a condicional não for atendida retorna falso
        return false;
    }

    //O método do tipo lista
    public List<Loan> listActiveLoans()
    {
        //Cria a lista de empréstimos ativos
        List<Loan> activeLoans = new ArrayList<>();
        //Percorre a lista de empréstimos
        for(Loan loan : this.loans)
        {
            //Se a data real de retorno for nula(livro ainda nao foi devolvido) então o empréstimo vai ser criado
            if(loan.getRealReturnDate() == null)
            {
                //Adiciona o empréstimo criado a lista de empréstimos
                activeLoans.add(loan);
            }
        }
        return activeLoans;
    }


}
