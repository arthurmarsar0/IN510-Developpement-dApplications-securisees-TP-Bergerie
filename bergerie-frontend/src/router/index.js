import { createRouter, createWebHistory } from "vue-router";

import MoutonsView from "../views/MoutonsView.vue";
import HomeView from "../views/HomeView.vue";

const routes = [
    {
        path: '/',
        name: 'accueil',
        component: HomeView
    },
    {
        path: '/moutons',
        name: 'moutons',
        component: MoutonsView
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

export default router;