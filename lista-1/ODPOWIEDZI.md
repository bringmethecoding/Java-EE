# Odpowiedzi

**A - nie kompiluje się.** Lokalna zmienna `limit` nie jest finalna

**B - nie kompiluje się.** Lokalna zmienna `count` jest modyfikowana w środku lambdy

**C - kompiluje się.** `count` nie jest zmienną lokalną, więc lambda może ją zmieniać