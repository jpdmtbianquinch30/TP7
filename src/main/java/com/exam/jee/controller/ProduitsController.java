package com.exam.jee.controller;

import com.exam.jee.dto.ProduitsDto;
import com.exam.jee.service.ProduitsService;
import com.exam.jee.service.UsersService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/produits/*")
public class ProduitsController extends HttpServlet {

    private static final Logger log = Logger.getLogger(ProduitsController.class.getName());

    @Inject
    private ProduitsService service;

    @Inject
    private UsersService usersService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();
        if (path == null) path = "/";

        switch (path) {
            case "/new":
                req.setAttribute("produit", new ProduitsDto());
                req.setAttribute("users", usersService.findAll());
                req.getRequestDispatcher("/views/produits/form.jsp")
                        .forward(req, resp);
                break;

            case "/delete":
                Long delId = Long.parseLong(req.getParameter("id"));
                service.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/produits");
                break;

            default:
                if (path.startsWith("/edit")) {
                    Long id = Long.parseLong(req.getParameter("id"));
                    req.setAttribute("produit", service.findById(id));
                    req.setAttribute("users", usersService.findAll());
                    req.getRequestDispatcher("/views/produits/form.jsp")
                            .forward(req, resp);
                } else {
                    req.setAttribute("produits", service.findAll());
                    req.getRequestDispatcher("/views/produits/list.jsp")
                            .forward(req, resp);
                }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        ProduitsDto dto = new ProduitsDto();
        dto.setId(idParam != null && !idParam.isEmpty() ? Long.parseLong(idParam) : null);
        dto.setRef(req.getParameter("ref"));
        dto.setName(req.getParameter("name"));
        dto.setStock(Double.parseDouble(req.getParameter("stock")));

        String userIdParam = req.getParameter("userId");
        if (userIdParam != null && !userIdParam.isEmpty()) {
            dto.setUser(usersService.findById(Long.parseLong(userIdParam)));
        }

        log.info("Sauvegarde produit : " + dto);
        service.save(dto);
        resp.sendRedirect(req.getContextPath() + "/produits");
    }
}