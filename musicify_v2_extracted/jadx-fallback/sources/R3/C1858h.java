package R3;

/* JADX INFO: renamed from: R3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1858h implements R3.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.l0 f16756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f16757b;

    /* JADX INFO: renamed from: R3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements R3.K {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R3.K f16758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uf.E<java.lang.Integer> f16759b;

        public a(R3.K r1, java.util.List<java.lang.Integer> r2) {
                r0 = this;
                r0.<init>()
                r0.f16758a = r1
                Uf.E r1 = Uf.E.y(r2)
                r0.f16759b = r1
                return
        }

        @Override // R3.K
        public final boolean a(androidx.media3.exoplayer.f r1) {
                r0 = this;
                R3.K r0 = r0.f16758a
                boolean r0 = r0.a(r1)
                return r0
        }

        @Override // R3.K
        public final long getBufferedPositionUs() {
                r2 = this;
                R3.K r2 = r2.f16758a
                long r0 = r2.getBufferedPositionUs()
                return r0
        }

        @Override // R3.K
        public final long getNextLoadPositionUs() {
                r2 = this;
                R3.K r2 = r2.f16758a
                long r0 = r2.getNextLoadPositionUs()
                return r0
        }

        @Override // R3.K
        public final boolean isLoading() {
                r0 = this;
                R3.K r0 = r0.f16758a
                boolean r0 = r0.isLoading()
                return r0
        }

        @Override // R3.K
        public final void reevaluateBuffer(long r1) {
                r0 = this;
                R3.K r0 = r0.f16758a
                r0.reevaluateBuffer(r1)
                return
        }
    }

    public C1858h(java.util.List<? extends R3.K> r7, java.util.List<java.util.List<java.lang.Integer>> r8) {
            r6 = this;
            r0 = 1
            r6.<init>()
            Uf.E$b r1 = Uf.E.f22670b
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
            int r2 = r7.size()
            int r3 = r8.size()
            r4 = 0
            if (r2 != r3) goto L18
            r2 = r0
            goto L19
        L18:
            r2 = r4
        L19:
            F3.m.n(r2)
        L1c:
            int r2 = r7.size()
            if (r4 >= r2) goto L38
            R3.h$a r2 = new R3.h$a
            java.lang.Object r3 = r7.get(r4)
            R3.K r3 = (R3.K) r3
            java.lang.Object r5 = r8.get(r4)
            java.util.List r5 = (java.util.List) r5
            r2.<init>(r3, r5)
            r1.c(r2)
            int r4 = r4 + r0
            goto L1c
        L38:
            Uf.l0 r7 = r1.g()
            r6.f16756a = r7
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f16757b = r7
            return
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f r14) {
            r13 = this;
            r0 = 0
            r1 = r0
        L2:
            long r2 = r13.getNextLoadPositionUs()
            r4 = -9223372036854775808
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto Ld
            return r1
        Ld:
            r6 = r0
            r7 = r6
        Lf:
            Uf.l0 r8 = r13.f16756a
            int r9 = r8.f22822d
            if (r6 >= r9) goto L44
            java.lang.Object r9 = r8.get(r6)
            R3.h$a r9 = (R3.C1858h.a) r9
            R3.K r9 = r9.f16758a
            long r9 = r9.getNextLoadPositionUs()
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r11 == 0) goto L2d
            long r11 = r14.f31985a
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 > 0) goto L2d
            r11 = 1
            goto L2e
        L2d:
            r11 = r0
        L2e:
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 == 0) goto L34
            if (r11 == 0) goto L41
        L34:
            java.lang.Object r8 = r8.get(r6)
            R3.h$a r8 = (R3.C1858h.a) r8
            R3.K r8 = r8.f16758a
            boolean r8 = r8.a(r14)
            r7 = r7 | r8
        L41:
            int r6 = r6 + 1
            goto Lf
        L44:
            r1 = r1 | r7
            if (r7 != 0) goto L2
            return r1
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
            r13 = this;
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2 = 0
            r3 = r0
            r5 = r3
        L8:
            Uf.l0 r7 = r13.f16756a
            int r8 = r7.f22822d
            r9 = -9223372036854775808
            if (r2 >= r8) goto L52
            java.lang.Object r7 = r7.get(r2)
            R3.h$a r7 = (R3.C1858h.a) r7
            R3.K r8 = r7.f16758a
            long r11 = r8.getBufferedPositionUs()
            r8 = 1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            Uf.E<java.lang.Integer> r7 = r7.f16759b
            boolean r8 = r7.contains(r8)
            if (r8 != 0) goto L3f
            r8 = 2
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r8 = r7.contains(r8)
            if (r8 != 0) goto L3f
            r8 = 4
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L47
        L3f:
            int r7 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r7 == 0) goto L47
            long r3 = java.lang.Math.min(r3, r11)
        L47:
            int r7 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r7 == 0) goto L4f
            long r5 = java.lang.Math.min(r5, r11)
        L4f:
            int r2 = r2 + 1
            goto L8
        L52:
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 == 0) goto L59
            r13.f16757b = r3
            return r3
        L59:
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L6a
            long r0 = r13.f16757b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L69
            return r0
        L69:
            return r5
        L6a:
            return r9
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
            r9 = this;
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2 = 0
            r3 = r0
        L7:
            Uf.l0 r5 = r9.f16756a
            int r6 = r5.f22822d
            r7 = -9223372036854775808
            if (r2 >= r6) goto L26
            java.lang.Object r5 = r5.get(r2)
            R3.h$a r5 = (R3.C1858h.a) r5
            R3.K r5 = r5.f16758a
            long r5 = r5.getNextLoadPositionUs()
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L23
            long r3 = java.lang.Math.min(r3, r5)
        L23:
            int r2 = r2 + 1
            goto L7
        L26:
            int r9 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r9 != 0) goto L2b
            return r7
        L2b:
            return r3
    }

    @Override // R3.K
    public final boolean isLoading() {
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            Uf.l0 r2 = r4.f16756a
            int r3 = r2.f22822d
            if (r1 >= r3) goto L1b
            java.lang.Object r2 = r2.get(r1)
            R3.h$a r2 = (R3.C1858h.a) r2
            R3.K r2 = r2.f16758a
            boolean r2 = r2.isLoading()
            if (r2 == 0) goto L18
            r4 = 1
            return r4
        L18:
            int r1 = r1 + 1
            goto L2
        L1b:
            return r0
    }

    @Override // R3.K
    public final void reevaluateBuffer(long r4) {
            r3 = this;
            r0 = 0
        L1:
            Uf.l0 r1 = r3.f16756a
            int r2 = r1.f22822d
            if (r0 >= r2) goto L13
            java.lang.Object r1 = r1.get(r0)
            R3.h$a r1 = (R3.C1858h.a) r1
            r1.reevaluateBuffer(r4)
            int r0 = r0 + 1
            goto L1
        L13:
            return
    }
}
