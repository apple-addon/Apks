package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class EvStatus {
    private final androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEvChargePortConnected;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEvChargePortOpen;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private EvStatus() {
            r1 = this;
            r1.<init>()
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN
            r1.mEvChargePortOpen = r0
            r1.mEvChargePortConnected = r0
            return
    }

    public EvStatus(androidx.car.app.hardware.info.EvStatus.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.hardware.info.EvStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.hardware.info.EvStatus r5 = (androidx.car.app.hardware.info.EvStatus) r5
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r1 = r4.mEvChargePortConnected
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r3 = r5.mEvChargePortConnected
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L21
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r4 = r4.mEvChargePortOpen
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r5 = r5.mEvChargePortOpen
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Boolean> getEvChargePortConnected() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r0 = r0.mEvChargePortConnected
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Boolean> getEvChargePortOpen() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r0 = r0.mEvChargePortOpen
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r0 = r1.mEvChargePortOpen
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r1 = r1.mEvChargePortConnected
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ EV charge port open: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r1 = r2.mEvChargePortOpen
            r0.append(r1)
            java.lang.String r1 = ", EV charge port connected: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Boolean> r2 = r2.mEvChargePortConnected
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
