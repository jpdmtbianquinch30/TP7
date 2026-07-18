package com.exam.jee.controller;

import com.exam.jee.dto.AchatsDto;
import com.exam.jee.service.AchatsService;
import com.exam.jee.service.ProduitsService;
import com.exam.jee.service.UsersService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.logging.Logger;

@WebServlet("/achats/*")
public class AchatsController extends HttpServlet {

    private static final Logger log = Logger.getLogger(AchatsController.class.getName());

    @Inject
    private AchatsService service;

    @Inject
    private ProduitsService produitsService;

    @Inject
    private UsersService usersService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();
        if (path == null) path = "/";

        switch (path) {
            case "/new":
                req.setAttribute("achat", new AchatsDto());
                req.setAttribute("produits", produitsService.findAll());
                req.setAttribute("users", usersService.findAll());
                req.getRequestDispatcher("/views/achats/form.jsp")
                        .forward(req, resp);
                break;

            case "/delete":
                Long delId = Long.parseLong(req.getParameter("id"));
                service.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/achats");
                break;

            default:
                if (path.startsWith("/edit")) {
                    Long id = Long.parseLong(req.getParameter("id"));
                    req.setAttribute("achat", service.findById(id));
                    req.setAttribute("produits", produitsService.findAll());
                    req.setAttribute("users", usersService.findAll());
                    req.getRequestDispatcher("/views/achats/form.jsp")
                            .forward(req, resp);
                } else {
                    req.setAttribute("achats", service.findAll());
                    req.getRequestDispatcher("/views/achats/list.jsp")
                            .forward(req, resp);
                }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String idParam = req.getParameter("id");
            AchatsDto dto = new AchatsDto();
            dto.setId(idParam != null && !idParam.isEmpty() ? Long.parseLong(idParam) : null);
            dto.setQuantity(Double.parseDouble(req.getParameter("quantity")));
            dto.setDateP(new SimpleDateFormat("yyyy-MM-dd").parse(req.getParameter("dateP")));

            String productId = req.getParameter("productId");
            if (productId != null && !productId.isEmpty()) {
                dto.setProduct(produitsService.findById(Long.parseLong(productId)));
            }

            String userId = req.getParameter("userId");
            if (userId != null && !userId.isEmpty()) {
                dto.setUser(usersService.findById(Long.parseLong(userId)));
            }

            log.info("Sauvegarde achat : " + dto);
            service.save(dto);
        } catch (Exception e) {
            log.severe("Erreur sauvegarde achat : " + e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/achats");
    }
}