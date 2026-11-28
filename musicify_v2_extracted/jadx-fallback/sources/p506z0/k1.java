package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.l1 f86049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f86050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object[] f86052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f86054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f86057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ag.b f86058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f86059k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f86060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f86061n;

    public k1(p506z0.l1 r3) {
            r2 = this;
            r2.<init>()
            r2.f86049a = r3
            int[] r0 = r3.f86067a
            r2.f86050b = r0
            int r0 = r3.f86068b
            r2.f86051c = r0
            java.lang.Object[] r1 = r3.f86069c
            r2.f86052d = r1
            int r3 = r3.f86070d
            r2.f86053e = r3
            r2.f86056h = r0
            r3 = -1
            r2.f86057i = r3
            Ag.b r3 = new Ag.b
            r3.<init>()
            r2.f86058j = r3
            return
    }

    public final p506z0.C6953a a(int r3) {
            r2 = this;
            z0.l1 r0 = r2.f86049a
            java.util.ArrayList<z0.a> r0 = r0.f86075j
            int r2 = r2.f86051c
            int r2 = p506z0.n1.e(r0, r3, r2)
            if (r2 >= 0) goto L18
            z0.a r1 = new z0.a
            r1.<init>(r3)
            int r2 = r2 + 1
            int r2 = -r2
            r0.add(r2, r1)
            return r1
        L18:
            java.lang.Object r2 = r0.get(r2)
            z0.a r2 = (p506z0.C6953a) r2
            return r2
    }

    public final java.lang.Object b(int r3, int[] r4) {
            r2 = this;
            int r3 = r3 * 5
            int r0 = r3 + 1
            r0 = r4[r0]
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r0
            if (r1 == 0) goto L20
            java.lang.Object[] r2 = r2.f86052d
            int r1 = r4.length
            if (r3 < r1) goto L12
            int r3 = r4.length
            goto L1d
        L12:
            int r3 = r3 + 4
            r3 = r4[r3]
            int r4 = r0 >> 29
            int r4 = java.lang.Integer.bitCount(r4)
            int r3 = r3 + r4
        L1d:
            r2 = r2[r3]
            return r2
        L20:
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            return r2
    }

    public final void c() {
            r2 = this;
            r0 = 1
            r2.f86054f = r0
            z0.l1 r0 = r2.f86049a
            r0.getClass()
            z0.l1 r1 = r2.f86049a
            if (r1 != r0) goto L11
            int r1 = r0.f86071e
            if (r1 <= 0) goto L11
            goto L16
        L11:
            java.lang.String r1 = "Unexpected reader close()"
            p506z0.C7003v.a(r1)
        L16:
            int r1 = r0.f86071e
            int r1 = r1 + (-1)
            r0.f86071e = r1
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.f86052d = r0
            return
    }

    public final boolean d(int r2) {
            r1 = this;
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            int[] r1 = r1.f86050b
            r1 = r1[r2]
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r2
            if (r1 == 0) goto Le
            return r0
        Le:
            r1 = 0
            return r1
    }

    public final void e() {
            r6 = this;
            int r0 = r6.f86059k
            if (r0 != 0) goto L4d
            int r0 = r6.f86055g
            int r1 = r6.f86056h
            r2 = 0
            r3 = 1
            if (r0 != r1) goto Le
            r0 = r3
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 != 0) goto L16
            java.lang.String r0 = "endGroup() not called at the end of a group"
            p506z0.C7003v.a(r0)
        L16:
            int r0 = r6.f86057i
            int r0 = r0 * 5
            int r0 = r0 + 2
            int[] r1 = r6.f86050b
            r0 = r1[r0]
            r6.f86057i = r0
            int r4 = r6.f86051c
            if (r0 >= 0) goto L28
            r5 = r4
            goto L2d
        L28:
            int r5 = p506z0.n1.a(r0, r1)
            int r5 = r5 + r0
        L2d:
            r6.f86056h = r5
            Ag.b r5 = r6.f86058j
            int r5 = r5.b()
            if (r5 >= 0) goto L3c
            r6.l = r2
            r6.f86060m = r2
            return
        L3c:
            r6.l = r5
            int r4 = r4 - r3
            if (r0 < r4) goto L44
            int r0 = r6.f86053e
            goto L4b
        L44:
            int r0 = r0 + r3
            int r0 = r0 * 5
            int r0 = r0 + 4
            r0 = r1[r0]
        L4b:
            r6.f86060m = r0
        L4d:
            return
    }

    public final java.lang.Object f() {
            r2 = this;
            int r0 = r2.f86055g
            int r1 = r2.f86056h
            if (r0 >= r1) goto Ld
            int[] r1 = r2.f86050b
            java.lang.Object r2 = r2.b(r0, r1)
            return r2
        Ld:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }

    public final int g() {
            r2 = this;
            int r0 = r2.f86055g
            int r1 = r2.f86056h
            if (r0 >= r1) goto Ld
            int r0 = r0 * 5
            int[] r2 = r2.f86050b
            r2 = r2[r0]
            return r2
        Ld:
            r2 = 0
            return r2
    }

    public final java.lang.Object h(int r4, int r5) {
            r3 = this;
            int[] r0 = r3.f86050b
            int r1 = p506z0.n1.c(r4, r0)
            int r4 = r4 + 1
            int r2 = r3.f86051c
            if (r4 >= r2) goto L13
            int r4 = r4 * 5
            int r4 = r4 + 4
            r4 = r0[r4]
            goto L15
        L13:
            int r4 = r3.f86053e
        L15:
            int r1 = r1 + r5
            if (r1 >= r4) goto L1d
            java.lang.Object[] r3 = r3.f86052d
            r3 = r3[r1]
            return r3
        L1d:
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            return r3
    }

    public final int i(int r1) {
            r0 = this;
            int r1 = r1 * 5
            int[] r0 = r0.f86050b
            r0 = r0[r1]
            return r0
    }

    public final boolean j(int r2) {
            r1 = this;
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            int[] r1 = r1.f86050b
            r1 = r1[r2]
            r2 = 134217728(0x8000000, float:3.85186E-34)
            r1 = r1 & r2
            if (r1 == 0) goto Le
            return r0
        Le:
            r1 = 0
            return r1
    }

    public final boolean k(int r2) {
            r1 = this;
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            int[] r1 = r1.f86050b
            r1 = r1[r2]
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r1 = r1 & r2
            if (r1 == 0) goto Le
            return r0
        Le:
            r1 = 0
            return r1
    }

    public final boolean l(int r2) {
            r1 = this;
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            int[] r1 = r1.f86050b
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto Le
            return r0
        Le:
            r1 = 0
            return r1
    }

    public final java.lang.Object m() {
            r3 = this;
            int r0 = r3.f86059k
            if (r0 > 0) goto L17
            int r0 = r3.l
            int r1 = r3.f86060m
            if (r0 < r1) goto Lb
            goto L17
        Lb:
            r1 = 1
            r3.f86061n = r1
            java.lang.Object[] r1 = r3.f86052d
            int r2 = r0 + 1
            r3.l = r2
            r3 = r1[r0]
            return r3
        L17:
            r0 = 0
            r3.f86061n = r0
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            return r3
    }

    public final java.lang.Object n(int r4) {
            r3 = this;
            int r4 = r4 * 5
            int r0 = r4 + 1
            int[] r1 = r3.f86050b
            r0 = r1[r0]
            r2 = 1073741824(0x40000000, float:2.0)
            r0 = r0 & r2
            if (r0 == 0) goto L1b
            if (r0 == 0) goto L18
            java.lang.Object[] r3 = r3.f86052d
            int r4 = r4 + 4
            r4 = r1[r4]
            r3 = r3[r4]
            return r3
        L18:
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            return r3
        L1b:
            r3 = 0
            return r3
    }

    public final int o(int r1) {
            r0 = this;
            int r1 = r1 * 5
            int r1 = r1 + 1
            int[] r0 = r0.f86050b
            r0 = r0[r1]
            r1 = 67108863(0x3ffffff, float:1.5046327E-36)
            r0 = r0 & r1
            return r0
    }

    public final java.lang.Object p(int r3, int[] r4) {
            r2 = this;
            int r3 = r3 * 5
            int r0 = r3 + 1
            r0 = r4[r0]
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            r1 = r1 & r0
            if (r1 == 0) goto L1b
            java.lang.Object[] r2 = r2.f86052d
            int r3 = r3 + 4
            r3 = r4[r3]
            int r4 = r0 >> 30
            int r4 = java.lang.Integer.bitCount(r4)
            int r4 = r4 + r3
            r2 = r2[r4]
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public final int q(int r1) {
            r0 = this;
            int r1 = r1 * 5
            int r1 = r1 + 2
            int[] r0 = r0.f86050b
            r0 = r0[r1]
            return r0
    }

    public final void r(int r5) {
            r4 = this;
            int r0 = r4.f86059k
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot reposition while in an empty region"
            p506z0.C7003v.a(r0)
        Lf:
            r4.f86055g = r5
            int[] r0 = r4.f86050b
            int r2 = r4.f86051c
            if (r5 >= r2) goto L1e
            int r5 = r5 * 5
            int r5 = r5 + 2
            r5 = r0[r5]
            goto L1f
        L1e:
            r5 = -1
        L1f:
            int r3 = r4.f86057i
            if (r5 == r3) goto L35
            r4.f86057i = r5
            if (r5 >= 0) goto L2a
            r4.f86056h = r2
            goto L31
        L2a:
            int r0 = p506z0.n1.a(r5, r0)
            int r0 = r0 + r5
            r4.f86056h = r0
        L31:
            r4.l = r1
            r4.f86060m = r1
        L35:
            return
    }

    public final int s() {
            r5 = this;
            int r0 = r5.f86059k
            r1 = 1
            if (r0 != 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot skip while in an empty region"
            p506z0.C7003v.a(r0)
        Lf:
            int r0 = r5.f86055g
            int r2 = r0 * 5
            int r2 = r2 + r1
            int[] r3 = r5.f86050b
            r2 = r3[r2]
            r4 = 1073741824(0x40000000, float:2.0)
            r2 = r2 & r4
            if (r2 == 0) goto L1e
            goto L27
        L1e:
            int r2 = r0 * 5
            int r2 = r2 + r1
            r1 = r3[r2]
            r2 = 67108863(0x3ffffff, float:1.5046327E-36)
            r1 = r1 & r2
        L27:
            int r2 = p506z0.n1.a(r0, r3)
            int r2 = r2 + r0
            r5.f86055g = r2
            return r1
    }

    public final void t() {
            r2 = this;
            int r0 = r2.f86059k
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot skip the enclosing group while in an empty region"
            p506z0.C7003v.a(r0)
        Lf:
            int r0 = r2.f86056h
            r2.f86055g = r0
            r2.l = r1
            r2.f86060m = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SlotReader(current="
            r0.<init>(r1)
            int r1 = r2.f86055g
            r0.append(r1)
            java.lang.String r1 = ", key="
            r0.append(r1)
            int r1 = r2.g()
            r0.append(r1)
            java.lang.String r1 = ", parent="
            r0.append(r1)
            int r1 = r2.f86057i
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r2 = r2.f86056h
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }

    public final void u() {
            r6 = this;
            int r0 = r6.f86059k
            if (r0 > 0) goto L52
            int r0 = r6.f86057i
            int r1 = r6.f86055g
            int r2 = r1 * 5
            int r2 = r2 + 2
            int[] r3 = r6.f86050b
            r2 = r3[r2]
            r4 = 1
            if (r2 != r0) goto L15
            r0 = r4
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 != 0) goto L1d
            java.lang.String r0 = "Invalid slot table detected"
            p506z0.K0.a(r0)
        L1d:
            int r0 = r6.l
            int r2 = r6.f86060m
            Ag.b r5 = r6.f86058j
            if (r0 != 0) goto L2c
            if (r2 != 0) goto L2c
            r0 = -1
            r5.c(r0)
            goto L2f
        L2c:
            r5.c(r0)
        L2f:
            r6.f86057i = r1
            int r0 = p506z0.n1.a(r1, r3)
            int r0 = r0 + r1
            r6.f86056h = r0
            int r0 = r1 + 1
            r6.f86055g = r0
            int r2 = p506z0.n1.c(r1, r3)
            r6.l = r2
            int r2 = r6.f86051c
            int r2 = r2 - r4
            if (r1 < r2) goto L4a
            int r0 = r6.f86053e
            goto L50
        L4a:
            int r0 = r0 * 5
            int r0 = r0 + 4
            r0 = r3[r0]
        L50:
            r6.f86060m = r0
        L52:
            return
    }
}
