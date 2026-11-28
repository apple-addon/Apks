package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DurationSpan extends androidx.car.app.model.CarSpan {
    private final long mDurationSeconds;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static androidx.car.app.model.DurationSpan a(java.time.Duration r3) {
                androidx.car.app.model.DurationSpan r0 = new androidx.car.app.model.DurationSpan
                java.util.Objects.requireNonNull(r3)
                long r1 = r3.getSeconds()
                r0.<init>(r1)
                return r0
        }
    }

    private DurationSpan() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mDurationSeconds = r0
            return
    }

    public DurationSpan(long r1) {
            r0 = this;
            r0.<init>()
            r0.mDurationSeconds = r1
            return
    }

    public static androidx.car.app.model.DurationSpan create(long r1) {
            androidx.car.app.model.DurationSpan r0 = new androidx.car.app.model.DurationSpan
            r0.<init>(r1)
            return r0
    }

    public static androidx.car.app.model.DurationSpan create(java.time.Duration r0) {
            androidx.car.app.model.DurationSpan r0 = androidx.car.app.model.DurationSpan.a.a(r0)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof androidx.car.app.model.DurationSpan
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.DurationSpan r6 = (androidx.car.app.model.DurationSpan) r6
            long r3 = r5.mDurationSeconds
            long r5 = r6.mDurationSeconds
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L15
            return r0
        L15:
            return r2
    }

    @android.annotation.SuppressLint({"MethodNameUnits"})
    public long getDurationSeconds() {
            r2 = this;
            long r0 = r2.mDurationSeconds
            return r0
    }

    public int hashCode() {
            r4 = this;
            long r0 = r4.mDurationSeconds
            r4 = 32
            long r2 = r0 >>> r4
            long r0 = r0 ^ r2
            int r4 = (int) r0
            return r4
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[seconds: "
            r0.<init>(r1)
            long r1 = r3.mDurationSeconds
            java.lang.String r3 = "]"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
