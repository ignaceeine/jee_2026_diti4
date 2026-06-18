package sn.diti4_2026_jee.dao;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

// import javax.persistence.EntityManager;
// import sn.diti4_2026_jee.entity.JPAUtil;

import sn.diti4_2026_jee.entity.Personne;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PersonneRepository {

    @PersistenceContext
    private EntityManager db;

    public PersonneRepository() {
        // db = JPAUtil.getEntityManagerFactory().createEntityManager();
    }

    public List<Personne> getAll()  {
        return db.createQuery("SELECT p FROM Personne p", Personne.class).getResultList();

        /*
        List<Personne> list = new ArrayList<>();
        db.getTransaction().begin();
        List<Personne> resultat = db.createQuery("FROM Personne",Personne.class).getResultList();
        db.getTransaction().commit();
        for (Personne p : resultat) {
            Personne personne = new Personne();
            personne.setId(p.getId());
            personne.setAge(p.getAge());
            personne.setNom(p.getNom());
            personne.setPrenom(p.getPrenom());
            list.add(personne);
        }
        return list;
        */
    }

    public void add(Personne personne)  {
        db.persist(personne);

        /*
        db.getTransaction().begin();
        db.persist(personne);
        db.getTransaction().commit();
        */
    }

    public void update(Personne personne)  {
        db.merge(personne);

        /*
        db.getTransaction().begin();
        Personne personneORM = getById(personne.getId());
        personneORM.setNom(personne.getNom());
        personneORM.setPrenom(personne.getPrenom());
        personneORM.setAge(personne.getAge());
        db.getTransaction().commit();
        */
    }

    public void delete(int id)  {
        Personne personne = this.getById(id);
        if (personne != null) {
            db.remove(personne);
        }

        /*
        db.getTransaction().begin();
        Personne personne = this.getById(id);
        db.remove(personne);
        db.getTransaction().commit();
        */
    }

    public Personne getById(int id) {
        return db.find(Personne.class, id);
    }

    public List<Personne> getSearch(String data) {
        return db.createQuery("SELECT p FROM Personne p where p.nom LIKE :data", Personne.class)
                .setParameter("data", "%" + data + "%")
                .getResultList();

        /*
        List<Personne> list = new ArrayList<>();
        db.getTransaction().begin();
        List<Personne> resultat = db.createQuery("FROM Personne p where p.nom LIKE '%"+data+"%'",Personne.class).getResultList();
        db.getTransaction().commit();
        for (Personne p : resultat) {
            Personne personne = new Personne();
            personne.setId(p.getId());
            personne.setAge(p.getAge());
            personne.setNom(p.getNom());
            personne.setPrenom(p.getPrenom());
            list.add(personne);
        }
        return list;
        */
    }
}