import React, { useEffect, useState } from 'react';
import { getClientes } from '../services/api';



const ListaClientes = () => {
    const [clientes, setClientes] = useState([]);

    useEffect(() => {
        getClientes().then(res =>{
            setClientes(res.data);
        })
    },[]);
    
    return (
        <div>
            <h2>Lista de Clientes</h2>
            <table border="1">
                <thead>
                    <tr>
                        <th>Nombre</th>
                        <th>Correo</th>
                        <th>Teléfono</th>
                    </tr>
                </thead>
                <tbody>
                    {clientes.map(c => (
                        <tr key={c.id}>
                            <td>{c.nombre}</td>
                            <td>{c.correo}</td>
                            <td>{c.telefono}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
    
    
}
export default ListaClientes;
