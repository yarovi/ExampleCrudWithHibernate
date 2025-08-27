package org.yasmani.io.dao;

import com.sun.tools.javac.util.List;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.yasmani.io.entity.Producto;

public class ProductoDAO {

    private EntityManagerFactory entityManagerFactory =
            Persistence.createEntityManagerFactory("crudPU");

    public void crear(Producto producto) {
        jakarta.persistence.EntityManager entityManager = entityManagerFactory.createEntityManager();
        jakarta.persistence.EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.persist(producto);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            entityManager.close();
        }
    }

    public Producto leer(Long id) {
        jakarta.persistence.EntityManager entityManager = entityManagerFactory.createEntityManager();
        Producto producto = null;
        try {
            producto = entityManager.find(Producto.class, id);
            return producto;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            entityManager.close();
        }
        return null;
    }

    public List<Producto> listar()
    {
        jakarta.persistence.EntityManager entityManager = entityManagerFactory.createEntityManager();
        List<Producto> productos = null;
        try {
            productos = (List<Producto>) entityManager.createQuery("FROM Producto").getResultList();
            return productos;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            entityManager.close();
        }
        return null;
    }

    public void actualizar(Producto producto) {
        jakarta.persistence.EntityManager entityManager = entityManagerFactory.createEntityManager();
        jakarta.persistence.EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.merge(producto);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            entityManager.close();
        }
    }

    public void eliminar(Long id) {
        jakarta.persistence.EntityManager entityManager = entityManagerFactory.createEntityManager();
        jakarta.persistence.EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            Producto producto = entityManager.find(Producto.class, id);
            if (producto != null) {
                entityManager.remove(producto);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            entityManager.close();
        }
    }



}
