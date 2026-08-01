# Feedback Form (Google Apps Script)

A simple project-level app to learn `doPost()` and handling form data.
Submissions are stored as rows in a Google Sheet, and the user sees a
thank-you page after submitting.

## Features
- Feedback form (Name, Email, Feedback)
- `doPost()` receives and processes submitted form data
- Each submission is appended as a new row in a Google Sheet
- Thank-you confirmation page shown after successful submit

## Files
- `src/Code.gs` — server-side script: `doGet()`, `doPost()`, sheet-writing logic
- `src/index.html` — the feedback form
- `src/thankyou.html` — confirmation page shown after submit

## Setup (5 minutes)
1. Go to [sheets.google.com](https://sheets.google.com) and create a new blank spreadsheet.
   (You don't need to add headers manually — the script creates a
   "Feedback" sheet with headers automatically on first submit.)
2. In the sheet, go to **Extensions > Apps Script**.
3. Delete the default `Code.gs` content and paste in this project's `Code.gs`.
4. Click the `+` next to Files, choose **HTML**, name it `index`, paste `index.html` content.
5. Repeat for `thankyou` using `thankyou.html` content.
6. Click **Deploy > New deployment**.
   - Select type: **Web app**
   - Execute as: **Me**
   - Who has access: **Anyone**
7. Click **Deploy**, authorize the permissions when prompted.
8. Open the given Web App URL — that's your live feedback form.

## How it works
- Opening the Web App URL triggers `doGet()`, which serves `index.html`.
- Submitting the form sends a POST request, triggering `doPost(e)`.
- `e.parameter` contains the submitted form fields (`name`, `email`, `feedback`).
- `saveFeedback()` appends a new row to the "Feedback" sheet with a timestamp.
- The user is shown `thankyou.html` as the response.

## Notes
- Data is stored in a Google Sheet (Apps Script's native spreadsheet
  format). You can open the sheet anytime, or download it as `.xlsx`
  via **File > Download > Microsoft Excel (.xlsx)** if you specifically
  need an Excel file.
