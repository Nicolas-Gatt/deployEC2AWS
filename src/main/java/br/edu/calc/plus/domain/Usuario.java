package br.edu.calc.plus.domain;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.springframework.format.annotation.DateTimeFormat;

/** Represents a registered user and the user's competition history. */
@Entity
@XmlRootElement
@NamedQueries({
  @NamedQuery(name = "Usuario.findAll", query = "SELECT u FROM Usuario u"),
  @NamedQuery(name = "Usuario.findById", query = "SELECT u FROM Usuario u WHERE u.id = :id"),
  @NamedQuery(name = "Usuario.findByNome", query = "SELECT u FROM Usuario u WHERE u.nome = :nome"),
  @NamedQuery(
      name = "Usuario.findByLogin",
      query = "SELECT u FROM Usuario u WHERE u.login = :login"),
  @NamedQuery(
      name = "Usuario.findByEmail",
      query = "SELECT u FROM Usuario u WHERE u.email = :email"),
  @NamedQuery(
      name = "Usuario.findBySenha",
      query = "SELECT u FROM Usuario u WHERE u.senha = :senha"),
  @NamedQuery(
      name = "Usuario.findByCidade",
      query = "SELECT u FROM Usuario u WHERE u.cidade = :cidade"),
  @NamedQuery(
      name = "Usuario.findByDataNascimento",
      query = "SELECT u FROM Usuario u WHERE u.dataNascimento = :dataNascimento")
})
public class Usuario implements Serializable {

  private static final String pattern =
      "(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{6,}";
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Basic(optional = false)
  @Column(nullable = false)
  private Integer id;

  @Basic(optional = false)
  @NotNull
  @NotBlank
  @Size(min = 1, max = 45)
  @Column(nullable = false, length = 45)
  private String nome;

  @Basic(optional = false)
  @NotNull
  @NotBlank
  @Size(min = 1, max = 15)
  @Column(nullable = false, length = 15)
  private String login;

  @Basic(optional = false)
  @NotNull
  @Size(min = 1, max = 90)
  @Column(nullable = false, length = 90)
  private String email;

  @Basic(optional = false)
  @NotNull
  @Size()
  @Column(nullable = false, length = 90)
  private String senha;

  @Basic(optional = false)
  @NotNull
  @Size(min = 1, max = 45)
  @Column(nullable = true, length = 45)
  private String cidade;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE, pattern = "yyyy-MM-dd")
  @Basic(optional = false)
  @NotNull
  @Column(name = "data_nascimento", nullable = false)
  private LocalDate dataNascimento;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "usuario")
  private List<Partida> partidaList;

  public Usuario() {}

  public Usuario(Integer id) {
    this.id = id;
  }

  /**
   * Creates a user with the supplied profile and account details.
   *
   * @param id the user identifier
   * @param nome the user's display name
   * @param login the user's login name
   * @param email the user's email address
   * @param senha the user's encoded password
   * @param cidade the user's city
   * @param dataNascimento the user's birth date
   */
  public Usuario(
      Integer id,
      String nome,
      String login,
      String email,
      String senha,
      String cidade,
      LocalDate dataNascimento) {
    this.id = id;
    this.nome = nome;
    this.login = login;
    this.email = email;
    this.senha = senha;
    this.cidade = cidade;
    this.dataNascimento = dataNascimento;
  }

  public String getData() {
    return dataNascimento == null ? null : dataNascimento.format(DateTimeFormatter.ISO_LOCAL_DATE);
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

  public String getLogin() {
    return login;
  }

  public void setLogin(String login) {
    this.login = login;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getSenha() {
    return senha;
  }

  public void setSenha(String senha) {
    this.senha = senha;
  }

  public String getCidade() {
    return cidade;
  }

  public void setCidade(String cidade) {
    this.cidade = cidade;
  }

  public LocalDate getDataNascimento() {
    return dataNascimento;
  }

  public void setDataNascimento(LocalDate dataNascimento) {
    this.dataNascimento = dataNascimento;
  }

  @XmlTransient
  public List<Partida> getPartidaList() {
    return partidaList;
  }

  public void setPartidaList(List<Partida> partidaList) {
    this.partidaList = partidaList;
  }

  @Override
  public int hashCode() {
    int hash = 0;
    hash += (id != null ? id.hashCode() : 0);
    return hash;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (object == null || getClass() != object.getClass()) {
      return false;
    }
    Usuario other = (Usuario) object;
    return Objects.equals(id, other.id);
  }

  @Override
  public String toString() {
    return "Usuario[ id=" + id + " ]";
  }

  public boolean senhaValida() {

    return (getSenha().length() >= 6) && (getSenha().matches(pattern));
  }

  public boolean loginValida() {
    return (getLogin().length() >= 6 && getLogin().length() <= 15) && (!getLogin().contains(" "));
  }
}
