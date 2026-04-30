public class AuthMiddleware extends Middleware {
    @Override
    public boolean processar(Requisicao req) {
        if (req.getToken().equals("invalido")) {
            System.out.println("AUTH: Token inválido → acesso negado");
            return false;
        } else {
            proximo.processar(req);
            return true;
        }
    }
}
