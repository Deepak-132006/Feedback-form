/**
 * Feedback Form - Google Apps Script backend
 *
 * Features:
 *  - Serves an HTML feedback form (doGet)
 *  - Accepts submitted form data (doPost)
 *  - Stores each submission as a new row in a Google Sheet
 *  - Shows a "Thank You" confirmation page after submit
 *
 * SETUP:
 *  1. Create a new Google Sheet. Add header row in Sheet1:
 *       Timestamp | Name | Email | Feedback
 *  2. Extensions > Apps Script, paste this file's code as Code.gs
 *  3. Add index.html and thankyou.html (provided) to the same project.
 *  4. Deploy > New deployment > Web app
 *       - Execute as: Me
 *       - Who has access: Anyone
 *  5. Open the deployed Web App URL to use the form.
 */

// Name of the sheet (tab) where responses are stored
const SHEET_NAME = "Feedback";

/**
 * Handles GET requests - serves the feedback form page.
 */
function doGet(e) {
  return HtmlService.createHtmlOutputFromFile('index')
    .setTitle('Feedback Form')
    .addMetaTag('viewport', 'width=device-width, initial-scale=1');
}

/**
 * Handles POST requests - saves form data to the sheet
 * and returns the thank-you page.
 */
function doPost(e) {
  try {
    // e.parameter holds the submitted form fields (form data)
    const name = e.parameter.name || "";
    const email = e.parameter.email || "";
    const feedback = e.parameter.feedback || "";

    saveFeedback(name, email, feedback);

    return HtmlService.createHtmlOutputFromFile('thankyou')
      .setTitle('Thank You');
  } catch (err) {
    return HtmlService.createHtmlOutput(
      "<h2>Something went wrong</h2><p>" + err.message + "</p>"
    );
  }
}

/**
 * Appends a feedback row to the sheet, creating the sheet
 * and header row if they don't exist yet.
 */
function saveFeedback(name, email, feedback) {
  const ss = SpreadsheetApp.getActiveSpreadsheet();
  let sheet = ss.getSheetByName(SHEET_NAME);

  if (!sheet) {
    sheet = ss.insertSheet(SHEET_NAME);
    sheet.appendRow(["Timestamp", "Name", "Email", "Feedback"]);
  }

  sheet.appendRow([new Date(), name, email, feedback]);
}
