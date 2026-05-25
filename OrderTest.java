import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class OrderTest {
    @Before
    public void set(){
        User.menu.clear();
        User.menu();
    }
    @Test
    public void item_availability_available(){
        Customer c = new Customer();
        String av = c.check_availability(4);
        assertEquals("available", av);
    }

    @Test
    public void item_availability_not_available(){
        Customer c = new Customer();
        String av = c.check_availability(5);
        assertEquals("Item is Out of stock !","Out of stock", av);
    }

    @Test
    public void item_availability(){
        Customer c = new Customer();
        String av = c.check_availability(55);
        assertEquals("available", av);
    }
}
