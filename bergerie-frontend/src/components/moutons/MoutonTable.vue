<template>
    <v-card>
        <v-card-title class="d-flex justify-space-between align-center">
            Liste des moutons
        </v-card-title>
        <v-card-text>
            <v-data-table :headers="headers" :items="moutonStore.moutons" item-value="id">
                <template #item.actions="{ item }">
                    <v-btn icon="mdi-pencil" variant="text" color="primary" @click="modifierMouton(item)" />
                    <v-btn icon="mdi-delete" variant="text" color="error" @click="supprimerMouton(item)" />
                </template>
            </v-data-table>

            <v-dialog v-model="dialogModification" max-width="500">
                <v-card>
                    <v-card-title>Modifier un mouton</v-card-title>
                    <v-card-text>
                        <v-text-field v-model="moutonModifie.id" label="Id" readonly disabled />
                        <v-text-field v-model="moutonModifie.nom" label="Nom" required />
                        <v-text-field v-model="moutonModifie.dateNaissance" label="Date de naissance" type="date"required />
                    </v-card-text>
                    <v-card-actions>
                        <v-spacer />
                        <v-btn variant="text" @click="dialogModification = false">Annuler</v-btn>
                        <v-btn color="primary" :loading="moutonStore.saving" @click="enregistrerModification">Enregistrer</v-btn>
                    </v-card-actions>
                </v-card>
            </v-dialog>
        </v-card-text>
    </v-card>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import { useMoutonStore } from '../../stores/moutonStore';


const moutonStore = useMoutonStore();

const headers = [
    { title: "Id", key: "id", sortable: true },
    { title: "Nom", key: "nom", sortable: true },
    { title: "Date de naissance", key: "dateNaissance", sortable: true },
    { title: "Actions", key: "actions", sortable: false }
]

// Chargement des moutons au montage du composant
onMounted(() => {
    moutonStore.fetchMoutons();
});

const supprimerMouton = async (item) => {
    const mouton = item.raw ?? item;
    const confirmation = confirm(
        `Voulez-vous vraiment supprimer le mouton ${mouton.nom} ?`
    );
    if (!confirmation) {
        return;
    }
    try {
        await moutonStore.deleteMouton(mouton.id);
    } catch (error) {
        console.error("Erreur lors de la suppression du mouton : " + error)
    }
}

const dialogModification = ref(false);
const moutonModifie = ref({
    id: null,
    nom: ''
    ,
    dateNaissance: ''
});
const modifierMouton = (item) => {
    const mouton = item.raw ?? item;
    moutonModifie.value = {
        id: mouton.id,
        nom: mouton.nom,
        dateNaissance: mouton.dateNaissance
    };
    dialogModification.value = true;
}
const enregistrerModification = async () => {
    if (!moutonModifie.value.nom || !moutonModifie.value.dateNaissance) {
        alert('Veuillez renseigner tous les champs');
        return;
    }
    try {
        await moutonStore.updateMouton(moutonModifie.value.id,
            {
                nom: moutonModifie.value.nom,
                dateNaissance: moutonModifie.value.dateNaissance
            }
        );
        dialogModification.value = false;
    } catch (error) {
        console.error('Erreur lors de la modification : ' + error);
    }
}
</script>