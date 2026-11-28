package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Model {
    private final androidx.car.app.hardware.common.CarValue<java.lang.String> mManufacturer;
    private final androidx.car.app.hardware.common.CarValue<java.lang.String> mName;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mYear;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Model() {
            r1 = this;
            r1.<init>()
            androidx.car.app.hardware.common.CarValue<java.lang.String> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_STRING
            r1.mName = r0
            r1.mManufacturer = r0
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER
            r1.mYear = r0
            return
    }

    public Model(androidx.car.app.hardware.info.Model.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.hardware.info.Model
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.hardware.info.Model r5 = (androidx.car.app.hardware.info.Model) r5
            androidx.car.app.hardware.common.CarValue<java.lang.String> r1 = r4.mName
            androidx.car.app.hardware.common.CarValue<java.lang.String> r3 = r5.mName
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r1 = r4.mYear
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r3 = r5.mYear
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            androidx.car.app.hardware.common.CarValue<java.lang.String> r4 = r4.mManufacturer
            androidx.car.app.hardware.common.CarValue<java.lang.String> r5 = r5.mManufacturer
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L2b
            return r0
        L2b:
            return r2
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.String> getManufacturer() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.String> r0 = r0.mManufacturer
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.String> getName() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.String> r0 = r0.mName
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getYear() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = r0.mYear
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.String> r0 = r2.mName
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r1 = r2.mYear
            androidx.car.app.hardware.common.CarValue<java.lang.String> r2 = r2.mManufacturer
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ name: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.String> r1 = r2.mName
            r0.append(r1)
            java.lang.String r1 = ", year: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r1 = r2.mYear
            r0.append(r1)
            java.lang.String r1 = ", manufacturer: "
            r0.append(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.String> r2 = r2.mManufacturer
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
