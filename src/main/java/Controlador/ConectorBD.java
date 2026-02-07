/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Controlador;

import Modelo.Album;
import Modelo.Cantante;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.swing.JOptionPane;

/**
 * @author anago
 */
public class ConectorBD {

    private EntityManagerFactory emf;
    private EntityManager em;

    // ============================
    // Constructor
    // ============================
    public ConectorBD() {
    }

    // ============================
    // Sesión y cierre
    // ============================
    private void Sesion() {
        emf = Persistence.createEntityManagerFactory("musica"); // Nombre de persistence-unit
        em = emf.createEntityManager();
    }

    private void Cerrarsesion() {
        em.close();
    }

    // ============================
    // Insertar
    // ============================
    public boolean InsertarCantante(Cantante c1) {
        boolean resul = false;
        Sesion();
        try {
            em.getTransaction().begin();
            em.persist(c1);
            em.getTransaction().commit();
            resul = true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(null, "CLAVE DUPLICADA", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

    public boolean InsertarAlbum(Album a1) {
        boolean resul = false;
        Sesion();
        try {
            em.getTransaction().begin();
            em.persist(a1);
            em.getTransaction().commit();
            resul = true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(null, "CLAVE DUPLICADA", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

    // ============================
    // Actualizar
    // ============================
    public boolean Actualizar(Album a1) {
        boolean resul = false;
        Sesion();
        try {
            em.getTransaction().begin();
            em.merge(a1);
            em.getTransaction().commit();
            resul = true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(null, "ERROR al actualizar el álbum.", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

    // ============================
    // Eliminar
    // ============================
    public boolean Eliminar(Integer numero) {
        boolean resul = false;
        Sesion();
        Album a = em.find(Album.class, numero);
        try {
            em.getTransaction().begin();
            em.remove(a);
            em.getTransaction().commit();
            resul = true;

        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(null, "ERROR. No se ha eliminado.");
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

    // ============================
    // Buscar
    // ============================
    public Album Buscar(Album a1) {
        Sesion();
        try {
            return em.find(Album.class, a1.getNumalbum());
        } finally {
            Cerrarsesion();
        }
    }

     // ============================
    // CONSULTA JPQL SIMPLE
    // ============================
    // Tipo: JPQL
    // Uso: listar datos o consultas simples SIN parámetros
    // Devuelve: una lista de entidades
    // Ejemplo:
    // "SELECT c FROM Cantante c"
    public List lanzarConsulta(String consulta) {
        List resul = null;
        Sesion();
        try {
            Query query = em.createQuery(consulta); // JPQL
            resul = query.getResultList();           // varias filas
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la consulta", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

    // ============================
    // NAMED QUERY (JPQL PREDEFINIDA)
    // ============================
    // Tipo: NamedQuery
    // Uso: consultas reutilizables definidas en la entidad
    // Más ordenadas y buenas prácticas
    // Ejemplo:
    // Cantante.findByNombre
    public List lanzarConsultaQuery(String cpredefinida, String parametro, String valor) {
        List resul = null;
        Sesion();
        try {
            Query query = em.createNamedQuery(cpredefinida); // NamedQuery
            query.setParameter(parametro, valor);           // parámetro dinámico
            resul = query.getResultList();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la consulta", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

    // ============================
    // CONSULTA JPQL CON PARÁMETROS
    // ============================
    // Tipo: JPQL dinámica
    // Uso: búsquedas con filtros introducidos por el usuario
    // Evita SQL Injection
    // Ejemplo:
    // "SELECT a FROM Album a WHERE a.nombre = :nombre"
    public List<Album> lanzarConsultaJPQL(String consulta, String nombre) {
        List<Album> a1 = null;
        Sesion();
        try {
            Query query = em.createQuery(consulta); // JPQL
            query.setParameter("nombre", nombre);   // parámetro nombrado
            a1 = query.getResultList();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la consulta", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return a1;
    }

    // ============================
    // CONSULTA NATIVA (SQL PURO)
    // ============================
    // Tipo: SQL nativo
    // Uso: cuando JPQL no es suficiente
    // Se usan tablas y columnas reales
    // Ejemplo:
    // "SELECT * FROM album WHERE precio > ?"
    public List<Album> lanzarConsultaNativa(String consulta, int precio) {
        List<Album> a1 = null;
        Sesion();
        try {
            Query query = em.createNativeQuery(consulta, Album.class); // SQL
            query.setParameter(1, precio);                             // parámetro posicional
            a1 = query.getResultList();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la consulta", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return a1;
    }

    // ============================
    // CONSULTA NATIVA CON JOIN
    // ============================
    // Tipo: SQL nativo con JOIN
    // Uso: consultas complejas entre varias tablas
    // Ideal para informes
    public List<Album> lanzarConsultaNativaJoin(String consulta, String nombre) {
        List<Album> a = null;
        Sesion();
        try {
            Query query = em.createNativeQuery(consulta, Album.class);
            query.setParameter(1, nombre);
            a = query.getResultList();
        } catch (Exception e) {
            System.err.println(e);
        } finally {
            Cerrarsesion();
        }
        return a;
    }

    // ============================
    // CONSULTA DE AGREGACIÓN (COUNT)
    // ============================
    // Tipo: JPQL de agregación
    // Uso: contar registros
    // Devuelve: UN SOLO VALOR
    // Ejemplo:
    // "SELECT COUNT(a) FROM Album a"
    public long Consulta(String consulta) {
        long resul = 0;
        Sesion();
        try {
            resul = (Long) em.createQuery(consulta).getSingleResult();
        } catch (Exception e) {
            System.err.println(e);
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

    // ============================
    // CONSULTA DE AGREGACIÓN (AVG)
    // ============================
    // Tipo: JPQL de agregación
    // Uso: calcular medias
    // Devuelve: UN SOLO VALOR
    // Ejemplo:
    // "SELECT AVG(a.precio) FROM Album a"
    public double ConsultaMedia(String consulta) {
        double media = 0;
        Sesion();
        try {
            media = (Double) em.createQuery(consulta).getSingleResult();
        } catch (Exception e) {
            System.err.println(e);
        } finally {
            Cerrarsesion();
        }
        return media;
    }
}