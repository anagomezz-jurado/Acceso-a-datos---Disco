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
        if (em != null && em.isOpen()) em.close();
        if (emf != null && emf.isOpen()) emf.close();
    }

    // ============================
    // Insertar
    // ============================
    public boolean InsertarCantante(Cantante c1) {
        boolean ok = false;
        Sesion();
        try {
            em.getTransaction().begin();
            em.persist(c1);
            em.getTransaction().commit();
            ok = true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(null, "CLAVE DUPLICADA", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return ok;
    }

    public boolean InsertarAlbum(Album a1) {
        boolean ok = false;
        Sesion();
        try {
            em.getTransaction().begin();
            em.persist(a1);
            em.getTransaction().commit();
            ok = true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(null, "CLAVE DUPLICADA", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return ok;
    }

    // ============================
    // Actualizar
    // ============================
    public boolean Actualizar(Album a1) {
        boolean ok = false;
        Sesion();
        try {
            em.getTransaction().begin();
            em.merge(a1);
            em.getTransaction().commit();
            ok = true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(null, "ERROR al actualizar el álbum.", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return ok;
    }

    // ============================
    // Eliminar
    // ============================
    public boolean Eliminar(Integer numero) {
        boolean ok = false;
        Sesion();
        try {
            Album a = em.find(Album.class, numero);
            if (a != null) {
                em.getTransaction().begin();
                em.remove(a);
                em.getTransaction().commit();
                ok = true;
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(null, "ERROR. No se ha eliminado.");
        } finally {
            Cerrarsesion();
        }
        return ok;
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
        List result = new ArrayList<>();
        Sesion();
        try {
            Query query = em.createQuery(consulta);
            result = query.getResultList();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la consulta", "ERROR", 0);
        } finally {
            Cerrarsesion();
        }
        return result;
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

    public long Consulta(String consulta) {
        long resul = 12345678910L;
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



