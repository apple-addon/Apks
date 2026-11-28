package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements R3.InterfaceC1870u, R3.InterfaceC1870u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R3.InterfaceC1870u[] f16480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f16481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.IdentityHashMap<R3.J, java.lang.Integer> f16482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.library3.W f16483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList<R3.InterfaceC1870u> f16484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.HashMap<p509z3.N, p509z3.N> f16485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public R3.InterfaceC1870u.a f16486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public R3.T f16487h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public R3.InterfaceC1870u[] f16488j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public R3.C1858h f16489k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends U3.s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.N f16490b;

        public a(U3.q r1, p509z3.N r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f16490b = r2
                return
        }

        @Override // U3.s
        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = super.equals(r2)
                if (r0 == 0) goto L16
                boolean r0 = r2 instanceof R3.A.a
                if (r0 != 0) goto Lb
                goto L16
            Lb:
                R3.A$a r2 = (R3.A.a) r2
                z3.N r1 = r1.f16490b
                z3.N r2 = r2.f16490b
                boolean r1 = r1.equals(r2)
                return r1
            L16:
                r1 = 0
                return r1
        }

        @Override // U3.s, U3.u
        public final p509z3.r getFormat(int r2) {
                r1 = this;
                U3.q r0 = r1.f22042a
                int r2 = r0.getIndexInTrackGroup(r2)
                z3.N r1 = r1.f16490b
                z3.r[] r1 = r1.f86553d
                r1 = r1[r2]
                return r1
        }

        @Override // U3.s, U3.q
        public final p509z3.r getSelectedFormat() {
                r1 = this;
                U3.q r0 = r1.f22042a
                int r0 = r0.getSelectedIndexInTrackGroup()
                z3.N r1 = r1.f16490b
                z3.r[] r1 = r1.f86553d
                r1 = r1[r0]
                return r1
        }

        @Override // U3.s, U3.u
        public final p509z3.N getTrackGroup() {
                r0 = this;
                z3.N r0 = r0.f16490b
                return r0
        }

        @Override // U3.s
        public final int hashCode() {
                r1 = this;
                U3.q r0 = r1.f22042a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                z3.N r1 = r1.f16490b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }
    }

    public A(com.apple.android.music.library3.W r7, long[] r8, R3.InterfaceC1870u... r9) {
            r6 = this;
            r0 = 1
            r6.<init>()
            r6.f16483d = r7
            r6.f16480a = r9
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r6.f16484e = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r6.f16485f = r1
            r7.getClass()
            R3.h r7 = new R3.h
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            r7.<init>(r1, r1)
            r6.f16489k = r7
            java.util.IdentityHashMap r7 = new java.util.IdentityHashMap
            r7.<init>()
            r6.f16482c = r7
            r7 = 0
            R3.u[] r1 = new R3.InterfaceC1870u[r7]
            r6.f16488j = r1
            int r1 = r9.length
            boolean[] r1 = new boolean[r1]
            r6.f16481b = r1
        L35:
            int r1 = r9.length
            if (r7 >= r1) goto L51
            r1 = r8[r7]
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L4f
            boolean[] r3 = r6.f16481b
            r3[r7] = r0
            R3.u[] r3 = r6.f16480a
            R3.Q r4 = new R3.Q
            r5 = r9[r7]
            r4.<init>(r5, r1)
            r3[r7] = r4
        L4f:
            int r7 = r7 + r0
            goto L35
        L51:
            return
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f r5) {
            r4 = this;
            java.util.ArrayList<R3.u> r0 = r4.f16484e
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1d
            int r4 = r0.size()
            r1 = 0
            r2 = r1
        Le:
            if (r2 >= r4) goto L1c
            java.lang.Object r3 = r0.get(r2)
            R3.u r3 = (R3.InterfaceC1870u) r3
            r3.a(r5)
            int r2 = r2 + 1
            goto Le
        L1c:
            return r1
        L1d:
            R3.h r4 = r4.f16489k
            boolean r4 = r4.a(r5)
            return r4
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(R3.InterfaceC1870u r18) {
            r17 = this;
            r0 = r17
            java.util.ArrayList<R3.u> r1 = r0.f16484e
            r2 = r18
            r1.remove(r2)
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L10
            return
        L10:
            R3.u[] r1 = r0.f16480a
            int r2 = r1.length
            r4 = 0
            r5 = 0
        L15:
            if (r4 >= r2) goto L23
            r6 = r1[r4]
            R3.T r6 = r6.getTrackGroups()
            int r6 = r6.f16696a
            int r5 = r5 + r6
            int r4 = r4 + 1
            goto L15
        L23:
            z3.N[] r2 = new p509z3.N[r5]
            r4 = 0
            r5 = 0
        L27:
            int r6 = r1.length
            if (r4 >= r6) goto Lbb
            r6 = r1[r4]
            R3.T r6 = r6.getTrackGroups()
            int r7 = r6.f16696a
            r8 = 0
        L33:
            if (r8 >= r7) goto Lb5
            z3.N r9 = r6.a(r8)
            int r10 = r9.f86550a
            z3.r[] r11 = new p509z3.r[r10]
            r12 = 0
        L3e:
            java.lang.String r13 = ":"
            if (r12 >= r10) goto L8a
            z3.r[] r14 = r9.f86553d
            r14 = r14[r12]
            z3.r$a r15 = r14.a()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            r3.append(r13)
            r16 = r1
            java.lang.String r1 = r14.f86902a
            if (r1 != 0) goto L5d
            java.lang.String r1 = ""
        L5d:
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r15.f86947a = r1
            java.lang.String r1 = r14.f86913m
            if (r1 == 0) goto L7e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            r3.append(r13)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r15.l = r1
        L7e:
            z3.r r1 = new z3.r
            r1.<init>(r15)
            r11[r12] = r1
            int r12 = r12 + 1
            r1 = r16
            goto L3e
        L8a:
            r16 = r1
            z3.N r1 = new z3.N
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            r3.append(r13)
            java.lang.String r10 = r9.f86551b
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            r1.<init>(r3, r11)
            java.util.HashMap<z3.N, z3.N> r3 = r0.f16485f
            r3.put(r1, r9)
            int r3 = r5 + 1
            r2[r5] = r1
            int r8 = r8 + 1
            r5 = r3
            r1 = r16
            goto L33
        Lb5:
            r16 = r1
            int r4 = r4 + 1
            goto L27
        Lbb:
            R3.T r1 = new R3.T
            r1.<init>(r2)
            r0.f16487h = r1
            R3.u$a r1 = r0.f16486g
            r1.getClass()
            r1.b(r0)
            return
    }

    @Override // R3.K.a
    public final void c(R3.K r1) {
            r0 = this;
            R3.u r1 = (R3.InterfaceC1870u) r1
            R3.u$a r1 = r0.f16486g
            r1.getClass()
            r1.c(r0)
            return
    }

    @Override // R3.InterfaceC1870u
    public final void d(R3.InterfaceC1870u.a r4, long r5) {
            r3 = this;
            r3.f16486g = r4
            java.util.ArrayList<R3.u> r4 = r3.f16484e
            R3.u[] r0 = r3.f16480a
            java.util.Collections.addAll(r4, r0)
            int r4 = r0.length
            r1 = 0
        Lb:
            if (r1 >= r4) goto L15
            r2 = r0[r1]
            r2.d(r3, r5)
            int r1 = r1 + 1
            goto Lb
        L15:
            return
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long r4, boolean r6) {
            r3 = this;
            R3.u[] r3 = r3.f16488j
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto Le
            r2 = r3[r1]
            r2.discardBuffer(r4, r6)
            int r1 = r1 + 1
            goto L4
        Le:
            return
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] r23, boolean[] r24, R3.J[] r25, boolean[] r26, long r27) {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r25
            int r3 = r1.length
            int[] r3 = new int[r3]
            int r4 = r1.length
            int[] r4 = new int[r4]
            r5 = 0
            r6 = r5
        Le:
            int r7 = r1.length
            java.util.IdentityHashMap<R3.J, java.lang.Integer> r8 = r0.f16482c
            if (r6 >= r7) goto L4b
            r7 = r2[r6]
            if (r7 != 0) goto L19
            r9 = 0
            goto L20
        L19:
            java.lang.Object r7 = r8.get(r7)
            r9 = r7
            java.lang.Integer r9 = (java.lang.Integer) r9
        L20:
            r7 = -1
            if (r9 != 0) goto L25
            r8 = r7
            goto L29
        L25:
            int r8 = r9.intValue()
        L29:
            r3[r6] = r8
            r8 = r1[r6]
            if (r8 == 0) goto L46
            z3.N r7 = r8.getTrackGroup()
            java.lang.String r7 = r7.f86551b
            java.lang.String r8 = ":"
            int r8 = r7.indexOf(r8)
            java.lang.String r7 = r7.substring(r5, r8)
            int r7 = java.lang.Integer.parseInt(r7)
            r4[r6] = r7
            goto L48
        L46:
            r4[r6] = r7
        L48:
            int r6 = r6 + 1
            goto Le
        L4b:
            r8.clear()
            int r6 = r1.length
            R3.J[] r7 = new R3.J[r6]
            int r10 = r1.length
            R3.J[] r14 = new R3.J[r10]
            int r10 = r1.length
            U3.q[] r12 = new U3.q[r10]
            java.util.ArrayList r10 = new java.util.ArrayList
            R3.u[] r11 = r0.f16480a
            int r13 = r11.length
            r10.<init>(r13)
            r16 = r27
            r13 = r5
        L62:
            int r15 = r11.length
            if (r13 >= r15) goto Lfc
            r15 = r5
            r18 = 0
        L68:
            int r9 = r1.length
            if (r15 >= r9) goto La2
            r9 = r3[r15]
            if (r9 != r13) goto L72
            r9 = r2[r15]
            goto L74
        L72:
            r9 = r18
        L74:
            r14[r15] = r9
            r9 = r4[r15]
            if (r9 != r13) goto L98
            r9 = r1[r15]
            r9.getClass()
            z3.N r5 = r9.getTrackGroup()
            r19 = r3
            java.util.HashMap<z3.N, z3.N> r3 = r0.f16485f
            java.lang.Object r3 = r3.get(r5)
            z3.N r3 = (p509z3.N) r3
            r3.getClass()
            R3.A$a r5 = new R3.A$a
            r5.<init>(r9, r3)
            r12[r15] = r5
            goto L9c
        L98:
            r19 = r3
            r12[r15] = r18
        L9c:
            int r15 = r15 + 1
            r3 = r19
            r5 = 0
            goto L68
        La2:
            r19 = r3
            r3 = r11
            r11 = r3[r13]
            r15 = r26
            r5 = r13
            r13 = r24
            long r20 = r11.g(r12, r13, r14, r15, r16)
            if (r5 != 0) goto Lb5
            r16 = r20
            goto Lb9
        Lb5:
            int r9 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r9 != 0) goto Lf4
        Lb9:
            r9 = 0
            r11 = 0
        Lbb:
            int r13 = r1.length
            if (r9 >= r13) goto Le5
            r13 = r4[r9]
            r15 = 1
            if (r13 != r5) goto Ld5
            r11 = r14[r9]
            r11.getClass()
            r13 = r14[r9]
            r7[r9] = r13
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)
            r8.put(r11, r13)
            r11 = r15
            goto Le2
        Ld5:
            r13 = r19[r9]
            if (r13 != r5) goto Le2
            r13 = r14[r9]
            if (r13 != 0) goto Lde
            goto Ldf
        Lde:
            r15 = 0
        Ldf:
            F3.m.y(r15)
        Le2:
            int r9 = r9 + 1
            goto Lbb
        Le5:
            if (r11 == 0) goto Lec
            r9 = r3[r5]
            r10.add(r9)
        Lec:
            int r13 = r5 + 1
            r11 = r3
            r3 = r19
            r5 = 0
            goto L62
        Lf4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Children enabled at different positions."
            r0.<init>(r1)
            throw r0
        Lfc:
            r1 = r5
            java.lang.System.arraycopy(r7, r1, r2, r1, r6)
            R3.u[] r1 = new R3.InterfaceC1870u[r1]
            java.lang.Object[] r1 = r10.toArray(r1)
            R3.u[] r1 = (R3.InterfaceC1870u[]) r1
            r0.f16488j = r1
            Hd.w r1 = new Hd.w
            r2 = 4
            r1.<init>(r2)
            java.util.AbstractList r1 = Uf.S.a(r1, r10)
            com.apple.android.music.library3.W r2 = r0.f16483d
            r2.getClass()
            R3.h r2 = new R3.h
            r2.<init>(r10, r1)
            r0.f16489k = r2
            return r16
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
            r2 = this;
            R3.h r2 = r2.f16489k
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
            r2 = this;
            R3.h r2 = r2.f16489k
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final R3.T getTrackGroups() {
            r0 = this;
            R3.T r0 = r0.f16487h
            r0.getClass()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final long i(long r4, I3.A0 r6) {
            r3 = this;
            R3.u[] r0 = r3.f16488j
            int r1 = r0.length
            r2 = 0
            if (r1 <= 0) goto L9
            r3 = r0[r2]
            goto Ld
        L9:
            R3.u[] r3 = r3.f16480a
            r3 = r3[r2]
        Ld:
            long r3 = r3.i(r4, r6)
            return r3
    }

    @Override // R3.K
    public final boolean isLoading() {
            r0 = this;
            R3.h r0 = r0.f16489k
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws java.io.IOException {
            r3 = this;
            R3.u[] r3 = r3.f16480a
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto Le
            r2 = r3[r1]
            r2.maybeThrowPrepareError()
            int r1 = r1 + 1
            goto L4
        Le:
            return
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
            r15 = this;
            R3.u[] r0 = r15.f16488j
            int r1 = r0.length
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = 0
            r6 = r2
            r5 = r4
        Lb:
            if (r5 >= r1) goto L5e
            r8 = r0[r5]
            long r9 = r8.readDiscontinuity()
            int r11 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            java.lang.String r12 = "Unexpected child seekToUs result."
            if (r11 == 0) goto L48
            int r11 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r11 != 0) goto L3b
            R3.u[] r6 = r15.f16488j
            int r7 = r6.length
            r11 = r4
        L21:
            if (r11 >= r7) goto L39
            r13 = r6[r11]
            if (r13 != r8) goto L28
            goto L39
        L28:
            long r13 = r13.seekToUs(r9)
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 != 0) goto L33
            int r11 = r11 + 1
            goto L21
        L33:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            r15.<init>(r12)
            throw r15
        L39:
            r6 = r9
            goto L5b
        L3b:
            int r8 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r8 != 0) goto L40
            goto L5b
        L40:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Conflicting discontinuities."
            r15.<init>(r0)
            throw r15
        L48:
            int r9 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r9 == 0) goto L5b
            long r8 = r8.seekToUs(r6)
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 != 0) goto L55
            goto L5b
        L55:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            r15.<init>(r12)
            throw r15
        L5b:
            int r5 = r5 + 1
            goto Lb
        L5e:
            return r6
    }

    @Override // R3.K
    public final void reevaluateBuffer(long r1) {
            r0 = this;
            R3.h r0 = r0.f16489k
            r0.reevaluateBuffer(r1)
            return
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long r4) {
            r3 = this;
            R3.u[] r0 = r3.f16488j
            r1 = 0
            r0 = r0[r1]
            long r4 = r0.seekToUs(r4)
            r0 = 1
        La:
            R3.u[] r1 = r3.f16488j
            int r2 = r1.length
            if (r0 >= r2) goto L24
            r1 = r1[r0]
            long r1 = r1.seekToUs(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L1c
            int r0 = r0 + 1
            goto La
        L1c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Unexpected child seekToUs result."
            r3.<init>(r4)
            throw r3
        L24:
            return r4
    }
}
