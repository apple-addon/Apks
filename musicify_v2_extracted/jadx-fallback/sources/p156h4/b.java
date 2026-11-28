package p156h4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f59037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.InterfaceC2808p f59038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f59042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p176i4.b f59043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Z3.C2802j f59044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Z3.K f59045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p394t4.g f59046j;

    public b() {
            r2 = this;
            r2.<init>()
            C3.K r0 = new C3.K
            r1 = 2
            r0.<init>(r1)
            r2.f59037a = r0
            r0 = -1
            r2.f59042f = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            r0.f59038b = r1
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r9) throws java.io.IOException {
            r8 = this;
            Z3.j r9 = (Z3.C2802j) r9
            C3.K r0 = r8.f59037a
            r1 = 2
            r0.K(r1)
            byte[] r2 = r0.f1638a
            r3 = 0
            r9.peekFully(r2, r3, r1, r3)
            int r2 = r0.H()
            r4 = 65496(0xffd8, float:9.178E-41)
            if (r2 == r4) goto L18
            goto L3b
        L18:
            r0.K(r1)
            byte[] r2 = r0.f1638a
            r9.peekFully(r2, r3, r1, r3)
            int r2 = r0.H()
            r8.f59040d = r2
            r4 = 65498(0xffda, float:9.1782E-41)
            if (r2 != r4) goto L2c
            goto L3b
        L2c:
            r0.K(r1)
            byte[] r2 = r0.f1638a
            r9.peekFully(r2, r3, r1, r3)
            int r2 = r0.H()
            int r2 = r2 - r1
            if (r2 >= 0) goto L3c
        L3b:
            return r3
        L3c:
            int r4 = r8.f59040d
            r5 = 65505(0xffe1, float:9.1792E-41)
            if (r4 == r5) goto L47
            r9.c(r2, r3)
            goto L18
        L47:
            r0.K(r2)
            byte[] r4 = r0.f1638a
            r9.peekFully(r4, r3, r2, r3)
            java.lang.String r2 = r0.v()
            java.lang.String r4 = "http://ns.adobe.com/xap/1.0/"
            boolean r2 = java.util.Objects.equals(r2, r4)
            if (r2 != 0) goto L5c
            goto L18
        L5c:
            java.lang.String r2 = r0.v()
            if (r2 != 0) goto L63
            goto L18
        L63:
            java.lang.String[] r4 = p156h4.d.f59052a
            r5 = r3
        L66:
            r6 = 4
            if (r5 >= r6) goto L18
            r6 = r4[r5]
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r6 = "=\"1\""
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            boolean r6 = r2.contains(r6)
            if (r6 == 0) goto L84
            r8 = 1
            return r8
        L84:
            int r5 = r5 + 1
            goto L66
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r27, Z3.E r28) throws java.io.IOException {
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            r3 = -1
            r4 = 1
            r5 = 0
            int r6 = r0.f59039c
            r7 = 2
            r8 = -1
            C3.K r10 = r0.f59037a
            r11 = 4
            if (r6 == 0) goto L1b2
            if (r6 == r4) goto L19b
            if (r6 == r7) goto Ld1
            r7 = 5
            if (r6 == r11) goto L50
            if (r6 == r7) goto L26
            r0 = 6
            if (r6 != r0) goto L20
            return r3
        L20:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L26:
            Z3.K r3 = r0.f59045i
            if (r3 == 0) goto L2e
            Z3.j r3 = r0.f59044h
            if (r1 == r3) goto L3b
        L2e:
            Z3.j r1 = (Z3.C2802j) r1
            r0.f59044h = r1
            Z3.K r3 = new Z3.K
            long r5 = r0.f59042f
            r3.<init>(r1, r5)
            r0.f59045i = r3
        L3b:
            t4.g r1 = r0.f59046j
            r1.getClass()
            Z3.K r3 = r0.f59045i
            int r1 = r1.c(r3, r2)
            if (r1 != r4) goto L4f
            long r3 = r2.f27974a
            long r5 = r0.f59042f
            long r3 = r3 + r5
            r2.f27974a = r3
        L4f:
            return r1
        L50:
            r3 = r1
            Z3.j r3 = (Z3.C2802j) r3
            long r8 = r3.f28092d
            long r12 = r0.f59042f
            int r3 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r3 == 0) goto L5e
            r2.f27974a = r12
            return r4
        L5e:
            byte[] r2 = r10.f1638a
            Z3.j r1 = (Z3.C2802j) r1
            boolean r2 = r1.peekFully(r2, r5, r4, r4)
            if (r2 != 0) goto L6c
            r0.f()
            return r5
        L6c:
            r1.f28094f = r5
            t4.g r2 = r0.f59046j
            if (r2 != 0) goto L7d
            t4.g r2 = new t4.g
            w4.n$a$a r3 = w4.n.a.f80233a
            r6 = 8
            r2.<init>(r3, r6)
            r0.f59046j = r2
        L7d:
            Z3.K r2 = new Z3.K
            long r8 = r0.f59042f
            r2.<init>(r1, r8)
            r0.f59045i = r2
            t4.g r1 = r0.f59046j
            boolean r1 = r1.b(r2)
            if (r1 == 0) goto Lcd
            t4.g r1 = r0.f59046j
            Z3.L r2 = new Z3.L
            long r8 = r0.f59042f
            Z3.p r3 = r0.f59038b
            r3.getClass()
            r2.<init>(r8, r3)
            r1.a(r2)
            i4.b r1 = r0.f59043g
            r1.getClass()
            Z3.p r2 = r0.f59038b
            r2.getClass()
            r3 = 1024(0x400, float:1.435E-42)
            Z3.M r2 = r2.track(r3, r11)
            z3.r$a r3 = new z3.r$a
            r3.<init>()
            java.lang.String r6 = "image/jpeg"
            java.lang.String r6 = p509z3.A.n(r6)
            r3.f86958m = r6
            z3.z r6 = new z3.z
            z3.z$a[] r4 = new z3.z.a[r4]
            r4[r5] = r1
            r6.<init>(r4)
            r3.f86957k = r6
            J3.C1365w.a(r3, r2)
            r0.f59039c = r7
            return r5
        Lcd:
            r0.f()
            return r5
        Ld1:
            int r2 = r0.f59040d
            r6 = 65505(0xffe1, float:9.1792E-41)
            if (r2 != r6) goto L191
            C3.K r2 = new C3.K
            int r6 = r0.f59041e
            r2.<init>(r6)
            byte[] r6 = r2.f1638a
            int r10 = r0.f59041e
            r11 = r1
            Z3.j r11 = (Z3.C2802j) r11
            r11.readFully(r6, r5, r10, r5)
            i4.b r6 = r0.f59043g
            if (r6 != 0) goto L198
            java.lang.String r6 = "http://ns.adobe.com/xap/1.0/"
            java.lang.String r10 = r2.v()
            boolean r6 = r6.equals(r10)
            if (r6 == 0) goto L198
            java.lang.String r2 = r2.v()
            if (r2 == 0) goto L198
            Z3.j r1 = (Z3.C2802j) r1
            long r10 = r1.f28091c
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 != 0) goto L10a
        L107:
            r6 = 0
            goto L188
        L10a:
            h4.c r1 = p156h4.d.a(r2)     // Catch: java.lang.Throwable -> L10f
            goto L115
        L10f:
            java.lang.String r1 = "Ignoring unexpected XMP metadata"
            C3.C1005x.g(r1)
            r1 = 0
        L115:
            if (r1 != 0) goto L118
            goto L107
        L118:
            Uf.l0 r2 = r1.f59048b
            int r12 = r2.f22822d
            if (r12 >= r7) goto L11f
            goto L107
        L11f:
            int r12 = r12 - r4
            r14 = r8
            r16 = r14
            r20 = r16
            r22 = r20
        L127:
            if (r12 < 0) goto L16d
            java.lang.Object r7 = r2.get(r12)
            h4.c$a r7 = (h4.c.a) r7
            java.lang.String r13 = r7.f59049a
            r18 = r3
            java.lang.String r3 = "video/mp4"
            boolean r3 = r13.equals(r3)
            if (r3 != 0) goto L146
            java.lang.String r3 = "video/quicktime"
            boolean r3 = r13.equals(r3)
            if (r3 == 0) goto L144
            goto L146
        L144:
            r3 = r5
            goto L147
        L146:
            r3 = r4
        L147:
            if (r12 != 0) goto L154
            long r6 = r7.f59051c
            long r10 = r10 - r6
            r6 = 0
        L14e:
            r24 = r10
            r10 = r6
            r6 = r24
            goto L159
        L154:
            long r6 = r7.f59050b
            long r6 = r10 - r6
            goto L14e
        L159:
            if (r3 == 0) goto L163
            int r3 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r3 == 0) goto L163
            long r22 = r6 - r10
            r20 = r10
        L163:
            if (r12 != 0) goto L168
            r16 = r6
            r14 = r10
        L168:
            int r12 = r12 + (-1)
            r3 = r18
            goto L127
        L16d:
            int r2 = (r20 > r8 ? 1 : (r20 == r8 ? 0 : -1))
            if (r2 == 0) goto L107
            int r2 = (r22 > r8 ? 1 : (r22 == r8 ? 0 : -1))
            if (r2 == 0) goto L107
            int r2 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r2 == 0) goto L107
            int r2 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
            if (r2 != 0) goto L17e
            goto L107
        L17e:
            i4.b r13 = new i4.b
            long r1 = r1.f59047a
            r18 = r1
            r13.<init>(r14, r16, r18, r20, r22)
            r6 = r13
        L188:
            r0.f59043g = r6
            if (r6 == 0) goto L198
            long r1 = r6.f66838d
            r0.f59042f = r1
            goto L198
        L191:
            int r2 = r0.f59041e
            Z3.j r1 = (Z3.C2802j) r1
            r1.h(r2, r5)
        L198:
            r0.f59039c = r5
            goto L1e5
        L19b:
            Z3.j r1 = (Z3.C2802j) r1
            r10.K(r7)
            byte[] r2 = r10.f1638a
            r1.peekFully(r2, r5, r7, r5)
            int r2 = r10.H()
            int r2 = r2 - r7
            r0.f59041e = r2
            r1.h(r7, r5)
            r0.f59039c = r7
            return r5
        L1b2:
            r10.K(r7)
            byte[] r2 = r10.f1638a
            Z3.j r1 = (Z3.C2802j) r1
            r1.readFully(r2, r5, r7, r5)
            int r1 = r10.H()
            r0.f59040d = r1
            r2 = 65498(0xffda, float:9.1782E-41)
            if (r1 != r2) goto L1d4
            long r1 = r0.f59042f
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 == 0) goto L1d0
            r0.f59039c = r11
            return r5
        L1d0:
            r0.f()
            return r5
        L1d4:
            r2 = 65488(0xffd0, float:9.1768E-41)
            if (r1 < r2) goto L1de
            r2 = 65497(0xffd9, float:9.1781E-41)
            if (r1 <= r2) goto L1e5
        L1de:
            r2 = 65281(0xff01, float:9.1478E-41)
            if (r1 == r2) goto L1e5
            r0.f59039c = r4
        L1e5:
            return r5
    }

    public final void f() {
            r4 = this;
            Z3.p r0 = r4.f59038b
            r0.getClass()
            r0.endTracks()
            Z3.p r0 = r4.f59038b
            Z3.F$b r1 = new Z3.F$b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.<init>(r2)
            r0.b(r1)
            r0 = 6
            r4.f59039c = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            t4.g r0 = r0.f59046j
            if (r0 == 0) goto L7
            r0.getClass()
        L7:
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r3, long r5) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto Ld
            r3 = 0
            r2.f59039c = r3
            r3 = 0
            r2.f59046j = r3
            return
        Ld:
            int r0 = r2.f59039c
            r1 = 5
            if (r0 != r1) goto L1a
            t4.g r2 = r2.f59046j
            r2.getClass()
            r2.seek(r3, r5)
        L1a:
            return
    }
}
