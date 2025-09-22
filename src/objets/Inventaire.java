package objets;

import java.util.*;

public class Inventaire {
    private final int capacite;
    private final Map<Objet, Integer> objets = new HashMap<>();

    public Inventaire(int capacite) {
        this.capacite = capacite;
    }

    public void ajouter(Objet objet, int qte) throws InventairePleinException {
        int total = objets.values().stream().mapToInt(Integer::intValue).sum();
        if (total + qte > capacite) {
            throw new InventairePleinException("Inventaire plein (" + total + "/" + capacite + ")");
        }
        objets.merge(objet, qte, Integer::sum);
    }

    public boolean consommer(Objet objet) {
        Integer q = objets.get(objet);
        if (q == null || q <= 0) return false;
        if (q == 1) objets.remove(objet);
        else objets.put(objet, q - 1);
        return true;
    }

    public java.util.List<Objet> objetsTriesParNom() {
        return objets.keySet().stream()
                .sorted(java.util.Comparator.comparing(Objet::getNom))
                .collect(java.util.stream.Collectors.toList());
    }

    public java.util.List<Map.Entry<Objet, Integer>> entreesTrieesParNom() {
        return objets.entrySet().stream()
                .sorted(java.util.Comparator.comparing(e -> e.getKey().getNom()))
                .collect(java.util.stream.Collectors.toList());
    }

    public boolean estVide() { return objets.isEmpty(); }
}