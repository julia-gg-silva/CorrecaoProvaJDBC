package org.example;

import org.example.dao.*;
import org.example.model.*;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Menu();
    }

    public static void Menu() {
        int opcao = 0;
        do {
            System.out.println("== SISTEMA DE MANUTENÇÃO INDUSTRIAL ==");
            System.out.println("1. Cadastrar Máquina");
            System.out.println("2. Cadastrar Técnico");
            System.out.println("3. Cadastrar Peça");
            System.out.println("4. Criar Ordem de Manutenção");
            System.out.println("5. Associar Peças à Ordem");
            System.out.println("6. Executar Manutenção");
            System.out.println("0. Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: {
                    cadastrarMaquina();
                    break;
                }
                case 2: {
                    cadastrarTecnico();
                    break;
                }
                case 3: {
                    cadastrarPeca();
                    break;
                }
                case 4: {
                    criarOrdemManutencao();
                    break;
                }
                case 5: {
                    associarPeca();
                    break;
                }
                case 6: {
//                executarManutencao();
                    break;
                }

            }


        } while (opcao != 0);
    }

    private static void associarPeca() {
        OrdemManutencaoDAO ordemManutencaoDAO = new OrdemManutencaoDAO();
        PecaDAO pecaDAO = new PecaDAO();
        OrdemPecaDAO ordemPecaDAO = new OrdemPecaDAO();
        List<Integer> idsOrdens = new ArrayList<>();
        List<Integer> idsPeca = new ArrayList<>();
        boolean sair = false;

        System.out.println("-- Associar Peça à Ordem --");

        for (OrdemManutencao o : ordemManutencaoDAO.listarOrdemManutencao("PENDENTE")) {
            System.out.println("----------ORDEM DE MANUTENÇÃO-----------");
            System.out.println(o);
            System.out.println("--------------------------------------------\n");

            idsOrdens.add(o.getId());
        }

        System.out.println("Informe o ID da Ordem de Manutenção que deseja: ");
        int idOrdem = sc.nextInt();

        while (sair != false) {
            if (idsOrdens.contains(idOrdem)) {

                for (Peca p : pecaDAO.listarPeca()) {
                    System.out.println("----------PEÇA-----------");
                    System.out.println(p);
                    System.out.println("------------------------");

                    idsPeca.add(p.getId());
                }

                System.out.println("Informe o ID da Peça que deseja: ");
                int idPeca = sc.nextInt();

                if (idsPeca.contains(idPeca)) {

                    System.out.println("Informe a quantidade necessária de peças para à manutenção: ");
                    double quantidade = sc.nextDouble();

                    if (quantidade > 0) {

                        OrdemPeca ordemPeca = new OrdemPeca(idOrdem, idPeca, quantidade);
                        ordemPecaDAO.associarPecaAOrdem(ordemPeca);

                        System.out.println("Deseja associar mais uma peça à esta ordem de manutenção? ");
                        System.out.println("1. SIM");
                        System.out.println("0. NÃO");
                        int opcao = sc.nextInt();

                        if (opcao == 1) {
                            sair = true;
                        }

                    } else {
                        System.err.println("\nQuantidade inválida!\n");
                    }

                } else {
                    System.err.println("\nO ID informado não existe!\n");
                }


            } else {
                System.err.println("\nO ID informado não existe!\n");
            }
        }
    }

    private static void criarOrdemManutencao() {
        OrdemManutencaoDAO ordemManutencaoDAO = new OrdemManutencaoDAO();
        MaquinaDAO maquinaDAO = new MaquinaDAO();
        TecnicoDAO tecnicoDAO = new TecnicoDAO();
        List<Integer> idsMaquina = new ArrayList<>();
        List<Integer> idsTecnico = new ArrayList<>();

        System.out.println("-- Criar Ordem de Manutenção --");

        for (Maquina m : maquinaDAO.listarMaquinasPorStatus("OPERACIONAL")) {
            System.out.println("----------MÁQUINA-----------");
            System.out.println(m);
            System.out.println("--------------------------\n");

            idsMaquina.add(m.getId());
        }

        System.out.println("Informe o ID da máquina que deseja: ");
        int idMaquina = sc.nextInt();
        sc.nextLine();

        if (idsMaquina.contains(idMaquina)) {
            for (Tecnico t : tecnicoDAO.listarTecnicos()) {
                System.out.println("----------TÉCNICO-----------");
                System.out.println(t);
                System.out.println("--------------------------\n");

                idsTecnico.add(t.getId());
            }

            System.out.println("Informe o ID do técnico que deseja: ");
            int idTecnico = sc.nextInt();
            sc.nextLine();

            if (idsTecnico.contains(idTecnico)) {

                OrdemManutencao ordemManutencao = new OrdemManutencao(idMaquina, idTecnico, LocalDate.now(), "PENDENTE");
                ordemManutencaoDAO.cadastrarOrdemManutencao(ordemManutencao);
                maquinaDAO.atualizarStatusMaquina(idMaquina, "EM_MANUTENÇÃO");
            } else {
                System.err.println("\nO ID informado não existe!\n");
            }

        } else {
            System.err.println("\nO ID informado não existe!\n");
        }
    }

    private static void cadastrarPeca() {
        PecaDAO pecaDAO = new PecaDAO();

        System.out.println("-- Cadastrar Peça --");
        System.out.println("Informe o nome da peça: ");
        String nome = sc.nextLine();

        System.out.println("Informe a quantidade inicial do estoque: ");
        double quantidade = sc.nextDouble();
        sc.nextLine();

        boolean existe = pecaDAO.pecaJaExistente(nome);

        if (!nome.isEmpty() && quantidade > 0) {
            if (!existe) {
                Peca peca = new Peca(nome, quantidade);
                pecaDAO.cadastrarPeca(peca);
            } else {
                System.err.println("\nA peça informada já foi cadastrada!\n");
            }
        } else {
            System.err.println("\nO nome e a quantidade incial são items obrigatórios!\n");
        }
    }

    private static void cadastrarTecnico() {
        TecnicoDAO tecnicoDAO = new TecnicoDAO();

        System.out.println("-- Cadastrar Técnico --");
        System.out.println("Informe o nome da técnico: ");
        String nome = sc.nextLine();

        System.out.println("Informe a especialidade do técnico: ");
        String especiadade = sc.nextLine();

        boolean existe = tecnicoDAO.tecnicoJaExistente(nome);

        if (!nome.isEmpty() && !especiadade.isEmpty()) {
            if (!existe) {
                Tecnico tecnico = new Tecnico(nome, especiadade);
                tecnicoDAO.cadastrarTecnico(tecnico);
            } else {
                System.err.println("\nO Técnico informado já está cadastrado!\n");
            }
        } else {
            System.err.println("\nO nome e a especialidade são items obrigatórios!\n");
        }
    }


    private static void cadastrarMaquina() {
        MaquinaDAO maquinaDAO = new MaquinaDAO();

        System.out.println("-- Cadastrar Máquina --");
        System.out.println("Informe o nome da máquina: ");
        String nome = sc.nextLine();

        System.out.println("Informe o setor da máquina: ");
        String setor = sc.nextLine();

        boolean existe = maquinaDAO.maquinaJaExistente(nome, setor);

        if (!nome.isEmpty() && !setor.isEmpty()) {
            if (!existe) {
                Maquina maquina = new Maquina(nome, setor, "OPERACIONAL");
                maquinaDAO.cadastrarMaquina(maquina);
            } else {
                System.err.println("\nA maquina informada já existe neste setor!\n");
            }
        } else {
            System.err.println("\nO nome e o setor são items obrigatórios!\n");
        }
    }

}