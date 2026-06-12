# language: pt
@Regressivo
Funcionalidade: Gerenciamento do Carrinho de Compras
  Como um usuário autenticado na plataforma SauceDemo
  Desejo adicionar produtos distintos ao carrinho
  Para verificar o correto funcionamento da contagem e persistência dos itens

  @FluxoPositivo
  Cenário: Validar quantidade no ícone do carrinho ao adicionar dois produtos
    Dado que o usuário acessa o site da loja virtual "https://www.saucedemo.com"
    E informa as credenciais válidas "standard_user" e "secret_sauce"
    E realiza o login com sucesso
    Quando o usuário adiciona dois produtos distintos à sacola de compras
    Então o sistema deve exibir o número "2" no ícone do carrinho no canto superior direito
    E deve refletir corretamente a quantidade de itens atualmente adicionados
