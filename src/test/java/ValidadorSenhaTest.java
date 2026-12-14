import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Requisito: senha válida = no mínimo 8 caracteres, ao menos 1 dígito
 * e ao menos 1 letra maiúscula.
 *
 * Técnicas usadas: partição de equivalência + análise de valor-limite.
 */
class ValidadorSenhaTest {

    // ---------- Valores-limite (7 e 8 caracteres) ----------

    @Test
    void senhaComSeteCaracteresEhInvalida() {
        // Arrange
        var validador = new ValidadorSenha();
        // Act
        boolean resultado = validador.validar("Abcde12");
        // Assert
        assertFalse(resultado);
    }

    @Test
    void senhaComOitoCaracteresEhValida() {
        var validador = new ValidadorSenha();

        boolean resultado = validador.validar("Abcdef12");

        assertTrue(resultado);
    }

    // ---------- Classe válida ----------

    @ParameterizedTest
    @ValueSource(strings = {
        "Abcdefg1",          // 8 caracteres, exatamente no limite
        "Senha1234",         // caso típico
        "ABCDEFG1",          // só maiúsculas + dígito
        "abcdefG1",          // maiúscula e dígito nas pontas
        "1bcdefgH",          // dígito no início, maiúscula no fim
        "Senh@Forte2026!",   // com símbolos e mais longa
        "Abcdefgh1234567890" // bem longa
    })
    void senhasQueAtendemTodosOsRequisitosSaoValidas(String senha) {
        var validador = new ValidadorSenha();

        boolean resultado = validador.validar(senha);

        assertTrue(resultado, "Deveria ser válida: " + senha);
    }

    // ---------- Classe inválida: tamanho ----------

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"A1", "A1bcdef", "       1"})
    void senhaNulaVaziaOuCurtaEhInvalida(String senha) {
        var validador = new ValidadorSenha();

        boolean resultado = validador.validar(senha);

        assertFalse(resultado, "Deveria ser inválida: " + senha);
    }

    // ---------- Classe inválida: falta dígito ----------

    @ParameterizedTest
    @ValueSource(strings = {"Abcdefgh", "ABCDEFGH", "Senha@Forte"})
    void senhaSemDigitoEhInvalida(String senha) {
        var validador = new ValidadorSenha();

        boolean resultado = validador.validar(senha);

        assertFalse(resultado, "Deveria ser inválida: " + senha);
    }

    // ---------- Classe inválida: falta maiúscula ----------

    @ParameterizedTest
    @ValueSource(strings = {"abcdefg1", "12345678", "senha@1234"})
    void senhaSemMaiusculaEhInvalida(String senha) {
        var validador = new ValidadorSenha();

        boolean resultado = validador.validar(senha);

        assertFalse(resultado, "Deveria ser inválida: " + senha);
    }

    // ---------- Classe inválida: falta tudo ----------

    @Test
    void senhaSoComMinusculasEhInvalida() {
        var validador = new ValidadorSenha();

        boolean resultado = validador.validar("abcdefgh");

        assertFalse(resultado);
    }

    @Test
    void senhaSoComEspacosEhInvalida() {
        var validador = new ValidadorSenha();

        boolean resultado = validador.validar("        ");

        assertFalse(resultado);
    }
}
