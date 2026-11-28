package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarHardwareLocation {
    public static final androidx.car.app.hardware.common.CarValue<android.location.Location> UNIMPLEMENTED_LOCATION = null;
    public static final androidx.car.app.hardware.common.CarValue<android.location.Location> UNKNOWN_LOCATION = null;
    private final androidx.car.app.hardware.common.CarValue<android.location.Location> mLocation;

    static {
            androidx.car.app.hardware.common.CarValue r0 = new androidx.car.app.hardware.common.CarValue
            r1 = 2
            r2 = 0
            r3 = 0
            r0.<init>(r2, r3, r1)
            androidx.car.app.hardware.info.CarHardwareLocation.UNIMPLEMENTED_LOCATION = r0
            androidx.car.app.hardware.common.CarValue r0 = new androidx.car.app.hardware.common.CarValue
            r1 = 0
            r0.<init>(r2, r3, r1)
            androidx.car.app.hardware.info.CarHardwareLocation.UNKNOWN_LOCATION = r0
            return
    }

    private CarHardwareLocation() {
            r1 = this;
            r1.<init>()
            androidx.car.app.hardware.common.CarValue<android.location.Location> r0 = androidx.car.app.hardware.info.CarHardwareLocation.UNKNOWN_LOCATION
            r1.mLocation = r0
            return
    }

    public CarHardwareLocation(androidx.car.app.hardware.common.CarValue<android.location.Location> r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.mLocation = r1
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.hardware.info.CarHardwareLocation
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.hardware.info.CarHardwareLocation r2 = (androidx.car.app.hardware.info.CarHardwareLocation) r2
            androidx.car.app.hardware.common.CarValue<android.location.Location> r1 = r1.mLocation
            androidx.car.app.hardware.common.CarValue<android.location.Location> r2 = r2.mLocation
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public androidx.car.app.hardware.common.CarValue<android.location.Location> getLocation() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<android.location.Location> r0 = r0.mLocation
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<android.location.Location> r0 = r0.mLocation
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ location: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue<android.location.Location> r2 = r2.mLocation
            r0.append(r2)
            java.lang.String r2 = " ]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
