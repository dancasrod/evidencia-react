/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clientes_spring_aa3_ev01.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

// Habilitamos CORS para permitir la conexión con el frontend en React
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // Método POST para recibir las credenciales del usuario
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> credenciales) {
        
        // Obtenemos los valores enviados desde el frontend
        String usuario = credenciales.get("usuario");
        String password = credenciales.get("password");

        // Lógica de validación (simulando una verificación de base de datos)
        // Nota: En un caso real, aquí consultarías a tu repositorio de usuarios
        if ("admin".equals(usuario) && "1234".equals(password)) {
            // Si las credenciales son correctas, retornamos éxito
            return ResponseEntity.ok("Autenticación satisfactoria");
        } else {
            // Si no coinciden, retornamos un estado 401 (No autorizado)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Error en la autenticación");
        }
    }
}
