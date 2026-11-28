package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ForegroundCarColorSpan extends androidx.car.app.model.CarSpan {
    private final androidx.car.app.model.CarColor mCarColor;

    private ForegroundCarColorSpan() {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.CarColor r0 = androidx.car.app.model.CarColor.DEFAULT
            r1.mCarColor = r0
            return
    }

    private ForegroundCarColorSpan(androidx.car.app.model.CarColor r1) {
            r0 = this;
            r0.<init>()
            r0.mCarColor = r1
            return
    }

    public static androidx.car.app.model.ForegroundCarColorSpan create(androidx.car.app.model.CarColor r3) {
            y.a r0 = p485y.a.f84174b
            r0.getClass()
            int r1 = r3.getType()
            java.util.HashSet<java.lang.Integer> r0 = r0.f84175a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L1b
            androidx.car.app.model.ForegroundCarColorSpan r0 = new androidx.car.app.model.ForegroundCarColorSpan
            r0.<init>(r3)
            return r0
        L1b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Car color type is not allowed: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.ForegroundCarColorSpan
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.ForegroundCarColorSpan r2 = (androidx.car.app.model.ForegroundCarColorSpan) r2
            androidx.car.app.model.CarColor r1 = r1.mCarColor
            androidx.car.app.model.CarColor r2 = r2.mCarColor
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public androidx.car.app.model.CarColor getColor() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mCarColor
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mCarColor
            int r0 = java.util.Objects.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[color: "
            r0.<init>(r1)
            androidx.car.app.model.CarColor r2 = r2.mCarColor
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
