package controller;

import java.util.ArrayList;
import model.Cliente;

public class ClienteController {

	// lista onde os clientes ficam guardados enquanto o programa está aberto
	private ArrayList<Cliente> lista = new ArrayList<Cliente>();

	// GRAVAR
	public void gravar(Cliente cliente) {
		lista.add(cliente);
	}

	// EDITAR
	public void editar(int indice, Cliente cliente) {
		lista.set(indice, cliente);
	}

	// APAGAR
	public void apagar(int indice) {
		lista.remove(indice);
	}

	public Cliente buscar(int indice) {
		return lista.get(indice);
	}

	public ArrayList<Cliente> listar() {
		return lista;
	}

	// Confere os dados do cliente.
	// Devolve o texto do erro, ou "" se estiver tudo certo.
	// indiceAtual = posição do cliente que está sendo editado (use -1 para cliente novo)
	public String validar(Cliente c, int indiceAtual) {

		if (c.getNome().equals("") || c.getEmail().equals("") || c.getCpf().equals("")
				|| c.getTelefone().equals("") || c.getEndereco().equals("") || c.getCidade().equals("")
				|| c.getModelo().equals("") || c.getPlaca().equals("") || c.getKm().equals("")) {
			return "Preencha todos os campos, por favor!";
		}

		if (c.getMarca().equals("Selecione") || c.getAno().equals("Selecione")
				|| c.getServico().equals("Selecione") || c.getPagamento().equals("Selecione")) {
			return "Escolha a marca, o ano, o serviço e o pagamento!";
		}

		if (!c.getEmail().contains("@") || !c.getEmail().contains(".")) {
			return "Digite um e-mail válido!";
		}

		String cpf = somenteNumeros(c.getCpf());
		if (cpf.length() != 11) {
			return "O CPF precisa ter 11 números!";
		}

		String telefone = somenteNumeros(c.getTelefone());
		if (telefone.length() < 10) {
			return "Digite o telefone com DDD!";
		}

		try {
			Double.parseDouble(c.getKm().replace(",", "."));
		} catch (NumberFormatException erro) {
			return "Digite apenas números nos Km rodados!";
		}

		// não deixa cadastrar dois clientes com o mesmo CPF
		for (int i = 0; i < lista.size(); i++) {
			if (i != indiceAtual && somenteNumeros(lista.get(i).getCpf()).equals(cpf)) {
				return "Já existe um cliente cadastrado com esse CPF!";
			}
		}

		return "";
	}

	private String somenteNumeros(String texto) {
		return texto.replaceAll("[^0-9]", "");
	}
}
