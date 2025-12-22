package com.example;


import org.junit.Assert;
import org.junit.Test;
/**
 * Unit test for simple App.
 */
public class AppTest 
{
    
    @Test
    public void shouldAnswerWithTrue()
    {
        System.out.println("********Teting Execution Demo*********");
    }
    @Test
    public void shouldAnswerWithTrue2()
    {
        System.out.println("********Teting Execution Demo2*********");
    }

    @Test
    public void testTrainer()
    {
        Assert.assertEquals("Trainer Name is not Matched","Shashank",App.trainerName());
    }
}
