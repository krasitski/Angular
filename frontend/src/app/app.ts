import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Article } from './model/article';
import { FaqService } from './services/faq';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class AppComponent implements OnInit {
  articles = signal<Article[]>([]);

  currentLang = signal('ru');

  constructor(private faqService: FaqService) {}

  ngOnInit(): void {
    const savedLang = localStorage.getItem('userLang') || 'ru';
    this.currentLang.set(savedLang);
    this.loadData();
  }

  loadData() {
    this.faqService.getArticles(this.currentLang()).subscribe({
      next: (data) => {
        this.articles.set(data);
      },
      error: (err) => console.error('Ошибка загрузки:', err)
    });
  }

  changeLang(lang: string) {
    this.currentLang.set(lang);
    localStorage.setItem('userLang', lang);
    this.loadData();
  }

  toggleAnswer(article: Article): void {
    article.isExpanded = !article.isExpanded;
    this.articles.update(items => [...items]);
  }
}
