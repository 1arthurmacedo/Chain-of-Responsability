public class Main {
    public static void main(String[] args) {
        Requisicao cenario1 = new Requisicao("admin", "valido", "ADMIN", true);

        Middleware auth = new AuthMiddleware();
        Middleware permissao = new PermissaoMiddleware();
        Middleware validacao = new ValidacaoMiddleware();
        Middleware log = new LogMiddleware();
        Middleware controller = new ControllerMiddleware();

        auth.setProximo(permissao);
        permissao.setProximo(validacao);
        validacao.setProximo(log);
        log.setProximo(controller);

        auth.processar(cenario1);

        Requisicao cenario2 = new Requisicao("admin", "invalido", "ADMIN", true);
        auth.processar(cenario2);

        Requisicao cenario3 = new Requisicao("admin", "valido", "sem permissão", true);
        auth.processar(cenario3);

        Requisicao cenario4 = new Requisicao("admin", "valido", "ADMIN", false);
        auth.processar(cenario4);
    }
}
