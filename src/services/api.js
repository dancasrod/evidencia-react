import axios from "axios"

const url = "http://localhost:8080/api/clientes"
export const getClientes = () => axios.get(url);
export const eliminarCliente = (id) => axios.delete(`${url}/${id}`)