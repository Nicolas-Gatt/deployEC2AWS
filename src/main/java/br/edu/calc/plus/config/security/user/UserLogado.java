




package br.edu.calc.plus.config.security.user;

import java.util.Set;
import java.util.Objects;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;





public class UserLogado extends User{

    private Integer id;
    private String nome, email;

    public UserLogado(Integer id, String nome, String email, String login, String senha, Set<GrantedAuthority> grantedAuthorities ) {
        super(login, senha, grantedAuthorities);
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        UserLogado other = (UserLogado) object;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Objects.hashCode(id);
    }
}
