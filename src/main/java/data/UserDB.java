package data;

import jakarta.persistence.*;
import org.example.User;

public class UserDB {

    public static int insert(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        try {
            trans.begin();
            em.persist(user);
            trans.commit();
            return 1;

        } catch (Exception e) {
            e.printStackTrace();

            if (trans.isActive()) {
                trans.rollback();
            }

            return 0;

        } finally {
            em.close();
        }
    }

    public static int update(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        try {
            trans.begin();

            User existingUser = em.createQuery(
                            "SELECT u FROM User u WHERE u.email = :email",
                            User.class)
                    .setParameter("email", user.getEmail())
                    .getSingleResult();

            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());

            em.merge(existingUser);
            trans.commit();

            return 1;

        } catch (Exception e) {
            e.printStackTrace();

            if (trans.isActive()) {
                trans.rollback();
            }

            return 0;

        } finally {
            em.close();
        }
    }

    public static int delete(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        try {
            trans.begin();

            User existingUser = em.createQuery(
                            "SELECT u FROM User u WHERE u.email = :email",
                            User.class)
                    .setParameter("email", user.getEmail())
                    .getSingleResult();

            em.remove(existingUser);
            trans.commit();

            return 1;

        } catch (Exception e) {
            e.printStackTrace();

            if (trans.isActive()) {
                trans.rollback();
            }

            return 0;

        } finally {
            em.close();
        }
    }

    public static User selectUser(String email) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();

        try {
            String query = "SELECT u FROM User u WHERE u.email = :email";

            TypedQuery<User> q = em.createQuery(query, User.class);
            q.setParameter("email", email);

            return q.getSingleResult();

        } catch (NoResultException e) {
            return null;

        } catch (PersistenceException e) {
            throw new IllegalStateException(e);

        } finally {
            em.close();
        }
    }

    public static boolean emailExists(String email) {
        return selectUser(email) != null;
    }
}
