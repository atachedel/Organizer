![Java](https://img.shields.io/badge/Java-25-blue) ![Status](https://img.shields.io/badge/status-development-yellow)


# Organizer - Sistema de controle de estoque por categoria
Sistema projetado para realizar estoque, dividido em categorias permitindo uma prévia de valor total de vendas e de compra de uma determinada categoria ou conjunto de itens.

## Colaboradores: 
  ### Andre 
  - Idealização e implementação.
  
  ### Gabriel de Souza 
  - Arquitetura, documentação e manutenção.
  
  ### João Victor
  - Implementação das regras de negócio e Manutenção, Protótipo de interface em HTML e CSS(na branch joao_victor).
  
  ### João Pedro Fernandes
  - Construção inicial das classes e validações.

  ### Hyago
  - Implementação de inteface

________________________________________________________
# O problema
Falta de controle de estoque, informação à respeito da rentabilidade de certos itens do estoque e segmentação dos itens presentes no estoque.
________________________________________________________
# Uso
A classe *Usuário* permite criar um usuário comum, que por sua vez é capaz de criar itens e manipular eles pelas classes *Estoque* e *Categoria*.
O Usuário, entretanto não pode criar *Estoque* ou *Categoria* estes objetos devem ser instanciados pelo desenvolvedor previamente.

## Criação de itens
Todos os Itens precisam de um nome, preço de venda, de compra, quantidade inicial e Categoria à qual pertencerão. Quantidade pode ser editada pelos botões acicionar e retirar.

## Categoria
Categoria é instanciada junto ao item e permite a criação de mais itens dentro de si mesma.

________________________________________________________

# Testes
Todos os testes estão em teste.java
## Retorno
Estoque adicionado!
Algum valor está invalido!
Obtido:   Pacote de Feijão com 20 unidade(s)
Obtido:   O nome do item é obrigatório.
Obtido:   Estoque insuficiente: há apenas 20 unidade(s) disponível(is).
Estoque atual: 20
________________________________________________________

# Uso de IA
## Hyago
Usou Inteligência artifical para resolver problemas de merge conflict

## João Victor, Gabriel de Souza, André
Uso destinado à retirada de dúvidas sobre Sintaxe de MarkDowns, Java e **pesquisa**

### Pesquisa
Pedimos recomendações de repositórios para nos inspirarmos na hora de desenhar a arquitetura.

________________________________________________________

# Desafios Adicionais
## Desafio 2
### ArrayList
ArrayList na classe Categoria.java

### Relacionamento significativo
Agregação entre Item e Categoria.
Representa uma relação em que uma Categoria agrupa 
vários Itens, mas os Itens podem existir 
independentemente dela.

## Desafio 3
### Protótipo Interface
na branch joao_victor, feita utilizando HTML e CSS, feita apenas para intuito visual.
(abra o arquivo index.html para visualizar)

### Melhorias de usabilidade
1. Organização visual dos campos e botões
2. Navegação intuitiva e identificação das ações
3. Melhorias de acessibilidade, como rótulos claros e navegação pelo Mouse
4. Design minimalista para usabilidade prática
### teste 
o design que esta feito se encontra na situação onde o usuário seleciona a categoria, e abre a aba de cadastro
na pasta prototipos, se encontram as telas das funções Cadastrar, Consultar, adicionar e retirar.

ao cadastrar ( função parcialmente funcional no arquivo executável do site) e possivel escrever os valores do nome
do produto, preço da compra, preço da venda e a quantidade, após cadastrar, e mostrado um pop up na tela dizendo que
o cadastro foi um sucesso e as caixas de texto são limpas ( ainda não foi feito salvamento de dados pois não foi feita a
integração com banco de dados).

ao clicar em Consultar e possivel Consultar todos os itens que estão salvos na categoria selecionada clicando em todos os
itens ou pesquisar por um item especifico. ( Apenas foto da tela)

# Desafio 4 (Problema real e justificativa da solução)
## Identificação do problema
Necessidade de gerenciamento,agrupamento e organização de artigos de revenda 

## Contextualização

A nossa Cliente se chama Francineide trabalha com revenda de roupa íntima feminina e queria um software para gerenciar seus produtos

## Proposta de solução
Propomos separa-lós em categorias de itens e os salvando no
estoque para melhor organização, de forma que o usuario possa adicionar itens com seu preços de compra e venda e a quantidade 
além de consultar o que já foi criado.

## Justificativa
Garantimos assim que o usuário consiga organizar facilmente seus itens e agrupa-los como quiser, deixando a organização das vendas de forma mais eficaz e eficiente