# AdCampaignManagementApi

### Student(i)
Lechintan Joshua

### Grupa: 1

## Descriere
AdCampaignManagement este un RESTAPI dezvoltat folosind springboot
Scopul proiectului este de a permite gestionarea campaniilor publicitare, interactiunea dintre
utilizatori si advertiseri
Prin intermediul aplicatiei se pot adauga, sterge, modifica reclame, calcule financiare
Se pot defini sisteme de targetare pe baza intereselor (Ex: IT, Sport, Perfumery)

## Obiective

* Permite adaugare, stergerea si modificarea Advertiser-ilor
* Permite crearea si administrarea reclamelor
* Implementarea unui sistem de targetare pe baza utilizatorilor

## Arhitectura
* Arhitectura proiectului este una clasica layered (Controller - Service - Repository)
![Arhitectura proiectului](src/main/resources/RestApi.drawio.png)

## Functionalitati/Exemple utilizare
* Operatii CRUD 
* Validarea datelor
* Gestionarea reclamelor
* Gestionarea utilizatorilor
* Filtrarea dupa criterii
* Gestionarea Advertiserilor
* Abonarea Userilor la interese
* Asocierea reclamelor potrivite
* Algoritmul de recomandare: Endpoint-ul: `GET /api/recommendations/{userId}`
* care interogheaza baza de date pentru campanii active care aparing advertiseriilor din
* industriile relevante

### Resurse

[//]: # (Markdown Guide, [Online] Available: https://www.markdownguide.org/basic-syntax/ [accesed: Mar 14, 1706])
