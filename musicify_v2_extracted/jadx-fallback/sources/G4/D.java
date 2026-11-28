package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements G4.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G4.C f4652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4657f;

    public D(G4.C r2) {
            r1 = this;
            r1.<init>()
            r1.f4652a = r2
            C3.K r2 = new C3.K
            r0 = 32
            r2.<init>(r0)
            r1.f4653b = r2
            return
    }

    @Override // G4.K
    public final void a(C3.U r2, Z3.InterfaceC2808p r3, G4.K.c r4) {
            r1 = this;
            G4.C r0 = r1.f4652a
            r0.a(r2, r3, r4)
            r2 = 1
            r1.f4657f = r2
            return
    }

    @Override // G4.K
    public final void b(int r8, C3.K r9) {
            r7 = this;
            r0 = 1
            r8 = r8 & r0
            r1 = 0
            if (r8 == 0) goto L7
            r8 = r0
            goto L8
        L7:
            r8 = r1
        L8:
            r2 = -1
            if (r8 == 0) goto L13
            int r3 = r9.A()
            int r4 = r9.f1639b
            int r4 = r4 + r3
            goto L14
        L13:
            r4 = r2
        L14:
            boolean r3 = r7.f4657f
            if (r3 == 0) goto L23
            if (r8 != 0) goto L1c
            goto Ld8
        L1c:
            r7.f4657f = r1
            r9.N(r4)
            r7.f4655d = r1
        L23:
            int r8 = r9.a()
            if (r8 <= 0) goto Ld8
            int r8 = r7.f4655d
            r3 = 3
            C3.K r4 = r7.f4653b
            if (r8 >= r3) goto L95
            if (r8 != 0) goto L43
            int r8 = r9.A()
            int r5 = r9.f1639b
            int r5 = r5 - r0
            r9.N(r5)
            r5 = 255(0xff, float:3.57E-43)
            if (r8 != r5) goto L43
            r7.f4657f = r0
            return
        L43:
            int r8 = r9.a()
            int r5 = r7.f4655d
            int r5 = 3 - r5
            int r8 = java.lang.Math.min(r8, r5)
            byte[] r5 = r4.f1638a
            int r6 = r7.f4655d
            r9.k(r5, r6, r8)
            int r5 = r7.f4655d
            int r5 = r5 + r8
            r7.f4655d = r5
            if (r5 != r3) goto L23
            r4.N(r1)
            r4.M(r3)
            r4.O(r0)
            int r8 = r4.A()
            int r5 = r4.A()
            r6 = r8 & 128(0x80, float:1.8E-43)
            if (r6 == 0) goto L74
            r6 = r0
            goto L75
        L74:
            r6 = r1
        L75:
            r7.f4656e = r6
            r8 = r8 & 15
            int r8 = r8 << 8
            r8 = r8 | r5
            int r8 = r8 + r3
            r7.f4654c = r8
            byte[] r3 = r4.f1638a
            int r5 = r3.length
            if (r5 >= r8) goto L23
            int r3 = r3.length
            int r3 = r3 * 2
            int r8 = java.lang.Math.max(r8, r3)
            r3 = 4098(0x1002, float:5.743E-42)
            int r8 = java.lang.Math.min(r3, r8)
            r4.c(r8)
            goto L23
        L95:
            int r8 = r9.a()
            int r3 = r7.f4654c
            int r5 = r7.f4655d
            int r3 = r3 - r5
            int r8 = java.lang.Math.min(r8, r3)
            byte[] r3 = r4.f1638a
            int r5 = r7.f4655d
            r9.k(r3, r5, r8)
            int r3 = r7.f4655d
            int r3 = r3 + r8
            r7.f4655d = r3
            int r8 = r7.f4654c
            if (r3 != r8) goto L23
            boolean r3 = r7.f4656e
            if (r3 == 0) goto Lc9
            byte[] r3 = r4.f1638a
            int r8 = C3.d0.o(r3, r1, r8, r2)
            if (r8 == 0) goto Lc1
            r7.f4657f = r0
            return
        Lc1:
            int r8 = r7.f4654c
            int r8 = r8 + (-4)
            r4.M(r8)
            goto Lcc
        Lc9:
            r4.M(r8)
        Lcc:
            r4.N(r1)
            G4.C r8 = r7.f4652a
            r8.b(r4)
            r7.f4655d = r1
            goto L23
        Ld8:
            return
    }

    @Override // G4.K
    public final void seek() {
            r1 = this;
            r0 = 1
            r1.f4657f = r0
            return
    }
}
