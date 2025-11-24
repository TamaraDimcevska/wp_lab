package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Chef> chefs = new ArrayList<>();
    public static List<Dish> dishes = new ArrayList<>();

    @PostConstruct
    public void init(){
        chefs.add(new Chef(0L, "Alain", "Ducasse", "French-born chef with 21 Michelin stars, world-class restaurateur", new ArrayList<>()));
        chefs.add(new Chef(1L, "Heston", "Blumenthal", "British chef known for molecular gastronomy and science cooking", new ArrayList<>()));
        chefs.add(new Chef(2L, "Thomas", "Keller", "American chef, owner of The French Laundry, perfectionist in fine dining", new ArrayList<>()));
        chefs.add(new Chef(3L, "Nobu", "Matsuhisa", "Japanese chef known for fusion cuisine blending Japanese and Peruvian", new ArrayList<>()));
        chefs.add(new Chef(4L, "Yotam", "Ottolenghi", "Israeli-British chef known for Middle Eastern flavour and bestselling books", new ArrayList<>()));


        dishes.add(new Dish("d1", "Beef Stroganoff", "Russian", 40));
        dishes.add(new Dish("d2", "Paella Valenciana", "Spanish", 50));
        dishes.add(new Dish("d3", "Pho Bo", "Vietnamese", 30));
        dishes.add(new Dish("d4", "Butter Chicken", "Indian", 35));
        dishes.add(new Dish("d5", "Ramen Tonkotsu", "Japanese", 45));



    }
}
