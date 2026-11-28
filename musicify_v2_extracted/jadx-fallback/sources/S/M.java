package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.W f18615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18619e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p252m1.Z f18620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p252m1.y0 f18621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f18623d;

        public a(p252m1.Z r1, p252m1.y0 r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f18620a = r1
                r0.f18621b = r2
                r0.f18622c = r3
                r1 = 1
                r0.f18623d = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f18624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f18625b;

        public b(boolean r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f18624a = r1
                r0.f18625b = r2
                return
        }
    }

    public M(S.W r1, long r2, int r4, int r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f18615a = r1
            r0.f18616b = r2
            r0.f18617c = r4
            r0.f18618d = r5
            r0.f18619e = r6
            return
    }

    public final S.M.a a(S.M.b r5, boolean r6, int r7, int r8, int r9, int r10) {
            r4 = this;
            boolean r5 = r5.f18625b
            r0 = 0
            if (r5 != 0) goto L6
            goto L4e
        L6:
            S.W r4 = r4.f18615a
            r4.getClass()
            int[] r5 = S.W.a.f18690a
            S.T$a r1 = r4.f18683a
            int r1 = r1.ordinal()
            r5 = r5[r1]
            r1 = 1
            if (r5 == r1) goto L40
            r2 = 2
            if (r5 == r2) goto L40
            r2 = 3
            if (r5 == r2) goto L28
            r2 = 4
            if (r5 != r2) goto L22
            goto L28
        L22:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L28:
            if (r6 == 0) goto L31
            m1.Z r5 = r4.f18684b
            F.h r6 = r4.f18688f
            m1.y0 r4 = r4.f18685c
            goto L3e
        L31:
            r5 = -1
            if (r7 < r5) goto L39
            if (r8 < 0) goto L39
            m1.Z r5 = r4.f18686d
            goto L3a
        L39:
            r5 = r0
        L3a:
            F.h r6 = r4.f18689g
            m1.y0 r4 = r4.f18687e
        L3e:
            if (r5 != 0) goto L42
        L40:
            r8 = r0
            goto L4c
        L42:
            S.M$a r8 = new S.M$a
            kotlin.jvm.internal.l.d(r6)
            long r2 = r6.f3635a
            r8.<init>(r5, r4, r2)
        L4c:
            if (r8 != 0) goto L4f
        L4e:
            return r0
        L4f:
            if (r7 < 0) goto L63
            if (r10 == 0) goto L64
            r4 = 32
            long r5 = r8.f18622c
            long r4 = r5 >> r4
            int r4 = (int) r4
            int r9 = r9 - r4
            if (r9 < 0) goto L63
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r10 >= r4) goto L63
            goto L64
        L63:
            r1 = 0
        L64:
            r8.f18623d = r1
            return r8
    }

    public final S.M.b b(boolean r20, int r21, long r22, F.C1100h r24, int r25, int r26, int r27, boolean r28, boolean r29) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r24
            r3 = r25
            r4 = r27
            int r7 = r26 + r4
            r11 = 1
            if (r2 != 0) goto L15
            S.M$b r0 = new S.M$b
            r0.<init>(r11, r11)
            return r0
        L15:
            S.W r5 = r0.f18615a
            S.T$a r6 = r5.f18683a
            S.T$a r8 = S.T.a.Visible
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r2.f3635a
            if (r6 != r8) goto L25
            goto L39
        L25:
            int r2 = r0.f18617c
            if (r3 < r2) goto L2a
            goto L33
        L2a:
            long r14 = r22 & r9
            int r2 = (int) r14
            long r14 = r12 & r9
            int r6 = (int) r14
            int r2 = r2 - r6
            if (r2 >= 0) goto L39
        L33:
            S.M$b r0 = new S.M$b
            r0.<init>(r11, r11)
            return r0
        L39:
            int r2 = r0.f18618d
            int r6 = r0.f18619e
            long r14 = r0.f18616b
            r8 = 2147483647(0x7fffffff, float:NaN)
            r16 = 32
            if (r1 != 0) goto L4a
            r17 = r9
        L48:
            r8 = r3
            goto L97
        L4a:
            if (r1 < r8) goto L4f
            r17 = r9
            goto L5c
        L4f:
            r17 = r9
            long r9 = r22 >> r16
            int r9 = (int) r9
            r10 = r9
            long r8 = r12 >> r16
            int r8 = (int) r8
            int r9 = r10 - r8
            if (r9 >= 0) goto L48
        L5c:
            if (r28 == 0) goto L64
            S.M$b r0 = new S.M$b
            r0.<init>(r11, r11)
            return r0
        L64:
            int r1 = O1.a.h(r14)
            long r8 = r22 & r17
            int r5 = (int) r8
            int r5 = r5 - r6
            int r5 = r5 - r4
            long r4 = F.C1100h.a(r1, r5)
            long r8 = r12 >> r16
            int r1 = (int) r8
            int r1 = r1 - r2
            long r8 = r12 & r17
            int r2 = (int) r8
            long r1 = F.C1100h.a(r1, r2)
            r8 = r3
            r3 = r4
            F.h r5 = new F.h
            r5.<init>(r1)
            int r6 = r8 + 1
            r2 = 0
            r8 = 0
            r9 = 1
            r10 = 0
            r1 = r20
            S.M$b r0 = r0.b(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            S.M$b r1 = new S.M$b
            boolean r0 = r0.f18625b
            r1.<init>(r11, r0)
            return r1
        L97:
            long r9 = r12 & r17
            int r0 = (int) r9
            int r3 = java.lang.Math.max(r4, r0)
            int r7 = r3 + r26
            if (r29 == 0) goto La5
            r3 = 0
        La3:
            r5 = r3
            goto Lac
        La5:
            r3 = r20
            F.h r3 = r5.a(r8, r7, r3)
            goto La3
        Lac:
            if (r5 == 0) goto Lf3
            int r1 = r1 + r11
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r1 < r3) goto Lb5
            goto Lc5
        Lb5:
            long r9 = r22 >> r16
            int r1 = (int) r9
            long r9 = r12 >> r16
            int r3 = (int) r9
            int r1 = r1 - r3
            int r1 = r1 - r2
            long r2 = r5.f3635a
            long r2 = r2 >> r16
            int r2 = (int) r2
            int r1 = r1 - r2
            if (r1 >= 0) goto Lf3
        Lc5:
            if (r29 == 0) goto Lcd
            S.M$b r0 = new S.M$b
            r0.<init>(r11, r11)
            return r0
        Lcd:
            int r1 = O1.a.h(r14)
            long r2 = r22 & r17
            int r2 = (int) r2
            int r2 = r2 - r6
            int r0 = java.lang.Math.max(r4, r0)
            int r2 = r2 - r0
            long r3 = F.C1100h.a(r1, r2)
            int r6 = r8 + 1
            r2 = 0
            r8 = 0
            r1 = 0
            r9 = 1
            r10 = 1
            r0 = r19
            S.M$b r0 = r0.b(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            S.M$b r1 = new S.M$b
            boolean r0 = r0.f18625b
            r1.<init>(r0, r0)
            return r1
        Lf3:
            S.M$b r0 = new S.M$b
            r1 = 0
            r0.<init>(r1, r1)
            return r0
    }
}
