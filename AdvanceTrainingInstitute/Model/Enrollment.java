package AdvanceTrainingInstitute.Model;

import java.math.BigDecimal;

public class Enrollment {

    private int studentId;
    private int courseId;
    private BigDecimal amountPaid;

    public Enrollment(int studentId, int courseId,
                      BigDecimal amountPaid) {

        this.studentId = studentId;
        this.courseId = courseId;
        this.amountPaid = amountPaid;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }
}
