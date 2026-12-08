Violação de Inversão de Dependência (DIP)

Onde: telaDeEdicao.java (linhas 92–99) e telaListagem.java (linhas 32, 43, 86, 114, 297).

Qual princípio e por quê: Inversão de Dependência. O slide diz para depender de abstrações e não de implementações concretas. Nessas telas da view, o código instancia e usa diretamente a implementação concreta LivroDao (new LivroDao(), livroDao.findByIsbn(...), livroDao.update(...), livroDao.delete(...)) em vez de depender apenas da abstração (LivroIController / LivroIService).

Violação de Responsabilidade Única (SRP)

Onde: telaDeEdicao.java (linhas 75–107) e telaListagem.java (linhas 41–57, 101–122, 280–303).

Qual princípio e por quê: Responsabilidade Única. Como mostra o slide, cada camada tem um motivo para mudar: a view muda quando a interface/layout muda, e o acesso a dados muda quando o banco muda. Ao executar livroDao.findByIsbn, livroDao.update, livroDao.delete e livroDao.findAll direto dentro dos métodos da tela, a classe da view passa a ter mais de um motivo para mudar.

Violação de Substituição de Liskov (LSP)

Onde: Pessoa.java (linhas 20–32) e Cliente.java (linhas 29–39).

Qual princípio e por quê: Substituição de Liskov. O slide destaca que uma subclasse tem que poder substituir a superclasse sem quebrar quem a usa, e alerta quando o contrato da classe base não se encaixa bem. Em Pessoa, autenticar(login, senha) retorna "Bem vindo" + login (sem validar credenciais), enquanto em Cliente autenticar retorna "Cliente autenticado: " + login e processar(Autenticavel pessoa, ...) ignora a validação e retorna "Cliente: " + login — comportamentos inconsistentes para quem espera autenticação de verdade pelo contrato.

Violação de Segregação de Interfaces (ISP)

Onde: LivroIService.java (linhas 5–15) e ClienteIService.java (linhas 5–17).

Qual princípio e por quê: Segregação de Interfaces. A ideia do slide é que ninguém deve ser forçado a depender de métodos que não usa, preferindo contratos específicos e enxutos. Em ClienteService (linhas 35–48), update, delete, findById e findAll apenas repassam direto para o dao sem nenhuma regra de negócio, enquanto LivroIService declara save, update, delete, findById e findAll sem um método específico de busca por ISBN no serviço, forçando quem usa o serviço a depender de um contrato genérico que não reflete o uso real.