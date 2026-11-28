package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Accelerometer {
    private final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> mForces;

    private Accelerometer() {
            r1 = this;
            r1.<init>()
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT_LIST
            r1.mForces = r0
            return
    }

    public Accelerometer(androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.mForces = r1
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.hardware.info.Accelerometer
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.hardware.info.Accelerometer r2 = (androidx.car.app.hardware.info.Accelerometer) r2
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> r1 = r1.mForces
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> r2 = r2.mForces
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> getForces() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> r0 = r0.mForces
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> r0 = r0.mForces
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ forces: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> r2 = r2.mForces
            r0.append(r2)
            java.lang.String r2 = " ]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
