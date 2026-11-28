package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DistanceSpan extends androidx.car.app.model.CarSpan {
    private final androidx.car.app.model.Distance mDistance;

    private DistanceSpan() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mDistance = r0
            return
    }

    private DistanceSpan(androidx.car.app.model.Distance r1) {
            r0 = this;
            r0.<init>()
            r0.mDistance = r1
            return
    }

    public static androidx.car.app.model.DistanceSpan create(androidx.car.app.model.Distance r1) {
            androidx.car.app.model.DistanceSpan r0 = new androidx.car.app.model.DistanceSpan
            java.util.Objects.requireNonNull(r1)
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.DistanceSpan
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.DistanceSpan r2 = (androidx.car.app.model.DistanceSpan) r2
            androidx.car.app.model.Distance r1 = r1.mDistance
            androidx.car.app.model.Distance r2 = r2.mDistance
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public androidx.car.app.model.Distance getDistance() {
            r0 = this;
            androidx.car.app.model.Distance r0 = r0.mDistance
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.model.Distance r0 = r0.mDistance
            int r0 = java.util.Objects.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[distance: "
            r0.<init>(r1)
            androidx.car.app.model.Distance r2 = r2.mDistance
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
