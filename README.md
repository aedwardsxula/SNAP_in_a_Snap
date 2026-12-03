
# SNAP in a SNAP

## Team Members

**Kylan Smith – Navigator**  
Email: ksmit152@xula.edu  
GitHub: kylansm98

@kylan Task 1 - Build a shopping list, due 11/24/2026

@kylan Task 3 - Show best prices based on a single store and rank three top stores according to total costs* (One store plan), due 11/30/2026

**Andres Santos – Driver**  
Email: asantos1@xula.edu  
GitHub: andresjsantos

@andres Task 8 - Add SNAP budget feature, due 11/24/2026

@andres Task 7 - Build Cart*, due 11/30/2026

**Oluwaseyi Popoola – Former Team Member**  
Email: opopoola@xula.edu  
GitHub: OluwaseyiPopoola

## Goal

The goal of SNAP in a SNAP is to make grocery shopping easier for pregnant mothers who use SNAP benefits. Our app allows users to search for grocery items, add them to their cart, and plan what they need before going shopping. We want to help users save time, stay organized, and make grocery shopping less stressful.

## Getting Started

### Requirements

- Android Studio
- Android SDK 37
- Android Emulator
- Git
- Python 3
- curl
- Kroger Developer account

### Download the Project

1. Open Terminal.
2. Clone the GitHub repository:

   `git clone https://github.com/aedwardsxula/SNAP_in_a_Snap.git`

3. Enter the project folder:

   `cd SNAP_in_a_Snap`

4. Open Android Studio and select Open.
5. Select the SNAP_in_a_Snap folder.
6. Allow Gradle to sync and download the required dependencies.
7. Open Device Manager and create an Android virtual device if needed.

### Kroger API Setup

1. Create a developer account at https://developer.kroger.com/.
2. Register an application with access to the Products and Locations APIs.
3. Create a file named `.env` in the main project folder.
4. Add your own Kroger credentials:

   ```
   KROGER_CLIENT_ID=your_client_id
   KROGER_CLIENT_SECRET=your_client_secret
   ```

5. Save the file. Do not upload this file to GitHub.

### Start the Backend

Open Terminal inside the project folder and run:

```
set -a
source .env
set +a
python3 kroger_server.py
```

Keep this Terminal running while using the app.

### Run the Android App

1. Start the Android emulator.
2. Open another Terminal and run:

   ```
   ~/Library/Android/sdk/platform-tools/adb reverse tcp:8000 tcp:8000
   ```

3. Build the project:

   `./gradlew assembleDebug`

4. Press the green Run button in Android Studio.
5. Select the Android emulator.

## Kroger API

The app uses the Kroger API to retrieve real grocery products and prices. Products are filtered to only show SNAP-eligible groceries with available prices.

The Python backend connects the Android app to Kroger using OAuth 2.0 authentication. The API credentials are stored in a local .env file and are excluded from GitHub.

The current version retrieves grocery prices from Kroger Studemont in Houston, Texas.

## Cart Feature

- Add grocery items to the cart.
- Open the cart using the shopping cart icon.
- Increase or decrease item quantities.
- Remove items from the cart.
- Display item names, prices, and quantities.
- Calculate the total price of the cart.
- Display the number of items next to the cart icon.
- Continue shopping from the cart screen.

## SNAP Budget Feature

- Allow users to enter their available SNAP budget.
- Validate the budget entered by the user.
- Allow users to reset their budget.

## Future Improvements

- Allow users to search for stores using their ZIP code.
- Allow users to select different grocery stores.
- Connect the cart total to the remaining SNAP budget.
- Deploy the backend so the app can run without a local server.

## Project Updates

| Who | Date | What |
|---|---|---|
| Andres | 11/12/2026 | Updated the README and worked on the cart tasks |
| Kylan | 11/14/2026 | Show options to choose from (e.g., bus, car, walk). Add a feature that allows users to enter their information |
| Andres | 11/14/2026 | Recommend default grocery items data used in SNAP in a SNAP |
| Seyi | 11/14/2026 | Build a search bar to allow users to search for grocery items |
| Andres | 11/24/2026 | Add SNAP budget feature |
| Kylan | 11/24/2026 | Add Shopping list feature |
| Kylan | 11/30/2026 | Show best prices based on a single store and rank three top stores according to total costs* (One store plan) |
| Andres | 12/03/2026 | Task 7 - Build Cart* |
| Andres | 12/03/2026 | Added cart screen, quantity buttons, remove items, cart total, cart icon, and Continue Shopping button |
| Andres | 12/03/2026 | Integrated the Kroger API to retrieve real grocery prices and SNAP-eligible products |
| Andres | 12/03/2026 | Created a Python backend to connect the Android app to the Kroger API and protect API credentials |
