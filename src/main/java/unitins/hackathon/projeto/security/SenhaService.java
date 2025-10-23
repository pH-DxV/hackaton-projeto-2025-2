package unitins.hackathon.projeto.security;

import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SenhaService {

    /**
     * Gera um hash Bcrypt de uma senha pura.
     * @param senhaPura A senha fornecida pelo usuário.
     * @return O hash da senha.
     */
    public String gerarHash(String senhaPura) {
        return BcryptUtil.bcryptHash(senhaPura);
    }

    /**
     * Verifica se a senha pura corresponde ao hash salvo.
     * @param senhaPura A senha fornecida no login.
     * @param hashSalvo O hash salvo no banco de dados.
     * @return true se a senha corresponder, false caso contrário.
     */
    public boolean verificar(String senhaPura, String hashSalvo) {
        return BcryptUtil.matches(senhaPura, hashSalvo);
    }
}
