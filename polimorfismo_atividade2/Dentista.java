package polimorfismo_atividade2;

public class Dentista extends ProfissionalSaude {
	private String cro;

	public Dentista(String nome, String especialidade, int valorConsulta, String cro) {
		super(nome, especialidade, valorConsulta);
		this.cro = cro;
	}

	@Override
	public void agendarConsulta() {
		System.out.println("Sua consulta está agendada para o dia 15/10!");
	}
}
