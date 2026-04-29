package com.dosideas.videojuegos.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Wyrnm
 */
@Controller
public class VideojuegoAbmController {
    
    @RequestMapping("/videojuegos/crear")
    public String mostrarFormAlta(){
        return "formvideojuego";
    }
}