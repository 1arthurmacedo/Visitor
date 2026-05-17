public class Main {
    public static void main(String[] args) {
        Setor armazem = new Armazem("Baixo", "Arthur", 5, "2");
        Setor administrativo = new Administrativo("Alto", "João", 4);
        Setor frota = new Frota("Médio", "Leticia", 9, 4);
        Setor producao = new Producao("Alto", "Alan", 18, 7);

       VisitanteSetor inspecaoSeguranca = new InspecaoSeguranca();
       VisitanteSetor avaliacaoLimpeza = new AvaliacaoLimpeza();

       armazem.aceitar(inspecaoSeguranca);
       armazem.aceitar(avaliacaoLimpeza);

        administrativo.aceitar(inspecaoSeguranca);
        administrativo.aceitar(avaliacaoLimpeza);

        frota.aceitar(inspecaoSeguranca);
        frota.aceitar(avaliacaoLimpeza);

        producao.aceitar(inspecaoSeguranca);
        producao.aceitar(avaliacaoLimpeza);
    }
}