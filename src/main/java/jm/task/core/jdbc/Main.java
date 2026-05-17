package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Main {
    public static void main(String[] args) {
        UserDaoJDBCImpl dao = new UserDaoJDBCImpl();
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
