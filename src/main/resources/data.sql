INSERT INTO movies (title, description, release_year, genre, director, rating)
SELECT 'Интерстеллар', 'Путешествие сквозь червоточину в поисках нового дома', 2014, 'Sci-Fi', 'Кристофер Нолан', 8.6
WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = 'Интерстеллар');

INSERT INTO movies (title, description, release_year, genre, director, rating)
SELECT 'Побег из Шоушенка', 'Несправедливо осуждённый банкир дружится с контрабандистом', 1994, 'Drama', 'Фрэнк Дарабонт', 9.3
WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = 'Побег из Шоушенка');

INSERT INTO movies (title, description, release_year, genre, director, rating)
SELECT 'Тёмный рыцарь', 'Бэтмен против Джокера в борьбе за Готэм', 2008, 'Action', 'Кристофер Нолан', 9.0
WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = 'Тёмный рыцарь');

INSERT INTO movies (title, description, release_year, genre, director, rating)
SELECT 'Начало', 'Вор, который крадёт корпоративные секреты через сны', 2010, 'Sci-Fi', 'Кристофер Нолан', 8.8
WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = 'Начало');

INSERT INTO movies (title, description, release_year, genre, director, rating)
SELECT 'Список Шиндлера', 'Немецкий бизнесмен спасает евреев во время Холокоста', 1993, 'Drama', 'Стивен Спилберг', 8.9
WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = 'Список Шиндлера');

INSERT INTO movies (title, description, release_year, genre, director, rating)
SELECT 'Криминальное чтиво', 'Переплетение историй преступного мира Лос-Анджелеса', 1994, 'Crime', 'Квентин Тарантино', 8.9
WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = 'Криминальное чтиво');

INSERT INTO movies (title, description, release_year, genre, director, rating)
SELECT 'Форрест Гамп', 'Жизнь простого человека, который оказался свидетелем великих событий', 1994, 'Drama', 'Роберт Земекис', 8.8
WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = 'Форрест Гамп');
