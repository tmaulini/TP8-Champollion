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
        salle = new Salle("B010", 30);
    }

    // Crée une intervention de l'enseignant "untel" dans la salle B010
    private Intervention creeIntervention(UE ue, TypeIntervention type, int duree) {
        return new Intervention(untel, ue, salle, type, new Date(), 8, duree);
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
    public void testHeuresPrevuesEquivalentTD() {
        untel.ajouteEnseignement(uml, 12, 20, 20);  // 18 + 20 + 15 = 53
        untel.ajouteEnseignement(java, 8, 20, 30);  // 12 + 20 + 22,5 = 54,5

        assertEquals(53, untel.heuresPrevuesPourUE(uml));
        assertEquals(108, untel.heuresPrevues(), "107,5 est arrondi à 108");
        assertEquals(0, untel.heuresPrevuesPourUE(new UE("Autre")), "UE sans enseignement");
    }

    @Test
    public void testEnSousService() {
        assertTrue(untel.enSousService());

        untel.ajouteEnseignement(uml, 0, 191, 0);
        assertTrue(untel.enSousService(), "191h est en sous-service");

        untel.ajouteEnseignement(java, 0, 1, 0);
        assertFalse(untel.enSousService(), "192h n'est pas en sous-service");
    }

    @Test
    public void testResteAPlanifier() {
        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD), "Aucun service prévu");

        untel.ajouteEnseignement(uml, 10, 20, 30);
        untel.ajouteEnseignement(java, 0, 10, 0);
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(20, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(30, untel.resteAPlanifier(uml, TypeIntervention.TP));

        untel.ajouteIntervention(creeIntervention(uml, TypeIntervention.TD, 5));
        untel.ajouteIntervention(creeIntervention(java, TypeIntervention.TD, 4));
        assertEquals(15, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(6, untel.resteAPlanifier(java, TypeIntervention.TD));
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM), "Les autres types ne changent pas");
    }

    @Test
    public void testAjouteIntervention() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        Intervention inter = creeIntervention(uml, TypeIntervention.TD, 10);

        untel.ajouteIntervention(inter);

        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertSame(inter, untel.getInterventionsPlanifiees().get(0));
        assertSame(inter, uml.getSeancesPlanifiees().get(0));
        assertSame(inter, salle.getOccupations().get(0));

        inter.setAnnulee(true);
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.TD), "Une intervention annulée ne compte pas");
    }

    @Test
    public void testInterventionDepasseLeService() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteIntervention(creeIntervention(uml, TypeIntervention.TD, 8));

        Intervention tropLongue = creeIntervention(uml, TypeIntervention.TD, 3);
        Intervention autreUE = creeIntervention(java, TypeIntervention.TD, 1);
        Intervention autreType = creeIntervention(uml, TypeIntervention.CM, 1);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(tropLongue));
        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(autreUE));
        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(autreType));
        assertEquals(1, untel.getInterventionsPlanifiees().size(), "Rien de plus ne doit avoir été ajouté");
    }

    @Test
    public void testInterventionAutreIntervenant() {
        Enseignant autre = new Enseignant("autre", "autre@gmail.com");
        untel.ajouteEnseignement(uml, 0, 10, 0);
        Intervention inter = new Intervention(autre, uml, salle, TypeIntervention.TD, new Date(), 8, 2);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(inter));
    }
}
