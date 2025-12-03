package modelo;

import java.util.ArrayList;
import java.util.List;

public class PerfilVideojuego {

    private String nickname;
    private int nivel;
    private int experiencia;
    private boolean premium;
    private String juegoFavorito;
    private List<String> logros;

    public PerfilVideojuego() {
        this.nickname = "Jugador";
        this.nivel = 1;
        this.experiencia = 0;
        this.premium = false;
        this.juegoFavorito = "Ninguno";
        this.logros = new ArrayList<>();
    }

    public PerfilVideojuego(String nickname, int nivel, int experiencia,
                            boolean premium, String juegoFavorito,
                            List<String> logros) {

        setNickname(nickname);
        setNivel(nivel);
        setExperiencia(experiencia);
        setPremium(premium);
        setJuegoFavorito(juegoFavorito);
        setLogros(logros);
    }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) {
        if (nickname == null || nickname.isBlank())
            throw new IllegalArgumentException("El nickname no puede ser vacío.");
        this.nickname = nickname;
    }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) {
        if (nivel < 1)
            throw new IllegalArgumentException("El nivel debe ser mínimo 1.");
        this.nivel = nivel;
    }

    public int getExperiencia() { return experiencia; }
    public void setExperiencia(int experiencia) {
        if (experiencia < 0)
            throw new IllegalArgumentException("La experiencia no puede ser negativa.");
        this.experiencia = experiencia;
    }

    public boolean isPremium() { return premium; }
    public void setPremium(boolean premium) { this.premium = premium; }

    public String getJuegoFavorito() { return juegoFavorito; }
    public void setJuegoFavorito(String juegoFavorito) {
        if (juegoFavorito == null || juegoFavorito.isBlank())
            throw new IllegalArgumentException("El juego favorito no puede ser vacío.");
        this.juegoFavorito = juegoFavorito;
    }

    public List<String> getLogros() { return logros; }
    public void setLogros(List<String> logros) {
        if (logros == null)
            throw new IllegalArgumentException("La lista de logros no puede ser nula.");
        this.logros = logros;
    }

    @Override
    public String toString() {
        return "PerfilVideoJuego{" +
                "nickname='" + nickname + '\'' +
                ", nivel=" + nivel +
                ", experiencia=" + experiencia +
                ", premium=" + premium +
                ", juegoFavorito='" + juegoFavorito + '\'' +
                ", logros=" + logros +
                '}';
    }
}
