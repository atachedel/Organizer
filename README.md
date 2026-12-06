![Java](https://img.shields.io/badge/Java-25-blue) ![Status](https://img.shields.io/badge/status-development-yellow)


# Organizer - Sistema de controle de estoque por categoria
Sistema projetado para realizar estoque, dividido em categorias permitindo uma prévia de valor total de vendas e de compra de uma determinada categoria ou conjunto de itens.

## Colaboradores: 
  ### Andre 
  - Idealização e implementação.
  
  ### Gabriel de Souza 
  - Arquitetura, documentação e manutenção.
  
  ### João Victor
  - Implementação das regras de negócio e Manutenção
  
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