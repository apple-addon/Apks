package A0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C6994q f50a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A0.a f51b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f52c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ag.b f53d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f55f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList<java.lang.Object> f57h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f60k;
    public int l;

    public b(p506z0.C6994q r1, A0.a r2) {
            r0 = this;
            r0.<init>()
            r0.f50a = r1
            r0.f51b = r2
            Ag.b r1 = new Ag.b
            r1.<init>()
            r0.f53d = r1
            r1 = 1
            r0.f54e = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f57h = r1
            r1 = -1
            r0.f58i = r1
            r0.f59j = r1
            r0.f60k = r1
            return
    }

    public final void a(p506z0.C6991o0 r4, p506z0.AbstractC7007x r5, p506z0.C6993p0 r6, p506z0.C6993p0 r7) {
            r3 = this;
            A0.a r3 = r3.f51b
            r3.getClass()
            A0.d$e r0 = A0.d.C0931e.f79c
            A0.h r3 = r3.f49b
            r3.l1(r0)
            int r0 = r3.f111g
            A0.d[] r1 = r3.f106b
            int r2 = r3.f107c
            int r2 = r2 + (-1)
            r1 = r1[r2]
            int r1 = r1.f64b
            int r0 = r0 - r1
            java.lang.Object[] r3 = r3.f110f
            r3[r0] = r4
            int r4 = r0 + 1
            r3[r4] = r5
            int r4 = r0 + 3
            r3[r4] = r7
            int r0 = r0 + 2
            r3[r0] = r6
            return
    }

    public final void b() {
            r2 = this;
            r2.d()
            java.util.ArrayList<java.lang.Object> r0 = r2.f57h
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L15
            int r2 = r0.size()
            int r2 = r2 + (-1)
            r0.remove(r2)
            return
        L15:
            int r0 = r2.f56g
            int r0 = r0 + 1
            r2.f56g = r0
            return
    }

    public final void c() {
            r6 = this;
            int r0 = r6.f56g
            r1 = 0
            if (r0 <= 0) goto L24
            A0.a r2 = r6.f51b
            r2.getClass()
            A0.d$I r3 = A0.d.I.f73c
            A0.h r2 = r2.f49b
            r2.l1(r3)
            int[] r3 = r2.f108d
            int r4 = r2.f109e
            A0.d[] r5 = r2.f106b
            int r2 = r2.f107c
            int r2 = r2 + (-1)
            r2 = r5[r2]
            int r2 = r2.f63a
            int r4 = r4 - r2
            r3[r4] = r0
            r6.f56g = r1
        L24:
            java.util.ArrayList<java.lang.Object> r0 = r6.f57h
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L53
            A0.a r6 = r6.f51b
            int r2 = r0.size()
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r4 = r1
        L35:
            if (r4 >= r2) goto L40
            java.lang.Object r5 = r0.get(r4)
            r3[r4] = r5
            int r4 = r4 + 1
            goto L35
        L40:
            r6.getClass()
            if (r2 != 0) goto L46
            goto L50
        L46:
            A0.d$h r2 = A0.d.C0934h.f82c
            A0.h r6 = r6.f49b
            r6.l1(r2)
            A0.h.b.a(r6, r1, r3)
        L50:
            r0.clear()
        L53:
            return
    }

    public final void d() {
            r8 = this;
            int r0 = r8.l
            if (r0 <= 0) goto L63
            int r1 = r8.f58i
            r2 = -1
            if (r1 < 0) goto L30
            r8.c()
            A0.a r3 = r8.f51b
            r3.getClass()
            A0.d$y r4 = A0.d.y.f99c
            A0.h r3 = r3.f49b
            r3.l1(r4)
            int r4 = r3.f109e
            A0.d[] r5 = r3.f106b
            int r6 = r3.f107c
            int r6 = r6 + (-1)
            r5 = r5[r6]
            int r5 = r5.f63a
            int r4 = r4 - r5
            int[] r3 = r3.f108d
            r3[r4] = r1
            int r4 = r4 + 1
            r3[r4] = r0
            r8.f58i = r2
            goto L60
        L30:
            int r1 = r8.f60k
            int r3 = r8.f59j
            r8.c()
            A0.a r4 = r8.f51b
            r4.getClass()
            A0.d$s r5 = A0.d.s.f93c
            A0.h r4 = r4.f49b
            r4.l1(r5)
            int r5 = r4.f109e
            A0.d[] r6 = r4.f106b
            int r7 = r4.f107c
            int r7 = r7 + (-1)
            r6 = r6[r7]
            int r6 = r6.f63a
            int r5 = r5 - r6
            int[] r4 = r4.f108d
            int r6 = r5 + 1
            r4[r6] = r1
            r4[r5] = r3
            int r5 = r5 + 2
            r4[r5] = r0
            r8.f59j = r2
            r8.f60k = r2
        L60:
            r0 = 0
            r8.l = r0
        L63:
            return
    }

    public final void e(boolean r6) {
            r5 = this;
            z0.q r0 = r5.f50a
            if (r6 == 0) goto L9
            z0.k1 r6 = r0.f86127G
            int r6 = r6.f86057i
            goto Ld
        L9:
            z0.k1 r6 = r0.f86127G
            int r6 = r6.f86055g
        Ld:
            int r0 = r5.f55f
            int r0 = r6 - r0
            if (r0 < 0) goto L14
            goto L19
        L14:
            java.lang.String r1 = "Tried to seek backward"
            p506z0.C7003v.a(r1)
        L19:
            if (r0 <= 0) goto L3a
            A0.a r1 = r5.f51b
            r1.getClass()
            A0.d$a r2 = A0.d.C0928a.f75c
            A0.h r1 = r1.f49b
            r1.l1(r2)
            int[] r2 = r1.f108d
            int r3 = r1.f109e
            A0.d[] r4 = r1.f106b
            int r1 = r1.f107c
            int r1 = r1 + (-1)
            r1 = r4[r1]
            int r1 = r1.f63a
            int r3 = r3 - r1
            r2[r3] = r0
            r5.f55f = r6
        L3a:
            return
    }

    public final void f() {
            r7 = this;
            z0.q r0 = r7.f50a
            z0.k1 r0 = r0.f86127G
            int r1 = r0.f86051c
            if (r1 <= 0) goto L4b
            int r1 = r0.f86057i
            Ag.b r2 = r7.f53d
            r3 = -2
            int r3 = r2.a(r3)
            if (r3 == r1) goto L4b
            boolean r3 = r7.f52c
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L2e
            boolean r3 = r7.f54e
            if (r3 == 0) goto L2e
            r7.e(r4)
            A0.a r3 = r7.f51b
            r3.getClass()
            A0.d$n r6 = A0.d.n.f88c
            A0.h r3 = r3.f49b
            r3.l1(r6)
            r7.f52c = r5
        L2e:
            if (r1 <= 0) goto L4b
            z0.a r0 = r0.a(r1)
            r2.c(r1)
            r7.e(r4)
            A0.a r1 = r7.f51b
            r1.getClass()
            A0.d$m r2 = A0.d.m.f87c
            A0.h r1 = r1.f49b
            r1.l1(r2)
            A0.h.b.a(r1, r4, r0)
            r7.f52c = r5
        L4b:
            return
    }

    public final void g(int r3, int r4) {
            r2 = this;
            if (r4 <= 0) goto L2b
            if (r3 < 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 != 0) goto L1a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid remove index "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            p506z0.C7003v.a(r0)
        L1a:
            int r0 = r2.f58i
            if (r0 != r3) goto L24
            int r3 = r2.l
            int r3 = r3 + r4
            r2.l = r3
            return
        L24:
            r2.d()
            r2.f58i = r3
            r2.l = r4
        L2b:
            return
    }
}
