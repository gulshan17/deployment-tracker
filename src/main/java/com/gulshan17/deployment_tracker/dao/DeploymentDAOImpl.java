package com.gulshan17.deployment_tracker.dao;

import com.gulshan17.deployment_tracker.entity.Deployment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DeploymentDAOImpl implements DeploymentDAO {

    private final EntityManager entityManager;

    @Autowired
    public DeploymentDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Deployment> findAll() {

        TypedQuery<Deployment> query =
                entityManager.createQuery(
                        "FROM Deployment",
                        Deployment.class
                );

        return query.getResultList();
    }

    @Override
    public Deployment findById(String id) {

        return entityManager.find(
                Deployment.class,
                id
        );
    }

    @Override
    public List<Deployment> findByService(String service) {

        TypedQuery<Deployment> query =
                entityManager.createQuery(
                        "FROM Deployment d WHERE UPPER(d.service) = UPPER(:service)",
                        Deployment.class
                );

        query.setParameter("service", service);

        return query.getResultList();
    }

    @Override
    public List<Deployment> findByStatus(String status) {

        TypedQuery<Deployment> query =
                entityManager.createQuery(
                        "FROM Deployment d WHERE UPPER(d.status) = UPPER(:status)",
                        Deployment.class
                );

        query.setParameter("status", status);

        return query.getResultList();
    }

    @Override
    public List<Deployment> findByServiceAndStatus(
            String service,
            String status
    ) {

        TypedQuery<Deployment> query =
                entityManager.createQuery(
                        """
                        FROM Deployment d
                        WHERE UPPER(d.service) = UPPER(:service)
                        AND UPPER(d.status) = UPPER(:status)
                        """,
                        Deployment.class
                );

        query.setParameter("service", service);
        query.setParameter("status", status);

        return query.getResultList();
    }
}