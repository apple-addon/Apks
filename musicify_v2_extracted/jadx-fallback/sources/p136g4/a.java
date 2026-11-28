package p136g4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f58597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.InterfaceC2808p f58598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z3.C2802j f58599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Z3.K f58600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p394t4.g f58601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f58603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f58604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f58606j;

    public a() {
            r2 = this;
            r2.<init>()
            C3.K r0 = new C3.K
            r1 = 16
            r0.<init>(r1)
            r2.f58597a = r0
            r0 = -1
            r2.f58606j = r0
            r0 = 0
            r2.f58602f = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            r0.f58598b = r1
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r1) throws java.io.IOException {
            r0 = this;
            r0 = 1
            Z3.j r1 = (Z3.C2802j) r1
            boolean r0 = p136g4.c.a(r1, r0)
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r24, Z3.E r25) throws java.io.IOException {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = 1
            r4 = 0
        L8:
            int r5 = r0.f58602f
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = 4
            r9 = 8
            r10 = -1
            r11 = 2
            if (r5 == 0) goto Lae
            if (r5 == r3) goto L9b
            r12 = 3
            if (r5 == r11) goto L50
            if (r5 == r12) goto L26
            if (r5 != r8) goto L20
            return r10
        L20:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L26:
            Z3.K r4 = r0.f58600d
            if (r4 == 0) goto L2e
            Z3.j r4 = r0.f58599c
            if (r1 == r4) goto L3b
        L2e:
            Z3.j r1 = (Z3.C2802j) r1
            r0.f58599c = r1
            Z3.K r4 = new Z3.K
            long r5 = r0.f58606j
            r4.<init>(r1, r5)
            r0.f58600d = r4
        L3b:
            t4.g r1 = r0.f58601e
            r1.getClass()
            Z3.K r4 = r0.f58600d
            int r1 = r1.c(r4, r2)
            if (r1 != r3) goto L4f
            long r3 = r2.f27974a
            long r5 = r0.f58606j
            long r3 = r3 + r5
            r2.f27974a = r3
        L4f:
            return r1
        L50:
            t4.g r5 = r0.f58601e
            if (r5 != 0) goto L5d
            t4.g r5 = new t4.g
            w4.n$a$a r10 = w4.n.a.f80233a
            r5.<init>(r10, r9)
            r0.f58601e = r5
        L5d:
            Z3.K r5 = new Z3.K
            long r9 = r0.f58606j
            r11 = r1
            Z3.j r11 = (Z3.C2802j) r11
            r5.<init>(r11, r9)
            r0.f58600d = r5
            t4.g r9 = r0.f58601e
            boolean r5 = r9.b(r5)
            if (r5 == 0) goto L85
            t4.g r5 = r0.f58601e
            Z3.L r6 = new Z3.L
            long r7 = r0.f58606j
            Z3.p r9 = r0.f58598b
            r9.getClass()
            r6.<init>(r7, r9)
            r5.a(r6)
            r0.f58602f = r12
            goto L8
        L85:
            Z3.p r5 = r0.f58598b
            r5.getClass()
            r5.endTracks()
            Z3.p r5 = r0.f58598b
            Z3.F$b r9 = new Z3.F$b
            r9.<init>(r6)
            r5.b(r9)
            r0.f58602f = r8
            goto L8
        L9b:
            long r5 = r0.f58604h
            int r7 = r0.f58605i
            long r7 = (long) r7
            long r5 = r5 - r7
            int r5 = (int) r5
            r6 = r1
            Z3.j r6 = (Z3.C2802j) r6
            r6.h(r5, r4)
            r0.f58605i = r4
            r0.f58602f = r4
            goto L8
        Lae:
            int r5 = r0.f58605i
            C3.K r12 = r0.f58597a
            if (r5 != 0) goto Le5
            byte[] r5 = r12.f1638a
            r13 = r1
            Z3.j r13 = (Z3.C2802j) r13
            boolean r5 = r13.readFully(r5, r4, r9, r3)
            if (r5 != 0) goto Ld4
            Z3.p r1 = r0.f58598b
            r1.getClass()
            r1.endTracks()
            Z3.p r1 = r0.f58598b
            Z3.F$b r2 = new Z3.F$b
            r2.<init>(r6)
            r1.b(r2)
            r0.f58602f = r8
            return r10
        Ld4:
            r0.f58605i = r9
            r12.N(r4)
            long r5 = r12.C()
            r0.f58604h = r5
            int r5 = r12.m()
            r0.f58603g = r5
        Le5:
            long r5 = r0.f58604h
            r13 = 1
            int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r5 != 0) goto L100
            byte[] r5 = r12.f1638a
            r6 = r1
            Z3.j r6 = (Z3.C2802j) r6
            r6.readFully(r5, r9, r9, r4)
            int r5 = r0.f58605i
            int r5 = r5 + r9
            r0.f58605i = r5
            long r5 = r12.G()
            r0.f58604h = r5
        L100:
            int r5 = r0.f58603g
            r6 = 1836086884(0x6d707664, float:4.6512205E27)
            if (r5 != r6) goto L14f
            r5 = r1
            Z3.j r5 = (Z3.C2802j) r5
            long r5 = r5.f28092d
            r0.f58606j = r5
            int r7 = r0.f58605i
            long r9 = (long) r7
            long r15 = r5 - r9
            i4.b r12 = new i4.b
            long r13 = r0.f58604h
            long r21 = r13 - r9
            r13 = 0
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r19 = r5
            r12.<init>(r13, r15, r17, r19, r21)
            Z3.p r5 = r0.f58598b
            r5.getClass()
            r6 = 1024(0x400, float:1.435E-42)
            Z3.M r5 = r5.track(r6, r8)
            z3.r$a r6 = new z3.r$a
            r6.<init>()
            java.lang.String r7 = "image/heic"
            java.lang.String r7 = p509z3.A.n(r7)
            r6.f86958m = r7
            z3.z r7 = new z3.z
            z3.z$a[] r8 = new z3.z.a[r3]
            r8[r4] = r12
            r7.<init>(r8)
            r6.f86957k = r7
            J3.C1365w.a(r6, r5)
            r0.f58602f = r11
            goto L8
        L14f:
            r0.f58602f = r3
            goto L8
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r1 = this;
            t4.g r0 = r1.f58601e
            if (r0 == 0) goto La
            r0.getClass()
            r0 = 0
            r1.f58601e = r0
        La:
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r3, long r5) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L17
            r3 = 0
            r2.f58602f = r3
            r2.f58605i = r3
            r3 = -1
            r2.f58606j = r3
            t4.g r3 = r2.f58601e
            if (r3 == 0) goto L24
            r3 = 0
            r2.f58601e = r3
            return
        L17:
            int r0 = r2.f58602f
            r1 = 3
            if (r0 != r1) goto L24
            t4.g r2 = r2.f58601e
            r2.getClass()
            r2.seek(r3, r5)
        L24:
            return
    }
}
