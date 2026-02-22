Feature: OrangeHRM LoginPage
Background:
Given Admin is on LoginPage

Scenario: LoginWithValidCredentiel

When Admin enter correct username "Admin" and correct password "admin123"
Then Admin is directed to home page that containes MSG "Dashboard"

Scenario: LoginWithInvalidCredentiel

When Admin enter incorrect username "mariem" and incorrect password "testauto"
Then Admin is still on login page that contains message "Invalid credentials"


