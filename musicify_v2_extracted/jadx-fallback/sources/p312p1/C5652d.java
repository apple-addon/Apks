package p312p1;

/* JADX INFO: renamed from: p1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5652d extends Aj.C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static p312p1.C5652d f67893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final K1.g f67894f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final K1.g f67895g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p507z1.Q f67896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p447w1.y f67897d;

    static {
            K1.g r0 = K1.g.Rtl
            p312p1.C5652d.f67894f = r0
            K1.g r0 = K1.g.Ltr
            p312p1.C5652d.f67895g = r0
            return
    }

    @Override // Aj.C
    public final int[] e(int r6) {
            r5 = this;
            java.lang.String r0 = r5.g()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            java.lang.String r0 = r5.g()
            int r0 = r0.length()
            if (r6 < r0) goto L17
            return r1
        L17:
            w1.y r0 = r5.f67897d     // Catch: java.lang.IllegalStateException -> L99
            if (r0 == 0) goto L93
            U0.d r0 = r0.g()     // Catch: java.lang.IllegalStateException -> L99
            float r2 = r0.f21748d     // Catch: java.lang.IllegalStateException -> L99
            float r0 = r0.f21746b     // Catch: java.lang.IllegalStateException -> L99
            float r2 = r2 - r0
            int r0 = java.lang.Math.round(r2)     // Catch: java.lang.IllegalStateException -> L99
            if (r6 <= 0) goto L2b
            goto L2c
        L2b:
            r6 = 0
        L2c:
            z1.Q r2 = r5.f67896c
            java.lang.String r3 = "layoutResult"
            if (r2 == 0) goto L8f
            z1.s r2 = r2.f86314b
            int r2 = r2.d(r6)
            z1.Q r4 = r5.f67896c
            if (r4 == 0) goto L8b
            z1.s r4 = r4.f86314b
            float r2 = r4.f(r2)
            float r0 = (float) r0
            float r2 = r2 + r0
            z1.Q r0 = r5.f67896c
            if (r0 == 0) goto L87
            if (r0 == 0) goto L83
            z1.s r0 = r0.f86314b
            int r4 = r0.f86402f
            int r4 = r4 + (-1)
            float r0 = r0.f(r4)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L69
            z1.Q r0 = r5.f67896c
            if (r0 == 0) goto L65
            z1.s r0 = r0.f86314b
            int r0 = r0.e(r2)
        L62:
            int r0 = r0 + (-1)
            goto L72
        L65:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L69:
            z1.Q r0 = r5.f67896c
            if (r0 == 0) goto L7f
            z1.s r0 = r0.f86314b
            int r0 = r0.f86402f
            goto L62
        L72:
            K1.g r1 = p312p1.C5652d.f67895g
            int r0 = r5.j(r0, r1)
            int r0 = r0 + 1
            int[] r5 = r5.f(r6, r0)
            return r5
        L7f:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L83:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L87:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L8b:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L8f:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L93:
            java.lang.String r5 = "node"
            kotlin.jvm.internal.l.m(r5)     // Catch: java.lang.IllegalStateException -> L99
            throw r1     // Catch: java.lang.IllegalStateException -> L99
        L99:
            return r1
    }

    @Override // Aj.C
    public final int[] h(int r6) {
            r5 = this;
            java.lang.String r0 = r5.g()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            if (r6 > 0) goto Lf
            return r1
        Lf:
            w1.y r0 = r5.f67897d     // Catch: java.lang.IllegalStateException -> L80
            if (r0 == 0) goto L7a
            U0.d r0 = r0.g()     // Catch: java.lang.IllegalStateException -> L80
            float r2 = r0.f21748d     // Catch: java.lang.IllegalStateException -> L80
            float r0 = r0.f21746b     // Catch: java.lang.IllegalStateException -> L80
            float r2 = r2 - r0
            int r0 = java.lang.Math.round(r2)     // Catch: java.lang.IllegalStateException -> L80
            java.lang.String r2 = r5.g()
            int r2 = r2.length()
            if (r2 <= r6) goto L2b
            goto L2c
        L2b:
            r6 = r2
        L2c:
            z1.Q r2 = r5.f67896c
            java.lang.String r3 = "layoutResult"
            if (r2 == 0) goto L76
            z1.s r2 = r2.f86314b
            int r2 = r2.d(r6)
            z1.Q r4 = r5.f67896c
            if (r4 == 0) goto L72
            z1.s r4 = r4.f86314b
            float r4 = r4.f(r2)
            float r0 = (float) r0
            float r4 = r4 - r0
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L58
            z1.Q r0 = r5.f67896c
            if (r0 == 0) goto L54
            z1.s r0 = r0.f86314b
            int r0 = r0.e(r4)
            goto L59
        L54:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L58:
            r0 = 0
        L59:
            java.lang.String r1 = r5.g()
            int r1 = r1.length()
            if (r6 != r1) goto L67
            if (r0 >= r2) goto L67
            int r0 = r0 + 1
        L67:
            K1.g r1 = p312p1.C5652d.f67894f
            int r0 = r5.j(r0, r1)
            int[] r5 = r5.f(r0, r6)
            return r5
        L72:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L76:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L7a:
            java.lang.String r5 = "node"
            kotlin.jvm.internal.l.m(r5)     // Catch: java.lang.IllegalStateException -> L80
            throw r1     // Catch: java.lang.IllegalStateException -> L80
        L80:
            return r1
    }

    public final int j(int r5, K1.g r6) {
            r4 = this;
            z1.Q r0 = r4.f67896c
            r1 = 0
            java.lang.String r2 = "layoutResult"
            if (r0 == 0) goto L38
            int r0 = r0.h(r5)
            z1.Q r3 = r4.f67896c
            if (r3 == 0) goto L34
            K1.g r0 = r3.i(r0)
            if (r6 == r0) goto L22
            z1.Q r4 = r4.f67896c
            if (r4 == 0) goto L1e
            int r4 = r4.h(r5)
            return r4
        L1e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L22:
            z1.Q r4 = r4.f67896c
            if (r4 == 0) goto L30
            z1.s r4 = r4.f86314b
            r6 = 0
            int r4 = r4.c(r5, r6)
            int r4 = r4 + (-1)
            return r4
        L30:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L34:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L38:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }
}
