package com.example.lavaJa;

import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import com.example.lavaJa.domain.servico.Servico;
import com.example.lavaJa.repositories.LavaRapidoRepository;
import com.example.lavaJa.repositories.ServicoRepository;
import com.example.lavaJa.repositories.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class ApplicationTests {

	@Autowired
	private LavaRapidoRepository lavaRapidoRepository;

	@Autowired
	private ServicoRepository servicoRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	private void limparBancoDeDados() {
		// agendamentoRepository.deleteAll();
		servicoRepository.deleteAll();
		usuarioRepository.deleteAll();
		lavaRapidoRepository.deleteAll();

		System.out.println("🗑️ Banco de dados limpo!");
	}

	@Test
	@Order(1)
	void testCriarLavaRapidoEServicos() {
		limparBancoDeDados();
		// Cria lava-rápido
		LavaRapido lavaRapido = new LavaRapido();
		lavaRapido.setEmail("lavagem@teste.com");
		lavaRapido.setSenha(passwordEncoder.encode("123456"));
		lavaRapido.setRazaoSocial("Lava Rápido Express");
		lavaRapido.setEnderecoRua("Rua Teste");
		lavaRapido.setEnderecoBairro("Bairro Teste");
		lavaRapido.setEnderecoCEP("000000000000");
		lavaRapido.setEnderecoUF("SP");
		lavaRapido.setEnderecoNumero("123");
		lavaRapido.setEnderecoCidade("Cidade Teste");
		lavaRapido.setTelefone("11999999999");
		lavaRapido = lavaRapidoRepository.save(lavaRapido);

		// Cria serviços
		Servico servico1 = new Servico();
		servico1.setNome("Lavagem Simples");
		servico1.setDescricao("Lavagem externa básica");
		servico1.setPreco(new BigDecimal("25.00"));
		servico1.setDuracaoEmMinutos(30);
		servico1.setLavaRapido(lavaRapido);
		servicoRepository.save(servico1);

		Servico servico2 = new Servico();
		servico2.setNome("Lavagem Completa");
		servico2.setDescricao("Lavagem interna e externa");
		servico2.setPreco(new BigDecimal("50.00"));
		servico2.setDuracaoEmMinutos(60);
		servico2.setLavaRapido(lavaRapido);
		servicoRepository.save(servico2);

		// ✅ ADICIONE ISSO: Atualiza a lista de serviços do lava-rápido
		lavaRapido.getServicos().add(servico1);
		lavaRapido.getServicos().add(servico2);
		lavaRapidoRepository.save(lavaRapido);

		System.out.println("✅ Lava-rápido e serviços criados!");

		// ✅ VERIFICAÇÃO
		List<Servico> services = servicoRepository.findByLavaRapidoId(lavaRapido.getId());
		System.out.println("📋 Serviços cadastrados: " + services.size());
	}

}
