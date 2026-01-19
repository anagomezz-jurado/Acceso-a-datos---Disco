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
    // Consultas generales
    // ============================
    public List lanzarConsulta(String consulta) {
        List resul = null;
        Sesion();
        try {
            Query query = em.createQuery(consulta);
            resul = query.getResultList();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la consulta", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

    public List lanzarConsultaQuery(String cpredefinida, String parametro, String valor) {
        List resul = null;
        Sesion();
        try {
            Query query = em.createNamedQuery(cpredefinida);
            query.setParameter(parametro, valor);
            resul = query.getResultList();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la consulta", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return resul;
    }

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

    public List<Album> lanzarConsultaNativa(String consulta, int precio) {

        List<Album> a1 = null;

        //Inicio la sesion con HibernateUtil. No va en try-catch porque HibernateUtil ya lanza excepcion si hay fallo.
        Sesion();

        //Capturamos toda excepcion que pueda ocurrir al lanzar una consulta
        try {

            Query query = em.createNativeQuery(consulta, Album.class); // Empleado es una entidad
            query.setParameter(1, precio);
            a1 = query.getResultList();

        } catch (Exception e) {
            String errQuery = "Ha ocurrido un error inesperado lanzando la consulta";
            System.err.println(errQuery);
            JOptionPane.showMessageDialog(null, errQuery, "ERROR", 0);
        } finally {
            //Cerramos la sesion
            Cerrarsesion();
        }
        return a1;
    }

    public List<Album> lanzarConsultaJPQL(String consulta, String nombre) {

        List<Album> a1 = null;

        //Inicio la sesion con HibernateUtil. No va en try-catch porque HibernateUtil ya lanza excepcion si hay fallo.
        Sesion();

        //Capturamos toda excepcion que pueda ocurrir al lanzar una consulta
        try {

            Query query = em.createQuery(consulta); // Empleado es una entidad
            query.setParameter("nombre", nombre);
            a1 = query.getResultList();

        } catch (Exception e) {
            String errQuery = "Ha ocurrido un error inesperado lanzando la consulta";
            System.err.println(errQuery);
            JOptionPane.showMessageDialog(null, errQuery, "ERROR", 0);
        } finally {
            //Cerramos la sesion
            Cerrarsesion();
        }
        return a1;
    }

    public long Consulta(String consulta) {
        long resul = 12345678910L;

        //Inicio la sesion con HibernateUtil. No va en try-catch porque HibernateUtil ya lanza excepcion si hay fallo.
        Sesion();

        //Capturamos toda excepcion que pueda ocurrir al lanzar una consulta
        try {
            resul = (Long) em.createQuery(consulta).getSingleResult();
        } catch (Exception e) {
            System.err.println(e);
        } finally {
            //Cerramos la sesion
            Cerrarsesion();
        }
        return resul;
    }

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
