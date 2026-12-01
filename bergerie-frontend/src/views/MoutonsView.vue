<template>
    <v-container fluid>
        <v-row>
            <v-col cols="12" md="8">
                <MoutonTable />
            </v-col>
            <v-col cols="12" md="4">
                <AjouterMouton />
            </v-col>
        </v-row>
    </v-container>
</template>
<script setup>
import MoutonTable from '../components/moutons/MoutonTable.vue';
import AjouterMouton from '../components/moutons/AjouterMouton.vue';
</script>