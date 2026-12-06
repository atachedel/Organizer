![Java](https://img.shields.io/badge/Java-25-blue) ![Status](https://img.shields.io/badge/status-development-yellow)


# Organizer - Sistema de controle de estoque por categoria
Sistema projetado para realizar estoque, dividido em categorias permitindo uma prévia de valor total de vendas e de compra de uma determinada categoria ou conjunto de itens.

## Colaboradores: 
  ### Andre 
  - Idealização e implementação.
  
  ### Gabriel de Souza 
  - Arquitetura e manutenção.
  
  ### João Victor
  - Implementação das regras de negócio e Manutenção
  
  ### João Pedro
  - Construção inicial das classes.

  ### Hyago
  - Implementação de inteface


# O problema
Falta de controle de estoque, informação à respeito da rentabilidade de certos itens do estoque e segmentação dos itens presentes no estoque.

# Uso
A classe *Usuário* permite criar um usuário comum, que por sua vez é capaz de criar itens e manipular eles pelas classes *Estoque* e *Categoria*.
O Usuário, entretanto não pode criar *Estoque* ou *Categoria* estes objetos devem ser instanciados pelo desenvolvedor previamente.

## Criação de itens
Todos os Itens precisam de um nome, preço de venda, de compra, quantidade inicial e Categoria à qual pertencerão. Quantidade pode ser editada pelos botões acicionar e retirar.
