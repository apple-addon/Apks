package p024b0;

/* JADX INFO: renamed from: b0.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3052w0 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p024b0.U0 f34725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p507z1.Q, kotlin.Unit> f34726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E1.L f34727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E1.B f34728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O1.c f34729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f34730f;

    public C3052w0(p024b0.U0 r1, p308oi.l<? super p507z1.Q, kotlin.Unit> r2, E1.L r3, E1.B r4, O1.c r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f34725a = r1
            r0.f34726b = r2
            r0.f34727c = r3
            r0.f34728d = r4
            r0.f34729e = r5
            r0.f34730f = r6
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r27, java.util.List<? extends p252m1.Z> r28, long r29) {
            r26 = this;
            r0 = r26
            b0.U0 r13 = r0.f34725a
            M0.g r1 = M0.g.a.a()
            if (r1 == 0) goto Lf
            oi.l r2 = r1.e()
            goto L10
        Lf:
            r2 = 0
        L10:
            M0.g r3 = M0.g.a.b(r1)
            b0.O1 r15 = r13.d()     // Catch: java.lang.Throwable -> L244
            M0.g.a.d(r1, r3, r2)
            if (r15 == 0) goto L20
            z1.Q r1 = r15.f34333a
            goto L21
        L20:
            r1 = 0
        L21:
            b0.k1 r2 = r13.f34390a
            O1.n r9 = r27.getLayoutDirection()
            int r3 = r2.f34571f
            r5 = 0
            r16 = 32
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r6 = 2
            boolean r7 = r2.f34570e
            int r8 = r2.f34568c
            if (r1 == 0) goto Lfb
            z1.s r10 = r1.f86314b
            z1.t r11 = r10.f86397a
            boolean r11 = r11.a()
            if (r11 == 0) goto L44
            goto Lfb
        L44:
            z1.P r11 = r1.f86313a
            z1.c r12 = r2.f34566a
            z1.c r4 = r11.f86303a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r12)
            if (r4 == 0) goto Lfb
            z1.X r4 = r11.f86304b
            z1.X r12 = r2.f34567b
            boolean r4 = r4.c(r12)
            if (r4 == 0) goto Lfb
            java.util.List<z1.c$d<z1.A>> r4 = r11.f86305c
            java.util.List<z1.c$d<z1.A>> r12 = r2.f34574i
            boolean r4 = kotlin.jvm.internal.l.c(r4, r12)
            if (r4 == 0) goto Lfb
            int r4 = r11.f86306d
            if (r4 != r8) goto Lfb
            boolean r4 = r11.f86307e
            if (r4 != r7) goto Lfb
            int r4 = r11.f86308f
            if (r4 != r3) goto Lfb
            O1.c r4 = r11.f86309g
            O1.c r12 = r2.f34572g
            boolean r4 = kotlin.jvm.internal.l.c(r4, r12)
            if (r4 == 0) goto Lfb
            O1.n r4 = r11.f86310h
            if (r4 != r9) goto Lfb
            D1.f$a r4 = r11.f86311i
            D1.f$a r12 = r2.f34573h
            boolean r4 = kotlin.jvm.internal.l.c(r4, r12)
            if (r4 != 0) goto L8a
            goto Lfb
        L8a:
            int r4 = O1.a.j(r29)
            r19 = r15
            long r14 = r11.f86312j
            int r12 = O1.a.j(r14)
            if (r4 == r12) goto L99
            goto Lf7
        L99:
            if (r7 != 0) goto La0
            if (r3 != r6) goto L9e
            goto La0
        L9e:
            r14 = r1
            goto Lb5
        La0:
            int r4 = O1.a.h(r29)
            int r12 = O1.a.h(r14)
            if (r4 != r12) goto Lf7
            int r4 = O1.a.g(r29)
            int r12 = O1.a.g(r14)
            if (r4 != r12) goto Lf7
            goto L9e
        Lb5:
            z1.P r1 = new z1.P
            int r7 = r11.f86308f
            O1.c r8 = r11.f86309g
            z1.c r3 = r11.f86303a
            r4 = r3
            z1.X r3 = r2.f34567b
            r2 = r4
            java.util.List<z1.c$d<z1.A>> r4 = r11.f86305c
            r6 = r5
            int r5 = r11.f86306d
            r9 = r6
            boolean r6 = r11.f86307e
            r12 = r9
            O1.n r9 = r11.f86310h
            D1.f$a r11 = r11.f86311i
            r15 = r10
            r10 = r11
            r11 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            float r2 = r15.f86400d
            int r2 = p024b0.C3021l1.a(r2)
            float r3 = r15.f86401e
            int r3 = p024b0.C3021l1.a(r3)
            long r4 = (long) r2
            long r4 = r4 << r16
            long r2 = (long) r3
            long r2 = r2 & r17
            long r2 = r2 | r4
            long r2 = O1.b.d(r11, r2)
            z1.Q r4 = new z1.Q
            r4.<init>(r1, r15, r2)
            r23 = r13
            r24 = r14
            goto L194
        Lf7:
            r11 = r29
            r14 = r1
            goto L100
        Lfb:
            r11 = r29
            r14 = r1
            r19 = r15
        L100:
            r2.a(r9)
            int r1 = O1.a.j(r11)
            if (r7 != 0) goto L10b
            if (r3 != r6) goto L116
        L10b:
            boolean r4 = O1.a.d(r11)
            if (r4 == 0) goto L116
            int r4 = O1.a.h(r11)
            goto L119
        L116:
            r4 = 2147483647(0x7fffffff, float:NaN)
        L119:
            if (r7 != 0) goto L120
            if (r3 != r6) goto L120
            r24 = 1
            goto L122
        L120:
            r24 = r8
        L122:
            java.lang.String r3 = "layoutIntrinsics must be called first"
            if (r1 != r4) goto L127
            goto L137
        L127:
            z1.t r5 = r2.f34575j
            if (r5 == 0) goto L23e
            float r5 = r5.b()
            int r5 = p024b0.C3021l1.a(r5)
            int r4 = p425ui.j.h(r5, r1, r4)
        L137:
            z1.s r20 = new z1.s
            z1.t r1 = r2.f34575j
            if (r1 == 0) goto L238
            int r3 = O1.a.g(r11)
            r6 = 0
            long r22 = O1.a.C0145a.b(r6, r4, r6, r3)
            int r3 = r2.f34571f
            r21 = r1
            r25 = r3
            r20.<init>(r21, r22, r24, r25)
            r15 = r20
            float r1 = r15.f86400d
            int r1 = p024b0.C3021l1.a(r1)
            float r3 = r15.f86401e
            int r3 = p024b0.C3021l1.a(r3)
            long r4 = (long) r1
            long r4 = r4 << r16
            long r6 = (long) r3
            long r6 = r6 & r17
            long r3 = r4 | r6
            long r3 = O1.b.d(r11, r3)
            z1.Q r1 = new z1.Q
            r5 = r1
            z1.P r1 = new z1.P
            int r7 = r2.f34571f
            O1.c r8 = r2.f34572g
            z1.c r6 = r2.f34566a
            r20 = r3
            z1.X r3 = r2.f34567b
            java.util.List<z1.c$d<z1.A>> r4 = r2.f34574i
            r10 = r5
            int r5 = r2.f34568c
            r22 = r6
            boolean r6 = r2.f34570e
            D1.f$a r2 = r2.f34573h
            r0 = r10
            r23 = r13
            r24 = r14
            r13 = r20
            r10 = r2
            r2 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0.<init>(r1, r15, r13)
            r4 = r0
        L194:
            long r0 = r4.f86315c
            long r2 = r0 >> r16
            int r2 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            long r0 = r0 & r17
            int r0 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r2.intValue()
            int r0 = r0.intValue()
            r14 = r24
            boolean r2 = kotlin.jvm.internal.l.c(r14, r4)
            if (r2 != 0) goto L1da
            b0.O1 r2 = new b0.O1
            if (r19 == 0) goto L1bd
            r3 = r19
            m1.A r14 = r3.f34335c
            goto L1be
        L1bd:
            r14 = 0
        L1be:
            r2.<init>(r14, r4)
            r3 = r23
            z0.C0 r5 = r3.f34398i
            r5.setValue(r2)
            r6 = 0
            r3.f34404p = r6
            r2 = r26
            oi.l<z1.Q, kotlin.Unit> r5 = r2.f34726b
            r5.invoke(r4)
            E1.L r5 = r2.f34727c
            E1.B r6 = r2.f34728d
            p024b0.B0.f(r3, r5, r6)
            goto L1de
        L1da:
            r2 = r26
            r3 = r23
        L1de:
            int r5 = r2.f34730f
            r6 = 1
            if (r5 != r6) goto L1ef
            z1.s r5 = r4.f86314b
            r6 = 0
            float r5 = r5.b(r6)
            int r5 = p024b0.C3021l1.a(r5)
            goto L1f1
        L1ef:
            r6 = 0
            r5 = r6
        L1f1:
            O1.c r2 = r2.f34729e
            float r2 = r2.q1(r5)
            O1.f r5 = new O1.f
            r5.<init>(r2)
            z0.C0 r2 = r3.f34396g
            r2.setValue(r5)
            m1.o r2 = p252m1.C5435b.f64951a
            float r3 = r4.f86316d
            int r3 = java.lang.Math.round(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r2, r3)
            m1.o r2 = p252m1.C5435b.f64952b
            float r3 = r4.f86317e
            int r3 = java.lang.Math.round(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r2, r3)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r5, r4}
            java.util.Map r2 = p042bi.H.s(r2)
            I.a1 r3 = new I.a1
            r4 = 5
            r3.<init>(r4)
            r4 = r27
            m1.b0 r0 = r4.G0(r1, r0, r2, r3)
            return r0
        L238:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
        L23e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
        L244:
            r0 = move-exception
            M0.g.a.d(r1, r3, r2)
            throw r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r1, java.util.List<? extends p252m1.InterfaceC5472u> r2, int r3) {
            r0 = this;
            b0.U0 r0 = r0.f34725a
            b0.k1 r2 = r0.f34390a
            O1.n r1 = r1.getLayoutDirection()
            r2.a(r1)
            b0.k1 r0 = r0.f34390a
            z1.t r0 = r0.f34575j
            if (r0 == 0) goto L1a
            float r0 = r0.b()
            int r0 = p024b0.C3021l1.a(r0)
            return r0
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "layoutIntrinsics must be called first"
            r0.<init>(r1)
            throw r0
    }
}
