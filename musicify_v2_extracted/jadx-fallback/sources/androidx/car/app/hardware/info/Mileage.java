package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Mileage {
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mDistanceDisplayUnit;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mOdometerMeters;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Mileage() {
            r1 = this;
            r1.<init>()
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT
            r1.mOdometerMeters = r0
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER
            r1.mDistanceDisplayUnit = r0
            return
    }

    public Mileage(androidx.car.app.hardware.info.Mileage.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.hardware.info.Mileage
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.hardware.info.Mileage r5 = (androidx.car.app.hardware.info.Mileage) r5
            androidx.car.app.hardware.common.CarValue r1 = r4.getOdometerMeters()
            androidx.car.app.hardware.common.CarValue r3 = r5.getOdometerMeters()
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L25
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r4 = r4.mDistanceDisplayUnit
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r5 = r5.mDistanceDisplayUnit
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L25
            return r0
        L25:
            return r2
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getDistanceDisplayUnit() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = r0.mDistanceDisplayUnit
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getOdometerMeters() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = r0.mOdometerMeters
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.car.app.hardware.common.CarValue r0 = r1.getOdometerMeters()
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r1 = r1.mDistanceDisplayUnit
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ odometer: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue r1 = r2.getOdometerMeters()
            r0.append(r1)
            java.lang.String r1 = ", distance display unit: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r2 = r2.mDistanceDisplayUnit
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
