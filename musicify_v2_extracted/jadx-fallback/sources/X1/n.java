package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements X1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f25464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f25465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f25466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f25467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f25468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f25469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f25470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f25471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25474k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f25475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f25476n;

    @Override // X1.m
    public final float a() {
            r1 = this;
            boolean r0 = r1.f25474k
            if (r0 == 0) goto Lc
            float r0 = r1.f25476n
            float r1 = r1.c(r0)
            float r1 = -r1
            return r1
        Lc:
            float r0 = r1.f25476n
            float r1 = r1.c(r0)
            return r1
    }

    @Override // X1.m
    public final boolean b() {
            r2 = this;
            float r0 = r2.a()
            r1 = 925353388(0x3727c5ac, float:1.0E-5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1a
            float r0 = r2.f25472i
            float r2 = r2.f25475m
            float r0 = r0 - r2
            float r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 >= 0) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final float c(float r4) {
            r3 = this;
            float r0 = r3.f25467d
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 > 0) goto Lf
            float r1 = r3.f25464a
            float r3 = r3.f25465b
            float r3 = r3 - r1
            float r3 = r3 * r4
            float r3 = r3 / r0
            float r3 = r3 + r1
            return r3
        Lf:
            int r1 = r3.f25473j
            r2 = 1
            if (r1 != r2) goto L15
            goto L36
        L15:
            float r4 = r4 - r0
            float r0 = r3.f25468e
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L25
            float r1 = r3.f25465b
            float r3 = r3.f25466c
            float r3 = r3 - r1
            float r3 = r3 * r4
            float r3 = r3 / r0
            float r3 = r3 + r1
            return r3
        L25:
            r2 = 2
            if (r1 != r2) goto L29
            goto L36
        L29:
            float r4 = r4 - r0
            float r0 = r3.f25469f
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 >= 0) goto L36
            float r3 = r3.f25466c
            float r4 = r4 * r3
            float r4 = r4 / r0
            float r3 = r3 - r4
            return r3
        L36:
            r3 = 0
            return r3
    }

    public final void d(float r9, float r10, float r11, float r12, float r13) {
            r8 = this;
            r8.f25472i = r10
            r0 = 0
            int r1 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r1 != 0) goto La
            r9 = 953267991(0x38d1b717, float:1.0E-4)
        La:
            float r1 = r9 / r11
            float r2 = r1 * r9
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r5 = 3
            r6 = 2
            if (r4 >= 0) goto L68
            float r13 = -r9
            float r13 = r13 / r11
            float r13 = r13 * r9
            float r13 = r13 / r3
            float r13 = r10 - r13
            float r13 = r13 * r11
            double r1 = (double) r13
            double r1 = java.lang.Math.sqrt(r1)
            float r13 = (float) r1
            int r1 = (r13 > r12 ? 1 : (r13 == r12 ? 0 : -1))
            if (r1 >= 0) goto L43
            r8.f25473j = r6
            r8.f25464a = r9
            r8.f25465b = r13
            r8.f25466c = r0
            float r12 = r13 - r9
            float r12 = r12 / r11
            r8.f25467d = r12
            float r11 = r13 / r11
            r8.f25468e = r11
            float r9 = r9 + r13
            float r9 = r9 * r12
            float r9 = r9 / r3
            r8.f25470g = r9
            r8.f25471h = r10
            r8.f25472i = r10
            return
        L43:
            r8.f25473j = r5
            r8.f25464a = r9
            r8.f25465b = r12
            r8.f25466c = r12
            float r13 = r12 - r9
            float r13 = r13 / r11
            r8.f25467d = r13
            float r11 = r12 / r11
            r8.f25469f = r11
            float r9 = r9 + r12
            float r9 = r9 * r13
            float r9 = r9 / r3
            float r11 = r11 * r12
            float r11 = r11 / r3
            float r13 = r10 - r9
            float r13 = r13 - r11
            float r13 = r13 / r12
            r8.f25468e = r13
            r8.f25470g = r9
            float r9 = r10 - r11
            r8.f25471h = r9
            r8.f25472i = r10
            return
        L68:
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 < 0) goto L7a
            float r3 = r3 * r10
            float r3 = r3 / r9
            r11 = 1
            r8.f25473j = r11
            r8.f25464a = r9
            r8.f25465b = r0
            r8.f25470g = r10
            r8.f25467d = r3
            return
        L7a:
            float r2 = r10 - r2
            float r4 = r2 / r9
            float r7 = r4 + r1
            int r13 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r13 >= 0) goto L95
            r8.f25473j = r6
            r8.f25464a = r9
            r8.f25465b = r9
            r8.f25466c = r0
            r8.f25470g = r2
            r8.f25471h = r10
            r8.f25467d = r4
            r8.f25468e = r1
            return
        L95:
            float r13 = r11 * r10
            float r1 = r9 * r9
            float r1 = r1 / r3
            float r1 = r1 + r13
            double r1 = (double) r1
            double r1 = java.lang.Math.sqrt(r1)
            float r13 = (float) r1
            float r1 = r13 - r9
            float r1 = r1 / r11
            r8.f25467d = r1
            float r2 = r13 / r11
            r8.f25468e = r2
            int r4 = (r13 > r12 ? 1 : (r13 == r12 ? 0 : -1))
            if (r4 >= 0) goto Lc2
            r8.f25473j = r6
            r8.f25464a = r9
            r8.f25465b = r13
            r8.f25466c = r0
            r8.f25467d = r1
            r8.f25468e = r2
            float r9 = r9 + r13
            float r9 = r9 * r1
            float r9 = r9 / r3
            r8.f25470g = r9
            r8.f25471h = r10
            return
        Lc2:
            r8.f25473j = r5
            r8.f25464a = r9
            r8.f25465b = r12
            r8.f25466c = r12
            float r13 = r12 - r9
            float r13 = r13 / r11
            r8.f25467d = r13
            float r11 = r12 / r11
            r8.f25469f = r11
            float r9 = r9 + r12
            float r9 = r9 * r13
            float r9 = r9 / r3
            float r11 = r11 * r12
            float r11 = r11 / r3
            float r13 = r10 - r9
            float r13 = r13 - r11
            float r13 = r13 / r12
            r8.f25468e = r13
            r8.f25470g = r9
            float r9 = r10 - r11
            r8.f25471h = r9
            r8.f25472i = r10
            return
    }

    @Override // X1.m
    public final float getInterpolation(float r7) {
            r6 = this;
            float r0 = r6.f25467d
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r2 = 1073741824(0x40000000, float:2.0)
            if (r1 > 0) goto L15
            float r1 = r6.f25464a
            float r3 = r1 * r7
            float r4 = r6.f25465b
            float r4 = r4 - r1
            float r4 = r4 * r7
            float r4 = r4 * r7
            float r0 = r0 * r2
            float r4 = r4 / r0
            float r4 = r4 + r3
            goto L51
        L15:
            int r1 = r6.f25473j
            r3 = 1
            if (r1 != r3) goto L1d
            float r4 = r6.f25470g
            goto L51
        L1d:
            float r0 = r7 - r0
            float r3 = r6.f25468e
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 >= 0) goto L36
            float r1 = r6.f25470g
            float r4 = r6.f25465b
            float r5 = r4 * r0
            float r5 = r5 + r1
            float r1 = r6.f25466c
            float r1 = r1 - r4
            float r1 = r1 * r0
            float r1 = r1 * r0
            float r3 = r3 * r2
            float r1 = r1 / r3
            float r4 = r1 + r5
            goto L51
        L36:
            r4 = 2
            if (r1 != r4) goto L3c
            float r4 = r6.f25471h
            goto L51
        L3c:
            float r0 = r0 - r3
            float r1 = r6.f25469f
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 > 0) goto L4f
            float r3 = r6.f25471h
            float r4 = r6.f25466c
            float r4 = r4 * r0
            float r3 = r3 + r4
            float r4 = r4 * r0
            float r1 = r1 * r2
            float r4 = r4 / r1
            float r4 = r3 - r4
            goto L51
        L4f:
            float r4 = r6.f25472i
        L51:
            r6.f25475m = r4
            r6.f25476n = r7
            boolean r7 = r6.f25474k
            float r6 = r6.l
            if (r7 == 0) goto L5d
            float r6 = r6 - r4
            return r6
        L5d:
            float r6 = r6 + r4
            return r6
    }
}
