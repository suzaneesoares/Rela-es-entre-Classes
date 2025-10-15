package polimorfismo_atividade2;

public class Medico extends ProfissionalSaude {
	private String crm;

	public Medico(String nome, String especialidade, int valorConsulta, String crm) {
		super(nome, especialidade, valorConsulta);
		this.crm = crm;
	}

	@Override
	public void agendarConsulta() {
		System.out.println("Sua consulta está agendada para o dia 15/10!");
	}
}
