# Firebase Cloud Firestore: Student Counter Application

**Course Code:** CS02310\
**Assignment:** 04\
**Platform:** Android Studio\
**Language:** Java\
**Database:** Firebase Cloud Firestore\
**Package:** `com.example.firbaseimplementation`

## Objective

Build an Android application that stores student names and sections in
Cloud Firestore, assigns sequential document IDs, preserves the counter
between app launches, and displays all saved students.

## Features

-   Student Name and Section input.
-   Empty-field validation.
-   Saves student records in the Firestore `students` collection.
-   Generates sequential document IDs such as `Student-01`,
    `Student-02`, and so on.
-   Uses a Firestore transaction and the `counters/studentCounter`
    document to keep the counter persistent.
-   Clears the input fields after a successful save.
-   Displays all saved students with their document ID, name, and
    section.
-   Shows a message when the student list is empty and reports Firestore
    errors.

## Firestore data structure

``` text
students
  Student-01
    name: "Ali Ahmed"
    section: "BSSE"
  Student-02
    name: "Ahmed Khan"
    section: "BSCS"

counters
  studentCounter
    count: 4
```

The `Students` collection with a capital S belongs to the earlier Lab 10
implementation. This assignment uses the separate lowercase `students`
collection.

## Technologies

-   Android Studio
-   Java
-   XML layouts
-   Firebase Cloud Firestore
-   Firebase BoM / Firestore Android SDK (as configured in the project)

## Setup instructions

1.  Clone or download this repository.
2.  Open the project in Android Studio.
3.  In Firebase Console, open the Firebase project connected to this app
    and make sure Cloud Firestore is enabled.
4.  Download the project's own `google-services.json` from Firebase
    Console.
5.  Place `google-services.json` inside the app module folder (`app/`).
    This file is intentionally excluded from GitHub and must be supplied
    locally.
6.  Confirm the Google Services plugin and Firebase Firestore dependency
    are configured in the app-level Gradle file.
7.  Sync Gradle, select an emulator or Android device, and run the app.

## Testing evidence

The `screenshots/` folder contains evidence captured during testing: -
`empty_validation.webp`: validation message when both fields are
empty. - `all_students.webp`: all four student records displayed. -
`firestore_counter_3.webp` and `firestore_counter_4.webp`: counter
values before and after the restart test.

## Repository security

`google-services.json` is listed in `.gitignore` and should not be
committed. If it was previously public, review Firebase/Google Cloud API
key restrictions and Firebase security rules. Do not put passwords,
signing keys, or `local.properties` in the repository.

## Student details

-   **Student Name:** Muhammad Rehan
-   **Student ID:** \[Add your student ID\]
-   **Section:** \[Add your section\]

## Repository

https://github.com/mlkrehan2025/Firebase_Firestore-Implementation
