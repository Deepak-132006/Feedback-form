package com.feedback;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * FeedbackServlet
 * ----------------
 * Handles the POST request from index.html (form action="submitFeedback").
 * Reads the submitted form fields, appends them as a new row to an Excel
 * (.xlsx) file using Apache POI, and redirects the user to thankyou.html.
 *
 * This is the core "doPost() + form data" learning example.
 */
public class FeedbackServlet extends HttpServlet {

    // Name of the Excel file where feedback is stored.
    private static final String FILE_NAME = "feedback_data.xlsx";
    private static final String SHEET_NAME = "Feedback";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Read form data sent by the browser (name attributes from index.html)
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String rating = request.getParameter("rating");
        String feedback = request.getParameter("feedback");
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        // 2. Figure out where to store the Excel file.
        //    We store it in the webapp's WEB-INF folder so it persists
        //    on the server between requests (WEB-INF is not directly
        //    browsable, which also keeps the data private).
        String filePath = getServletContext().getRealPath("/WEB-INF") + File.separator + FILE_NAME;
        File excelFile = new File(filePath);

        Workbook workbook;
        Sheet sheet;

        // 3. Load the existing workbook if it exists, otherwise create a new one.
        if (excelFile.exists()) {
            try (FileInputStream fis = new FileInputStream(excelFile)) {
                workbook = new XSSFWorkbook(fis);
            }
            sheet = workbook.getSheet(SHEET_NAME);
            if (sheet == null) {
                sheet = workbook.createSheet(SHEET_NAME);
            }
        } else {
            workbook = new XSSFWorkbook();
            sheet = workbook.createSheet(SHEET_NAME);
            // Create header row for a brand-new file
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Timestamp");
            header.createCell(1).setCellValue("Name");
            header.createCell(2).setCellValue("Email");
            header.createCell(3).setCellValue("Rating");
            header.createCell(4).setCellValue("Feedback");
        }

        // 4. Append a new row with the submitted data.
        int newRowNum = sheet.getLastRowNum() + 1;
        Row row = sheet.createRow(newRowNum);
        row.createCell(0).setCellValue(timestamp);
        row.createCell(1).setCellValue(name);
        row.createCell(2).setCellValue(email);
        row.createCell(3).setCellValue(rating);
        row.createCell(4).setCellValue(feedback);

        // 5. Auto-size columns for readability (optional, purely cosmetic).
        for (int i = 0; i <= 4; i++) {
            sheet.autoSizeColumn(i);
        }

        // 6. Save (write) the workbook back to disk.
        try (FileOutputStream fos = new FileOutputStream(excelFile)) {
            workbook.write(fos);
        }
        workbook.close();

        // 7. Redirect the browser to the thank-you page.
        response.sendRedirect("thankyou.html");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // If someone visits /submitFeedback directly in the browser (GET),
        // just send them back to the form.
        response.sendRedirect("index.html");
    }
}
