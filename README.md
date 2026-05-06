# RAM Page Replacement Algorithms Simulator

## 📝 Opis projektu
Aplikacja symulująca mechanizmy zarządzania pamięcią wirtualną w systemach operacyjnych, skupiająca się na **algorytmach zastępowania stron**. Projekt zrealizowany w ramach kursu Systemy Operacyjne na Politechnice Wrocławskiej.

Symulator pozwala na analizę wydajności różnych strategii zarządzania ramkami pamięci RAM poprzez zliczanie liczby błędów strony (**Page Faults**) dla zadanych ciągów odwołań do stron pamięci.

## ✨ Zaimplementowane algorytmy
Aplikacja oferuje porównanie następujących strategii:
* **FIFO (First-In, First-Out):** Najprostsza strategia zastępująca stronę, która znajduje się w pamięci najdłużej.
* **OPT (Optimal):** Teoretyczny algorytm optymalny, zastępujący stronę, która nie będzie używana przez najdłuższy czas w przyszłości (służy jako matematyczny punkt odniesienia).
* **LRU (Least Recently Used):** Zastępuje stronę, która nie była używana przez najdłuższy czas (oparty na zasadzie lokalności odwołań).
* **SCA (Second Chance Algorithm):** Zmodyfikowana wersja kolejki FIFO. Algorytm przed usunięciem strony sprawdza jej bit odwołania (reference bit). Jeśli strona była niedawno używana, otrzymuje "drugą szansę" – pozostaje w pamięci, a jej bit jest resetowany.
* **RAND (Random):** Losowy wybór strony do zastąpienia.
* 
## 🛠 Technologie i paradygmaty
* **Język:** Java
* **Struktury danych:** Wykorzystanie list (`ArrayList`) oraz kolejek (`Queue`)
* **Paradygmaty:** Programowanie Obiektowe (OOP) – każda strategia zaimplementowana jako osobny moduł, co pozwala na łatwe rozszerzanie symulatora o nowe algorytmy.
