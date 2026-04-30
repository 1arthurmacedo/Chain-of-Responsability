public class ValidacaoMiddleware extends Middleware {
    @Override
    public boolean processar(Requisicao req) {
        if (req.isDadosValidos()) {
            proximo.processar(req);
            return true;
        } else {
            System.out.println("VALIDAÇÃO: Dados inválidos");
            return false;
        }
    }
}