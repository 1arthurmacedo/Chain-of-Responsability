public class PermissaoMiddleware extends Middleware {
    @Override
    public boolean processar(Requisicao req) {
        if (req.getPermissao().equals("ADMIN")) {
            proximo.processar(req);
            return true;
        } else {
            System.out.println("PERMISSÃO: Acesso negado");
            return false;
        }
    }
}