# Corrigir
- ~~atributos do usuário~~
- ~~definir atributos como não nulos~~
- ~~alterar banco de dados~~
- ~~criar crud de usuários~~
 
# Próximos passos
- ~~CRUD de usuários~~
- ~~CRUD lava rápidos~~
- CRUD serviços (lógica de cadastrar serviços dentro de um lava-rápido e verificar se esse lava rápido existe)
- CRUD agendamentos (o cadastro de agendamentos deve verificar se o serviço e o lava-rápido existem)
- Implementação DTO
- ~~Exclusão de usuários em conformidade com LGPD (remoção/anonimização).~~
- Frontend básico de login consumindo a API.
- 
- implementar roles no login
- implementar leitura obrigatória dos termos de uso
- pesquisar como será a lógica de cadastro, sendo que temos tanto lava rapidos como usuários utilizandoa plataforma
- armazenar token como variável de ambiente
- adicionar respostas adequadas a cada requisiçao
- verificar se a lógica das requisições estão corretas

# Dúvidas
- o que é cors config?
- Anottation @Bean
  - Anotação usada para permitir que o Spring instâncie determinada classe.

# SecurityConfig
@Configuration, define a classe como uma classe de configuração
@EnableWebSecurity, sinaliza e informa ao Spring security que vamos habilitar as configurações web e que vamos fazer as definições dentro desta classe.

Classe onde desabilitamos as configurações padrões do Spring security e criamos as nossas próprias configurações de segurança

## Security filter chain
corrente de filtros de segurança

filtros são: os métodos que iremos chamar para verificar se um usuário está apto os não para fazer determinada requisição na aplicação. Esse método, o SecurityFilterChain(HttpSecurity httpSecurity) recebe um http security, onde, dentro desse http iremos criar os filtros de segurança da aplicação.

Nas configurações e definições de filtros de segurança, podemos bloquear todos os acessos a qualquer endpoint, ou, liberar acessos de acordo com as permissões do usuário. 

### Autenticação Statefull vs Stateless
- Na autenticação statefull, nós armazenamos as informações da sessão do usuário, o servidor armazena todas as sessões que estão ativas
- Na autenticação Stateless, a autenticação é feita via token.

O padrão das aplicações REST é usar a autenticação Stateless. Esse padrão (stateless) também é o mais utilizado na web. Desse forma, não armazenamos informações da sessão no servidor. Apenas um token.

# Implementações futuras
- Comentários e avaliações
- dados adicionais do usuário para contato, como telefone, whatsapp
- integração com o whatsapp, para notificar o usuário sobre o status do serviço, cancelamento do serviço, promoções...
- inserir dados do veículo no cadastro de usuários. Para usar esses dados no agendamento.



