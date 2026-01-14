package com.juan;

import com.example.Grid;
import com.example.Rover;
import com.example.Coordinate;

// JUnit 5 Lifecycle
import org.junit.jupiter.api.BeforeEach; 
// JUnit 5 Params (No RunWith needed!)
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

// Hamcrest
import static org.hamcrest.MatcherAssert.assertThat; 
import static org.hamcrest.Matchers.is;

import java.util.Arrays;
import java.util.Collections;

public class RoverShould {
    
    private Rover rover;
    private Grid grid;

    @BeforeEach 
    public void initialise() {
        grid = new Grid(Collections.emptyList());
        rover = new Rover(grid);
    }

    @ParameterizedTest
    @CsvSource({
        "R, 0:0:E",  // Input R, Expect East
        "RR, 0:0:S",
        "RRR, 0:0:W",
        "RRRR, 0:0:N"
    })
    public void rotate_right(String commands, String expectedPosition) {
        
        String result = rover.execute(commands);
        
        assertThat(result, is(expectedPosition));
    }

    @ParameterizedTest
    @CsvSource({
        "L, 0:0:W",
        "LL, 0:0:S",
        "LLL, 0:0:E",
        "LLLL, 0:0:N"
    })
    public void rotate_left(String commands, String expectedPosition){
        String result = rover.execute(commands);

        assertThat(result, is(expectedPosition));
    }

    @ParameterizedTest
    @CsvSource({
        "M, 0:1:N",
        "MMMM, 0:4:N"
    })
    public void move_up(String commands, String expectedPosition){
        String result = rover.execute(commands);

        assertThat(result, is(expectedPosition));
    }

    @ParameterizedTest
    @CsvSource({
        "RM, 1:0:E",
        "RMMMM, 4:0:E"
    })
    public void move_east(String commands, String expectedPosition){
        String result = rover.execute(commands);

        assertThat(result, is(expectedPosition));
    }

    @ParameterizedTest
    @CsvSource({
        "MMMM, O:0:3:N",
        "RMM, O:1:0:E"
    })
    public void stop_at_obstacle(String commands, String expectedPosition){
        Coordinate obstacle_0x4 = new Coordinate(0,4);
        Coordinate obstacle_2x0 = new Coordinate(2,0);
        Grid gridWithObstacle = new Grid(Arrays.asList(obstacle_0x4, obstacle_2x0));
        Rover roverWithObstacle = new Rover(gridWithObstacle);

        assertThat(roverWithObstacle.execute(commands), is(expectedPosition));
    }

}