package F5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3880d;

    static {
            F5.b r0 = new F5.b
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            return
    }

    public b(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f3877a = r1
            r0.f3878b = r2
            r0.f3879c = r3
            r0.f3880d = r4
            if (r1 > r3) goto L22
            if (r2 > r4) goto L10
            return
        L10:
            java.lang.String r0 = "top must be less than or equal to bottom, top: "
            java.lang.String r1 = ", bottom: "
            java.lang.String r0 = J3.r.d(r2, r4, r0, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L22:
            java.lang.String r0 = "Left must be less than or equal to right, left: "
            java.lang.String r2 = ", right: "
            java.lang.String r0 = J3.r.d(r1, r3, r0, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public b(android.graphics.Rect r4) {
            r3 = this;
            int r0 = r4.left
            int r1 = r4.top
            int r2 = r4.right
            int r4 = r4.bottom
            r3.<init>(r0, r1, r2, r4)
            return
    }

    public final int a() {
            r1 = this;
            int r0 = r1.f3880d
            int r1 = r1.f3878b
            int r0 = r0 - r1
            return r0
    }

    public final int b() {
            r1 = this;
            int r0 = r1.f3879c
            int r1 = r1.f3877a
            int r0 = r0 - r1
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            if (r5 == 0) goto Lb
            java.lang.Class r1 = r5.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<F5.b> r2 = F5.b.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.window.core.Bounds"
            kotlin.jvm.internal.l.e(r5, r1)
            F5.b r5 = (F5.b) r5
            int r1 = r4.f3877a
            int r3 = r5.f3877a
            if (r1 == r3) goto L24
            return r2
        L24:
            int r1 = r4.f3878b
            int r3 = r5.f3878b
            if (r1 == r3) goto L2b
            return r2
        L2b:
            int r1 = r4.f3879c
            int r3 = r5.f3879c
            if (r1 == r3) goto L32
            return r2
        L32:
            int r4 = r4.f3880d
            int r5 = r5.f3880d
            if (r4 == r5) goto L39
            return r2
        L39:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f3877a
            int r0 = r0 * 31
            int r1 = r2.f3878b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f3879c
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.f3880d
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<F5.b> r1 = F5.b.class
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = " { ["
            r0.append(r1)
            int r1 = r3.f3877a
            r0.append(r1)
            r1 = 44
            r0.append(r1)
            int r2 = r3.f3878b
            r0.append(r2)
            r0.append(r1)
            int r2 = r3.f3879c
            r0.append(r2)
            r0.append(r1)
            int r3 = r3.f3880d
            java.lang.String r1 = "] }"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }
}
