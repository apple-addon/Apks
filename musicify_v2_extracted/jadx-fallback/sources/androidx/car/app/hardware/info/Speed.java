package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Speed {
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mDisplaySpeedMetersPerSecond;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mRawSpeedMetersPerSecond;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mSpeedDisplayUnit;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Speed() {
            r1 = this;
            r1.<init>()
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT
            r1.mRawSpeedMetersPerSecond = r0
            r1.mDisplaySpeedMetersPerSecond = r0
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER
            r1.mSpeedDisplayUnit = r0
            return
    }

    public Speed(androidx.car.app.hardware.info.Speed.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.hardware.info.Speed
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.hardware.info.Speed r5 = (androidx.car.app.hardware.info.Speed) r5
            androidx.car.app.hardware.common.CarValue r1 = r4.getRawSpeedMetersPerSecond()
            androidx.car.app.hardware.common.CarValue r3 = r5.getRawSpeedMetersPerSecond()
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L33
            androidx.car.app.hardware.common.CarValue r1 = r4.getDisplaySpeedMetersPerSecond()
            androidx.car.app.hardware.common.CarValue r3 = r5.getDisplaySpeedMetersPerSecond()
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L33
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r4 = r4.mSpeedDisplayUnit
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r5 = r5.mSpeedDisplayUnit
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L33
            return r0
        L33:
            return r2
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getDisplaySpeedMetersPerSecond() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = r0.mDisplaySpeedMetersPerSecond
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getRawSpeedMetersPerSecond() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = r0.mRawSpeedMetersPerSecond
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getSpeedDisplayUnit() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = r0.mSpeedDisplayUnit
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.car.app.hardware.common.CarValue r0 = r2.getRawSpeedMetersPerSecond()
            androidx.car.app.hardware.common.CarValue r1 = r2.getDisplaySpeedMetersPerSecond()
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r2 = r2.mSpeedDisplayUnit
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ raw speed: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue r1 = r2.getRawSpeedMetersPerSecond()
            r0.append(r1)
            java.lang.String r1 = ", display speed: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue r1 = r2.getDisplaySpeedMetersPerSecond()
            r0.append(r1)
            java.lang.String r1 = ", speed display unit: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r2 = r2.mSpeedDisplayUnit
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
