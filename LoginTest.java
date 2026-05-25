import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class LoginTest {
    @Before
    public void set(){
        User.list.clear();
        User.credentials();
    }
    @Test
    public void CustomerLoginSuccessfulTest(){
        String getString = Customer.log(User.list.get(0),User.list.get(1));
        assertEquals("You Are Logged In Successfully", getString);
    }
//    @Test
//    public void CustomerLoginFailedTest(){
//        String getString = Customer.log(User.list.get(0),User.list.get(1));
//        assertEquals("Incorrect ID or Password. Try again....","Incorrect ID or Password. Try again....", getString);
//    }
    @Test
    public void StaffLoginSuccessfulTest(){
        String getString = Admin.log(User.list.get(2),User.list.get(3));
        assertEquals("You Are Logged In Successfully", getString);
    }
//    @Test
//    public void StaffLoginFailureTest(){
//        String getString = Admin.log(User.list.get(2),User.list.get(3));
//        assertEquals("Incorrect ID or Password. Try again....","Incorrect ID or Password. Try again....", getString);
//    }
}
