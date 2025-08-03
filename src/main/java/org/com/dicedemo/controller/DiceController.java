package org.com.dicedemo.controller;

import lombok.RequiredArgsConstructor;
import org.com.dicedemo.dto.DiceRollResponse;
import org.com.dicedemo.service.DiceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dice")
@RequiredArgsConstructor
public class DiceController {

    private final DiceService diceService;

    @GetMapping
    public DiceRollResponse rollDice(@RequestParam String command) {
        return diceService.roll(command);
    }

}
