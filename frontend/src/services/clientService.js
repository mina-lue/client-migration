import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api";

export function getLegacyClients() {
    return axios.get(`${API_BASE_URL}/legacy/clients`);
}

export function getNewClients() {
    return axios.get(`${API_BASE_URL}/new/clients`);
}

export function migrateClient(id) {
    return axios.post(`${API_BASE_URL}/migrate/${id}`);
}
