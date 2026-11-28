package androidx.car.app.hardware.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarValue<T> {
    public static final int STATUS_SUCCESS = 1;
    public static final int STATUS_UNAVAILABLE = 3;
    public static final int STATUS_UNIMPLEMENTED = 2;
    public static final int STATUS_UNKNOWN = 0;
    public static final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> UNIMPLEMENTED_FLOAT_LIST = null;
    public static final androidx.car.app.hardware.common.CarValue<java.lang.Integer> UNIMPLEMENTED_INTEGER = null;
    public static final androidx.car.app.hardware.common.CarValue<java.lang.Boolean> UNKNOWN_BOOLEAN = null;
    public static final androidx.car.app.hardware.common.CarValue<java.lang.Float> UNKNOWN_FLOAT = null;
    public static final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> UNKNOWN_FLOAT_LIST = null;
    public static final androidx.car.app.hardware.common.CarValue<java.lang.Integer> UNKNOWN_INTEGER = null;
    public static final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> UNKNOWN_INTEGER_LIST = null;
    public static final androidx.car.app.hardware.common.CarValue<java.lang.String> UNKNOWN_STRING = null;
    private final java.util.List<androidx.car.app.hardware.common.CarZone> mCarZones;
    private final int mStatus;
    private final long mTimestampMillis;
    private final T mValue;

    static {
            androidx.car.app.hardware.common.CarValue r0 = unimplemented()
            androidx.car.app.hardware.common.CarValue.UNIMPLEMENTED_INTEGER = r0
            androidx.car.app.hardware.common.CarValue r0 = unknown()
            androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER = r0
            androidx.car.app.hardware.common.CarValue r0 = unknown()
            androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN = r0
            androidx.car.app.hardware.common.CarValue r0 = unknown()
            androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT = r0
            androidx.car.app.hardware.common.CarValue r0 = unknown()
            androidx.car.app.hardware.common.CarValue.UNKNOWN_STRING = r0
            androidx.car.app.hardware.common.CarValue r0 = unimplemented()
            androidx.car.app.hardware.common.CarValue.UNIMPLEMENTED_FLOAT_LIST = r0
            androidx.car.app.hardware.common.CarValue r0 = unknown()
            androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT_LIST = r0
            androidx.car.app.hardware.common.CarValue r0 = unknown()
            androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER_LIST = r0
            return
    }

    private CarValue() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mValue = r0
            r0 = 0
            r2.mTimestampMillis = r0
            r0 = 0
            r2.mStatus = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r2.mCarZones = r0
            return
    }

    public CarValue(T r1, long r2, int r4) {
            r0 = this;
            r0.<init>()
            r0.mValue = r1
            r0.mTimestampMillis = r2
            r0.mStatus = r4
            androidx.car.app.hardware.common.CarZone r1 = androidx.car.app.hardware.common.CarZone.CAR_ZONE_GLOBAL
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r0.mCarZones = r1
            return
    }

    public CarValue(T r1, long r2, int r4, java.util.List<androidx.car.app.hardware.common.CarZone> r5) {
            r0 = this;
            r0.<init>()
            r0.mValue = r1
            r0.mTimestampMillis = r2
            r0.mStatus = r4
            r0.mCarZones = r5
            return
    }

    private static <T> androidx.car.app.hardware.common.CarValue<T> unimplemented() {
            androidx.car.app.hardware.common.CarValue r0 = new androidx.car.app.hardware.common.CarValue
            r1 = 0
            r3 = 2
            r4 = 0
            r0.<init>(r4, r1, r3)
            return r0
    }

    private static <T> androidx.car.app.hardware.common.CarValue<T> unknown() {
            androidx.car.app.hardware.common.CarValue r0 = new androidx.car.app.hardware.common.CarValue
            r1 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r4, r1, r3)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.car.app.hardware.common.CarValue
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.hardware.common.CarValue r8 = (androidx.car.app.hardware.common.CarValue) r8
            T r1 = r7.mValue
            T r3 = r8.mValue
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2f
            long r3 = r7.mTimestampMillis
            long r5 = r8.mTimestampMillis
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L2f
            int r1 = r7.mStatus
            int r3 = r8.mStatus
            if (r1 != r3) goto L2f
            java.util.List<androidx.car.app.hardware.common.CarZone> r7 = r7.mCarZones
            java.util.List<androidx.car.app.hardware.common.CarZone> r8 = r8.mCarZones
            boolean r7 = java.util.Objects.equals(r7, r8)
            if (r7 == 0) goto L2f
            return r0
        L2f:
            return r2
    }

    public java.util.List<androidx.car.app.hardware.common.CarZone> getCarZones() {
            r2 = this;
            int r0 = r2.mStatus
            r1 = 2
            if (r0 != r1) goto L8
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
        L8:
            java.util.List<androidx.car.app.hardware.common.CarZone> r2 = r2.mCarZones
            return r2
    }

    public int getStatus() {
            r0 = this;
            int r0 = r0.mStatus
            return r0
    }

    public long getTimestampMillis() {
            r2 = this;
            long r0 = r2.mTimestampMillis
            return r0
    }

    public T getValue() {
            r0 = this;
            T r0 = r0.mValue
            return r0
    }

    public int hashCode() {
            r3 = this;
            T r0 = r3.mValue
            long r1 = r3.mTimestampMillis
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            int r2 = r3.mStatus
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.util.List<androidx.car.app.hardware.common.CarZone> r3 = r3.mCarZones
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[value: "
            r0.<init>(r1)
            T r1 = r3.mValue
            r0.append(r1)
            java.lang.String r1 = ", timestamp: "
            r0.append(r1)
            long r1 = r3.mTimestampMillis
            r0.append(r1)
            java.lang.String r1 = ", Status: "
            r0.append(r1)
            int r1 = r3.mStatus
            r0.append(r1)
            java.lang.String r1 = ", CarZones: "
            r0.append(r1)
            java.util.List<androidx.car.app.hardware.common.CarZone> r3 = r3.mCarZones
            r0.append(r3)
            java.lang.String r3 = "]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
