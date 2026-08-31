package com.oop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class STUDENTTEST {
    @Test
    void testUpdateGrade() {

        //Arrenge
        student student= new student("joan", 70);
    
        //Act
        student.updateGrade(80);

        //Assert
        assertEquals(80, student.Grade9());
    }
    
}
