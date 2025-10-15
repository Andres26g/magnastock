/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.magnastock.magnastock;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

    // Instancia única de SessionFactory (patrón Singleton)
    private static final SessionFactory sessionFactory = buildSessionFactory();

    // Método que construye la SessionFactory
    private static SessionFactory buildSessionFactory() {
        try {
            // Configuración de Hibernate
            Configuration configuration = new Configuration();

            // Propiedades de conexión a MySQL
            configuration.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
            configuration.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3307/servlentlogin?useSSL=false&serverTimezone=UTC");
            configuration.setProperty("hibernate.connection.username", "root");
            configuration.setProperty("hibernate.connection.password", "");
            configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
            configuration.setProperty("hibernate.show_sql", "true");
            configuration.setProperty("hibernate.hbm2ddl.auto", "update");

            // Registrar la clase de entidad
            configuration.addAnnotatedClass(Usuario.class);

            // Construcción del ServiceRegistry
            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties())
                    .build();

            // Creación de la SessionFactory
            return configuration.buildSessionFactory(serviceRegistry);

        } catch (Exception ex) {
            System.err.println("Error al crear la SessionFactory: " + ex.getMessage());
            ex.printStackTrace();
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Devuelve la SessionFactory (para abrir sesiones desde o tras clases)
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    // Cierra la SessionFactory cuando la aplicación finaliza
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
            System.out.println("SessionFactory cerrada correctamente.");
        }
    }
}