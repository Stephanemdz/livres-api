// Au chargement de la page, on récupère auteurs, catégories et livres
document.addEventListener("DOMContentLoaded", () => {
    chargerAuteurs();
    chargerCategories();
    chargerLivres();
});

// EXEMPLE COMPLET : Remplir le menu déroulant des auteurs depuis GET /api/auteurs
async function chargerAuteurs() {
    const reponse = await fetch("/api/auteurs");
    const auteurs = await reponse.json();
    const select = document.getElementById("auteurId");

    auteurs.forEach(auteur => {
        const option = document.createElement("option");
        option.value = auteur.id;
        option.textContent = auteur.prenom + " " + auteur.nom;
        select.appendChild(option);
    });
}

// TODO 1 : Complétez chargerCategories()
async function chargerCategories() {
    const reponse = await fetch("/api/categories");
    const categories = await reponse.json();
    const select = document.getElementById("categorieId"); // <-- Correction de l'ID

    categories.forEach(category => {
        const option = document.createElement("option");
        option.value = category.id;
        option.textContent = category.nom; // <-- Correction : .nom au lieu de .name
        select.appendChild(option);
    });
} // <-- Accolade fermante replacée ici !

// Afficher une liste de livres dans le tableau HTML
function afficherTableau(livres) {
    const tbody = document.getElementById("tableau-livres");
    tbody.innerHTML = ""; // Vide le tableau avant de le remplir

    livres.forEach(livre => {
        const badges = (livre.categorieNoms || [])
            .map(nom => `<span class="badge">${nom}</span>`).join("");
        tbody.innerHTML += `
        <tr>
            <td>${livre.id}</td>
            <td><strong>${livre.titre}</strong></td>
            <td>${livre.auteurNomComplet || "Non renseigné"}</td>
            <td>${badges}</td>
            <td>${livre.anneePublication || "-"}</td>
            <td>${livre.prix.toFixed(2)} €</td>
            <td><button class="btn-del" onclick="supprimerLivre(${livre.id})">Supprimer</button></td>
        </tr>`;
    });
}

async function chargerLivres() {
    const reponse = await fetch("/api/livres");
    const livres = await reponse.json();
    afficherTableau(livres);
}

// TODO 2 : Complétez rechercherLivres()
async function rechercherLivres() {
    const motCle = document.getElementById("recherche").value;
    const reponse = await fetch("/api/livres/recherche?titre=" + encodeURIComponent(motCle));
    const livres = await reponse.json();
    afficherTableau(livres);
}

// TODO 3 : Complétez supprimerLivre(id)
async function supprimerLivre(id) {
    await fetch("/api/livres/" + id, { method: "DELETE" });
    chargerLivres();
}

document.getElementById("form-livre").addEventListener("submit", async (event) => {
    event.preventDefault(); // Empêche le rechargement classique de la page
    const zoneErreur = document.getElementById("message-erreur");
    zoneErreur.textContent = "";

    const catId = document.getElementById("categorieId").value;

    // Construction de l'objet JSON correspondant à LivreDTO
    const nouveauLivre = {
        titre: document.getElementById("titre").value,
        prix: parseFloat(document.getElementById("prix").value),
        anneePublication: parseInt(document.getElementById("annee").value) || null,
        disponible: true,
        auteurId: parseInt(document.getElementById("auteurId").value),
        categorieIds: catId ? [parseInt(catId)] : []
    };

    const reponse = await fetch("/api/livres", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(nouveauLivre)
    });

    if (reponse.ok) {
        document.getElementById("form-livre").reset();
        chargerLivres(); // Rafraîchit la liste immédiatement
    } else {
        // Récupère le JSON d'erreurs généré par GlobalExceptionHandler (HTTP 400)
        const erreurs = await reponse.json();
        zoneErreur.textContent = "Erreur : " + Object.values(erreurs).join(" | ");
    }
});
