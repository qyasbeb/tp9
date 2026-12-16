package bowling;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class PartieMultiJoueurs implements IPartieMultiJoueurs {

	private final Map<String, PartieMonoJoueur> parties = new LinkedHashMap<>();
	private final List<String> ordre = new ArrayList<>();
	private int indexJoueurCourant;

	@Override
	public String demarreNouvellePartie(String[] nomsDesJoueurs) throws IllegalArgumentException {
		if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
			throw new IllegalArgumentException("Il faut au moins un joueur");
		}
		Map<String, PartieMonoJoueur> nouvellesParties = new LinkedHashMap<>();
		for (String nom : nomsDesJoueurs) {
			if (nom == null || nouvellesParties.containsKey(nom)) {
				throw new IllegalArgumentException("Nom de joueur invalide ou en double");
			}
			nouvellesParties.put(nom, new PartieMonoJoueur());
		}
		parties.clear();
		parties.putAll(nouvellesParties);
		ordre.clear();
		ordre.addAll(nouvellesParties.keySet());
		indexJoueurCourant = 0;
		return messageProchainTir();
	}

	@Override
	public String enregistreLancer(int nombreDeQuillesAbattues) throws IllegalStateException {
		if (ordre.isEmpty()) {
			throw new IllegalStateException("La partie n'est pas démarrée");
		}
		PartieMonoJoueur partieCourante = parties.get(ordre.get(indexJoueurCourant));
		if (!partieCourante.enregistreLancer(nombreDeQuillesAbattues)) {
			// Le joueur a fini son tour : au suivant
			indexJoueurCourant = (indexJoueurCourant + 1) % ordre.size();
		}
		return messageProchainTir();
	}

	@Override
	public int scorePour(String nomDuJoueur) throws IllegalArgumentException {
		PartieMonoJoueur partie = parties.get(nomDuJoueur);
		if (partie == null) {
			throw new IllegalArgumentException("Joueur inconnu");
		}
		return partie.score();
	}

	private String messageProchainTir() {
		String nom = ordre.get(indexJoueurCourant);
		PartieMonoJoueur partie = parties.get(nom);
		if (partie.estTerminee()) {
			return "Partie terminée";
		}
		return "Prochain tir : joueur " + nom
				+ ", tour n° " + partie.numeroTourCourant()
				+ ", boule n° " + partie.numeroProchainLancer();
	}
}