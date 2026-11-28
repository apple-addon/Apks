package p251m0;

/* JADX INFO: renamed from: m0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5425e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p251m0.C5425e f64694f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f64696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f64697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K1.g f64698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f64699e;

    static {
            m0.e r0 = new m0.e
            K1.g r5 = K1.g.Ltr
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r4 = 0
            r1 = 0
            r6 = 0
            r0.<init>(r1, r2, r4, r5, r6)
            p251m0.C5425e.f64694f = r0
            return
    }

    public C5425e(boolean r1, long r2, float r4, K1.g r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f64695a = r1
            r0.f64696b = r2
            r0.f64697c = r4
            r0.f64698d = r5
            r0.f64699e = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L36
        L3:
            boolean r0 = r5 instanceof p251m0.C5425e
            if (r0 != 0) goto L8
            goto L34
        L8:
            m0.e r5 = (p251m0.C5425e) r5
            boolean r0 = r5.f64695a
            boolean r1 = r4.f64695a
            if (r1 == r0) goto L11
            goto L34
        L11:
            long r0 = r4.f64696b
            long r2 = r5.f64696b
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L1c
            goto L34
        L1c:
            float r0 = r4.f64697c
            float r1 = r5.f64697c
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L27
            goto L34
        L27:
            K1.g r0 = r4.f64698d
            K1.g r1 = r5.f64698d
            if (r0 == r1) goto L2e
            goto L34
        L2e:
            boolean r4 = r4.f64699e
            boolean r5 = r5.f64699e
            if (r4 == r5) goto L36
        L34:
            r4 = 0
            return r4
        L36:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r4 = this;
            boolean r0 = r4.f64695a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f64696b
            int r0 = F9.h.b(r0, r1, r2)
            float r2 = r4.f64697c
            int r0 = F9.g.b(r2, r0, r1)
            K1.g r2 = r4.f64698d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r4 = r4.f64699e
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r2
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextFieldHandleState(visible="
            r0.<init>(r1)
            boolean r1 = r3.f64695a
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f64696b
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", lineHeight="
            r0.append(r1)
            float r1 = r3.f64697c
            r0.append(r1)
            java.lang.String r1 = ", direction="
            r0.append(r1)
            K1.g r1 = r3.f64698d
            r0.append(r1)
            java.lang.String r1 = ", handlesCrossed="
            r0.append(r1)
            boolean r3 = r3.f64699e
            r1 = 41
            java.lang.String r3 = I8.a.a(r0, r3, r1)
            return r3
    }
}
