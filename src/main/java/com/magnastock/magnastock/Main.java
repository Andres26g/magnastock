/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.magnastock.magnastock;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.mapping.List;

/**
 *
 * @author andre
 */
public class Main {

    public static void main(String[] args) {

        // Obtener la SessionFactory desde HibernateUtil
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Transaction transaction = null;

        // Bloque try-with-resources para manejar la sesión automáticamente
        try (Session session = sessionFactory.openSession()) {

            // Iniciar transacción
            transaction = session.beginTransaction();

            // Crear un nuevo usuario
            Usuario usuario = new Usuario("juan", "2468");

            // Guardar el usuario en la base de datos
            session.save(usuario);

            // Confirmar transacción
            transaction.commit();

            System.out.println("Usuario guardado exitosamente");

        } catch (Exception e) {
            // Revertir cambios si ocurre un error
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            // Cerrar la SessionFactory al finalizar
            HibernateUtil.shutdown();
        }
    }
}