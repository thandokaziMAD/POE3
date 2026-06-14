/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    Login login = new Login();

    @Test
    public void testUsernameCorrectlyFormatted() {
        login.setUsername("kyl_1");
        assertTrue(login.checkUserName());
    }

    @Test
    public void testUsernameIncorrectlyFormatted() {
        login.setUsername("kyle!!!!!!!");
        assertFalse(login.checkUserName());
    }

    @Test
    public void testPasswordMeetsComplexity() {
        login.setPassword("Ch&&sec@ke99!");
        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordFailsComplexity() {
        login.setPassword("password");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testCellNumberCorrectlyFormatted() {
        login.setCellNumber("+27838968976");
        assertTrue(login.checkCellNumber());
    }

    @Test
    public void testCellNumberIncorrectlyFormatted() {
        login.setCellNumber("08966553");
        assertFalse(login.checkCellNumber());
    }

    @Test
    public void testRegisterUserSuccess() {
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");
        login.setCellNumber("+27838968976");
        assertEquals("User registered successfully.", login.registerUser());
    }

    @Test
    public void testRegisterUserUsernameFail() {
        login.setUsername("kyle!!!!!!!");
        login.setPassword("Ch&&sec@ke99!");
        login.setCellNumber("+27838968976");
        assertEquals("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.", login.registerUser());
    }

    @Test
    public void testLoginUserSuccess() {
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");
        login.setFirstName("Kyle");
        login.setLastName("Smith");
        login.registerUser(); // register first
        assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginUserFail() {
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");
        login.registerUser();
        assertFalse(login.loginUser("kyl_1", "wrongpass"));
    }

    @Test
    public void testReturnLoginStatusSuccess() {
        login.setFirstName("Kyle");
        login.setLastName("Smith");
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");
        login.registerUser();
        assertEquals("Welcome Kyle, Smith it is great to see you again.", login.returnLoginStatus("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testReturnLoginStatusFail() {
        assertEquals("Username or password incorrect, please try again.", login.returnLoginStatus("kyl_1", "wrong"));
    }
}