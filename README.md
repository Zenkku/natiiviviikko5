Viikkotehtävä 5: Sääsovellus (Retrofit + OpenWeather)
Tämä Android-sovellus hakee säädataa OpenWeatherMap API:sta ja näyttää sen käyttäjälle Jetpack Composen avulla.

Koodin toiminta ja tekninen toteutus
1. HTTP-pyynnöt (Retrofit)
Sovellus käyttää Retrofit-kirjastoa verkkoliikenteen hallintaan.

Retrofit abstrahoi HTTP-pyynnöt: määrittelemme rajapinnan (WeatherApi), ja kirjasto luo automaattisesti koodin, joka muodostaa yhteyden palvelimeen.

Tämä poistaa tarpeen käsitellä raakoja HTTP-yhteyksiä tai URL-osoitteiden manuaalista rakentamista.

2. JSON-muunnos (Gson)
Data saapuu API:sta JSON-muodossa.

Gson Converter toimii Retrofitin kanssa ja muuntaa (deserialisoi) saapuvan JSON-tekstin automaattisesti Kotlinin dataluokiksi (WeatherResponse).

Näin sovellus voi käsitellä säätietoja suoraan olioina ilman manuaalista JSON-parsintaa.

3. Asynkronisuus (Coroutines)
Verkkopyynnöt suoritetaan taustalla, jotta käyttöliittymä ei jäädy.

ViewModel käyttää Kotlin Coroutines -kirjastoa (viewModelScope.launch) suorittaakseen API-kutsun IO-säikeessä.

Kutsut ovat suspend-funktioita, jotka keskeyttävät suorituksen odotuksen ajaksi ja jatkavat automaattisesti vastauksen saavuttua.

4. UI-tila (ViewModel & Compose)
Sovellus noudattaa Unidirectional Data Flow -mallia.

ViewModel pitää yllä sovelluksen tilaa (WeatherUiState), joka voi olla: Loading, Success tai Error.

Jetpack Compose tarkkailee tätä tilaa (collectAsState). Kun ViewModel päivittää tilan (esim. säädata saapuu), Compose piirtää käyttöliittymän automaattisesti uudelleen vastaamaan uutta dataa.
