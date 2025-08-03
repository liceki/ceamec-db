package com.ifmg;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

public class GeradorSql {

    // --- LISTAS DE DADOS PARA GERAÇÃO ALEATÓRIA ---
    private static final String[] PRIMEIROS_NOMES = {"Ana", "Bruno", "Carla", "Daniel", "Eduarda", "Felipe", "Gabriela", "Heitor", "Isabela", "João", "Lara", "Marcos"};
    private static final String[] SOBRENOMES = {"Silva", "Souza", "Costa", "Santos", "Oliveira", "Pereira", "Rodrigues", "Almeida", "Nascimento", "Lima"};
    private static final String[] NOMES_EMPRESA = {"Supermercado BH", "Construtora Andrade", "Farmácia Central", "Padaria Pão de Mel", "Oficina Rápida", "Loja Estilo", "Restaurante Sabor Mineiro", "Papelaria do Estudante", "Clínica Vet Vidas", "Advocacia Justa"};
    private static final Endereco[] ENDERECOS_BASE = {
            new Endereco("Rua Doutor Pacífico Mascarenhas", "Centro", "Congonhas", "36415-000"),
            new Endereco("Avenida Júlia Kubitschek", "Centro", "Congonhas", "36415-123"),
            new Endereco("Rua Benedito Quintino", "Praia", "Congonhas", "36415-246"),
            new Endereco("Avenida Marechal Floriano Peixoto", "Centro", "Ouro Branco", "36420-000"),
            new Endereco("Rua Santo Antônio", "Pioneiros", "Ouro Branco", "36420-001"),
            new Endereco("Rua Dom Helvécio", "Centro", "Conselheiro Lafaiete", "36400-000")
    };
    private static final String[] LOGINS_USUARIO = {"gustavo.souza", "henrique.paim", "igor.diniz", "victor.oliveira", "admin.ceamec"};
    private static final String[] TIPOS_DOACAO = {"DINHEIRO", "ROUPA", "ALIMENTO", "MATERIAL_ESCOLAR", "OUTROS"};

    private static final Random rand = new Random();

    public static void main(String[] args) {
        final int TOTAL_REGISTROS = 100;
        final String NOME_ARQUIVO = "dados_iniciais.sql";

        try (PrintWriter writer = new PrintWriter(new FileWriter(NOME_ARQUIVO))) {
            System.out.println("Iniciando a geração do script SQL...");

            // --- CABEÇALHO DO SCRIPT ---
            writer.println("-- Script de inserção de dados em massa para o banco ceamec_db");
            writer.println("-- Gerado em: " + LocalDateTime.now());
            writer.println();
            writer.println("USE ceamec_db;");
            writer.println();
            writer.println("SET FOREIGN_KEY_CHECKS = 0;");
            writer.println("TRUNCATE TABLE contribuintes_projetos;");
            writer.println("TRUNCATE TABLE doacoes;");
            writer.println("TRUNCATE TABLE pessoas_fisicas;");
            writer.println("TRUNCATE TABLE pessoas_juridicas;");
            writer.println("TRUNCATE TABLE contribuintes;");
            writer.println("TRUNCATE TABLE projetos;");
            writer.println("TRUNCATE TABLE usuarios;");
            writer.println("TRUNCATE TABLE enderecos;");
            writer.println("SET FOREIGN_KEY_CHECKS = 1;");
            writer.println();

            // --- GERAÇÃO DOS DADOS ---
            for (int i = 1; i <= TOTAL_REGISTROS; i++) {
                // 1. Endereços
                Endereco end = ENDERECOS_BASE[rand.nextInt(ENDERECOS_BASE.length)];
                writer.printf("INSERT INTO enderecos (logradouro, numero, bairro, cidade, estado, cep) VALUES ('%s', '%d', '%s', '%s', 'MG', '%s');\n",
                        end.logradouro(), 1 + i, end.bairro(), end.cidade(), end.cep());

                // 2. Usuários
                String login = LOGINS_USUARIO[rand.nextInt(LOGINS_USUARIO.length)];
                writer.printf("INSERT INTO usuarios (login, senha, email) VALUES ('%s%d', '%s', '%s%d@email.com');\n",
                        login, i, "$2a$10$exemploDeHashSeguroParaTestes123", login, i);

                // 3. Projetos
                LocalDate dataInicial = LocalDate.of(2024, 1, 1).plusDays(rand.nextInt(365));
                LocalDate dataFinal = dataInicial.plusMonths(rand.nextInt(12) + 1);
                writer.printf("INSERT INTO projetos (nome, descricao, data_inicial, data_final) VALUES ('%s', '%s', '%s', '%s');\n",
                        "Projeto " + PRIMEIROS_NOMES[rand.nextInt(PRIMEIROS_NOMES.length)] + " " + i,
                        "Descrição do projeto de teste " + i, dataInicial, dataFinal);


                // 4. Contribuintes (70% PF, 30% PJ)
                String nome;
                boolean isPessoaFisica = i <= (TOTAL_REGISTROS * 0.7);
                if (isPessoaFisica) {
                    nome = PRIMEIROS_NOMES[rand.nextInt(PRIMEIROS_NOMES.length)] + " " + SOBRENOMES[rand.nextInt(SOBRENOMES.length)];
                } else {
                    nome = NOMES_EMPRESA[rand.nextInt(NOMES_EMPRESA.length)] + " #" + (i - (int)(TOTAL_REGISTROS * 0.7));
                }
                writer.printf("INSERT INTO contribuintes (id, nome, telefone, email, endereco_id) VALUES (%d, '%s', '(31) 9%08d', 'contribuinte%d@email.com', %d);\n",
                        i, nome, rand.nextInt(100000000), i, i);

                // 5. Especialização do Contribuinte
                if (isPessoaFisica) {
                    writer.printf("INSERT INTO pessoas_fisicas (contribuinte_id, cpf) VALUES (%d, '%03d.%03d.%03d-%02d');\n",
                            i, rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(100));
                } else {
                    writer.printf("INSERT INTO pessoas_juridicas (contribuinte_id, cnpj) VALUES (%d, '%02d.%03d.%03d/0001-%02d');\n",
                            i, rand.nextInt(100), rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(100));
                }
            }

            for (int i = 1; i <= TOTAL_REGISTROS; i++) {
                // 6. Doações
                LocalDateTime dataDoacao = LocalDateTime.of(2024, 1, 1, 0, 0).plusSeconds(rand.nextInt(365 * 24 * 60 * 60));
                writer.printf("INSERT INTO doacoes (data, observacoes, quantidade, tipo, contribuinte_id, usuario_id) VALUES ('%s', '%s', %.2f, '%s', %d, %d);\n",
                        dataDoacao, "Observação da doação #" + i, rand.nextDouble() * 5000,
                        TIPOS_DOACAO[rand.nextInt(TIPOS_DOACAO.length)],
                        1 + rand.nextInt(TOTAL_REGISTROS), // ID de contribuinte aleatório
                        1 + rand.nextInt(TOTAL_REGISTROS)  // ID de usuário aleatório
                );

            }


            writer.println();
            System.out.println("Script '" + NOME_ARQUIVO + "' gerado com sucesso com " + TOTAL_REGISTROS + " registros por tabela!");

        } catch (
                IOException e) {
            System.err.println("Ocorreu um erro ao escrever o arquivo SQL: " + e.getMessage());
        }
    }

    // Record auxiliar para facilitar o armazenamento dos dados de endereço
    private record Endereco(String logradouro, String bairro, String cidade, String cep) {}
}

