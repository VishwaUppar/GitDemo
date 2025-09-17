package com.example.formservletapp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;


@WebServlet("/form-handler")
public class FormServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Receive form data
        String environment = request.getParameter("environment");
        String npa = request.getParameter("npa");
        String nxx = request.getParameter("nxx");
        String corp = request.getParameter("corp");
        String tnstatus = request.getParameter("tnstatus");

        // Step 2: Run Selenium with received data
        try {
            runSelenium(environment, npa, nxx, corp, tnstatus);
        } catch (Exception e) {
            e.printStackTrace();
            response.setContentType("text/html");
            response.getWriter().println("<h2>Error occurred while running automation</h2>");
            return;
        }

        // Step 3: Display result link
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Selenium Test Completed</h2>");
        out.println("<a href='result.html' target='_blank'>View Report</a>");
        out.println("</body></html>");
    }

    // Selenium Logic
    private void runSelenium(String environment, String npa, String nxx, String corp, String tnstatus)
            throws InterruptedException, IOException {

        // Setup WebDriver
        System.setProperty("webdriver.chrome.driver","C:/Users/vishwa/Downloads/chromedriver-win64/chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            // Map environment to URL
            String baseUrl = switch (environment) {
                case "QA INT" -> "https://qaint.yourwebsite.com";
                case "QA 1" -> "https://qa1.yourwebsite.com";
                case "QA 2" -> "https://qa2.yourwebsite.com";
                case "QA 3" -> "https://qa3.yourwebsite.com";
                default -> "https://default.yourwebsite.com";
            };

            // Open the page
            driver.get(baseUrl);

            // Example: Generate dummy TNs
            List<String> tnlists = Arrays.asList(
                    npa + nxx + "0001",
                    npa + nxx + "0002",
                    npa + nxx + "0003"
            );

            // TODO: Replace with real logic
            System.out.println("Generated TNs: " + tnlists);
            System.out.println("Corp: " + corp);
            System.out.println("TN Status: " + tnstatus);

            // Pause for demo (optional)
            Thread.sleep(2000);

        } finally {
            driver.quit(); // Always close browser
        }
    }
}
