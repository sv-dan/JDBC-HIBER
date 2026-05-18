package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import lombok.extern.slf4j.Slf4j;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class UserDaoHibernateImpl implements UserDao {
    public UserDaoHibernateImpl() {

    }

    @Override
    public void createUsersTable() {
        try (Session session = Util.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.createNativeQuery(SQLqueries.CREATE_TABLE).executeUpdate();
            session.getTransaction().commit();
            log.info("Таблица успешно создана");
        } catch (CustomException e) {
            log.error("Ошибка создания таблицы: {}", e.getMessage());
            throw new CustomException(e.getMessage());
        }
    }

    @Override
    public void dropUsersTable() {
        try (Session session = Util.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.createSQLQuery(SQLqueries.DROP_TABLE).executeUpdate();
            session.getTransaction().commit();
            log.info("Таблица успешно удалена");
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        try (Session session = Util.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            User user = new User(name, lastName, age);
            session.save(user);
            tx.commit();
            log.info("User с именем {} добавлен в базу данных с id {}", name, user.getId());
        } catch (CustomException e) {
            log.error("Ошибка при сохранении пользователя: {}", e.getMessage());
            throw new CustomException(e.getMessage());
        }
    }

    @Override
    public void removeUserById(long id) {
        try (Session session = Util.getSessionFactory().openSession()) {
            session.beginTransaction();
            User user = session.get(User.class, id);
            if (user == null) {
                throw new CustomException("Пользователь с id " + id + " не найден");
            }
            session.delete(user);
            session.getTransaction().commit();
            log.info("Пользователь с id {} был успешно удален", id);
        } catch (CustomException exception) {
            throw new CustomException(exception.getMessage());
        }

    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (Session session = Util.getSessionFactory().openSession()) {
            users = session.createQuery("FROM User", User.class).getResultList();
            for (User user : users) {
                log.info("Пользователь: {}", user);
            }
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        }
        return users;
    }

    @Override
    public void cleanUsersTable() {
        try (Session session = Util.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.createSQLQuery("TRUNCATE TABLE users RESTART IDENTITY").executeUpdate();
            session.getTransaction().commit();
            log.info("Таблица успешно очищена");
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        }
    }
}