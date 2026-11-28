package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A1 extends kotlin.jvm.internal.C5267k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34142a;

    public /* synthetic */ A1(int r2, java.lang.Object r3, java.lang.Class r4, java.lang.String r5, java.lang.String r6, int r7) {
            r1 = this;
            r0 = 0
            r1.f34142a = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public A1(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            r8.f34142a = r0
            java.lang.String r6 = "loadResource(Ljava/lang/String;)Ljava/io/InputStream;"
            r7 = 0
            r2 = 1
            java.lang.Class<rj.d> r4 = p369rj.d.class
            java.lang.String r5 = "loadResource"
            r1 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            int r0 = r8.f34142a
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.Object r8 = r8.receiver
            rj.d r8 = (p369rj.d) r8
            r8.getClass()
            java.io.InputStream r8 = p369rj.d.a(r9)
            return r8
        L18:
            g1.b r9 = (p133g1.b) r9
            android.view.KeyEvent r9 = r9.f58485a
            java.lang.Object r8 = r8.receiver
            b0.y1 r8 = (p024b0.C3059y1) r8
            r8.getClass()
            boolean r0 = W.K.f(r9)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L2d
        L2b:
            r3 = r1
            goto L4b
        L2d:
            b0.D0 r0 = r8.f34780i
            java.lang.Integer r0 = r0.a(r9)
            if (r0 == 0) goto L2b
            int r0 = r0.intValue()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r0 = r3.appendCodePoint(r0)
            java.lang.String r0 = r0.toString()
            E1.b r3 = new E1.b
            r3.<init>(r0, r2)
        L4b:
            p0.z0 r0 = r8.f34777f
            boolean r4 = r8.f34775d
            r5 = 0
            if (r3 == 0) goto L60
            if (r4 == 0) goto L5e
            java.util.List r9 = Bd.c.l(r3)
            r8.a(r9)
            r0.f67745a = r1
            goto Lc1
        L5e:
            r2 = r5
            goto Lc1
        L60:
            int r1 = p133g1.c.j(r9)
            r3 = 2
            if (r1 != r3) goto L5e
            b0.P0$a r1 = r8.f34781j
            b0.N0 r9 = r1.a(r9)
            if (r9 == 0) goto L5e
            boolean r1 = r9.a()
            if (r1 == 0) goto L78
            if (r4 != 0) goto L78
            goto L5e
        L78:
            kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
            r1.<init>()
            r1.f62965a = r2
            b0.w1 r3 = new b0.w1
            r4 = 0
            r3.<init>(r9, r8, r1, r4)
            p0.g0 r9 = new p0.g0
            b0.U0 r4 = r8.f34772a
            b0.O1 r4 = r4.d()
            E1.L r5 = r8.f34774c
            E1.B r6 = r8.f34778g
            r9.<init>(r5, r6, r4, r0)
            r3.invoke(r9)
            long r3 = r9.f67632f
            long r6 = r5.f3072b
            boolean r0 = p507z1.W.c(r3, r6)
            if (r0 == 0) goto Lab
            z1.c r0 = r9.f67633g
            z1.c r3 = r5.f3071a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto Lb9
        Lab:
            long r3 = r9.f67632f
            z1.c r9 = r9.f67633g
            r0 = 4
            E1.L r9 = E1.L.a(r5, r9, r3, r0)
            U5.V r0 = r8.f34782k
            r0.invoke(r9)
        Lb9:
            b0.Z1 r8 = r8.f34779h
            if (r8 == 0) goto Lbf
            r8.f34456f = r2
        Lbf:
            boolean r2 = r1.f62965a
        Lc1:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            return r8
    }
}
