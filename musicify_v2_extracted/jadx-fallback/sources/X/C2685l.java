package X;

/* JADX INFO: renamed from: X.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2685l implements X.InterfaceC2686m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p252m1.y0> f25316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f25318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O0.e.a f25319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O0.e.b f25320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O1.n f25321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f25322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f25324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25325k;
    public int l;

    public C2685l() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C2685l(int r1, int r2, java.util.List r3, long r4, java.lang.Object r6, O.D0 r7, O0.e.b r8, O1.n r9) {
            r0 = this;
            O0.e$a r2 = O0.c.a.f14351n
            r0.<init>()
            r0.f25315a = r1
            r0.f25316b = r3
            r0.f25317c = r4
            r0.f25318d = r6
            r0.f25319e = r2
            r0.f25320f = r8
            r0.f25321g = r9
            O.D0 r1 = O.D0.Vertical
            r2 = 0
            if (r7 != r1) goto L1a
            r1 = 1
            goto L1b
        L1a:
            r1 = r2
        L1b:
            r0.f25322h = r1
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r4 = r2
        L25:
            if (r2 >= r1) goto L3d
            java.lang.Object r5 = r3.get(r2)
            m1.y0 r5 = (p252m1.y0) r5
            boolean r6 = r0.f25322h
            if (r6 != 0) goto L34
            int r5 = r5.f65020b
            goto L36
        L34:
            int r5 = r5.f65019a
        L36:
            int r4 = java.lang.Math.max(r4, r5)
            int r2 = r2 + 1
            goto L25
        L3d:
            r0.f25323i = r4
            java.util.List<m1.y0> r1 = r0.f25316b
            int r1 = r1.size()
            int r1 = r1 * 2
            int[] r1 = new int[r1]
            r0.f25324j = r1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.l = r1
            return
    }

    @Override // X.InterfaceC2686m
    public final int a() {
            r0 = this;
            int r0 = r0.f25325k
            return r0
    }

    public final void b(int r7) {
            r6 = this;
            int r0 = r6.f25325k
            int r0 = r0 + r7
            r6.f25325k = r0
            int[] r0 = r6.f25324j
            int r1 = r0.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L22
            boolean r3 = r6.f25322h
            if (r3 == 0) goto L14
            int r4 = r2 % 2
            r5 = 1
            if (r4 == r5) goto L1a
        L14:
            if (r3 != 0) goto L1f
            int r3 = r2 % 2
            if (r3 != 0) goto L1f
        L1a:
            r3 = r0[r2]
            int r3 = r3 + r7
            r0[r2] = r3
        L1f:
            int r2 = r2 + 1
            goto L9
        L22:
            return
    }

    public final void c(int r11, int r12, int r13) {
            r10 = this;
            r10.f25325k = r11
            boolean r0 = r10.f25322h
            if (r0 == 0) goto L8
            r1 = r13
            goto L9
        L8:
            r1 = r12
        L9:
            r10.l = r1
            java.util.List<m1.y0> r1 = r10.f25316b
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
        L15:
            if (r3 >= r2) goto L65
            java.lang.Object r4 = r1.get(r3)
            m1.y0 r4 = (p252m1.y0) r4
            int r5 = r3 * 2
            int[] r6 = r10.f25324j
            if (r0 == 0) goto L44
            O0.e$a r7 = r10.f25319e
            if (r7 == 0) goto L39
            int r8 = r4.f65019a
            O1.n r9 = r10.f25321g
            int r7 = r7.a(r8, r12, r9)
            r6[r5] = r7
            int r5 = r5 + 1
            r6[r5] = r11
            int r4 = r4.f65020b
        L37:
            int r11 = r11 + r4
            goto L57
        L39:
            java.lang.String r10 = "null horizontalAlignment"
            R.d.b(r10)
            ai.h r10 = new ai.h
            r10.<init>()
            throw r10
        L44:
            r6[r5] = r11
            int r5 = r5 + 1
            O0.e$b r7 = r10.f25320f
            if (r7 == 0) goto L5a
            int r8 = r4.f65020b
            int r7 = r7.a(r8, r13)
            r6[r5] = r7
            int r4 = r4.f65019a
            goto L37
        L57:
            int r3 = r3 + 1
            goto L15
        L5a:
            java.lang.String r10 = "null verticalAlignment"
            R.d.b(r10)
            ai.h r10 = new ai.h
            r10.<init>()
            throw r10
        L65:
            return
    }

    @Override // X.InterfaceC2686m
    public final int getIndex() {
            r0 = this;
            int r0 = r0.f25315a
            return r0
    }
}
