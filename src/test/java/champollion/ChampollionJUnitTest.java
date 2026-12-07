package champollion;

import org.junit.jupiter.api.*;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;
    Salle salle;
	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");
        salle= new Salle("B101",35);
	}


	@Test
	public void testNouvelEnseignantSansService() {
		assertEquals(0, untel.heuresPrevues(),
                        "Un nouvel enseignant doit avoir 0 heures prévues");
	}

	@Test
	public void testAjouteHeures() {
                // 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml),
                        "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

		// 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);

		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
                         "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");

	}
    @Test
    public void testCalculEquivalentTD_CM_TD_TP() {
        // 10h CM (15) + 10h TD (10) + 10h TP (7.5) = 32.5 -> arrondi à 33
        untel.ajouteEnseignement(uml, 10, 10, 10);
        assertEquals(33, untel.heuresPrevues());
    }

    @Test
    public void testAjouteInterventionEtResteAPlanifier() {
        untel.ajouteEnseignement(uml, 0, 20, 0);
        assertEquals(20, untel.resteAPlanifier(uml, TypeIntervention.TD));

            Intervention inter1 = new Intervention(new Date(), 8, 8, salle, uml, untel, TypeIntervention.TD);
        untel.ajouteIntervention(inter1);
        assertEquals(12, untel.resteAPlanifier(uml, TypeIntervention.TD));

        // Dépassement du reste (12h) : doit lever une exception
        Intervention interTropLongue = new Intervention(new Date(), 15, 10, salle, uml, untel, TypeIntervention.TD);
        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(interTropLongue));
    }

}
