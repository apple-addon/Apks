package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarLocation {
    private final double mLat;
    private final double mLng;

    private CarLocation() {
            r2 = this;
            r0 = 0
            r2.<init>(r0, r0)
            return
    }

    private CarLocation(double r1, double r3) {
            r0 = this;
            r0.<init>()
            r0.mLat = r1
            r0.mLng = r3
            return
    }

    public static androidx.car.app.model.CarLocation create(double r1, double r3) {
            androidx.car.app.model.CarLocation r0 = new androidx.car.app.model.CarLocation
            r0.<init>(r1, r3)
            return r0
    }

    public static androidx.car.app.model.CarLocation create(android.location.Location r4) {
            java.util.Objects.requireNonNull(r4)
            double r0 = r4.getLatitude()
            double r2 = r4.getLongitude()
            androidx.car.app.model.CarLocation r4 = create(r0, r2)
            return r4
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.car.app.model.CarLocation
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.CarLocation r8 = (androidx.car.app.model.CarLocation) r8
            double r3 = r7.mLat
            long r3 = java.lang.Double.doubleToLongBits(r3)
            double r5 = r8.mLat
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L2d
            double r3 = r7.mLng
            long r3 = java.lang.Double.doubleToLongBits(r3)
            double r7 = r8.mLng
            long r7 = java.lang.Double.doubleToLongBits(r7)
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 != 0) goto L2d
            return r0
        L2d:
            return r2
    }

    public double getLatitude() {
            r2 = this;
            double r0 = r2.mLat
            return r0
    }

    public double getLongitude() {
            r2 = this;
            double r0 = r2.mLng
            return r0
    }

    public int hashCode() {
            r3 = this;
            double r0 = r3.mLat
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            double r1 = r3.mLng
            java.lang.Double r3 = java.lang.Double.valueOf(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            double r1 = r3.getLatitude()
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            double r1 = r3.getLongitude()
            r0.append(r1)
            java.lang.String r3 = "]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
