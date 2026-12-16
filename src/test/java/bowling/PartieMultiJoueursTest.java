package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PartieMultiJoueursTest {

	private PartieMultiJoueurs partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMultiJoueurs();
	}


	private void lancerPlusieurs(int n, int quilles) {
		for (int i = 0; i < n; i++) {
			partie.enregistreLancer(quilles);
		}
	}

	@Test
	void exempleDeLEnonce() {
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 1",
				partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" }));
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 2", partie.enregistreLancer(5));
		assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1", partie.enregistreLancer(3));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 1", partie.enregistreLancer(10));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 2", partie.enregistreLancer(7));
		assertEquals("Prochain tir : joueur Paul, tour n° 2, boule n° 1", partie.enregistreLancer(3));
		assertEquals(18, partie.scorePour("Pierre"));

		assertEquals(10, partie.scorePour("Paul"));
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Jacques"));
		assertEquals("Joueur inconnu", e.getMessage());
	}

	@Test
	void unStrikePasseLaMainAuJoueurSuivant() {
		partie.demarreNouvellePartie(new String[] { "A", "B" });
		assertEquals("Prochain tir : joueur B, tour n° 1, boule n° 1", partie.enregistreLancer(10));
	}

	@Test
	void unSeulJoueurRejoueSansCesse() {
		partie.demarreNouvellePartie(new String[] { "Solo" });
		partie.enregistreLancer(1);
		assertEquals("Prochain tir : joueur Solo, tour n° 2, boule n° 1", partie.enregistreLancer(1));

	}

	@Test
	void partieTermineeAvecDeuxJoueurs() {
		partie.demarreNouvellePartie(new String[] { "A", "B" });
		lancerPlusieurs(40, 5); // A a fini ; B a joué ses 9 premiers tours et 1 boule du dernier
		assertEquals("Prochain tir : joueur B, tour n° 10, boule n° 3", partie.enregistreLancer(5));
		assertEquals("Partie terminée", partie.enregistreLancer(5));
		assertEquals(150, partie.scorePour("A"));
		assertEquals(150, partie.scorePour("B"));
	}

	@Test
	void partieTermineeAvecUnSeulJoueur() {
		partie.demarreNouvellePartie(new String[] { "Solo" });
		lancerPlusieurs(19, 0);

		assertEquals("Partie terminée", partie.enregistreLancer(0));
	}

	@Test
	void lancerApresLaFinEstRefuse() {
		partie.demarreNouvellePartie(new String[] { "Solo" });
		lancerPlusieurs(21, 5);
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(1));
	}

	@Test
	void lancerAvantLeDemarrageEstRefuse() {
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(1));
	}

	@Test

	void scoreAvantLeDemarrageEstRefuse() {
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("A"));
	}

	@Test
	void demarrageRefuseTableauNullOuVide() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(null));
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[0]));
	}

	@Test
	void demarrageRefuseNomNullOuEnDouble() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[] { "A", null }));
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[] { "A", "A" }));
	}


	@Test
	void demarrageInvalideNeCassePasLaPartieEnCours() {
		partie.demarreNouvellePartie(new String[] { "A" });
		partie.enregistreLancer(4);
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[] { "B", "B" }));
		assertEquals(4, partie.scorePour("A"));
	}

	@Test
	void nouvellePartieRemplaceLAncienne() {
		partie.demarreNouvellePartie(new String[] { "A" });
		partie.enregistreLancer(4);
		assertEquals("Prochain tir : joueur B, tour n° 1, boule n° 1",
				partie.demarreNouvellePartie(new String[] { "B" }));
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("A"));
		assertEquals(0, partie.scorePour("B"));

	}
}