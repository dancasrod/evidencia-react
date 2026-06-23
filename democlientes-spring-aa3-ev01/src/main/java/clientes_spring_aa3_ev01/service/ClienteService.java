/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package clientes_spring_aa3_ev01.service;

import clientes_spring_aa3_ev01.model.Cliente;
import java.util.List;

public interface ClienteService {
    
    public List<Cliente> listarClientes();
    
    public Cliente guardarCliente(Cliente cliente);
    
    public Cliente obtenerClientePorId(Long id);
    
    public void eliminarCliente(Long id);
}
