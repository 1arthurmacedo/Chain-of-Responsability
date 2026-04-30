public class LogMiddleware extends Middleware {
    @Override
    public boolean processar(Requisicao req) {
        System.out.println("LOG: Requisição processada");
        proximo.processar(req);
        return true;
    }
}
