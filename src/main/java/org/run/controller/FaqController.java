package org.run.controller;

import org.run.model.Article;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class FaqController {

    @GetMapping("/api/faq")
    public List<Article> getFaqList(@RequestParam(defaultValue = "ru") String lang) {
        return switch (lang.toLowerCase()) {
            case "en" -> getEnglishArticles();
            case "pl" -> getPolishArticles();
            default -> getRussianArticles();
        };
    }

    private List<Article> getRussianArticles() {
        return List.of(
                new Article(1L, "🚀 Как начать работу?", "Зарегистрируйтесь и следуйте инструкциям в кабинете."),
                new Article(2L, "💳 Способы оплаты?", "Мы принимаем карты и криптоплатежи."),
                new Article(3L, "🔒 Безопасность?", "Ваши данные защищены шифрованием AES-256."),
                new Article(4L, "📱 Мобильное приложение?", "Доступно в App Store и Google Play."),
                new Article(5L, "🌙 Темная тема?", "Включите её в настройках интерфейса."),
                new Article(6L, "💬 Поддержка?", "Напишите нам в чат, мы работаем 24/7."),
                new Article(7L, "🔄 Как оформить возврат?", "Напишите нам в течение 14 дней после покупки."),
                new Article(8L, "👥 Партнерская программа?", "Приглашайте друзей и получайте 10% от их покупок.")
        );
    }

    private List<Article> getEnglishArticles() {
        return List.of(
                new Article(1L, "🚀 How to start?", "Sign up and follow the instructions in your dashboard."),
                new Article(2L, "💳 Payment methods?", "We accept credit cards and crypto."),
                new Article(3L, "🔒 Security?", "Your data is secured with AES-256 encryption."),
                new Article(4L, "📱 Mobile App?", "Available on App Store and Google Play."),
                new Article(5L, "🌙 Dark Theme?", "You can toggle it in the interface settings."),
                new Article(6L, "💬 Support?", "Contact us via chat, we are available 24/7."),
                new Article(7L, "🔄 Refund policy?", "Contact us within 14 days for a full refund."),
                new Article(8L, "👥 Affiliate program?", "Invite friends and earn 10% from their purchases.")
        );
    }

    private List<Article> getPolishArticles() {
        return List.of(
                new Article(1L, "🚀 Jak zacząć?", "Zarejestruj się i postępuj zgodnie z instrukcjami."),
                new Article(2L, "💳 Metody płatności?", "Akceptujemy karty płatnicze i kryptowaluty."),
                new Article(3L, "🔒 Bezpieczeństwo?", "Twoje dane są chronione szyfrowaniem AES-256."),
                new Article(4L, "📱 Aplikacja mobilna?", "Dostępna w App Store i Google Play."),
                new Article(5L, "🌙 Ciemny motyw?", "Możesz go włączyć в ustawieniach interfejsu."),
                new Article(6L, "💬 Wsparcie?", "Skontaktuj się z nami przez czat, pracujemy 24/7."),
                new Article(7L, "🔄 Polityka zwrotów?", "Skontaktuj się z nami w ciągu 14 dni, aby otrzymać zwrot."),
                new Article(8L, "👥 Program partnerski?", "Zaproś znajomych i zarabiaj 10% od ich zakupów.")
        );
    }
}