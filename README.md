# BMI Calculator Android App (Kotlin)
Android application built in Kotlin to calculate BMI and classify health status using OOP and enum-based logic.

## Overview
This project is an **Android mobile application developed in Kotlin** that calculates a user’s **Body Mass Index (BMI)** and determines whether the user is **underweight, normal weight, or overweight**. The application was designed based on a real-world client scenario focused on improving employee health and fitness awareness after the Covid-19 pandemic.

The app follows **Object-Oriented Programming (OOP)** principles in Kotlin and uses **enums** and conditional logic to classify BMI results and present user-friendly feedback.

---

## Client Scenario
**Client:** 123 Start Up  

After resuming physical office work post-pandemic, the client observed weight-related health concerns among staff. The company requested a simple, non-invasive mobile solution to help employees understand their health status and receive appropriate fitness guidance.

**Note:**  
The solution strictly avoids medical procedures such as blood sampling or x-ray scans and relies solely on basic physical parameters.

---

## Application Features
- Input fields for:
  - Weight
  - Height
  - Gender
- A **Calculate BMI** button
- BMI calculation using standard health formulas
- Health classification:
  - Underweight
  - Normal weight
  - Overweight
- Color-coded results:
  - 🔴 Red text for underweight or overweight
  - 🟢 Green text for normal weight
- Clear, user-friendly health messages
- Business logic implemented using **Kotlin OOP concepts**

---

## BMI Classification Logic
The application uses standard BMI ranges:

| BMI Value | Classification |
|---------|----------------|
| Less than 18.5 | Underweight |
| 18.5 – 24.9 | Normal weight |
| 25.0 and above | Overweight |

These ranges are applied consistently using Kotlin enums and conditional control structures.

---

## Technical Design

### Object-Oriented Approach
A Kotlin class is created to represent a person with properties such as:
- Weight
- Height
- Gender
- Age (optional extension)

This class contains a method responsible for calculating BMI.

---

### Enum-Based Classification
A Kotlin `enum class` is used to represent BMI categories:
- UNDERWEIGHT
- NORMAL
- OVERWEIGHT

A `when` expression determines:
- The BMI category
- The message displayed
- The color used in the UI

This ensures clean, readable, and maintainable business logic.

---

## Application Workflow
1. User enters weight, height, and gender.
2. User taps the **Calculate** button.
3. An object of the BMI calculation class is created.
4. BMI is computed using the class method.
5. The result is classified using a Kotlin enum.
6. The result screen displays:
   - Calculated BMI
   - Health status message
   - Appropriate color indicator

---

## User Interface
- Simple and intuitive input screen
- Clear call-to-action button
- Result display screen with visual feedback
- Designed for ease of use and accessibility

---

## Technologies Used
- **Kotlin**
- **Android SDK**
- **Android Studio**
- **XML (UI Layouts)**

---

## Project Structure
