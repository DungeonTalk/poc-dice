package org.com.dicedemo.dto;

import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DiceRollResponse {

    private String input;                           // e.g., "2d6+3"
    private List<Integer> individualRolls;          // [4, 6]
    private int modifier;                           // +3
    private int total;                              // 4 + 6 + 3 = 13

}
