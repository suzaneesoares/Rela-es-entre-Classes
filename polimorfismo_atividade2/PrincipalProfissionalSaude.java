package polimorfismo_atividade2;

public class PrincipalProfissionalSaude {

	public static void main(String[] args) {
			Medico medico = new Medico("Suzane", "Pediatra", 400, "CRM-SP 123456");
			System.out.println("O médico é: " + medico.getNome());
			medico.agendarConsulta();
			
			Dentista dentista = new Dentista("Maria", "Dentista", 350, "CRO-RJ 04567");
			System.out.println("O dentista é: " + dentista.getNome());
			dentista.agendarConsulta();
			
			Fisioterapeuta fisioterapeuta = new Fisioterapeuta("João", "Cardiovascular", 200, "CREFITO-3 98765");
			System.out.println("O fisioterapeuta é: " + fisioterapeuta.getNome());
			fisioterapeuta.agendarConsulta();
			
	}
}
