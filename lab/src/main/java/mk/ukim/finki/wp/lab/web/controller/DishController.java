package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.service.ChefService;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/dishes")
    public String getDishesPage(
            @RequestParam(required = false) String error,
            Model model) {

        if (error != null && !error.isEmpty()) {
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        }

        model.addAttribute("dishes", dishService.listDishes());
        return "listDishes";  // листата ќе се прикаже во listDishes.html
    }

    @PostMapping("/dishes/add")
    public String saveDish(@RequestParam String dishId,
                           @RequestParam String name,
                           @RequestParam String cuisine,
                           @RequestParam int preparationTime) {

        dishService.create(dishId, name, cuisine, preparationTime);

        return "redirect:/dishes";
    }

    @GetMapping("/dishes/add")
    public String showAddDishForm() {
        return "addDish";
    }

    @PostMapping("/dishes/edit/{id}")
    public String editDish(@PathVariable Long id,
                           @RequestParam String dishId,
                           @RequestParam String name,
                           @RequestParam String cuisine,
                           @RequestParam int preparationTime) {

        dishService.update(id, dishId, name, cuisine, preparationTime);

        return "redirect:/dishes";
    }

    @GetMapping("/dishes/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("dish", dishService.findById(id));
        return "editDish"; // editDish.html
    }

    @PostMapping("/dishes/delete/{id}")
    public String deleteDish(@PathVariable Long id) {

        dishService.delete(id);

        return "redirect:/dishes";
    }


    @GetMapping("/dishes/dish-form/{id}")
    public String getEditDishForm(@PathVariable Long id, Model model) {

        Dish dish = dishService.findById(id);

        if (dish == null) {
            return "redirect:/dishes?error=DishNotFound";
        }

        model.addAttribute("dish", dish);
        return "dish-form";   // отвора заедничка форма за уредување
    }

    @GetMapping("/dishes/dish-form")
    public String getAddDishPage(Model model) {

        // не праќаме "dish" → формата ќе биде празна (add режим)
        return "dish-form";   // отвора празна форма за додавање ново јадење
    }

    @RequestMapping("/chefDetails")
    public class ChefController {

        private final ChefService chefService;
        private final DishService dishService;

        public ChefController(ChefService chefService, DishService dishService) {
            this.chefService = chefService;
            this.dishService = dishService;
        }

        // -------- SHOW CHEF DETAILS --------
        @GetMapping
        public String showChefDetails(@RequestParam Long chefId, Model model) {

            Chef chef = chefService.findById(chefId);

            if (chef == null) {
                return "redirect:/listChefs?error=ChefNotFound";
            }

            model.addAttribute("chefName", chef.getFirstName() + " " + chef.getLastName());
            model.addAttribute("chefBio", chef.getBio());
            model.addAttribute("dishes", chef.getDishes());
            model.addAttribute("chefId", chef.getId());

            return "chefDetails";
        }

        // -------- ADD DISH TO CHEF --------
        @PostMapping
        public String addDishToChef(@RequestParam Long chefId,
                                    @RequestParam String dishId) {

            Chef chef = chefService.addDishToChef(chefId, dishId);
            return "redirect:/chefDetails?chefId=" + chef.getId();
        }
    }
}