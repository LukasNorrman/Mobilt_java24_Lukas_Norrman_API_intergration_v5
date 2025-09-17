# API Integration v5

## Beskrivning

I detta projekt har jag skapat en väderapp där man som användare kan logga in och söka efter det aktuella vädret i olika städer.

### Funktioner

- Logga in

- Spara din profilinformation

- Utforska menyn

- Söka efter aktuellt väder i olika städer

- Logga ut


### Hur jag kopplade till API:et
För att få väderinformation använder jag OpenWeatherMap API.

1. När användaren trycker på knappen, skickar appen en förfrågan med namnet på staden.

2. Jag använder några bibliotek som heter Retrofit och Moshi. De gör det superenkelt att skicka förfrågningar och att ta emot data tillbaka. Jag behövde inte skriva en massa krånglig kod för det.

3. För att appen inte ska bli långsam har jag sett till att nätverksanropen körs i bakgrunden. Det hanterar jag med något som kallas Kotlin Coroutines.

Om något går fel, till exempel om användaren skriver in en stad som inte finns, visas ett litet felmeddelande.

### Endpoint

####  Den primära endpoint som används är https://api.openweathermap.org/data/2.5/weather.

#### Request-parametrar: För att göra en förfrågan skickas följande parametrar med i URL:en:

- q: Stadsnamnet som användaren matar in.

- appid: Min unika API-nyckel för OpenWeatherMap.

- units=metric: För att få temperaturen i Celsius.


## Hur man kör programmet


- Klona detta repo: [https://github.com/LukasNorrman/Mobilt_java24_Lukas_Norrman_API_intergration_v5.git]

- Öppna projektet i Android Studio.

- Kotlin API-level 36

- Bygg och kör

  

## Projektets Funktioner

Start/ Inloggninssidan, Använd: user och password för att logga in

<img width="361"  alt="image" src="https://github.com/user-attachments/assets/daf16c73-8a78-4ebc-bb0b-3c75a5037f14" />

Menyn

<img width="361" alt="image" src="https://github.com/user-attachments/assets/1bb5e532-3d14-4667-9316-0a235976f659" />

Profilinformation

<img width="361" alt="image" src="https://github.com/user-attachments/assets/ea05132a-9b44-43fd-a145-82f30e85cb3b" />

Vädersökning

<img width="361" alt="image" src="https://github.com/user-attachments/assets/c4f895f8-c606-4000-86b8-7916e9629ce5" />

## Teknisk info

- Utvecklingsmiljö: Android Studio

- Språk: Kotlin

- Bibliotek: Retrofit, Moshi, Coroutines.

- Design: Jag har anpassat designen så att appen funkar både när du håller telefonen stående och liggande.

- Lagring: SharedPreferences används för att spara enklare användardata.


