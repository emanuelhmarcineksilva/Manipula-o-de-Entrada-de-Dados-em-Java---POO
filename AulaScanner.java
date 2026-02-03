import java.util.Scanner; // importando o scanner

public class AulaScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in); // criando o leitor do teclado

		String x;
		x = sc.next(); // a proxima coisa que eu escrever vai ser armazenada
		
		System.out.println(x);
		
		
		// Agora para numeros inteiros
		
		int y;
		y = sc.nextInt();
		
		System.out.println("Você digitou o numero inteiro: " + y);
		
		
		// Agora double
		
		double u; 
		
		// Locale.setDefault(Locale.US); // com isso o separador é o ponto "."
		u = sc.nextDouble(); // ele pega o separador "," ou "." de acordo com sua localidade e se vc quiser mudar utilize o codigo a cima
		
		System.out.println(u);
		System.out.printf("Com separador identico ao que vc digitou %.2f %n", u); // aqui esta com a virgula porque foi usado o printf
		
		
		// Primeiro caracter
		
		char j;
		j = sc.next().charAt(0); // aqui pega o primeiro caracter, o 0 é a posição
		System.out.println("O primeiro digito é = " + j);
		
		
		// Digitar dados em uma mesma linha
		
		System.out.println("digite seu nome sua idade e sua futura renda mensal, separe os dados por espaço");
		
		String nome;
		int idade;
		double salarioFuturo;
		
		nome = sc.next(); // bom sabermos que o next só le a primeira palavra e por isso da para separar por espaço
		idade = sc.nextInt();
		salarioFuturo = sc.nextDouble();
		
		System.out.println("Seus dados digitados foram");
		System.out.println(nome);
		System.out.println(idade);
		System.out.println(salarioFuturo);
		
		sc.close(); // encerrando o scanner ao final do programa
	}

}
