package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoHibernateImpl;
import jm.task.core.jdbc.service.UserServiceImpl;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Main {
    public static void main(String[] args) {

        UserServiceImpl dao = new UserServiceImpl(new UserDaoHibernateImpl());
        dao.createUsersTable();
        log.info("");
        dao.saveUser("Петя", "Бобров", (byte) 52);
        dao.saveUser("Лиза", "Сидорова", (byte) 33);
        dao.saveUser("Женя", "Михайлов", (byte) 41);
        dao.saveUser("Дима", "Пучков", (byte) 30);
        log.info("");
        dao.getAllUsers();
        log.info("");
        dao.cleanUsersTable();
        log.info("");
        dao.dropUsersTable();
    }
}
