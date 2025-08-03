package org.com.dicedemo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.com.dicedemo.dto.DiceRollResponse;
import org.com.dicedemo.util.DiceNotationParser;
import org.springframework.stereotype.Service;

@Service
public class DiceService {

    private final Random random = new Random();

    public DiceRollResponse roll(String command) {
        var notation = DiceNotationParser.parse(command);

        List<Integer> rolls = new ArrayList<>();
        int total = 0;

        for (int i = 0; i < notation.numDice(); i++) {
            int roll = random.nextInt(notation.diceSides()) + 1;
            rolls.add(roll);
            total += roll;
        }

        total += notation.modifier();

        return DiceRollResponse.builder()
            .input(command)
            .individualRolls(rolls)
            .modifier(notation.modifier())
            .total(total)
            .build();
    }

}
