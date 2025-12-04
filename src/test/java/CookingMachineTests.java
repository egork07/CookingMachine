import org.example.controller.NoodleMachineControllerImpl;
import org.example.factories.IndiaNoodleFactory;
import org.example.factories.ThailandNoodleFactory;
import org.example.machine.NoodleMachineConnector;
import org.example.machine.NoodleMachineV17;
import org.example.model.NoodleDish;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CookingMachineTests {

    // Tests for NoodleMachineConnector
    @Test
    void testValidOrderFormat() {
        NoodleMachineV17 machine = NoodleMachineConnector.getInstance();
        assertDoesNotThrow(() -> machine.send("120g 400ml 250ml 50g"));
    }

    @Test
    void testInvalidOrderFormat() {
        NoodleMachineV17 machine = NoodleMachineConnector.getInstance();
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> machine.send("invalid order"));
        assertTrue(exception.getMessage().contains("Invalid order format"));
    }

    @Test
    void testEmptyOrder() {
        NoodleMachineV17 machine = NoodleMachineConnector.getInstance();
        assertThrows(IllegalArgumentException.class, () -> machine.send(""));
    }

    @Test
    void testNullOrder() {
        NoodleMachineV17 machine = NoodleMachineConnector.getInstance();
        assertThrows(IllegalArgumentException.class, () -> machine.send(null));
    }

    // Tests for NoodleMachineControllerImpl
    @Test
    void testProcessOrderCallsMachineCorrectly() {
        NoodleMachineV17 mockMachine = mock(NoodleMachineV17.class);
        NoodleMachineControllerImpl controller =
                new NoodleMachineControllerImpl(new ThailandNoodleFactory(), mockMachine);

        String[] orders = {"ramen", "spaghetti"};
        controller.processOrder(orders);

        ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
        verify(mockMachine, times(2)).send(captor.capture());

        assertTrue(captor.getAllValues().contains("110g 350ml 220ml 80g")); // ramen
        assertTrue(captor.getAllValues().contains("120g 150ml 70ml 50g"));  // spaghetti
    }

    @Test
    void testProcessOrderWithUnknownDish() {
        NoodleMachineV17 mockMachine = mock(NoodleMachineV17.class);
        NoodleMachineControllerImpl controller =
                new NoodleMachineControllerImpl(new ThailandNoodleFactory(), mockMachine);

        String[] orders = {"unknownDish"};
        controller.processOrder(orders);

        // The machine should not be called
        verify(mockMachine, never()).send(anyString());
    }

    @Test
    void testProcessOrderWithEmptyArray() {
        NoodleMachineV17 mockMachine = mock(NoodleMachineV17.class);
        NoodleMachineControllerImpl controller =
                new NoodleMachineControllerImpl(new ThailandNoodleFactory(), mockMachine);

        controller.processOrder(new String[]{});
        verify(mockMachine, never()).send(anyString());
    }

    // Tests for factories
    @Test
    void testThailandNoodleFactory() {
        ThailandNoodleFactory factory = new ThailandNoodleFactory();
        NoodleDish ramen = factory.createRamen();
        assertEquals("110g 350ml 220ml 80g", ramen.toCommand());

        NoodleDish spaghetti = factory.createSpaghetti();
        assertEquals("120g 150ml 70ml 50g", spaghetti.toCommand());
    }

    @Test
    void testIndiaNoodleFactory() {
        IndiaNoodleFactory factory = new IndiaNoodleFactory();
        NoodleDish ramen = factory.createRamen();
        assertEquals("120g 300ml 150ml 70g", ramen.toCommand());

        NoodleDish chowMein = factory.createChowMein();
        assertEquals("130g 100ml 70ml 40g", chowMein.toCommand());
    }
}