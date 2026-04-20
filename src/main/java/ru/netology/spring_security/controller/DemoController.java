package ru.netology.spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "<h1>Публичная страница</h1>" +
                "<p>Эта страница доступна всем</p>" +
                "<a href='/private'>Приватная страница</a><br>" +
                "<a href='/admin'>Админская страница</a>";
    }

    @GetMapping("/private")
    public String privateEndpoint() {
        return "<h1>Приватная страница</h1>" +
                "<p>Добро пожаловать, пользователь!</p>" +
                "<a href='/logout'>Выйти</a> | " +
                "<a href='/public'>На главную</a>";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "<h1>Админская панель</h1>" +
                "<p>Добро пожаловать, администратор!</p>" +
                "<a href='/logout'>Выйти</a> | " +
                "<a href='/public'>На главную</a>";
    }
}