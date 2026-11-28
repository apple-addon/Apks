package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarIconSpan extends androidx.car.app.model.CarSpan {
    public static final int ALIGN_BASELINE = 1;
    public static final int ALIGN_BOTTOM = 0;
    public static final int ALIGN_CENTER = 2;
    private final int mAlignment;
    private final androidx.car.app.model.CarIcon mIcon;

    private CarIconSpan() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mIcon = r0
            r0 = 1
            r1.mAlignment = r0
            return
    }

    private CarIconSpan(androidx.car.app.model.CarIcon r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.mIcon = r1
            r0.mAlignment = r2
            return
    }

    private static java.lang.String alignmentToString(int r1) {
            if (r1 == 0) goto L11
            r0 = 1
            if (r1 == r0) goto Le
            r0 = 2
            if (r1 == r0) goto Lb
            java.lang.String r1 = "unknown"
            return r1
        Lb:
            java.lang.String r1 = "center"
            return r1
        Le:
            java.lang.String r1 = "baseline"
            return r1
        L11:
            java.lang.String r1 = "bottom"
            return r1
    }

    public static androidx.car.app.model.CarIconSpan create(androidx.car.app.model.CarIcon r1) {
            r0 = 1
            androidx.car.app.model.CarIconSpan r1 = create(r1, r0)
            return r1
    }

    public static androidx.car.app.model.CarIconSpan create(androidx.car.app.model.CarIcon r1, int r2) {
            y.b r0 = p485y.b.f84176b
            r0.a(r1)
            r0 = 1
            if (r2 == r0) goto L1a
            if (r2 == 0) goto L1a
            r0 = 2
            if (r2 != r0) goto Le
            goto L1a
        Le:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid alignment value: "
            java.lang.String r2 = F9.c.a(r2, r0)
            r1.<init>(r2)
            throw r1
        L1a:
            androidx.car.app.model.CarIconSpan r0 = new androidx.car.app.model.CarIconSpan
            java.util.Objects.requireNonNull(r1)
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.CarIconSpan
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.CarIconSpan r2 = (androidx.car.app.model.CarIconSpan) r2
            androidx.car.app.model.CarIcon r1 = r1.mIcon
            androidx.car.app.model.CarIcon r2 = r2.mIcon
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public int getAlignment() {
            r0 = this;
            int r0 = r0.mAlignment
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            int r0 = java.util.Objects.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[icon: "
            r0.<init>(r1)
            androidx.car.app.model.CarIcon r1 = r2.mIcon
            r0.append(r1)
            java.lang.String r1 = ", alignment: "
            r0.append(r1)
            int r2 = r2.mAlignment
            java.lang.String r2 = alignmentToString(r2)
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
