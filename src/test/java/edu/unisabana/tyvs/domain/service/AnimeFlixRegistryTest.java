package edu.unisabana.tyvs.domain.service;

import org.junit.Assert;
import org.junit.Test;

import edu.unisabana.tyvs.domain.model.RegistrationResult;
import edu.unisabana.tyvs.domain.model.User;

/**
 * Clase de pruebas unitarias para AnimeFlixRegistry.
 * 
 * Verifica que el proceso de registro de usuarios
 * funcione correctamente bajo diferentes escenarios.
 */
public class AnimeFlixRegistryTest {

    /**
     * Verifica que un usuario válido pueda registrarse exitosamente.
     * 
     * Condiciones:
     * - Edad mayor o igual a 18 años.
     * - Edad menor o igual a 120 años.
     * - Usuario no bloqueado.
     * - Correo no registrado previamente.
     * 
     * Resultado esperado: VALID.
     */
    @Test
    public void shouldRegisterValidUser() {
        AnimeFlixRegistry r = new AnimeFlixRegistry();
        User u = new User("Naruto", "naruto@animeflix.com", 20, false);

        Assert.assertEquals(
            RegistrationResult.VALID,
            r.registerUser(u)
        );
    }

    /**
     * Verifica que el sistema rechace un usuario nulo.
     * 
     * Resultado esperado: INVALID.
     */
    @Test
    public void shouldRejectNullUser() {
        AnimeFlixRegistry r = new AnimeFlixRegistry();

        Assert.assertEquals(
            RegistrationResult.INVALID,
            r.registerUser(null)
        );
    }

    /**
     * Verifica que un usuario menor de edad
     * no pueda registrarse en la plataforma.
     * 
     * Resultado esperado: UNDERAGE.
     */
    @Test
    public void shouldRejectUnderageUser() {
        AnimeFlixRegistry r = new AnimeFlixRegistry();
        User u = new User("Luffy", "luffy@animeflix.com", 12, false);

        Assert.assertEquals(
            RegistrationResult.UNDERAGE,
            r.registerUser(u)
        );
    }

    /**
     * Verifica que edades superiores a 120 años
     * sean consideradas inválidas.
     * 
     * Resultado esperado: INVALID_AGE.
     */
    @Test
    public void shouldRejectAgeOver120() {
        AnimeFlixRegistry r = new AnimeFlixRegistry();
        User u = new User("Goku", "goku@animeflix.com", 121, false);

        Assert.assertEquals(
            RegistrationResult.INVALID_AGE,
            r.registerUser(u)
        );
    }

    /**
     * Verifica que un usuario marcado como bloqueado
     * no pueda registrarse en el sistema.
     * 
     * Resultado esperado: BLOCKED.
     */
    @Test
    public void shouldRejectBlockedUser() {
        AnimeFlixRegistry r = new AnimeFlixRegistry();
        User u = new User("Aizen", "aizen@animeflix.com", 25, true);

        Assert.assertEquals(
            RegistrationResult.BLOCKED,
            r.registerUser(u)
        );
    }

    /**
     * Verifica que no se permitan registros
     * con correos electrónicos duplicados.
     * 
     * Procedimiento:
     * 1. Registrar un usuario con un correo.
     * 2. Intentar registrar otro usuario con el mismo correo.
     * 
     * Resultado esperado: DUPLICATED.
     */
    @Test
    public void shouldRejectDuplicatedEmail() {
        AnimeFlixRegistry r = new AnimeFlixRegistry();

        User a = new User("A", "a@animeflix.com", 20, false);
        User b = new User("B", "a@animeflix.com", 22, false);

        // Primer registro exitoso
        r.registerUser(a);

        // Segundo registro con el mismo correo
        Assert.assertEquals(
            RegistrationResult.DUPLICATED,
            r.registerUser(b)
        );
    }
}
