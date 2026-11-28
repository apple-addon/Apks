package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnergyProfile {
    public static final int EVCONNECTOR_TYPE_CHADEMO = 3;
    public static final int EVCONNECTOR_TYPE_COMBO_1 = 4;
    public static final int EVCONNECTOR_TYPE_COMBO_2 = 5;
    public static final int EVCONNECTOR_TYPE_GBT = 9;
    public static final int EVCONNECTOR_TYPE_GBT_DC = 10;
    public static final int EVCONNECTOR_TYPE_J1772 = 1;
    public static final int EVCONNECTOR_TYPE_MENNEKES = 2;
    public static final int EVCONNECTOR_TYPE_OTHER = 101;
    public static final int EVCONNECTOR_TYPE_SCAME = 11;
    public static final int EVCONNECTOR_TYPE_TESLA_HPWC = 7;
    public static final int EVCONNECTOR_TYPE_TESLA_ROADSTER = 6;
    public static final int EVCONNECTOR_TYPE_TESLA_SUPERCHARGER = 8;
    public static final int EVCONNECTOR_TYPE_UNKNOWN = 0;
    public static final int FUEL_TYPE_BIODIESEL = 5;
    public static final int FUEL_TYPE_CNG = 8;
    public static final int FUEL_TYPE_DIESEL_1 = 3;
    public static final int FUEL_TYPE_DIESEL_2 = 4;
    public static final int FUEL_TYPE_E85 = 6;
    public static final int FUEL_TYPE_ELECTRIC = 10;
    public static final int FUEL_TYPE_HYDROGEN = 11;
    public static final int FUEL_TYPE_LEADED = 2;
    public static final int FUEL_TYPE_LNG = 9;
    public static final int FUEL_TYPE_LPG = 7;
    public static final int FUEL_TYPE_OTHER = 12;
    public static final int FUEL_TYPE_UNKNOWN = 0;
    public static final int FUEL_TYPE_UNLEADED = 1;
    private final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> mEvConnectorTypes;
    private final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> mFuelTypes;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private EnergyProfile() {
            r1 = this;
            r1.<init>()
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER_LIST
            r1.mEvConnectorTypes = r0
            r1.mFuelTypes = r0
            return
    }

    public EnergyProfile(androidx.car.app.hardware.info.EnergyProfile.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.hardware.info.EnergyProfile
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.hardware.info.EnergyProfile r5 = (androidx.car.app.hardware.info.EnergyProfile) r5
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r1 = r4.mEvConnectorTypes
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r3 = r5.mEvConnectorTypes
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L21
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r4 = r4.mFuelTypes
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r5 = r5.mFuelTypes
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> getEvConnectorTypes() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r0 = r0.mEvConnectorTypes
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> getFuelTypes() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r0 = r0.mFuelTypes
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r0 = r1.mEvConnectorTypes
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r1 = r1.mFuelTypes
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ evConnectorTypes: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r1 = r2.mEvConnectorTypes
            r0.append(r1)
            java.lang.String r1 = ", fuelTypes: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> r2 = r2.mFuelTypes
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
