package cursojava.agendacontactos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ContactoDAO {
    

    private String username;
    private String password;


    public ContactoDAO() {
        username = "jairo";
        password = "";
    }


    public List<Contacto> obtenerContactos(String q, int desde, int cantidad) {
        List<Contacto> contactos = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(
                            "jdbc:postgresql://localhost:5432/agenda",
                            username,
                            password);

            if (q == null) {
                q = "";
            }
            PreparedStatement stmt = con.prepareStatement("SELECT * FROM contactos WHERE nombre ILIKE ? LIMIT ? OFFSET ?");
            stmt.setString(1, "%" + q + "%");
            stmt.setInt(2, cantidad);
            stmt.setInt(3, desde);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Contacto contacto = new Contacto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("email")
                );
                contactos.add(contacto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return contactos;
    }


    public Contacto obtenerDetalleContacto(int id) {
        Contacto contacto = null;

        try {
            Connection con = DriverManager.getConnection(
                            "jdbc:postgresql://localhost:5432/agenda",
                            username,
                            password);

            PreparedStatement stmt = con.prepareStatement("SELECT * FROM contactos WHERE id = ?");
            stmt.setInt(1, id); // Parámetro para el primer ? -> id
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                contacto = new Contacto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return contacto;
    }


    public void actualizarContacto(Contacto contacto) {
        try {
            Connection con = DriverManager.getConnection(
                            "jdbc:postgresql://localhost:5432/agenda",
                            username,
                            password);

            PreparedStatement stmt = con.prepareStatement("UPDATE contactos SET nombre = ?, direccion = ?, telefono = ?, email = ? WHERE id = ?");
            stmt.setString(1, contacto.getNombre());
            stmt.setString(2, contacto.getDireccion());
            stmt.setString(3, contacto.getTelefono());
            stmt.setString(4, contacto.getEmail());
            stmt.setInt(5, contacto.getId());
            stmt.executeUpdate();   

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public void eliminarContacto(int id) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/agenda",
                username,
                password);
            Contacto contacto = obtenerDetalleContacto(id);
            
            if (contacto == null) {
                return; // No existe el contacto, salir del método
            }


            PreparedStatement stmt = con.prepareStatement("DELETE FROM contactos WHERE id = ?");
            stmt.setInt(1, id);
            stmt.executeUpdate();   

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Contacto crearContacto(Contacto contacto) {
        try {
            Connection con = DriverManager.getConnection(
                            "jdbc:postgresql://localhost:5432/agenda",
                            username,
                            password);

            // Random random = new Random();
            // contacto.setId(random.nextInt(100000)); // Generar un ID aleatorio para el nuevo contacto

            PreparedStatement stmt = con.prepareStatement("INSERT INTO contactos (id, nombre, direccion, telefono, email) VALUES (?, ?, ?, ?, ?)");
            stmt.setInt(1, contacto.getId());
            stmt.setString(2, contacto.getNombre());
            stmt.setString(3, contacto.getDireccion());
            stmt.setString(4, contacto.getTelefono());
            stmt.setString(5, contacto.getEmail());
            stmt.executeUpdate();   

        } catch (Exception e) {
            e.printStackTrace();
        }
        return contacto;
    }    
}
