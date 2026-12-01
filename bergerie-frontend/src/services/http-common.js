import axios from "axios";

const apiBergerie = axios.create({
    baseURL: "http://localhost:8887",
    headers: {
        "Content-Type": "application/json"
    }
});

export default apiBergerie;
