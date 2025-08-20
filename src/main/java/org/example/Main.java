package org.example;


import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;


        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Listar todos os contatos");
            System.out.println("2. Cadastrar novo contato");
            System.out.println("3. Alterar contato por ID");
            System.out.println("4. Deletar contato por ID");
            System.out.println("5. Pesquisar contato por nome");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();


            switch (opcao) {
                case 1:
                    List<Contato> lista = ContatoDAO.listarTodos();
                    System.out.println("\n--- Lista de Contatos ---");
                    for (Contato c : lista) {
                        System.out.println(c.getId() + " - " + c.getNome() + " - " + c.getTelefone());
                    }
                    break;


                case 2:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    ContatoDAO.inserirContato(new Contato(nome, telefone));
                    break;


                case 3:
                    List<Contato> contatosAlt = ContatoDAO.listarTodos();
                    for (Contato c : contatosAlt) {
                        System.out.println(c.getId() + " - " + c.getNome());
                    }
                    System.out.print("ID do contato a alterar: ");
                    int idAlt = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Novo nome: ");
                    String novoNome = scanner.nextLine();
                    System.out.print("Novo telefone: ");
                    String novoTelefone = scanner.nextLine();
                    ContatoDAO.atualizarContato(idAlt, novoNome, novoTelefone);
                    break;


                case 4:
                    List<Contato> contatosDel = ContatoDAO.listarTodos();
                    for (Contato c : contatosDel) {
                        System.out.println(c.getId() + " - " + c.getNome());
                    }
                    System.out.print("ID do contato a deletar: ");
                    int idDel = scanner.nextInt();
                    ContatoDAO.deletarContato(idDel);
                    break;


                case 5:
                    System.out.print("Nome para buscar: ");
                    String nomeBusca = scanner.nextLine();
                    List<Contato> resultadoBusca = ContatoDAO.pesquisarPorNome(nomeBusca);
                    System.out.println("\n--- Resultados ---");
                    for (Contato c : resultadoBusca) {
                        System.out.println(c.getId() + " - " + c.getNome() + " - " + c.getTelefone());
                    }
                    if (resultadoBusca.isEmpty()) {
                        System.out.println("Nenhum contato encontrado.");
                    }
                    break;


                case 0:
                    System.out.println("Saindo...");
                    break;


                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);


        scanner.close();
    }
}