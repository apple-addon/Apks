package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Distance {
    public static final int UNIT_FEET = 6;
    public static final int UNIT_KILOMETERS = 2;
    public static final int UNIT_KILOMETERS_P1 = 3;
    public static final int UNIT_METERS = 1;
    public static final int UNIT_MILES = 4;
    public static final int UNIT_MILES_P1 = 5;
    public static final int UNIT_YARDS = 7;
    private final double mDisplayDistance;
    private final int mDisplayUnit;

    private Distance() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mDisplayDistance = r0
            r0 = 1
            r2.mDisplayUnit = r0
            return
    }

    private Distance(double r1, int r3) {
            r0 = this;
            r0.<init>()
            r0.mDisplayDistance = r1
            r0.mDisplayUnit = r3
            return
    }

    public static androidx.car.app.model.Distance create(double r2, int r4) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto Lc
            androidx.car.app.model.Distance r0 = new androidx.car.app.model.Distance
            r0.<init>(r2, r4)
            return r0
        Lc:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "displayDistance must be a positive value"
            r2.<init>(r3)
            throw r2
    }

    private static java.lang.String unitToString(int r0) {
            switch(r0) {
                case 1: goto L18;
                case 2: goto L15;
                case 3: goto L12;
                case 4: goto Lf;
                case 5: goto Lc;
                case 6: goto L9;
                case 7: goto L6;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = "?"
            return r0
        L6:
            java.lang.String r0 = "yd"
            return r0
        L9:
            java.lang.String r0 = "ft"
            return r0
        Lc:
            java.lang.String r0 = "mi_p1"
            return r0
        Lf:
            java.lang.String r0 = "mi"
            return r0
        L12:
            java.lang.String r0 = "km_p1"
            return r0
        L15:
            java.lang.String r0 = "km"
            return r0
        L18:
            java.lang.String r0 = "m"
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof androidx.car.app.model.Distance
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Distance r6 = (androidx.car.app.model.Distance) r6
            int r1 = r5.mDisplayUnit
            int r3 = r6.mDisplayUnit
            if (r1 != r3) goto L1b
            double r3 = r5.mDisplayDistance
            double r5 = r6.mDisplayDistance
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L1b
            return r0
        L1b:
            return r2
    }

    public double getDisplayDistance() {
            r2 = this;
            double r0 = r2.mDisplayDistance
            return r0
    }

    public int getDisplayUnit() {
            r0 = this;
            int r0 = r0.mDisplayUnit
            return r0
    }

    public int hashCode() {
            r2 = this;
            double r0 = r2.mDisplayDistance
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            int r2 = r2.mDisplayUnit
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            java.util.Locale r0 = java.util.Locale.US
            double r1 = r3.mDisplayDistance
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            int r3 = r3.mDisplayUnit
            java.lang.String r3 = unitToString(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3}
            java.lang.String r1 = "%.04f%s"
            java.lang.String r3 = java.lang.String.format(r0, r1, r3)
            return r3
    }
}
