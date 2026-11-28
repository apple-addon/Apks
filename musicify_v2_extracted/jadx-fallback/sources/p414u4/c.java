package p414u4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z3.InterfaceC2808p f76435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p414u4.h f76436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f76437c;

    static {
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            r0.f76435a = r1
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r1) throws java.io.IOException {
            r0 = this;
            Z3.j r1 = (Z3.C2802j) r1     // Catch: p509z3.B -> L7
            boolean r0 = r0.f(r1)     // Catch: p509z3.B -> L7
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r22, Z3.E r23) throws java.io.IOException {
            r21 = this;
            r0 = r21
            Z3.p r1 = r0.f76435a
            r1.getClass()
            u4.h r1 = r0.f76436b
            r2 = 0
            if (r1 != 0) goto L21
            r1 = r22
            Z3.j r1 = (Z3.C2802j) r1
            boolean r3 = r0.f(r1)
            if (r3 == 0) goto L19
            r1.f28094f = r2
            goto L21
        L19:
            java.lang.String r0 = "Failed to determine bitstream type"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L21:
            boolean r1 = r0.f76437c
            r3 = 1
            if (r1 != 0) goto L3e
            Z3.p r1 = r0.f76435a
            Z3.M r1 = r1.track(r2, r3)
            Z3.p r4 = r0.f76435a
            r4.endTracks()
            u4.h r4 = r0.f76436b
            Z3.p r5 = r0.f76435a
            r4.f76455c = r5
            r4.f76454b = r1
            r4.d(r3)
            r0.f76437c = r3
        L3e:
            u4.h r7 = r0.f76436b
            Z3.M r0 = r7.f76454b
            r0.getClass()
            int r0 = C3.d0.f1720a
            int r0 = r7.f76460h
            u4.d r1 = r7.f76453a
            r4 = -1
            r6 = -1
            r8 = 3
            r9 = 2
            if (r0 == 0) goto Lf6
            if (r0 == r3) goto Le9
            if (r0 == r9) goto L5f
            if (r0 != r8) goto L59
            return r6
        L59:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L5f:
            u4.f r0 = r7.f76456d
            r9 = r22
            Z3.j r9 = (Z3.C2802j) r9
            long r10 = r0.a(r9)
            r12 = 0
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 < 0) goto L74
            r0 = r23
            r0.f27974a = r10
            return r3
        L74:
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 >= 0) goto L7f
            r14 = 2
            long r10 = r10 + r14
            long r10 = -r10
            r7.a(r10)
        L7f:
            boolean r0 = r7.l
            if (r0 != 0) goto L9c
            u4.f r0 = r7.f76456d
            Z3.F r0 = r0.createSeekMap()
            r0.getClass()
            Z3.p r10 = r7.f76455c
            r10.b(r0)
            Z3.M r10 = r7.f76454b
            long r14 = r0.getDurationUs()
            r10.g(r14)
            r7.l = r3
        L9c:
            long r10 = r7.f76463k
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 > 0) goto Lac
            boolean r0 = r1.b(r9)
            if (r0 == 0) goto La9
            goto Lac
        La9:
            r7.f76460h = r8
            return r6
        Lac:
            r7.f76463k = r12
            C3.K r0 = r1.f76439b
            long r8 = r7.b(r0)
            int r1 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r1 < 0) goto Le3
            long r10 = r7.f76459g
            long r12 = r10 + r8
            long r14 = r7.f76457e
            int r1 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r1 < 0) goto Le3
            r12 = 1000000(0xf4240, double:4.940656E-318)
            long r10 = r10 * r12
            int r1 = r7.f76461i
            long r12 = (long) r1
            long r15 = r10 / r12
            Z3.M r1 = r7.f76454b
            int r3 = r0.f1640c
            r1.b(r3, r0)
            Z3.M r14 = r7.f76454b
            int r0 = r0.f1640c
            r19 = 0
            r20 = 0
            r17 = 1
            r18 = r0
            r14.e(r15, r17, r18, r19, r20)
            r7.f76457e = r4
        Le3:
            long r0 = r7.f76459g
            long r0 = r0 + r8
            r7.f76459g = r0
            return r2
        Le9:
            long r0 = r7.f76458f
            int r0 = (int) r0
            r1 = r22
            Z3.j r1 = (Z3.C2802j) r1
            r1.h(r0, r2)
            r7.f76460h = r9
            return r2
        Lf6:
            r0 = r22
            Z3.j r0 = (Z3.C2802j) r0
            boolean r10 = r1.b(r0)
            if (r10 != 0) goto L103
            r7.f76460h = r8
            return r6
        L103:
            long r10 = r0.f28092d
            long r12 = r7.f76458f
            long r10 = r10 - r12
            r7.f76463k = r10
            u4.h$a r0 = r7.f76462j
            C3.K r10 = r1.f76439b
            boolean r0 = r7.c(r10, r12, r0)
            if (r0 == 0) goto L11d
            r0 = r22
            Z3.j r0 = (Z3.C2802j) r0
            long r10 = r0.f28092d
            r7.f76458f = r10
            goto Lf6
        L11d:
            u4.h$a r0 = r7.f76462j
            z3.r r0 = r0.f76465a
            int r6 = r0.f86886H
            r7.f76461i = r6
            boolean r6 = r7.f76464m
            if (r6 != 0) goto L130
            Z3.M r6 = r7.f76454b
            r6.f(r0)
            r7.f76464m = r3
        L130:
            u4.h$a r0 = r7.f76462j
            u4.b$a r0 = r0.f76466b
            if (r0 == 0) goto L13b
            r7.f76456d = r0
        L138:
            r1 = r9
            r0 = r10
            goto L16f
        L13b:
            r0 = r22
            Z3.j r0 = (Z3.C2802j) r0
            long r11 = r0.f28091c
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 != 0) goto L14d
            u4.h$b r0 = new u4.h$b
            r0.<init>()
            r7.f76456d = r0
            goto L138
        L14d:
            u4.e r0 = r1.f76438a
            int r1 = r0.f76443a
            r1 = r1 & 4
            if (r1 == 0) goto L158
            r16 = r3
            goto L15a
        L158:
            r16 = r2
        L15a:
            u4.a r6 = new u4.a
            r1 = r9
            long r8 = r7.f76458f
            int r3 = r0.f76446d
            int r4 = r0.f76447e
            int r3 = r3 + r4
            long r3 = (long) r3
            long r14 = r0.f76444b
            r0 = r10
            r10 = r11
            r12 = r3
            r6.<init>(r7, r8, r10, r12, r14, r16)
            r7.f76456d = r6
        L16f:
            r7.f76460h = r1
            byte[] r1 = r0.f1638a
            int r3 = r1.length
            r4 = 65025(0xfe01, float:9.112E-41)
            if (r3 != r4) goto L17a
            return r2
        L17a:
            int r3 = r0.f1640c
            int r3 = java.lang.Math.max(r4, r3)
            byte[] r1 = java.util.Arrays.copyOf(r1, r3)
            int r3 = r0.f1640c
            r0.L(r1, r3)
            return r2
    }

    public final boolean f(Z3.C2802j r9) throws java.io.IOException {
            r8 = this;
            u4.e r0 = new u4.e
            r0.<init>()
            r1 = 1
            boolean r2 = r0.a(r9, r1)
            r3 = 0
            if (r2 == 0) goto L71
            int r2 = r0.f76443a
            r4 = 2
            r2 = r2 & r4
            if (r2 == r4) goto L14
            goto L71
        L14:
            int r0 = r0.f76447e
            r2 = 8
            int r0 = java.lang.Math.min(r0, r2)
            C3.K r2 = new C3.K
            r2.<init>(r0)
            byte[] r4 = r2.f1638a
            r9.peekFully(r4, r3, r0, r3)
            r2.N(r3)
            int r9 = r2.a()
            r0 = 5
            if (r9 < r0) goto L4b
            int r9 = r2.A()
            r0 = 127(0x7f, float:1.78E-43)
            if (r9 != r0) goto L4b
            long r4 = r2.C()
            r6 = 1179402563(0x464c4143, double:5.82702289E-315)
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 != 0) goto L4b
            u4.b r9 = new u4.b
            r9.<init>()
            r8.f76436b = r9
            return r1
        L4b:
            r2.N(r3)
            boolean r9 = Z3.P.d(r1, r2, r1)     // Catch: p509z3.B -> L53
            goto L54
        L53:
            r9 = r3
        L54:
            if (r9 == 0) goto L5e
            u4.i r9 = new u4.i
            r9.<init>()
            r8.f76436b = r9
            goto L70
        L5e:
            r2.N(r3)
            byte[] r9 = p414u4.g.f76450o
            boolean r9 = p414u4.g.e(r2, r9)
            if (r9 == 0) goto L71
            u4.g r9 = new u4.g
            r9.<init>()
            r8.f76436b = r9
        L70:
            return r1
        L71:
            return r3
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r6, long r8) {
            r5 = this;
            u4.h r5 = r5.f76436b
            if (r5 == 0) goto L43
            u4.d r0 = r5.f76453a
            u4.e r1 = r0.f76438a
            r2 = 0
            r1.f76443a = r2
            r3 = 0
            r1.f76444b = r3
            r1.f76445c = r2
            r1.f76446d = r2
            r1.f76447e = r2
            C3.K r1 = r0.f76439b
            r1.K(r2)
            r1 = -1
            r0.f76440c = r1
            r0.f76442e = r2
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 != 0) goto L2b
            boolean r6 = r5.l
            r6 = r6 ^ 1
            r5.d(r6)
            return
        L2b:
            int r6 = r5.f76460h
            if (r6 == 0) goto L43
            int r6 = r5.f76461i
            long r6 = (long) r6
            long r6 = r6 * r8
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = r6 / r8
            r5.f76457e = r6
            u4.f r8 = r5.f76456d
            int r9 = C3.d0.f1720a
            r8.startSeek(r6)
            r6 = 2
            r5.f76460h = r6
        L43:
            return
    }
}
