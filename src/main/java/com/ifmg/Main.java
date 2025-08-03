package com.ifmg;



import com.ifmg.dao.OperacoesDAO;
import com.ifmg.model.Usuario;
import com.ifmg.relatorios.RelatorioArrecadacaoDoador;
import com.ifmg.relatorios.RelatorioDuracaoProjeto;

import java.util.List;
import java.util.Scanner;

// --- CLASSES DE MODELO (POJOs) ---
// Representam as entidades do banco de dados

// --- CLASSE PRINCIPAL COM MENU INTERATIVO ---
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final OperacoesDAO dao = new OperacoesDAO();

    public static void main(String[] args) {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                processarOpcao(opcao);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Por favor, digite um número.");
            }
        }
        System.out.println("Saindo do sistema. Até logo!");
    }

    private static void exibirMenu() {
        System.out.println("\n--- SISTEMA DE GESTÃO CEAMEC ---");
        System.out.println("1. Adicionar Novo Usuário");
        System.out.println("2. Listar Todos os Usuários");
        System.out.println("3. Atualizar E-mail de Usuário");
        System.out.println("4. Deletar Usuário");
        System.out.println("----------------------------------");
        System.out.println("5. Gerar Relatório de Arrecadação por Doador");
        System.out.println("6. Gerar Relatório de Duração de Projetos");
        System.out.println("----------------------------------");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1: adicionarUsuario(); break;
            case 2: listarUsuarios(); break;
            case 3: atualizarUsuario(); break;
            case 4: deletarUsuario(); break;
            case 5: gerarRelatorioArrecadacao(); break;
            case 6: gerarRelatorioDuracao(); break;
            case 0: break;
            default: System.out.println("Opção inválida. Tente novamente.");
        }
    }

    private static void adicionarUsuario() {
        System.out.println("\n--- Adicionar Novo Usuário ---");
        System.out.print("Digite o login: ");
        String login = scanner.nextLine();
        System.out.print("Digite o e-mail: ");
        String email = scanner.nextLine();
        System.out.print("Digite a senha: ");
        String senha = scanner.nextLine();

        Usuario novoUsuario = new Usuario(login, senha, email);
        dao.createUsuario(novoUsuario);
        System.out.println("Usuário criado com sucesso com ID: " + novoUsuario.getId());
    }

    private static void listarUsuarios() {
        System.out.println("\n--- Lista de Usuários ---");
        List<Usuario> usuarios = dao.listarTodosUsuarios();
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            usuarios.forEach(System.out::println);
        }
    }

    private static void atualizarUsuario() {
        System.out.println("\n--- Atualizar E-mail de Usuário ---");
        System.out.print("Digite o ID do usuário a ser atualizado: ");
        long id = Long.parseLong(scanner.nextLine());

        Usuario u = new Usuario(); // Apenas para passar os dados
        u.setId(id);

        System.out.print("Digite o novo e-mail: ");
        String novoEmail = scanner.nextLine();
        u.setEmail(novoEmail);

        dao.updateUsuario(u);
        System.out.println("E-mail do usuário " + id + " atualizado com sucesso.");
    }

    private static void deletarUsuario() {
        System.out.println("\n--- Deletar Usuário ---");
        System.out.print("Digite o ID do usuário a ser deletado: ");
        long id = Long.parseLong(scanner.nextLine());
        dao.deleteUsuario(id);
        System.out.println("Usuário " + id + " deletado com sucesso.");
    }

    private static void gerarRelatorioArrecadacao() {
        System.out.println("\n--- Relatório de Arrecadação por Doador ---");
        System.out.print("Digite o ano (ex: 2024): ");
        int ano = Integer.parseInt(scanner.nextLine());
        System.out.print("Digite o mês (1-12): ");
        int mes = Integer.parseInt(scanner.nextLine());

        List<RelatorioArrecadacaoDoador> relatorio = dao.totalArrecadadoPorDoadorNoMes(ano, mes);
        if (relatorio.isEmpty()) {
            System.out.println("Nenhum dado encontrado para este período.");
        } else {
            relatorio.forEach(System.out::println);
        }
    }

    private static void gerarRelatorioDuracao() {
        System.out.println("\n--- Relatório de Duração de Projetos Finalizados ---");
        List<RelatorioDuracaoProjeto> relatorio = dao.duracaoProjetosFinalizados();
        if (relatorio.isEmpty()) {
            System.out.println("Nenhum projeto finalizado encontrado.");
        } else {
            relatorio.forEach(System.out::println);
        }
    }
}

