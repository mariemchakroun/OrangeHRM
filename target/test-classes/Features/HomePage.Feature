Feature: HomePAge OrangeHRM
Scenario: Acceder aux page de chaque menu du Homepage
Given  utilisateur est connecté avec le bon username "Admin" et le bon password "admin123"
When utilisateur clique sur chaque "<menu>"
Then la page menu est affichée "<menu>"

Examples:
|menu|
|Admin|
|PIM|
|Leave|
|Time|
|Recruitment|
|My Info|
|Performance|
|Dashboard|
|Directory|
|Maintenance|
|Claim|
|Buzz|