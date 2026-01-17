
package com.gym.app.controller;

import com.gym.app.service.GymService;

public class GymController {
    private final GymService service;

    public GymController(GymService service) {
        this.service = service;
    }

    public void showWelcome() {
        System.out.println(service.getWelcomeMessage());
    }
}