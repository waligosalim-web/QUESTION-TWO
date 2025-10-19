/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn2.question_two_concavemirror;

/**
 *
 * @author Yoga
 */

public class Mirror {
    private double objectDistance;
    private double imageDistance;

    public Mirror(double objectDistance, double imageDistance) {
        this.objectDistance = (objectDistance > 0) ? -objectDistance : objectDistance;
        this.imageDistance = imageDistance;
    }

    public double calculateFocalLength() {
        return 1 / (1 / this.objectDistance + 1 / this.imageDistance);
    }

    public boolean isAcceptable() {
        double focalLength = calculateFocalLength();
        return focalLength >= 21.0 && focalLength <= 25.0;
    }

    public double getObjectDistance() {
        return objectDistance;
    }

    public double getImageDistance() {
        return imageDistance;
    }
}
