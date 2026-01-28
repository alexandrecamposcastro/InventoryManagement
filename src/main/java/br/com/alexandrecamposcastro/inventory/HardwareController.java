package br.com.alexandrecamposcastro.inventory;

import br.com.alexandrecamposcastro.inventory.model.HardwareEntity;
import br.com.alexandrecamposcastro.inventory.repository.HardwareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HardwareController {

    @Autowired
    private HardwareRepository repository;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("assets", repository.findAll());
        model.addAttribute("newAsset", new HardwareEntity());
        return "inventory";
    }

    @PostMapping("/save")
    public String saveAsset(@ModelAttribute HardwareEntity asset) {
        repository.save(asset);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteAsset(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}