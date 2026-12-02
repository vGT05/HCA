import java.util.*;
import java.sql.*;

import Classes.Repos.*;
import Classes.Modelos.*;

//que porra é essa véi

void main() {
    Scanner input = new Scanner(System.in);
    try {
        RepCargo repCargo = new RepCargo();
        RepFunc repFunc = new RepFunc();
        RepUser repUser = new RepUser();

        Usuario usuario = login(repUser);

        IO.println("Bem-vindo, " + usuario.getNome());
        menuPrincipal(usuario, repCargo, repFunc, repUser);

        repCargo.fecharConexao();
        repFunc.fecharConexao();
        repUser.fecharConexao();
    } catch (SQLException e) {
        IO.println("Erro: " + e.getMessage());
    }

}

public static Usuario login(RepUser repUser) throws SQLException {
    Scanner input = new Scanner(System.in);
    Usuario usuario = null;

    while (usuario == null) {

        System.out.println("\n=== HOTEL CLODOALDO ANIMADO ===");
        System.out.println("          LOGIN\n");

        System.out.print("Login: ");
        String login = input.nextLine();

        System.out.print("Senha: ");
        String senha = input.nextLine();

        usuario = repUser.autenticarUsuario(login, senha);

        if (usuario == null) {
            System.out.println("Credenciais inválidas ou usuário inativo!");
        }
    }
    return usuario;
}

