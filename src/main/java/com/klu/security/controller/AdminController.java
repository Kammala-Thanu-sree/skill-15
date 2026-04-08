package com.klu.security.controller;

import org.springframework.web.bind.annotation.*;


@RestController
//http://localhost:8080/admin/dashboard
@RequestMapping("/admin")
public class AdminController 
{

@GetMapping("/dashboard")
public String dashboard()
{

return "Admin Dashboard API working";

}

}