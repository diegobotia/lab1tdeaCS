/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.udea.logica;

import com.udea.hb.Empresa;
import com.udea.hb.NewHibernateUtil;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;

/**
 *
 * @author Diego
 */
public class consulta_empresa {

    public List<Empresa> getEmpresa() {

        List<Empresa> empre = null;
        Session session = null;

        try {
            session = NewHibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();

            Query q = session.createQuery("from Empresa");
            empre = q.list();

            session.getTransaction().commit();

        } catch (Exception e) {
            if (session != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

        return empre;
    }


    public List<Empresa> buscarEmpresa(String criterio, String valor) {

        List<Empresa> empre = null;
        Session session = null;

        try {
            session = NewHibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();

            Query q = null;

            if (criterio.equals("rut")) {
                q = session.createQuery("from Empresa where rut = :valor");
                q.setParameter("valor", valor);
            } else if (criterio.equals("nombre")) {
                q = session.createQuery("from Empresa where nombre like :valor");
                q.setParameter("valor", "%" + valor + "%");
            }

            empre = q.list();

            session.getTransaction().commit();

        } catch (Exception e) {
            if (session != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

        return empre;
    }
}
