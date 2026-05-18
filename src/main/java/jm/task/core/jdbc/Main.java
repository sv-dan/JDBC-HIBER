package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Main {
    public static void main(String[] args) {
        UserDaoJDBCImpl dao = new UserDaoJDBCImpl();

        log.info("НАЧАЛО РАБОТЫ ПРОГРАММЫ");
        dao.createUsersTable();
        log.info("Таблица пользователей создана (или уже существовала)");
        log.info("ДОБАВЛЕНИЕ ПОЛЬЗОВАТЕЛЕЙ");
        dao.saveUser("Петя", "Бобров", (byte) 52);
        dao.saveUser("Лиза", "Сидорова", (byte) 33);
        dao.saveUser("Женя", "Михайлов", (byte) 41);
        dao.saveUser("Дима", "Пучков", (byte) 30);
        log.info("ВСЕ ПОЛЬЗОВАТЕЛИ В БАЗЕ");
        dao.getAllUsers();
        log.info("ОЧИСТКА ТАБЛИЦЫ");
        dao.cleanUsersTable();
        log.info("Таблица пользователей очищена");
        log.info("УДАЛЕНИЕ ТАБЛИЦЫ");
        dao.dropUsersTable();
        log.info("Таблица пользователей удалена");
        log.info("ПРОГРАММА ЗАВЕРШЕНА");
    }
}