package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I3.w0 f7176c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7178b;

    static {
            I3.w0 r0 = new I3.w0
            r1 = 0
            r0.<init>(r1, r1)
            I3.w0.f7176c = r0
            return
    }

    public w0(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f7177a = r1
            r0.f7178b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L1f
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<I3.w0> r3 = I3.w0.class
            if (r3 == r2) goto L10
            goto L1f
        L10:
            I3.w0 r5 = (I3.w0) r5
            int r2 = r4.f7177a
            int r3 = r5.f7177a
            if (r2 != r3) goto L1f
            boolean r4 = r4.f7178b
            boolean r5 = r5.f7178b
            if (r4 != r5) goto L1f
            return r0
        L1f:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f7177a
            int r0 = r0 << 1
            boolean r1 = r1.f7178b
            int r0 = r0 + r1
            return r0
    }
}
