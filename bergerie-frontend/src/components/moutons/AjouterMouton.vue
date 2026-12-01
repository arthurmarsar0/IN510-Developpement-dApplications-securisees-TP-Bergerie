<template>
    <v-card>
        <v-card-title>Nouveau mouton</v-card-title>
        <v-card-text>
            <v-text-field v-model="nouveauMouton.nom" label="Nom" required />
            <v-text-field v-model="nouveauMouton.dateNaissance" label="Date de naissance" type="date" required />
        </v-card-text>
        <v-card-actions>
            <v-spacer />
            <v-btn color="primary" @click="enregistrerMouton">Enregistrer</v-btn>
        </v-card-actions>
    </v-card>
</template>
<script setup>
import { ref } from 'vue';
import { useMoutonStore } from '../../stores/moutonStore';
const moutonStore = useMoutonStore();
const nouveauMouton = ref({
    nom: '',
    dateNaissance: ''
})
const enregistrerMouton = async () => {
    if (!nouveauMouton.value.nom || !nouveauMouton.value.dateNaissance) {
        alert('Veuillez renseigner tous les champs');
        return;
    }
    try {
        await moutonStore.createMouton(nouveauMouton.value);
        nouveauMouton.value = {
            nom: '',
            dateNaissance: ''
        };
    } catch (error) {
        console.error("Erreur lors de l'ajout du mouton : ", error);
    }
}
</script>