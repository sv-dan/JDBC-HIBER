package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoHibernateImpl;
import jm.task.core.jdbc.service.UserServiceImpl;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Main {
    public static void main(String[] args) {
        UserServiceImpl userService = new UserServiceImpl(new UserDaoHibernateImpl());

        log.info("[STEP 1] Creating table 'users'...");
        userService.createUsersTable();
        log.info("[STEP 1] Table 'users' created successfully.");
        log.info("[STEP 2] Adding users to database...");
        userService.saveUser("Петя", "Бобров", (byte) 52);
        userService.saveUser("Лиза", "Сидорова", (byte) 33);
        userService.saveUser("Женя", "Михайлов", (byte) 41);
        userService.saveUser("Дима", "Пучков", (byte) 30);
        log.info("[STEP 2] All 4 users added successfully.");
        log.info("[STEP 3] Retrieving all users...");
        userService.getAllUsers();
        log.info("[STEP 4] Cleaning table 'users'...");
        userService.cleanUsersTable();
        log.info("[STEP 4] Table 'users' cleaned successfully.");
        log.info("[STEP 5] Dropping table 'users'...");
        userService.dropUsersTable();
        log.info("[STEP 5] Table 'users' dropped successfully.");
    }
}