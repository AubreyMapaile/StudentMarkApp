package com.example.studentmarkapp.servlets;

import com.example.studentmarkapp.entity.Student;
import com.example.studentmarkapp.exceptions.StudentMarkException;
import com.example.studentmarkapp.exceptions.StudentNameException;
import com.example.studentmarkapp.repository.StudentRepository;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final Logger LOGGER = Logger.getLogger(HomeServlet.class.getName());

    @Inject
    private StudentRepository studentRepository;  // CDI injection

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String studentName = request.getParameter("studentName");
        String markParam = request.getParameter("mark");
        String result;
        String color;

        try {
            if (studentName == null || studentName.trim().isEmpty()) {
                throw new StudentNameException("Student name cannot be empty.");
            }

            int mark = Integer.parseInt(markParam);

            if (mark < 0 || mark > 100) {
                throw new StudentMarkException("Mark must be between 0 and 100.");
            }

            if (mark < 50) {
                result = "Failed";
                color = "red";
            } else if (mark < 75) {
                result = "Passed";
                color = "green";
            } else {
                result = "Passed with Distinction";
                color = "green";
            }

            Student student = new Student();
            student.setName(studentName.trim());
            student.setMark(mark);
            student.setCreated_date(LocalDateTime.now());
            student.setGrade(result);

            studentRepository.addStudent(student);

            LOGGER.info(() -> String.format(
                    "Student processed: name=%s, mark=%d, grade=%s",
                    studentName, mark, result));

            request.setAttribute("result", result);
            request.setAttribute("color", color);
            request.setAttribute("studentName", studentName);
            request.setAttribute("mark", mark);
            request.getRequestDispatcher("/result.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            logAndForward(request, response,
                    "Invalid number format for mark: " + markParam, e);

        } catch (StudentMarkException | StudentNameException e) {
            logAndForward(request, response, e.getMessage(), e);
        }
    }

    private void logAndForward(HttpServletRequest request, HttpServletResponse response,
                               String message, Exception e)
            throws ServletException, IOException {
        LOGGER.log(Level.SEVERE, message, e);
        request.setAttribute("error", message);
        request.getRequestDispatcher("/error.jsp").forward(request, response);
    }
}

