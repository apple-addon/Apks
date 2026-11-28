package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnergyLevel {
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mBatteryPercent;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mDistanceDisplayUnit;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEnergyIsLow;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mFuelPercent;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mFuelVolumeDisplayUnit;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mRangeRemainingMeters;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private EnergyLevel() {
            r2 = this;
            r2.<init>()
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT
            r2.mBatteryPercent = r0
            r2.mFuelPercent = r0
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r1 = androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN
            r2.mEnergyIsLow = r1
            r2.mRangeRemainingMeters = r0
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER
            r2.mDistanceDisplayUnit = r0
            r2.mFuelVolumeDisplayUnit = r0
            return
    }

    public EnergyLevel(androidx.car.app.hardware.info.EnergyLevel.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.hardware.info.EnergyLevel
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.hardware.info.EnergyLevel r5 = (androidx.car.app.hardware.info.EnergyLevel) r5
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r1 = r4.mBatteryPercent
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r3 = r5.mBatteryPercent
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4d
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r1 = r4.mFuelPercent
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r3 = r5.mFuelPercent
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4d
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r1 = r4.mEnergyIsLow
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r3 = r5.mEnergyIsLow
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4d
            androidx.car.app.hardware.common.CarValue r1 = r4.getRangeRemainingMeters()
            androidx.car.app.hardware.common.CarValue r3 = r5.getRangeRemainingMeters()
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4d
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r1 = r4.mDistanceDisplayUnit
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r3 = r5.mDistanceDisplayUnit
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4d
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r4 = r4.mFuelVolumeDisplayUnit
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r5 = r5.mFuelVolumeDisplayUnit
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L4d
            return r0
        L4d:
            return r2
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getBatteryPercent() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = r0.mBatteryPercent
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getDistanceDisplayUnit() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = r0.mDistanceDisplayUnit
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Boolean> getEnergyIsLow() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r0 = r0.mEnergyIsLow
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getFuelPercent() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = r0.mFuelPercent
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getFuelVolumeDisplayUnit() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = r0.mFuelVolumeDisplayUnit
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getRangeRemainingMeters() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = r0.mRangeRemainingMeters
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r6 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r0 = r6.mBatteryPercent
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r1 = r6.mFuelPercent
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r2 = r6.mEnergyIsLow
            androidx.car.app.hardware.common.CarValue r3 = r6.getRangeRemainingMeters()
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r4 = r6.mDistanceDisplayUnit
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r5 = r6.mFuelVolumeDisplayUnit
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            int r6 = java.util.Objects.hash(r6)
            return r6
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ battery percent: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r1 = r2.mBatteryPercent
            r0.append(r1)
            java.lang.String r1 = ", fuel percent: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Float> r1 = r2.mFuelPercent
            r0.append(r1)
            java.lang.String r1 = ", energyIsLow: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r1 = r2.mEnergyIsLow
            r0.append(r1)
            java.lang.String r1 = ", range remaining: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue r1 = r2.getRangeRemainingMeters()
            r0.append(r1)
            java.lang.String r1 = ", distance display unit: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r1 = r2.mDistanceDisplayUnit
            r0.append(r1)
            java.lang.String r1 = ", fuel volume display unit: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r2 = r2.mFuelVolumeDisplayUnit
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
