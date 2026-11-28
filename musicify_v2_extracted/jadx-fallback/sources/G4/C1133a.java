package G4;

/* JADX INFO: renamed from: G4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1133a implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G4.C1134b f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4719c;

    static {
            return
    }

    public C1133a() {
            r2 = this;
            r2.<init>()
            G4.b r0 = new G4.b
            java.lang.String r1 = "audio/ac3"
            r0.<init>(r1)
            r2.f4717a = r0
            C3.K r0 = new C3.K
            r1 = 2786(0xae2, float:3.904E-42)
            r0.<init>(r1)
            r2.f4718b = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r4) {
            r3 = this;
            G4.K$c r0 = new G4.K$c
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            G4.b r3 = r3.f4717a
            r3.d(r4, r0)
            r4.endTracks()
            Z3.F$b r3 = new Z3.F$b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.<init>(r0)
            r4.b(r3)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r13) throws java.io.IOException {
            r12 = this;
            C3.K r12 = new C3.K
            r0 = 10
            r12.<init>(r0)
            r1 = 0
            r2 = r1
        L9:
            byte[] r3 = r12.f1638a
            r4 = r13
            Z3.j r4 = (Z3.C2802j) r4
            r4.peekFully(r3, r1, r0, r1)
            r12.N(r1)
            int r3 = r12.D()
            r5 = 4801587(0x494433, float:6.728456E-39)
            r6 = 3
            if (r3 == r5) goto L80
            r4.f28094f = r1
            r4.c(r2, r1)
            r13 = r1
            r3 = r2
        L25:
            byte[] r5 = r12.f1638a
            r7 = 6
            r4.peekFully(r5, r1, r7, r1)
            r12.N(r1)
            int r5 = r12.H()
            r8 = 2935(0xb77, float:4.113E-42)
            if (r5 == r8) goto L46
            r4.f28094f = r1
            int r3 = r3 + 1
            int r13 = r3 - r2
            r5 = 8192(0x2000, float:1.148E-41)
            if (r13 < r5) goto L41
            goto L79
        L41:
            r4.c(r3, r1)
            r13 = r1
            goto L25
        L46:
            r5 = 1
            int r13 = r13 + r5
            r8 = 4
            if (r13 < r8) goto L4c
            return r5
        L4c:
            byte[] r9 = r12.f1638a
            int r10 = r9.length
            r11 = -1
            if (r10 >= r7) goto L54
            r8 = r11
            goto L77
        L54:
            r10 = 5
            r10 = r9[r10]
            r10 = r10 & 248(0xf8, float:3.48E-43)
            int r10 = r10 >> r6
            if (r10 <= r0) goto L6b
            r7 = 2
            r8 = r9[r7]
            r8 = r8 & 7
            int r8 = r8 << 8
            r9 = r9[r6]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r8 = r8 | r9
            int r8 = r8 + r5
            int r8 = r8 * r7
            goto L77
        L6b:
            r5 = r9[r8]
            r8 = r5 & 192(0xc0, float:2.69E-43)
            int r7 = r8 >> 6
            r5 = r5 & 63
            int r8 = Z3.C2794b.a(r7, r5)
        L77:
            if (r8 != r11) goto L7a
        L79:
            return r1
        L7a:
            int r8 = r8 + (-6)
            r4.c(r8, r1)
            goto L25
        L80:
            r12.O(r6)
            int r3 = r12.z()
            int r5 = r3 + 10
            int r2 = r2 + r5
            r4.c(r3, r1)
            goto L9
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r5, Z3.E r6) throws java.io.IOException {
            r4 = this;
            C3.K r6 = r4.f4718b
            byte[] r0 = r6.f1638a
            Z3.j r5 = (Z3.C2802j) r5
            r1 = 0
            r2 = 2786(0xae2, float:3.904E-42)
            int r5 = r5.read(r0, r1, r2)
            r0 = -1
            if (r5 != r0) goto L11
            return r0
        L11:
            r6.N(r1)
            r6.M(r5)
            boolean r5 = r4.f4719c
            G4.b r0 = r4.f4717a
            if (r5 != 0) goto L24
            r2 = 0
            r0.f4732n = r2
            r5 = 1
            r4.f4719c = r5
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
            r0.f4719c = r1
            G4.b r0 = r0.f4717a
            r0.seek()
            return
    }
}
