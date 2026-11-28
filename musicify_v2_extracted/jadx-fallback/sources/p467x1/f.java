package p467x1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.B<x1.f.a> f82767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x1.f.a f82768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f82769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f82770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f82771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f82772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f82773g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final W.C2633c.a f82775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final K.I f82776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public x1.f.a f82777d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f82778e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f82779f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f82780g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p467x1.f f82781h;

        public a(p467x1.f r1, int r2, W.C2633c.a r3, K.I r4) {
                r0 = this;
                r0.<init>()
                r0.f82781h = r1
                r0.f82774a = r2
                r0.f82775b = r3
                r0.f82776c = r4
                r1 = -9223372036854775808
                r0.f82780g = r1
                return
        }

        public final void a(long r16, long r18, long r20, long r22, float[] r24) {
                r15 = this;
                x1.f r1 = r15.f82781h
                long r11 = r1.f82772f
                W.c$a r14 = r15.f82775b
                r1 = 2
                o1.d0 r1 = p291o1.C5571k.e(r14, r1)
                o1.E r2 = p291o1.C5571k.g(r14)
                boolean r3 = r2.h()
                if (r3 != 0) goto L17
                r1 = 0
                goto L7b
            L17:
                o1.b0 r2 = r2.f66494i0
                o1.d0 r3 = r2.f66678d
                if (r3 == r1) goto L6b
                r3 = 32
                long r4 = r16 >> r3
                int r4 = (int) r4
                float r4 = (float) r4
                r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r7 = r16 & r5
                int r7 = (int) r7
                float r7 = (float) r7
                int r4 = java.lang.Float.floatToRawIntBits(r4)
                long r8 = (long) r4
                int r4 = java.lang.Float.floatToRawIntBits(r7)
                r18 = r3
                long r3 = (long) r4
                long r7 = r8 << r18
                long r3 = r3 & r5
                long r3 = r3 | r7
                long r7 = r1.f65021c
                o1.d0 r2 = r2.f66678d
                r2.getClass()
                long r1 = r2.H(r1, r3)
                long r3 = E1.M.s(r1)
                x1.e r2 = new x1.e
                long r9 = r3 >> r18
                int r1 = (int) r9
                long r9 = r7 >> r18
                int r9 = (int) r9
                int r1 = r1 + r9
                long r9 = r3 & r5
                int r9 = (int) r9
                long r7 = r7 & r5
                int r7 = (int) r7
                int r9 = r9 + r7
                long r7 = (long) r1
                long r7 = r7 << r18
                long r9 = (long) r9
                long r5 = r5 & r9
                long r5 = r5 | r7
                r7 = r20
                r9 = r22
                r13 = r24
                r2.<init>(r3, r5, r7, r9, r11, r13, r14)
            L69:
                r1 = r2
                goto L7b
            L6b:
                x1.e r2 = new x1.e
                r3 = r16
                r5 = r18
                r7 = r20
                r9 = r22
                r13 = r24
                r2.<init>(r3, r5, r7, r9, r11, r13, r14)
                goto L69
            L7b:
                if (r1 != 0) goto L7e
                return
            L7e:
                K.I r0 = r15.f82776c
                r0.invoke(r1)
                return
        }

        public final void b() {
                r9 = this;
                x1.f r0 = r9.f82781h
                F.B<x1.f$a> r1 = r0.f82767a
                int r2 = r9.f82774a
                java.lang.Object r3 = r1.g(r2)
                x1.f$a r3 = (x1.f.a) r3
                r4 = 0
                if (r3 != 0) goto L10
                goto L5d
            L10:
                boolean r5 = r3.equals(r9)
                if (r5 == 0) goto L4b
                x1.f$a r0 = r9.f82777d
                r9.f82777d = r4
                if (r0 == 0) goto L2b
                int r9 = r1.d(r2)
                java.lang.Object[] r3 = r1.f3641c
                r4 = r3[r9]
                int[] r1 = r1.f3640b
                r1[r9] = r2
                r3[r9] = r0
                return
            L2b:
                W.c$a r9 = r9.f82775b
                O0.i$c r9 = r9.f14367a
                o1.E r9 = p291o1.C5571k.g(r9)
                boolean r0 = r9.f66492h
                if (r0 == 0) goto L81
                o1.q0 r0 = p291o1.I.a(r9)
                x1.d r0 = r0.getRectManager()
                r0.getClass()
                int r9 = r9.f66480b
                x1.a r0 = r0.f82750a
                r1 = 0
                r0.c(r9, r1)
                return
            L4b:
                int r5 = r1.d(r2)
                java.lang.Object[] r6 = r1.f3641c
                r7 = r6[r5]
                int[] r1 = r1.f3640b
                r1[r5] = r2
                r6[r5] = r3
            L59:
                x1.f$a r1 = r3.f82777d
                if (r1 != 0) goto L82
            L5d:
                x1.f$a r1 = r0.f82768b
                if (r1 != r9) goto L68
                x1.f$a r1 = r1.f82777d
                r0.f82768b = r1
                r9.f82777d = r4
                return
            L68:
                if (r1 == 0) goto L6d
                x1.f$a r0 = r1.f82777d
                goto L6e
            L6d:
                r0 = r4
            L6e:
                r8 = r1
                r1 = r0
                r0 = r8
                if (r1 == 0) goto L81
                if (r1 != r9) goto L7e
                if (r0 == 0) goto L7b
                x1.f$a r1 = r1.f82777d
                r0.f82777d = r1
            L7b:
                r9.f82777d = r4
                return
            L7e:
                x1.f$a r0 = r1.f82777d
                goto L6e
            L81:
                return
            L82:
                if (r1 != r9) goto L8b
                x1.f$a r0 = r9.f82777d
                r3.f82777d = r0
                r9.f82777d = r4
                return
            L8b:
                r3 = r1
                goto L59
        }
    }

    public f() {
            r2 = this;
            r2.<init>()
            F.B r0 = F.C1104l.f3644a
            F.B r0 = new F.B
            r0.<init>()
            r2.f82767a = r0
            r0 = -1
            r2.f82769c = r0
            r0 = 0
            r2.f82770d = r0
            r2.f82771e = r0
            return
    }

    public final void a(x1.f.a r11, long r12, long r14, float[] r16, long r17) {
            r10 = this;
            r0 = r17
            long r2 = r11.f82780g
            long r4 = r0 - r2
            r6 = 0
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 > 0) goto L15
            r4 = -9223372036854775808
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 != 0) goto L13
            goto L15
        L13:
            r10 = 0
            goto L16
        L15:
            r10 = 1
        L16:
            if (r10 == 0) goto L26
            r11.f82780g = r0
            long r1 = r11.f82778e
            long r3 = r11.f82779f
            r0 = r11
            r5 = r12
            r7 = r14
            r9 = r16
            r0.a(r1, r3, r5, r7, r9)
        L26:
            return
    }
}
