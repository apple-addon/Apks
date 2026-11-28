package p024b0;

/* JADX INFO: renamed from: b0.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3008h0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34524d;

    public /* synthetic */ C3008h0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f34521a = r4
            r0.f34522b = r1
            r0.f34523c = r2
            r0.f34524d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            int r0 = r10.f34521a
            switch(r0) {
                case 0: goto L193;
                default: goto L5;
            }
        L5:
            d0.a r11 = (p068d0.a) r11
            r11.a()
            b0.j1 r0 = p024b0.EnumC3015j1.Cut
            java.lang.Object r1 = r10.f34522b
            p0.p0 r1 = (p311p0.p0) r1
            E1.L r2 = r1.n()
            long r2 = r2.f3072b
            boolean r2 = p507z1.W.d(r2)
            if (r2 != 0) goto L2e
            boolean r2 = r1.j()
            if (r2 == 0) goto L2e
            E1.Z r2 = r1.f67663f
            boolean r2 = r2 instanceof E1.D
            if (r2 != 0) goto L2e
            p1.l0 r2 = r1.f67665h
            if (r2 == 0) goto L2e
            r2 = 1
            goto L2f
        L2e:
            r2 = 0
        L2f:
            p0.u0 r3 = new p0.u0
            r4 = 0
            r3.<init>(r1, r4)
            b9.h r5 = new b9.h
            java.lang.Object r6 = r10.f34523c
            Nj.G r6 = (Nj.G) r6
            r5.<init>(r6, r3)
            java.lang.Object r10 = r10.f34524d
            android.content.Context r10 = (android.content.Context) r10
            android.content.res.Resources r3 = r10.getResources()
            S.V r7 = new S.V
            r8 = 3
            r7.<init>(r5, r8, r4)
            F.H<e0.b> r5 = r11.f56508a
            if (r2 == 0) goto L68
            java.lang.Object r2 = r0.e()
            int r8 = r0.g()
            java.lang.String r3 = r3.getString(r8)
            int r0 = r0.a()
            e0.d r8 = new e0.d
            r8.<init>(r2, r3, r0, r7)
            r5.g(r8)
        L68:
            b0.j1 r0 = p024b0.EnumC3015j1.Copy
            E1.L r2 = r1.n()
            long r2 = r2.f3072b
            boolean r2 = p507z1.W.d(r2)
            if (r2 != 0) goto L82
            E1.Z r2 = r1.f67663f
            boolean r2 = r2 instanceof E1.D
            if (r2 != 0) goto L82
            p1.l0 r2 = r1.f67665h
            if (r2 == 0) goto L82
            r2 = 1
            goto L83
        L82:
            r2 = 0
        L83:
            p0.v0 r3 = new p0.v0
            r3.<init>(r1, r4)
            b9.h r7 = new b9.h
            r7.<init>(r6, r3)
            android.content.res.Resources r3 = r10.getResources()
            S.V r8 = new S.V
            r9 = 3
            r8.<init>(r7, r9, r4)
            if (r2 == 0) goto Lb1
            java.lang.Object r2 = r0.e()
            int r7 = r0.g()
            java.lang.String r3 = r3.getString(r7)
            int r0 = r0.a()
            e0.d r7 = new e0.d
            r7.<init>(r2, r3, r0, r8)
            r5.g(r7)
        Lb1:
            b0.j1 r0 = p024b0.EnumC3015j1.Paste
            boolean r2 = r1.j()
            if (r2 == 0) goto Lcd
            z0.C0 r2 = r1.f67680y
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto Lcd
            p1.l0 r2 = r1.f67665h
            if (r2 == 0) goto Lcd
            r2 = 1
            goto Lce
        Lcd:
            r2 = 0
        Lce:
            p0.w0 r3 = new p0.w0
            r3.<init>(r1, r4)
            b9.h r7 = new b9.h
            r7.<init>(r6, r3)
            android.content.res.Resources r3 = r10.getResources()
            S.V r6 = new S.V
            r8 = 3
            r6.<init>(r7, r8, r4)
            if (r2 == 0) goto Lfc
            java.lang.Object r2 = r0.e()
            int r7 = r0.g()
            java.lang.String r3 = r3.getString(r7)
            int r0 = r0.a()
            e0.d r7 = new e0.d
            r7.<init>(r2, r3, r0, r6)
            r5.g(r7)
        Lfc:
            b0.j1 r0 = p024b0.EnumC3015j1.SelectAll
            E1.L r2 = r1.n()
            long r2 = r2.f3072b
            int r2 = p507z1.W.e(r2)
            E1.L r3 = r1.n()
            z1.c r3 = r3.f3071a
            java.lang.String r3 = r3.f86347b
            int r3 = r3.length()
            if (r2 == r3) goto L118
            r2 = 1
            goto L119
        L118:
            r2 = 0
        L119:
            O4.u r3 = new O4.u
            r6 = 10
            r3.<init>(r1, r6)
            F7.l r6 = new F7.l
            r7 = 13
            r6.<init>(r1, r7)
            android.content.res.Resources r7 = r10.getResources()
            S.V r8 = new S.V
            r9 = 3
            r8.<init>(r6, r9, r3)
            if (r2 == 0) goto L14b
            java.lang.Object r2 = r0.e()
            int r3 = r0.g()
            java.lang.String r3 = r7.getString(r3)
            int r0 = r0.a()
            e0.d r6 = new e0.d
            r6.<init>(r2, r3, r0, r8)
            r5.g(r6)
        L14b:
            b0.j1 r0 = p024b0.EnumC3015j1.Autofill
            boolean r2 = r1.j()
            if (r2 == 0) goto L161
            E1.L r2 = r1.n()
            long r2 = r2.f3072b
            boolean r2 = p507z1.W.d(r2)
            if (r2 == 0) goto L161
            r2 = 1
            goto L162
        L161:
            r2 = 0
        L162:
            F7.m r3 = new F7.m
            r6 = 15
            r3.<init>(r1, r6)
            android.content.res.Resources r10 = r10.getResources()
            S.V r1 = new S.V
            r6 = 3
            r1.<init>(r3, r6, r4)
            if (r2 == 0) goto L18d
            java.lang.Object r2 = r0.e()
            int r3 = r0.g()
            java.lang.String r10 = r10.getString(r3)
            int r0 = r0.a()
            e0.d r3 = new e0.d
            r3.<init>(r2, r10, r0, r1)
            r5.g(r3)
        L18d:
            r11.a()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L193:
            X0.e r11 = (X0.e) r11
            java.lang.Object r0 = r10.f34522b
            b0.U0 r0 = (p024b0.U0) r0
            b0.O1 r1 = r0.d()
            if (r1 == 0) goto L260
            X0.a$b r11 = r11.E1()
            V0.x r11 = r11.a()
            z0.C0 r2 = r0.f34388A
            java.lang.Object r2 = r2.getValue()
            z1.W r2 = (p507z1.W) r2
            long r2 = r2.f86329a
            z0.C0 r4 = r0.f34389B
            java.lang.Object r4 = r4.getValue()
            z1.W r4 = (p507z1.W) r4
            long r4 = r4.f86329a
            long r6 = r0.f34413z
            boolean r8 = p507z1.W.d(r2)
            z1.Q r1 = r1.f34333a
            V0.i r0 = r0.f34412y
            java.lang.Object r9 = r10.f34524d
            E1.B r9 = (E1.B) r9
            if (r8 != 0) goto L1e9
            r0.c(r6)
            int r10 = p507z1.W.g(r2)
            int r10 = r9.b(r10)
            int r2 = p507z1.W.f(r2)
            int r2 = r9.b(r2)
            if (r10 == r2) goto L25d
            V0.k r10 = r1.j(r10, r2)
            r11.o(r10, r0)
            goto L25d
        L1e9:
            boolean r2 = p507z1.W.d(r4)
            if (r2 != 0) goto L233
            z1.P r10 = r1.f86313a
            z1.X r10 = r10.f86304b
            long r2 = r10.b()
            V0.y r10 = new V0.y
            r10.<init>(r2)
            r6 = 16
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L203
            r10 = 0
        L203:
            if (r10 == 0) goto L208
            long r2 = r10.f23313a
            goto L20a
        L208:
            long r2 = V0.C2558y.f23304b
        L20a:
            float r10 = V0.C2558y.d(r2)
            r6 = 1045220557(0x3e4ccccd, float:0.2)
            float r10 = r10 * r6
            long r2 = V0.C2558y.b(r2, r10)
            r0.c(r2)
            int r10 = p507z1.W.g(r4)
            int r10 = r9.b(r10)
            int r2 = p507z1.W.f(r4)
            int r2 = r9.b(r2)
            if (r10 == r2) goto L25d
            V0.k r10 = r1.j(r10, r2)
            r11.o(r10, r0)
            goto L25d
        L233:
            java.lang.Object r10 = r10.f34523c
            E1.L r10 = (E1.L) r10
            long r2 = r10.f3072b
            boolean r2 = p507z1.W.d(r2)
            if (r2 != 0) goto L25d
            r0.c(r6)
            long r2 = r10.f3072b
            int r10 = p507z1.W.g(r2)
            int r10 = r9.b(r10)
            int r2 = p507z1.W.f(r2)
            int r2 = r9.b(r2)
            if (r10 == r2) goto L25d
            V0.k r10 = r1.j(r10, r2)
            r11.o(r10, r0)
        L25d:
            p507z1.V.a(r11, r1)
        L260:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
