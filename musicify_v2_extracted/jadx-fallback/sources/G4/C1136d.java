package G4;

/* JADX INFO: renamed from: G4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1136d implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G4.C1137e f4733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4735c;

    static {
            return
    }

    public C1136d() {
            r4 = this;
            r4.<init>()
            G4.e r0 = new G4.e
            r1 = 0
            r2 = 0
            java.lang.String r3 = "audio/ac4"
            r0.<init>(r1, r2, r3)
            r4.f4733a = r0
            C3.K r0 = new C3.K
            r1 = 16384(0x4000, float:2.2959E-41)
            r0.<init>(r1)
            r4.f4734b = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r4) {
            r3 = this;
            G4.K$c r0 = new G4.K$c
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            G4.e r3 = r3.f4733a
            r3.d(r4, r0)
            r4.endTracks()
            Z3.F$b r3 = new Z3.F$b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.<init>(r0)
            r4.b(r3)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r14) throws java.io.IOException {
            r13 = this;
            C3.K r13 = new C3.K
            r0 = 10
            r13.<init>(r0)
            r1 = 0
            r2 = r1
        L9:
            byte[] r3 = r13.f1638a
            r4 = r14
            Z3.j r4 = (Z3.C2802j) r4
            r4.peekFully(r3, r1, r0, r1)
            r13.N(r1)
            int r3 = r13.D()
            r5 = 4801587(0x494433, float:6.728456E-39)
            r6 = 3
            if (r3 == r5) goto L90
            r4.f28094f = r1
            r4.c(r2, r1)
            r14 = r1
            r0 = r2
        L25:
            byte[] r3 = r13.f1638a
            r5 = 7
            r4.peekFully(r3, r1, r5, r1)
            r13.N(r1)
            int r3 = r13.H()
            r7 = 44096(0xac40, float:6.1792E-41)
            r8 = 44097(0xac41, float:6.1793E-41)
            if (r3 == r7) goto L4c
            if (r3 == r8) goto L4c
            r4.f28094f = r1
            int r0 = r0 + 1
            int r14 = r0 - r2
            r3 = 8192(0x2000, float:1.148E-41)
            if (r14 < r3) goto L47
            goto L89
        L47:
            r4.c(r0, r1)
            r14 = r1
            goto L25
        L4c:
            r7 = 1
            int r14 = r14 + r7
            r9 = 4
            if (r14 < r9) goto L52
            return r7
        L52:
            byte[] r7 = r13.f1638a
            int r10 = r7.length
            r11 = -1
            if (r10 >= r5) goto L5a
            r10 = r11
            goto L87
        L5a:
            r10 = 2
            r10 = r7[r10]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r10 = r10 << 8
            r12 = r7[r6]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r10 = r10 | r12
            r12 = 65535(0xffff, float:9.1834E-41)
            if (r10 != r12) goto L81
            r9 = r7[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 << 16
            r10 = 5
            r10 = r7[r10]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r10 = r10 << 8
            r9 = r9 | r10
            r10 = 6
            r7 = r7[r10]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r10 = r9 | r7
            goto L82
        L81:
            r5 = r9
        L82:
            if (r3 != r8) goto L86
            int r5 = r5 + 2
        L86:
            int r10 = r10 + r5
        L87:
            if (r10 != r11) goto L8a
        L89:
            return r1
        L8a:
            int r10 = r10 + (-7)
            r4.c(r10, r1)
            goto L25
        L90:
            r13.O(r6)
            int r3 = r13.z()
            int r5 = r3 + 10
            int r2 = r2 + r5
            r4.c(r3, r1)
            goto L9
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r5, Z3.E r6) throws java.io.IOException {
            r4 = this;
            C3.K r6 = r4.f4734b
            byte[] r0 = r6.f1638a
            Z3.j r5 = (Z3.C2802j) r5
            r1 = 0
            r2 = 16384(0x4000, float:2.2959E-41)
            int r5 = r5.read(r0, r1, r2)
            r0 = -1
            if (r5 != r0) goto L11
            return r0
        L11:
            r6.N(r1)
            r6.M(r5)
            boolean r5 = r4.f4735c
            G4.e r0 = r4.f4733a
            if (r5 != 0) goto L24
            r2 = 0
            r0.f4748n = r2
            r5 = 1
            r4.f4735c = r5
        L24:
            r0.b(r6)
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r1, long r3) {
            r0 = this;
            r1 = 0
            r0.f4735c = r1
            G4.e r0 = r0.f4733a
            r0.seek()
            return
    }
}