public static void menuPrincipal(Usuario usuario, RepCargo repCargo, RepFunc repFunc, RepUser repUser) {
    Scanner input = new Scanner(System.in);
    int opcao = -1;

    while (opcao != 0) {

        System.out.println("\n=== HOTEL CLODOALDO ANIMADO ===");
        System.out.println("Usuário: " + usuario.getNome());
        System.out.println("Perfil: " + usuario.getPerfil());

        System.out.println("\n1 - Gerenciar cargos");
        System.out.println("2 - Gerenciar funcionários");
        System.out.println("3 - Gerenciar usuários");
        System.out.println("0 - Sair");

        System.out.print("\nEscolha uma opção: ");

        try {
            opcao = Integer.parseInt(input.nextLine());

            switch (opcao) {
                case 1 -> menuCargos(repCargo);
                case 2 -> menuFuncionarios(repFunc, repCargo);
                case 3 -> {
                    if (usuario.getPerfil().equals("Admin")) {
                        menuUsuarios(repUser, usuario);
                    } else {
                        System.out.println("Acesso negado! Permissão insuficiente.");
                    }
                }
                case 0 -> System.out.println("Encerrando sistema...");
                default -> System.out.println("Opção inválida!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite um número válido!");
        }
    }
}

public static void menuCargos(RepCargo repCargo) {
    Scanner input = new Scanner(System.in);
    int opcao = -1;

    while (opcao != 0) {

        System.out.println("\n=== GERENCIAMENTO DE CARGOS ===");

        System.out.println("1 - Cadastrar cargo");
        System.out.println("2 - Listar cargos");
        System.out.println("3 - Consultar cargo");
        System.out.println("4 - Atualizar cargo");
        System.out.println("5 - Excluir cargo");
        System.out.println("0 - Voltar");

        System.out.print("\nEscolha uma opção: ");

        try {
            opcao = Integer.parseInt(input.nextLine());

            switch (opcao) {
                case 1 -> cadastrarCargo(repCargo);
                case 2 -> listarCargos(repCargo);
                case 3 -> consultarCargo(repCargo);
                case 4 -> atualizarCargo(repCargo);
                case 5 -> excluirCargo(repCargo);
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite um número válido!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

public static void cadastrarCargo(RepCargo repCargo) throws SQLException {
    Scanner input = new Scanner(System.in);
    System.out.println("\n=== CADASTRAR CARGO ===");

    System.out.print("Nome do cargo: ");
    String nome = input.nextLine();

    System.out.print("Salário base: ");
    double salario = Double.parseDouble(input.nextLine());

    if (nome.isBlank() || salario <= 0 || !Double.isFinite(salario)) {
        System.out.println("Dados inválidos!");
        return;
    }

    Cargo cargo = new Cargo(nome, salario);

    repCargo.cadastrarCargo(cargo);

    System.out.println("Cargo cadastrado com sucesso!");
}

public static void listarCargos(RepCargo repCargo) throws SQLException {

    System.out.println("\n=== LISTA DE CARGOS ===");

    for (Cargo cargo : repCargo.listaCargos()) {
        System.out.println("ID: " + cargo.getId() + " | " + cargo);
    }
}

public static void consultarCargo(RepCargo repCargo) throws SQLException {
    Scanner input = new Scanner(System.in);
    System.out.print("Informe o ID do cargo: ");
    int id = Integer.parseInt(input.nextLine());

    Cargo cargo = repCargo.consultarCargoID(id);

    if (cargo != null) {
        System.out.println(cargo);
    } else {
        System.out.println("Cargo não encontrado!");
    }
}

public static void atualizarCargo(RepCargo repCargo) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarCargos(repCargo);

    System.out.print("Informe o ID do cargo: ");
    int id = Integer.parseInt(input.nextLine());

    Cargo cargo = repCargo.consultarCargoID(id);

    if (cargo == null) {
        System.out.println("Cargo não encontrado!");
        return;
    }

    System.out.print("Novo nome: ");
    String nome = input.nextLine();

    System.out.print("Novo salário: ");
    double salario = Double.parseDouble(input.nextLine());

    if (nome.isBlank() || salario <= 0 || !Double.isFinite(salario)) {
        System.out.println("Dados inválidos!");
        return;
    }

    cargo.setNome(nome);
    cargo.setSalario(salario);

    if (repCargo.atualizarCargo(cargo)) {
        System.out.println("Cargo atualizado com sucesso!");
    } else {
        System.out.println("Não foi possível atualizar o cargo!");
    }
}

public static void excluirCargo(RepCargo repCargo) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarCargos(repCargo);

    System.out.print("Informe o ID do cargo: ");
    int id = Integer.parseInt(input.nextLine());

    System.out.print("Confirma a exclusão? (S/N): ");
    String confirmacao = input.nextLine();

    if (confirmacao.equalsIgnoreCase("S")) {

        if (repCargo.excluirCargo(id)) {
            System.out.println("Cargo excluído com sucesso!");
        } else {
            System.out.println("Cargo não encontrado!");
        }

    } else {
        System.out.println("Exclusão cancelada!");
    }
}


public static void menuFuncionarios(RepFunc repFunc, RepCargo repCargo) {
    Scanner input = new Scanner(System.in);
    int opcao = -1;

    while (opcao != 0) {

        System.out.println("\n=== GERENCIAMENTO DE FUNCIONÁRIOS ===");

        System.out.println("1 - Cadastrar funcionário");
        System.out.println("2 - Listar funcionários");
        System.out.println("3 - Consultar funcionário");
        System.out.println("4 - Atualizar funcionário");
        System.out.println("5 - Alterar status");
        System.out.println("6 - Excluir funcionário");
        System.out.println("0 - Voltar");

        System.out.print("\nEscolha uma opção: ");

        try {
            opcao = Integer.parseInt(input.nextLine());

            switch (opcao) {
                case 1 -> cadastrarFuncionario(repFunc, repCargo);
                case 2 -> listarFuncionarios(repFunc);
                case 3 -> consultarFuncionario(repFunc);
                case 4 -> atualizarFuncionario(repFunc, repCargo);
                case 5 -> alterarStatusFuncionario(repFunc);
                case 6 -> excluirFuncionario(repFunc);
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite um número válido!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

public static void cadastrarFuncionario(RepFunc repFunc, RepCargo repCargo) throws SQLException {
    Scanner input = new Scanner(System.in);
    System.out.println("\n=== CADASTRAR FUNCIONÁRIO ===");

    if (repCargo.listaCargos().isEmpty()) {
        System.out.println("Cadastre um cargo primeiro!");
        return;
    }

    System.out.print("Nome: ");
    String nome = input.nextLine();

    System.out.print("CPF: ");
    String cpf = input.nextLine();

    System.out.print("Telefone: ");
    String fone = input.nextLine();

    listarCargos(repCargo);

    System.out.print("ID do cargo: ");
    int cargoId = Integer.parseInt(input.nextLine());

    if (nome.isBlank() || cpf.isBlank() || fone.isBlank()) {
        System.out.println("Dados inválidos!");
        return;
    }

    if (repCargo.consultarCargoID(cargoId) == null) {
        System.out.println("Cargo não encontrado!");
        return;
    }

    Funcionario funcionario = new Funcionario(nome, cpf, fone, cargoId);

    repFunc.cadastrarFuncionario(funcionario);

    System.out.println("Funcionário cadastrado com sucesso!");
}

public static void listarFuncionarios(RepFunc repFunc) throws SQLException {

    System.out.println("\n=== LISTA DE FUNCIONÁRIOS ===");

    for (Funcionario funcionario : repFunc.listaFuncionarios()) {
        System.out.println("ID: " + funcionario.getId() + " | " + funcionario);
    }
}

public static void consultarFuncionario(RepFunc repFunc) throws SQLException {
    Scanner input = new Scanner(System.in);
    System.out.print("Informe o ID do funcionário: ");
    int id = Integer.parseInt(input.nextLine());

    Funcionario funcionario = repFunc.consultarFuncionarioID(id);

    if (funcionario != null) {
        System.out.println(funcionario);
    } else {
        System.out.println("Funcionário não encontrado!");
    }
}

public static void atualizarFuncionario(RepFunc repFunc, RepCargo repCargo) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarFuncionarios(repFunc);

    System.out.print("Informe o ID do funcionário: ");
    int id = Integer.parseInt(input.nextLine());

    Funcionario funcionario = repFunc.consultarFuncionarioID(id);

    if (funcionario == null) {
        System.out.println("Funcionário não encontrado!");
        return;
    }

    System.out.print("Novo nome: ");
    String nome = input.nextLine();

    System.out.print("Novo CPF: ");
    String cpf = input.nextLine();

    System.out.print("Novo telefone: ");
    String fone = input.nextLine();

    listarCargos(repCargo);

    System.out.print("Novo ID do cargo: ");
    int cargoId = Integer.parseInt(input.nextLine());

    if (nome.isBlank() || cpf.isBlank() || fone.isBlank()) {
        System.out.println("Dados inválidos!");
        return;
    }

    if (repCargo.consultarCargoID(cargoId) == null) {
        System.out.println("Cargo não encontrado!");
        return;
    }

    funcionario.setNome(nome);
    funcionario.setCpf(cpf);
    funcionario.setFone(fone);
    funcionario.setCargoId(cargoId);

    if (repFunc.atualizarFuncionario(funcionario)) {
        System.out.println("Funcionário atualizado com sucesso!");
    } else {
        System.out.println("Não foi possível atualizar!");
    }
}

public static void alterarStatusFuncionario(RepFunc repFunc) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarFuncionarios(repFunc);

    System.out.print("Informe o ID do funcionário: ");
    int id = Integer.parseInt(input.nextLine());

    Funcionario funcionario = repFunc.consultarFuncionarioID(id);

    if (funcionario == null) {
        System.out.println("Funcionário não encontrado!");
        return;
    }

    System.out.println("1 - Ativar funcionário");
    System.out.println("2 - Desativar funcionário");

    System.out.print("Escolha uma opção: ");
    int opcao = Integer.parseInt(input.nextLine());

    switch (opcao) {
        case 1 -> {
            repFunc.alterarStatus(id, true);
            System.out.println("Funcionário ativado!");
        }
        case 2 -> {
            repFunc.alterarStatus(id, false);
            System.out.println("Funcionário desativado!");
        }
        default -> System.out.println("Opção inválida!");
    }
}

public static void excluirFuncionario(RepFunc repFunc) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarFuncionarios(repFunc);

    System.out.print("Informe o ID do funcionário: ");
    int id = Integer.parseInt(input.nextLine());

    System.out.print("Confirma a exclusão? (S/N): ");
    String confirmacao = input.nextLine();

    if (confirmacao.equalsIgnoreCase("S")) {

        if (repFunc.excluirFuncionario(id)) {
            System.out.println("Funcionário excluído com sucesso!");
        } else {
            System.out.println("Funcionário não encontrado!");
        }

    } else {
        System.out.println("Exclusão cancelada!");
    }
}

public static void menuUsuarios(RepUser repUser, Usuario logado) {
    Scanner input = new Scanner(System.in);
    int opcao = -1;

    while (opcao != 0) {

        System.out.println("\n=== GERENCIAMENTO DE USUÁRIOS ===");

        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Listar usuários");
        System.out.println("3 - Consultar usuário");
        System.out.println("4 - Atualizar usuário");
        System.out.println("5 - Alterar senha");
        System.out.println("6 - Alterar status");
        System.out.println("7 - Excluir usuário");
        System.out.println("0 - Voltar");

        System.out.print("\nEscolha uma opção: ");

        try {
            opcao = Integer.parseInt(input.nextLine());

            switch (opcao) {
                case 1 -> cadastrarUsuario(repUser);
                case 2 -> listarUsuarios(repUser);
                case 3 -> consultarUsuario(repUser);
                case 4 -> atualizarUsuario(repUser);
                case 5 -> alterarSenhaUsuario(repUser);
                case 6 -> alterarStatusUsuario(repUser, logado);
                case 7 -> excluirUsuario(repUser,logado);
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite um número válido!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

public static void cadastrarUsuario(RepUser repUser) throws SQLException {
    Scanner input = new Scanner(System.in);
    System.out.println("\n=== CADASTRAR USUÁRIO ===");

    System.out.print("Nome: ");
    String nome = input.nextLine();

    System.out.print("Login: ");
    String login = input.nextLine();

    System.out.print("Senha: ");
    String senha = input.nextLine();

    System.out.println("1 - Administrador");
    System.out.println("2 - Usuário comum");

    System.out.print("Escolha o perfil: ");
    int opcao = Integer.parseInt(input.nextLine());

    String perfil;

    switch (opcao) {
        case 1 -> perfil = "Admin";
        case 2 -> perfil = "Comum";
        default -> {
            System.out.println("Perfil inválido!");
            return;
        }
    }

    if (nome.isBlank() || login.isBlank() || senha.isBlank()) {
        System.out.println("Dados inválidos!");
        return;
    }

    Usuario usuario = new Usuario(nome, login, senha, perfil);

    repUser.cadastrarUsuario(usuario);

    System.out.println("Usuário cadastrado com sucesso!");
}

public static void listarUsuarios(RepUser repUser) throws SQLException {
    System.out.println("\n=== LISTA DE USUÁRIOS ===");
    for (Usuario usuario : repUser.listarUsuarios()) {
        System.out.println("ID: " + usuario.getId() + " | " + usuario);
    }
}

public static void consultarUsuario(RepUser repUser) throws SQLException {
    Scanner input = new Scanner(System.in);
    System.out.print("Informe o ID do usuário: ");
    int id = Integer.parseInt(input.nextLine());

    Usuario usuario = repUser.consultarUsuarioID(id);

    if (usuario != null) {
        System.out.println(usuario);
    } else {
        System.out.println("Usuário não encontrado!");
    }
}

public static void atualizarUsuario(RepUser repUser) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarUsuarios(repUser);

    System.out.print("Informe o ID do usuário: ");
    int id = Integer.parseInt(input.nextLine());

    Usuario usuario = repUser.consultarUsuarioID(id);

    if (usuario == null) {
        System.out.println("Usuário não encontrado!");
        return;
    }

    System.out.print("Novo nome: ");
    String nome = input.nextLine();

    System.out.print("Novo login: ");
    String login = input.nextLine();

    if (nome.isBlank() || login.isBlank()) {
        System.out.println("Dados inválidos!");
        return;
    }

    usuario.setNome(nome);
    usuario.setLogin(login);

    if (repUser.atualizarUsuario(usuario)) {
        System.out.println("Usuário atualizado com sucesso!");
    } else {
        System.out.println("Não foi possível atualizar!");
    }
}

public static void alterarSenhaUsuario(RepUser repUser) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarUsuarios(repUser);

    System.out.print("Informe o ID do usuário: ");
    int id = Integer.parseInt(input.nextLine());

    System.out.print("Nova senha: ");
    String senha = input.nextLine();

    if (senha.isBlank()) {
        System.out.println("Senha inválida!");
        return;
    }

    if (repUser.alterarSenha(id, senha)) {
        System.out.println("Senha alterada com sucesso!");
    } else {
        System.out.println("Usuário não encontrado!");
    }
}

public static void alterarStatusUsuario(RepUser repUser, Usuario logado) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarUsuarios(repUser);

    System.out.print("Informe o ID do usuário: ");
    int id = Integer.parseInt(input.nextLine());

    if (id == logado.getId()) {
        System.out.println("Você não pode alterar seu próprio status!");
        return;
    }

    Usuario usuario = repUser.consultarUsuarioID(id);

    if (usuario == null) {
        System.out.println("Usuário não encontrado!");
        return;
    }

    System.out.println("1 - Ativar usuário");
    System.out.println("2 - Desativar usuário");

    System.out.print("Escolha uma opção: ");
    int opcao = Integer.parseInt(input.nextLine());

    switch (opcao) {
        case 1 -> {
            repUser.alterarStatus(id, true);
            System.out.println("Usuário ativado!");
        }
        case 2 -> {
            repUser.alterarStatus(id, false);
            System.out.println("Usuário desativado!");
        }
        default -> System.out.println("Opção inválida!");
    }
}

public static void excluirUsuario(RepUser repUser, Usuario logado) throws SQLException {
    Scanner input = new Scanner(System.in);
    listarUsuarios(repUser);

    System.out.print("Informe o ID do usuário: ");
    int id = Integer.parseInt(input.nextLine());

    if (id == logado.getId()) {
        System.out.println("Você não pode excluir sua própria conta!");
        return;
    }

    System.out.print("Confirma a exclusão? (S/N): ");
    String confirmacao = input.nextLine();

    if (confirmacao.equalsIgnoreCase("S")) {

        if (repUser.excluirUsuario(id)) {
            System.out.println("Usuário excluído com sucesso!");
        } else {
            System.out.println("Usuário não encontrado!");
        }

    } else {
        System.out.println("Exclusão cancelada!");
    }
}


