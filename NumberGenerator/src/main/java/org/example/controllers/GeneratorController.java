package org.example.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.models.GeneratorDTO;
import org.example.models.GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

// Táto trieda reprezentuje controller, ktorý bude obsluhovať URL endpointy a HTTP metódy
@Controller
public class GeneratorController {

    // ATRIBÚTY

    /**
     * Keďže chceme mať prístup k service triede, musíme si ju pridať do controllera a tento atribút označiť anotáciou @Autowired
     * Vďaka tejto anotácií nám Spring vytvorí automaticky service inštanciu a my ju nemusíme vytvárať manuálne cez GeneratorService generator = new GeneratorService()
     * Následne môžeme generatorService používať a volať ju pred konečným vrátením HTML šablóny
     */
    @Autowired
    private GeneratorService generatorService;

    // METÓDY
    /**
     * Táto metóda nám vygeneruje našu základnú index.html šablónu
     * Označíme ju anotáciou @GetMapping, aby Spring vedel, že ide o GET HTTP metódu
     * Nezabudneme do parametra uviesť ("/") - to znamená, že appka bude štartovať na defaultnej adrese localhost:8080
     * V argumentoch metódy uvedieme Model model, ktorým vložíme do stránky nadpis
     */
    @GetMapping("/")
    public String renderGenerator(Model model,
                                  @ModelAttribute GeneratorDTO generatorDTO) {
        model.addAttribute("pageTitle", "Random Number Generator Ultimate Edition by Chajeno 😁😎");
        model.addAttribute("generatorDTO", generatorDTO);

        return "index";
    }

    /**
     * Vytvoríme si POST metódu, ktorá spracuje odoslanie požiadavky
     * Do argumentu jej vložíme dáta získané z formulára (generatorDTO)
     * Následne vygenerujeme pomocou týchto dát cez service triedu náhodné číslo
     * Toto číslo uložíme do premennej
     * @param generatorDTO
     * @return
     */
    @PostMapping("/")
    public String renderGenerator(@ModelAttribute GeneratorDTO generatorDTO,
                                  Model model) {
        int generatedNumber = generatorService.generateNumber(generatorDTO);
        model.addAttribute("generatedNumber", generatedNumber);
        model.addAttribute("generatorDTO", generatorDTO);
        model.addAttribute("pageTitle", "Random Number Generator Ultimate Edition by Chajeno 😁😎");

        return "index";
    }








    // ODCHYTÁVANIE VÝNIMIEK
    // Pridáme si metódu, ktorá bude reagovať na to, keď prvé číslo bude väčšie ako druhé
    // Túto metódu označíme anotáciou @ExceptionHandler a do jej parametra uvedieme výnimku IllegalArgumentException.class, teda výnimku, na ktorú bude metóda reagovať
    // Metóda bude vracať String, ktorý ako vždy v controlleri bude odkazovať na názov HTML šablóny (samozrejme, bez prípony .HTML)
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgumentException() {
        return "invalid-form";
    }
}
