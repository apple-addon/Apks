package p312p1;

/* JADX INFO: renamed from: p1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5649c extends Aj.C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p312p1.C5649c f67887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final K1.g f67888e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final K1.g f67889f = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p507z1.Q f67890c;

    static {
            K1.g r0 = K1.g.Rtl
            p312p1.C5649c.f67888e = r0
            K1.g r0 = K1.g.Ltr
            p312p1.C5649c.f67889f = r0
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
            K1.g r0 = p312p1.C5649c.f67888e
            java.lang.String r2 = "layoutResult"
            if (r6 >= 0) goto L2d
            z1.Q r6 = r5.f67890c
            if (r6 == 0) goto L29
            z1.s r6 = r6.f86314b
            r3 = 0
            int r6 = r6.d(r3)
            goto L41
        L29:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L2d:
            z1.Q r3 = r5.f67890c
            if (r3 == 0) goto L61
            z1.s r3 = r3.f86314b
            int r3 = r3.d(r6)
            int r4 = r5.j(r3, r0)
            if (r4 != r6) goto L3f
            r6 = r3
            goto L41
        L3f:
            int r6 = r3 + 1
        L41:
            z1.Q r3 = r5.f67890c
            if (r3 == 0) goto L5d
            z1.s r2 = r3.f86314b
            int r2 = r2.f86402f
            if (r6 < r2) goto L4c
            return r1
        L4c:
            int r0 = r5.j(r6, r0)
            K1.g r1 = p312p1.C5649c.f67889f
            int r6 = r5.j(r6, r1)
            int r6 = r6 + 1
            int[] r5 = r5.f(r0, r6)
            return r5
        L5d:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L61:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // Aj.C
    public final int[] h(int r5) {
            r4 = this;
            java.lang.String r0 = r4.g()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            if (r5 > 0) goto Lf
            return r1
        Lf:
            java.lang.String r0 = r4.g()
            int r0 = r0.length()
            K1.g r2 = p312p1.C5649c.f67889f
            java.lang.String r3 = "layoutResult"
            if (r5 <= r0) goto L34
            z1.Q r5 = r4.f67890c
            if (r5 == 0) goto L30
            java.lang.String r0 = r4.g()
            int r0 = r0.length()
            z1.s r5 = r5.f86314b
            int r5 = r5.d(r0)
            goto L4a
        L30:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L34:
            z1.Q r0 = r4.f67890c
            if (r0 == 0) goto L5e
            z1.s r0 = r0.f86314b
            int r0 = r0.d(r5)
            int r3 = r4.j(r0, r2)
            int r3 = r3 + 1
            if (r3 != r5) goto L48
            r5 = r0
            goto L4a
        L48:
            int r5 = r0 + (-1)
        L4a:
            if (r5 >= 0) goto L4d
            return r1
        L4d:
            K1.g r0 = p312p1.C5649c.f67888e
            int r0 = r4.j(r5, r0)
            int r5 = r4.j(r5, r2)
            int r5 = r5 + 1
            int[] r4 = r4.f(r0, r5)
            return r4
        L5e:
            kotlin.jvm.internal.l.m(r3)
            throw r1
    }

    public final int j(int r5, K1.g r6) {
            r4 = this;
            z1.Q r0 = r4.f67890c
            r1 = 0
            java.lang.String r2 = "layoutResult"
            if (r0 == 0) goto L38
            int r0 = r0.h(r5)
            z1.Q r3 = r4.f67890c
            if (r3 == 0) goto L34
            K1.g r0 = r3.i(r0)
            if (r6 == r0) goto L22
            z1.Q r4 = r4.f67890c
            if (r4 == 0) goto L1e
            int r4 = r4.h(r5)
            return r4
        L1e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L22:
            z1.Q r4 = r4.f67890c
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
