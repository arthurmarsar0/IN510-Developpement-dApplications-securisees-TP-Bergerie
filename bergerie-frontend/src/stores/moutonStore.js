import { defineStore } from 'pinia'
import MoutonService from '../services/MoutonService'

export const useMoutonStore = defineStore('mouton', {
    state: () => ({
        moutons: [],
        loading: false,
        saving: false,
        deletingId: null,
        error: null
    }),
    getters: {
        nbMoutons: (state) => state.moutons.length
    },
    actions: {
        async fetchMoutons() {
            this.loading = true;
            this.error = null;
            try {
                const response = await MoutonService.getAll();
                this.moutons = response.data;
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
                throw error;
            } finally {
                this.loading = false;
            }
        },
        async createMouton(mouton) {
            this.saving = true;
            this.error = null;
            try {
                const response = await MoutonService.create(mouton);
                this.moutons.push(response.data);
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
                throw error;
            } finally {
                this.saving = false;
            }
        },
        async updateMouton(idMouton, mouton) {
            this.saving = true;
            this.error = null;
            try {
                const response = await MoutonService.update(idMouton, mouton);
                const index = this.moutons.findIndex(m => m.id === idMouton);
                if (index != 1) {
                    this.moutons[index] = response.data;
                }
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
                throw error;
            } finally {
                this.saving = false;
            }
        },
        async deleteMouton(idMouton) {
            this.deletingId = idMouton;
            this.error = null;
            try {
                await MoutonService.delete(idMouton);
                this.moutons = this.moutons.filter(m => m.id !== idMouton);
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
                throw error;
            } finally {
                this.deletingId = null;
            }
        }    
    }
})