package com.exam.jee.controller;

import com.exam.jee.dto.UsersDto;
import com.exam.jee.service.UsersService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/users/*")
public class UsersController extends HttpServlet {

    private static final Logger log = Logger.getLogger(UsersController.class.getName());

    @Inject
    private UsersService service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();
        if (path == null) path = "/";

        switch (path) {
            case "/new":
                req.setAttribute("user", new UsersDto());
                req.getRequestDispatcher("/views/users/form.jsp")
                        .forward(req, resp);
                break;

            case "/delete":
                Long delId = Long.parseLong(req.getParameter("id"));
                service.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/users");
                break;

            default:
                if (path.startsWith("/edit")) {
                    Long id = Long.parseLong(req.getParameter("id"));
                    req.setAttribute("user", service.findById(id));
                    req.getRequestDispatcher("/views/users/form.jsp")
                            .forward(req, resp);
                } else {
                    req.setAttribute("users", service.findAll());
                    req.getRequestDispatcher("/views/users/list.jsp")
                            .forward(req, resp);
                }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        UsersDto dto = new UsersDto();
        dto.setId(idParam != null && !idParam.isEmpty() ? Long.parseLong(idParam) : null);
        dto.setEmail(req.getParameter("email"));
        dto.setPassword(req.getParameter("password"));

        log.info("Sauvegarde user : " + dto);
        service.save(dto);
        resp.sendRedirect(req.getContextPath() + "/users");
    }
}