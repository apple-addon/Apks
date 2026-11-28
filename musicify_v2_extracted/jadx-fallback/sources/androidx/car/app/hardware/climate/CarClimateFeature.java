package androidx.car.app.hardware.climate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarClimateFeature {
    private final java.util.List<androidx.car.app.hardware.common.CarZone> mCarZones;
    private final int mFeature;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public CarClimateFeature(androidx.car.app.hardware.climate.CarClimateFeature.a r1) {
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
            r1 = 0
            if (r5 == 0) goto L2f
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<androidx.car.app.hardware.climate.CarClimateFeature> r3 = androidx.car.app.hardware.climate.CarClimateFeature.class
            if (r3 == r2) goto L10
            goto L2f
        L10:
            androidx.car.app.hardware.climate.CarClimateFeature r5 = (androidx.car.app.hardware.climate.CarClimateFeature) r5
            int r2 = r4.mFeature
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r5.mFeature
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2f
            java.util.List<androidx.car.app.hardware.common.CarZone> r4 = r4.mCarZones
            java.util.List<androidx.car.app.hardware.common.CarZone> r5 = r5.mCarZones
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L2f
            return r0
        L2f:
            return r1
    }

    public java.util.List<androidx.car.app.hardware.common.CarZone> getCarZones() {
            r0 = this;
            java.util.List<androidx.car.app.hardware.common.CarZone> r0 = r0.mCarZones
            return r0
    }

    public int getFeature() {
            r0 = this;
            int r0 = r0.mFeature
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.mFeature
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List<androidx.car.app.hardware.common.CarZone> r1 = r1.mCarZones
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ClimateProfileFeature{mFeature='"
            r0.<init>(r1)
            int r1 = r2.mFeature
            r0.append(r1)
            java.lang.String r1 = "', mCarZones="
            r0.append(r1)
            java.util.List<androidx.car.app.hardware.common.CarZone> r2 = r2.mCarZones
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
