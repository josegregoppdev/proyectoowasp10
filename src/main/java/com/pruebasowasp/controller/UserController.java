package com.pruebasowasp.controller;

import com.pruebasowasp.entity.User;
import com.pruebasowasp.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("users", userService.listarTodos());
        return "user/list";
    }

    @GetMapping("/nuevo")
    public String nuevoForm(Model model) {
        model.addAttribute("user", new User());
        return "user/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute User user, BindingResult result,
                          RedirectAttributes redirect, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("user", user);
            return "user/form";
        }

        if (userService.usernameYaExiste(user.getUsername())) {
            result.rejectValue("username", "error.username", "El username ya está registrado");
            model.addAttribute("user", user);
            return "user/form";
        }

        if (userService.emailYaExiste(user.getEmail())) {
            result.rejectValue("email", "error.email", "El email ya está registrado");
            model.addAttribute("user", user);
            return "user/form";
        }

        userService.guardar(user);
        redirect.addFlashAttribute("success", "Usuario creado correctamente");
        return "redirect:/users";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        Optional<User> userOpt = userService.buscarPorId(id);
        if (userOpt.isEmpty()) {
            redirect.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/users";
        }
        model.addAttribute("user", userOpt.get());
        return "user/form";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, @Valid @ModelAttribute User user,
                             BindingResult result, RedirectAttributes redirect, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("user", user);
            return "user/form";
        }

        Optional<User> existente = userService.buscarPorId(id);
        if (existente.isEmpty()) {
            redirect.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/users";
        }

        User dbUser = existente.get();
        dbUser.setNombre(user.getNombre());
        dbUser.setUsername(user.getUsername());
        dbUser.setEmail(user.getEmail());
        dbUser.setActivo(user.getActivo());

        userService.guardar(dbUser);
        redirect.addFlashAttribute("success", "Usuario actualizado correctamente");
        return "redirect:/users";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirect) {
        Optional<User> userOpt = userService.buscarPorId(id);
        if (userOpt.isEmpty()) {
            redirect.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/users";
        }
        userService.eliminar(id);
        redirect.addFlashAttribute("success", "Usuario eliminado correctamente");
        return "redirect:/users";
    }

}