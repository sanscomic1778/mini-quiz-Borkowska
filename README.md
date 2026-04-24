# Mini Quiz – Oliwia Borkowska

## Opis projektu

Aplikacja polega na wykonaniu 5-pytaniowego quizu wielokrotnego wyboru, napisana w języku Java, wykonana w programie Android Studio.

Po uruchomieniu aplikacji użytkownik widzi ekran główny z tytułem, aktualnym wynikiem oraz przyciskami umożliwiającymi rozpoczęcie lub zresetowanie quizu.  
Po rozpoczęciu quizu losowanych jest 5 pytań z wcześniej przygotowanej bazy. Każde pytanie posiada trzy możliwe odpowiedzi, z których tylko jedna jest poprawna.

Po udzieleniu odpowiedzi:
- aplikacja sprawdza poprawność wyboru,
- aktualizuje wynik,
- przechodzi do kolejnego pytania.

Po zakończeniu wszystkich pytań wyświetlany jest komunikat (AlertDialog) z wynikiem końcowym. Następnie użytkownik wraca do ekranu głównego, gdzie wynik zostaje zapisany i wyświetlony.

Aplikacja zabezpiecza się przed ponownym rozpoczęciem quizu bez wcześniejszego resetu wyniku. W takim przypadku wyświetlany jest odpowiedni komunikat.

## Funkcjonalność

- rozpoczęcie quizu
- losowanie 5 pytań z listy
- wybór jednej z trzech odpowiedzi (A, B, C)
- automatyczne naliczanie punktów
- wyświetlenie wyniku końcowego w oknie dialogowym
- przekazanie wyniku do ekranu głównego
- blokada ponownego uruchomienia quizu bez resetu
- resetowanie wyniku

## Instrukcja uruchomienia

1. Sklonuj repozytorium
2. Otwórz projekt w Android Studio.
3. Uruchom emulator lub podłącz urządzenie mobilne.
4. Kliknij przycisk „Run”, aby uruchomić aplikację.

## Zrzuty ekranu

### 1. Ekran startowy aplikacji
Widok po uruchomieniu aplikacji – tytuł, wynik równy 0 oraz przyciski sterujące.

![Ekran startowy](/screenshots/1.png)

### 2. Pierwsze pytanie quizu
Widok po kliknięciu przycisku „ROZPOCZNIJ QUIZ”.

![Pierwsze pytanie](/screenshots/2.png)

### 3. Drugie pytanie i aktualizacja wyniku
Przykład działania aplikacji po udzieleniu poprawnej odpowiedzi – wynik się aktualizuje.

![Drugie pytanie](/screenshots/3.png)

### 4. Wynik końcowy
Okno dialogowe wyświetlane po zakończeniu quizu, zawierające końcowy wynik.

![Wynik końcowy](/screenshots/4.png)

### 5. Powrót do ekranu głównego
Po kliknięciu „OK” wynik zostaje przekazany i wyświetlony na ekranie głównym.

![Powrót](/screenshots/5.png)

### 6. Próba ponownego uruchomienia quizu bez resetu
Wyświetlany jest komunikat informujący o konieczności resetu.

![Blokada](/screenshots/6.png)

### 7. Reset quizu
Widok po zresetowaniu wyniku – aplikacja wraca do stanu początkowego.

![Reset](/screenshots/7.png)

## Autor
Oliwia Borkowska
