/*
 * ملف جاهز موحّد بواسطة الغراب من مشروع مفتوح المصدر: https://github.com/myriadmobile/fortune
 * الرخصة: MIT (نسختها في licenses/myriadmobile-fortune-LICENSE.txt)
 * الملف الأصلي: app/src/main/java/com/myriadmobile/fortune/paths/OvalWheelPath.java — عُدّل بتوحيد الحزمة إلى com.mdskun.dinnerdecider.crowdonors.donor3 وترويسة المصدر والربط في سجلّ المانحين فقط.
 */
package com.mdskun.dinnerdecider.crowdonors.donor3;

/**
 * Created by cclose on 9/8/14.
 */
public class OvalWheelPath extends CustomWheelPath {

    double A = 1;
    double B = 1;

    public OvalWheelPath(double A, double B) {
        this.A = A;
        this.B = B;
    }

    @Override
    public double getRadiusAtRadians(double radians) {

        double scale = Math.sqrt(Math.pow(A,2) + Math.pow(B,2));
        double a = A * scale;
        double b = B * scale;

        return (a*b)/Math.sqrt(Math.pow((b*Math.cos(radians)),2) + Math.pow((a*Math.sin(radians)),2));
    }

    @Override
    public boolean sizeBasedOnRadius() {
        return false;
    }
}
