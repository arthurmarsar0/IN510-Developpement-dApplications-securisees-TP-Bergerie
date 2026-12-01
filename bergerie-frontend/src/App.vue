<template>
    <v-app>
        <v-navigation-drawer>
            <v-list>
                <v-list-item prepend-icon="mdi-home" title="Accueil" to="/" exact />
                <v-list-item prepend-icon="mdi-sheep" title="Moutons" to="/moutons" />
            </v-list>
        </v-navigation-drawer>
        
        <v-main>
            <v-container fluid>
                <router-view />
            </v-container>
        </v-main>
    </v-app>
</template>