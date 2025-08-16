import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        
        // 3.1 - Inserir todos os funcionários
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));
        
        // 3.2 - Remover o funcionário "João"
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));
        
        // 3.3 - Imprimir todos os funcionários com formatação
        System.out.println("=== FUNCIONÁRIOS ===");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.getDefault());
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00", symbols);
        
        for (Funcionario funcionario : funcionarios) {
            System.out.println("Nome: " + funcionario.getNome() + 
                             ", Data Nascimento: " + funcionario.getDataNascimento().format(dateFormatter) +
                             ", Salário: " + decimalFormat.format(funcionario.getSalario()) +
                             ", Função: " + funcionario.getFuncao());
        }
        
        // 3.4 - Aplicar aumento de 10%
        System.out.println("\n=== APÓS AUMENTO DE 10% ===");
        for (Funcionario funcionario : funcionarios) {
            BigDecimal novoSalario = funcionario.getSalario().multiply(new BigDecimal("1.10"));
            funcionario.setSalario(novoSalario);
        }
        
        for (Funcionario funcionario : funcionarios) {
            System.out.println("Nome: " + funcionario.getNome() + 
                             ", Salário: " + decimalFormat.format(funcionario.getSalario()));
        }
        
        // 3.5 e 3.6 - Agrupar por função e imprimir
        System.out.println("\n=== FUNCIONÁRIOS AGRUPADOS POR FUNÇÃO ===");
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
        
        for (Map.Entry<String, List<Funcionario>> entry : funcionariosPorFuncao.entrySet()) {
            System.out.println("\n" + entry.getKey() + ":");
            for (Funcionario funcionario : entry.getValue()) {
                System.out.println("  - " + funcionario.getNome());
            }
        }
        
        // 3.8 - Funcionários que fazem aniversário nos meses 10 e 12
        System.out.println("\n=== ANIVERSARIANTES DOS MESES 10 E 12 ===");
        funcionarios.stream()
                .filter(f -> f.getDataNascimento().getMonthValue() == 10 || f.getDataNascimento().getMonthValue() == 12)
                .forEach(f -> System.out.println("Nome: " + f.getNome() + 
                                               ", Data Nascimento: " + f.getDataNascimento().format(dateFormatter)));
        
        // 3.9 - Funcionário com maior idade
        System.out.println("\n=== FUNCIONÁRIO MAIS VELHO ===");
        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElse(null);
        
        if (maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.println("Nome: " + maisVelho.getNome() + ", Idade: " + idade + " anos");
        }
        
        // 3.10 - Lista por ordem alfabética
        System.out.println("\n=== FUNCIONÁRIOS EM ORDEM ALFABÉTICA ===");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(f -> System.out.println(f.getNome()));
        
        // 3.11 - Total dos salários
        System.out.println("\n=== TOTAL DOS SALÁRIOS ===");
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Total: " + decimalFormat.format(totalSalarios));
        
        // 3.12 - Salários em relação ao salário mínimo
        System.out.println("\n=== SALÁRIOS EM RELAÇÃO AO SALÁRIO MÍNIMO ===");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        DecimalFormat salarioMinimoFormat = new DecimalFormat("0.0", symbols);
        
        for (Funcionario funcionario : funcionarios) {
            BigDecimal quantidadeSalariosMinimos = funcionario.getSalario().divide(salarioMinimo, 1, RoundingMode.HALF_UP);
            System.out.println(funcionario.getNome() + " ganha " + 
                             salarioMinimoFormat.format(quantidadeSalariosMinimos) + " salários mínimos");
        }
    }
}