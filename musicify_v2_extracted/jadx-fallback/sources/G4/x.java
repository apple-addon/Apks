package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x implements G4.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G4.InterfaceC1144l f4995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.I f4996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3.U f4999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5005k;
    public long l;

    public x(G4.InterfaceC1144l r3) {
            r2 = this;
            r2.<init>()
            r2.f4995a = r3
            C3.I r3 = new C3.I
            r0 = 10
            byte[] r1 = new byte[r0]
            r3.<init>(r1, r0)
            r2.f4996b = r3
            r3 = 0
            r2.f4997c = r3
            return
    }

    @Override // G4.K
    public final void a(C3.U r1, Z3.InterfaceC2808p r2, G4.K.c r3) {
            r0 = this;
            r0.f4999e = r1
            G4.l r0 = r0.f4995a
            r0.d(r2, r3)
            return
    }

    @Override // G4.K
    public final void b(int r19, C3.K r20) throws p509z3.B {
            r18 = this;
            r0 = r18
            r1 = r20
            C3.U r2 = r0.f4999e
            r2.getClass()
            r2 = r19 & 1
            G4.l r3 = r0.f4995a
            r4 = 1
            r5 = 0
            r6 = -1
            r7 = 2
            r8 = 3
            if (r2 == 0) goto L54
            int r2 = r0.f4997c
            if (r2 == 0) goto L50
            if (r2 == r4) goto L50
            if (r2 == r7) goto L4b
            if (r2 != r8) goto L45
            int r2 = r0.f5004j
            if (r2 == r6) goto L3a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r9 = "Unexpected start indicator: expected "
            r2.<init>(r9)
            int r9 = r0.f5004j
            r2.append(r9)
            java.lang.String r9 = " more bytes"
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            C3.C1005x.g(r2)
        L3a:
            int r2 = r1.f1640c
            if (r2 != 0) goto L40
            r2 = r4
            goto L41
        L40:
            r2 = r5
        L41:
            r3.c(r2)
            goto L50
        L45:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L4b:
            java.lang.String r2 = "Unexpected start indicator reading extended header"
            C3.C1005x.g(r2)
        L50:
            r0.f4997c = r4
            r0.f4998d = r5
        L54:
            r2 = r19
        L56:
            int r9 = r1.a()
            if (r9 <= 0) goto L151
            int r9 = r0.f4997c
            if (r9 == 0) goto L149
            C3.I r10 = r0.f4996b
            if (r9 == r4) goto L131
            if (r9 == r7) goto L98
            if (r9 != r8) goto L92
            int r9 = r1.a()
            int r10 = r0.f5004j
            if (r10 != r6) goto L72
            r10 = r5
            goto L74
        L72:
            int r10 = r9 - r10
        L74:
            if (r10 <= 0) goto L7d
            int r9 = r9 - r10
            int r10 = r1.f1639b
            int r10 = r10 + r9
            r1.M(r10)
        L7d:
            r3.b(r1)
            int r10 = r0.f5004j
            if (r10 == r6) goto L12d
            int r10 = r10 - r9
            r0.f5004j = r10
            if (r10 != 0) goto L12d
            r3.c(r5)
            r0.f4997c = r4
            r0.f4998d = r5
            goto L12d
        L92:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L98:
            r9 = 10
            int r11 = r0.f5003i
            int r9 = java.lang.Math.min(r9, r11)
            byte[] r11 = r10.f1630a
            boolean r9 = r0.c(r1, r11, r9)
            if (r9 == 0) goto L12d
            r9 = 0
            int r11 = r0.f5003i
            boolean r9 = r0.c(r1, r9, r11)
            if (r9 == 0) goto L12d
            r10.m(r5)
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.l = r11
            boolean r9 = r0.f5000f
            r11 = 4
            if (r9 == 0) goto L11c
            r10.o(r11)
            int r9 = r10.g(r8)
            long r12 = (long) r9
            r9 = 30
            long r12 = r12 << r9
            r10.o(r4)
            r14 = 15
            int r15 = r10.g(r14)
            int r15 = r15 << r14
            long r6 = (long) r15
            long r6 = r6 | r12
            r10.o(r4)
            int r12 = r10.g(r14)
            long r12 = (long) r12
            long r6 = r6 | r12
            r10.o(r4)
            boolean r12 = r0.f5002h
            if (r12 != 0) goto L114
            boolean r12 = r0.f5001g
            if (r12 == 0) goto L114
            r10.o(r11)
            int r12 = r10.g(r8)
            long r12 = (long) r12
            long r12 = r12 << r9
            r10.o(r4)
            int r9 = r10.g(r14)
            int r9 = r9 << r14
            r16 = r12
            long r11 = (long) r9
            long r11 = r16 | r11
            r10.o(r4)
            int r9 = r10.g(r14)
            long r13 = (long) r9
            long r11 = r11 | r13
            r10.o(r4)
            C3.U r9 = r0.f4999e
            r9.b(r11)
            r0.f5002h = r4
        L114:
            C3.U r9 = r0.f4999e
            long r6 = r9.b(r6)
            r0.l = r6
        L11c:
            boolean r6 = r0.f5005k
            if (r6 == 0) goto L122
            r11 = 4
            goto L123
        L122:
            r11 = r5
        L123:
            r2 = r2 | r11
            long r6 = r0.l
            r3.packetStarted(r6, r2)
            r0.f4997c = r8
            r0.f4998d = r5
        L12d:
            r6 = -1
            r7 = 2
            goto L56
        L131:
            byte[] r6 = r10.f1630a
            r7 = 9
            boolean r6 = r0.c(r1, r6, r7)
            if (r6 == 0) goto L12d
            boolean r6 = r0.d()
            if (r6 == 0) goto L143
            r6 = 2
            goto L144
        L143:
            r6 = r5
        L144:
            r0.f4997c = r6
            r0.f4998d = r5
            goto L12d
        L149:
            int r6 = r1.a()
            r1.O(r6)
            goto L12d
        L151:
            return
    }

    public final boolean c(C3.K r4, byte[] r5, int r6) {
            r3 = this;
            int r0 = r4.a()
            int r1 = r3.f4998d
            int r1 = r6 - r1
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 1
            if (r0 > 0) goto L10
            return r1
        L10:
            if (r5 != 0) goto L16
            r4.O(r0)
            goto L1b
        L16:
            int r2 = r3.f4998d
            r4.k(r5, r2, r0)
        L1b:
            int r4 = r3.f4998d
            int r4 = r4 + r0
            r3.f4998d = r4
            if (r4 != r6) goto L23
            return r1
        L23:
            r3 = 0
            return r3
    }

    public final boolean d() {
            r6 = this;
            C3.I r0 = r6.f4996b
            r1 = 0
            r0.m(r1)
            r2 = 24
            int r2 = r0.g(r2)
            r3 = -1
            r4 = 1
            if (r2 == r4) goto L18
            java.lang.String r0 = "Unexpected start code prefix: "
            A3.f.f(r2, r0)
            r6.f5004j = r3
            return r1
        L18:
            r1 = 8
            r0.o(r1)
            r2 = 16
            int r2 = r0.g(r2)
            r5 = 5
            r0.o(r5)
            boolean r5 = r0.f()
            r6.f5005k = r5
            r5 = 2
            r0.o(r5)
            boolean r5 = r0.f()
            r6.f5000f = r5
            boolean r5 = r0.f()
            r6.f5001g = r5
            r5 = 6
            r0.o(r5)
            int r0 = r0.g(r1)
            r6.f5003i = r0
            if (r2 != 0) goto L4c
            r6.f5004j = r3
            return r4
        L4c:
            int r2 = r2 + (-3)
            int r2 = r2 - r0
            r6.f5004j = r2
            if (r2 >= 0) goto L68
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Found negative packet payload size: "
            r0.<init>(r1)
            int r1 = r6.f5004j
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.g(r0)
            r6.f5004j = r3
        L68:
            return r4
    }

    @Override // G4.K
    public final void seek() {
            r1 = this;
            r0 = 0
            r1.f4997c = r0
            r1.f4998d = r0
            r1.f5002h = r0
            G4.l r1 = r1.f4995a
            r1.seek()
            return
    }
}
