package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketMachineTest {
    private TicketMachine machine;

    @BeforeEach
    void setUp() {
        machine = new TicketMachine(30);
    }

    @Test // S1
    void priceMatchesInitialization() {
        assertEquals(30, machine.getPrice());
    }

    @Test // S2
    void balanceChangesWhenInsertingMoney() {
        machine.insertMoney(20);
        assertEquals(20, machine.getBalance());
        machine.insertMoney(15);
        assertEquals(35, machine.getBalance());
    }

    @Test // S3
    void noTicketIfAmountInsufficient() {
        machine.insertMoney(20);
        assertFalse(machine.printTicket());
        assertEquals(20, machine.getBalance());
    }

    @Test // S4
    void ticketPrintedIfAmountSufficient() {
        machine.insertMoney(30);
        assertTrue(machine.printTicket());
    }

    @Test // S5
    void balanceDecreasedByPriceAfterPrint() {
        machine.insertMoney(50);
        machine.printTicket();
        assertEquals(20, machine.getBalance());
    }

    @Test // S6
    void totalUpdatedOnlyWhenTicketPrinted() {
        machine.insertMoney(30);
        assertEquals(0, machine.getTotal());
        machine.printTicket();
        assertEquals(30, machine.getTotal());
    }

    @Test // S7
    void refundReturnsCorrectAmount() {
        machine.insertMoney(50);
        machine.printTicket();
        assertEquals(20, machine.refund());
    }

    @Test // S8
    void refundResetsBalanceToZero() {
        machine.insertMoney(50);
        machine.refund();
        assertEquals(0, machine.getBalance());
    }

    @Test // S9
    void cannotInsertNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-10));
    }

    @Test // S10
    void cannotCreateMachineWithNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-30));
    }
}