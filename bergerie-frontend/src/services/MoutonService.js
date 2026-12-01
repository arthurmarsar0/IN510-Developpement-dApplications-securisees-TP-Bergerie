import http from './http-common.js'

class MoutonService {
    getAll() {
        return http.get("/moutons");
    }
    create(mouton) {
        return http.post("/moutons", mouton);
    }
    update(idMouton, mouton) {
        return http.patch(`/moutons/${idMouton}`, mouton);
    }
    delete(idMouton) {
        return http.delete(`/moutons/${idMouton}`);
    }
}

export default new MoutonService();