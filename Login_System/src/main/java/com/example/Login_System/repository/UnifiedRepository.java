package com.example.Login_System.repository;

import com.example.Login_System.entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Transactional
public class UnifiedRepository {

    @PersistenceContext
    private EntityManager em;

    // ----------- USER -----------
    public Optional<User> findUserByEmail(String email) {
        return em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    public boolean existsUserByEmail(String email) {
        Long count = em.createQuery("SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
        return count > 0;
    }

    public void saveUser(User user) {
        if (user.getId() == null) em.persist(user);
        else em.merge(user);
    }

    // ----------- STUDENT -----------
    public Optional<StudentAuth> findStudentByEmail(String email) {
        return em.createQuery("SELECT s FROM StudentAuth s WHERE s.email = :email", StudentAuth.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    public boolean existsStudentByEmail(String email) {
        Long count = em.createQuery("SELECT COUNT(s) FROM StudentAuth s WHERE s.email = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
        return count > 0;
    }

    public void saveStudent(StudentAuth student) {
        if (student.getId() == null) em.persist(student);
        else em.merge(student);
    }

    // ----------- ADMIN MASTER -----------
    public Optional<AdminMaster> findAdminMasterByEmail(String email) {
        return em.createQuery("SELECT a FROM AdminMaster a WHERE a.email = :email", AdminMaster.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    // ----------- FACULTY MASTER -----------
    public Optional<FacultyMaster> findFacultyMasterByEmail(String email) {
        return em.createQuery("SELECT f FROM FacultyMaster f WHERE f.email = :email", FacultyMaster.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    // ----------- PASSWORD RESET TOKEN -----------
    public Optional<PasswordResetToken> findPasswordResetToken(String token) {
        return em.createQuery("SELECT t FROM PasswordResetToken t WHERE t.token = :token", PasswordResetToken.class)
                .setParameter("token", token)
                .getResultStream()
                .findFirst();
    }

    public void savePasswordResetToken(PasswordResetToken token) {
        if (token.getId() == null) em.persist(token);
        else em.merge(token);
    }
}
