package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p450w4.n f80218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p509z3.r f80219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f80220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.K f80221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f80222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.M f80223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f80224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f80225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f80226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f80227j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.lang.Comparable<w4.k.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f80228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f80229b;

        public a(long r1, byte[] r3) {
                r0 = this;
                r0.<init>()
                r0.f80228a = r1
                r0.f80229b = r3
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(w4.k.a r3) {
                r2 = this;
                w4.k$a r3 = (w4.k.a) r3
                long r0 = r2.f80228a
                long r2 = r3.f80228a
                int r2 = java.lang.Long.compare(r0, r2)
                return r2
        }
    }

    public k(p450w4.n r3) {
            r2 = this;
            r2.<init>()
            r2.f80218a = r3
            byte[] r3 = C3.d0.f1725f
            r2.f80222e = r3
            C3.K r3 = new C3.K
            r3.<init>()
            r2.f80221d = r3
            r3 = 0
            r2.f80219b = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f80220c = r3
            r3 = 0
            r2.f80225h = r3
            long[] r3 = C3.d0.f1726g
            r2.f80226i = r3
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f80227j = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r8) {
            r7 = this;
            int r0 = r7.f80225h
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            F3.m.y(r0)
            r0 = 3
            Z3.M r0 = r8.track(r1, r0)
            r7.f80223f = r0
            z3.r r3 = r7.f80219b
            if (r3 == 0) goto L34
            r0.f(r3)
            r8.endTracks()
            Z3.C r0 = new Z3.C
            r3 = 0
            long[] r5 = new long[r2]
            r5[r1] = r3
            long[] r6 = new long[r2]
            r6[r1] = r3
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.<init>(r3, r5, r6)
            r8.b(r0)
        L34:
            r7.f80225h = r2
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r1) throws java.io.IOException {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r24, Z3.E r25) throws java.io.IOException {
            r23 = this;
            r0 = r23
            int r1 = r0.f80225h
            r2 = 0
            r3 = 1
            if (r1 == 0) goto Ld
            r4 = 5
            if (r1 == r4) goto Ld
            r1 = r3
            goto Le
        Ld:
            r1 = r2
        Le:
            F3.m.y(r1)
            int r1 = r0.f80225h
            r4 = 2
            r5 = 1024(0x400, float:1.435E-42)
            r6 = -1
            if (r1 != r3) goto L3d
            r1 = r24
            Z3.j r1 = (Z3.C2802j) r1
            long r8 = r1.f28091c
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 == 0) goto L2f
            r1 = r24
            Z3.j r1 = (Z3.C2802j) r1
            long r8 = r1.f28091c
            int r1 = Yf.b.i1(r8)
            goto L30
        L2f:
            r1 = r5
        L30:
            byte[] r8 = r0.f80222e
            int r8 = r8.length
            if (r1 <= r8) goto L39
            byte[] r1 = new byte[r1]
            r0.f80222e = r1
        L39:
            r0.f80224g = r2
            r0.f80225h = r4
        L3d:
            int r1 = r0.f80225h
            java.util.ArrayList r8 = r0.f80220c
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11 = 4
            r12 = -1
            if (r1 != r4) goto Lda
            byte[] r1 = r0.f80222e
            int r4 = r1.length
            int r13 = r0.f80224g
            if (r4 != r13) goto L59
            int r4 = r1.length
            int r4 = r4 + r5
            byte[] r1 = java.util.Arrays.copyOf(r1, r4)
            r0.f80222e = r1
        L59:
            byte[] r1 = r0.f80222e
            int r4 = r0.f80224g
            int r13 = r1.length
            int r13 = r13 - r4
            r14 = r24
            Z3.j r14 = (Z3.C2802j) r14
            int r1 = r14.read(r1, r4, r13)
            if (r1 == r12) goto L6e
            int r4 = r0.f80224g
            int r4 = r4 + r1
            r0.f80224g = r4
        L6e:
            long r13 = r14.f28091c
            int r4 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r4 == 0) goto L7d
            int r4 = r0.f80224g
            r15 = r6
            long r5 = (long) r4
            int r4 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r4 == 0) goto L80
            goto L7e
        L7d:
            r15 = r6
        L7e:
            if (r1 != r12) goto Ldb
        L80:
            long r4 = r0.f80227j     // Catch: java.lang.RuntimeException -> Ld2
            int r1 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r1 == 0) goto L8e
            w4.n$b r1 = new w4.n$b     // Catch: java.lang.RuntimeException -> Ld2
            r1.<init>(r4, r3)     // Catch: java.lang.RuntimeException -> Ld2
        L8b:
            r21 = r1
            goto L91
        L8e:
            w4.n$b r1 = w4.n.b.f80234c     // Catch: java.lang.RuntimeException -> Ld2
            goto L8b
        L91:
            w4.n r1 = r0.f80218a     // Catch: java.lang.RuntimeException -> Ld2
            byte[] r4 = r0.f80222e     // Catch: java.lang.RuntimeException -> Ld2
            int r5 = r0.f80224g     // Catch: java.lang.RuntimeException -> Ld2
            D9.o r6 = new D9.o     // Catch: java.lang.RuntimeException -> Ld2
            r7 = 6
            r6.<init>(r0, r7)     // Catch: java.lang.RuntimeException -> Ld2
            r19 = 0
            r17 = r1
            r18 = r4
            r20 = r5
            r22 = r6
            r17.b(r18, r19, r20, r21, r22)     // Catch: java.lang.RuntimeException -> Ld2
            java.util.Collections.sort(r8)     // Catch: java.lang.RuntimeException -> Ld2
            int r1 = r8.size()     // Catch: java.lang.RuntimeException -> Ld2
            long[] r1 = new long[r1]     // Catch: java.lang.RuntimeException -> Ld2
            r0.f80226i = r1     // Catch: java.lang.RuntimeException -> Ld2
            r1 = r2
        Lb6:
            int r4 = r8.size()     // Catch: java.lang.RuntimeException -> Ld2
            if (r1 >= r4) goto Lcb
            long[] r4 = r0.f80226i     // Catch: java.lang.RuntimeException -> Ld2
            java.lang.Object r5 = r8.get(r1)     // Catch: java.lang.RuntimeException -> Ld2
            w4.k$a r5 = (w4.k.a) r5     // Catch: java.lang.RuntimeException -> Ld2
            long r5 = r5.f80228a     // Catch: java.lang.RuntimeException -> Ld2
            r4[r1] = r5     // Catch: java.lang.RuntimeException -> Ld2
            int r1 = r1 + 1
            goto Lb6
        Lcb:
            byte[] r1 = C3.d0.f1725f     // Catch: java.lang.RuntimeException -> Ld2
            r0.f80222e = r1     // Catch: java.lang.RuntimeException -> Ld2
            r0.f80225h = r11
            goto Ldb
        Ld2:
            r0 = move-exception
            java.lang.String r1 = "SubtitleParser failed."
            z3.B r0 = p509z3.B.a(r0, r1)
            throw r0
        Lda:
            r15 = r6
        Ldb:
            int r1 = r0.f80225h
            r4 = 3
            if (r1 != r4) goto L123
            r1 = r24
            Z3.j r1 = (Z3.C2802j) r1
            long r4 = r1.f28091c
            int r1 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r1 == 0) goto Lf5
            r1 = r24
            Z3.j r1 = (Z3.C2802j) r1
            long r4 = r1.f28091c
            int r5 = Yf.b.i1(r4)
            goto Lf7
        Lf5:
            r5 = 1024(0x400, float:1.435E-42)
        Lf7:
            r1 = r24
            Z3.j r1 = (Z3.C2802j) r1
            int r1 = r1.g(r5)
            if (r1 != r12) goto L123
            long r4 = r0.f80227j
            int r1 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r1 != 0) goto L109
            r1 = r2
            goto L10f
        L109:
            long[] r1 = r0.f80226i
            int r1 = C3.d0.f(r1, r4, r3)
        L10f:
            int r3 = r8.size()
            if (r1 >= r3) goto L121
            java.lang.Object r3 = r8.get(r1)
            w4.k$a r3 = (w4.k.a) r3
            r0.f(r3)
            int r1 = r1 + 1
            goto L10f
        L121:
            r0.f80225h = r11
        L123:
            int r0 = r0.f80225h
            if (r0 != r11) goto L128
            return r12
        L128:
            return r2
    }

    public final void f(w4.k.a r9) {
            r8 = this;
            Z3.M r0 = r8.f80223f
            r0.getClass()
            byte[] r0 = r9.f80229b
            int r5 = r0.length
            C3.K r1 = r8.f80221d
            r1.getClass()
            int r2 = r0.length
            r1.L(r0, r2)
            Z3.M r0 = r8.f80223f
            r0.b(r5, r1)
            Z3.M r1 = r8.f80223f
            long r2 = r9.f80228a
            r4 = 1
            r6 = 0
            r7 = 0
            r1.e(r2, r4, r5, r6, r7)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r2 = this;
            int r0 = r2.f80225h
            r1 = 5
            if (r0 != r1) goto L6
            return
        L6:
            w4.n r0 = r2.f80218a
            r0.reset()
            r2.f80225h = r1
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r2, long r4) {
            r1 = this;
            int r2 = r1.f80225h
            r3 = 1
            if (r2 == 0) goto La
            r0 = 5
            if (r2 == r0) goto La
            r2 = r3
            goto Lb
        La:
            r2 = 0
        Lb:
            F3.m.y(r2)
            r1.f80227j = r4
            int r2 = r1.f80225h
            r4 = 2
            if (r2 != r4) goto L17
            r1.f80225h = r3
        L17:
            int r2 = r1.f80225h
            r3 = 4
            if (r2 != r3) goto L1f
            r2 = 3
            r1.f80225h = r2
        L1f:
            return
    }
}
