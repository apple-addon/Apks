package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<Z2.S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.j1.a f27788a = null;

        static {
                Z2.j1$a r0 = new Z2.j1$a
                java.lang.String r4 = "<init>()V"
                r5 = 0
                r1 = 0
                java.lang.Class<Z2.S> r2 = Z2.S.class
                java.lang.String r3 = "<init>"
                r0.<init>(r1, r2, r3, r4, r5)
                Z2.j1.a.f27788a = r0
                return
        }

        @Override // p308oi.a
        public final Z2.S invoke() {
                r0 = this;
                Z2.S r0 = new Z2.S
                r0.<init>()
                return r0
        }
    }

    public static final void a(int r18, long r19, Z2.k1 r21, p308oi.p r22, p506z0.InterfaceC6988n r23) {
            r2 = r19
            r4 = r21
            r1 = 0
            r5 = 4
            r6 = 2
            r7 = 361732211(0x158f9873, float:5.799776E-26)
            r8 = r23
            z0.q r9 = r8.i(r7)
            boolean r7 = r9.O(r4)
            if (r7 == 0) goto L18
            r7 = r5
            goto L19
        L18:
            r7 = r6
        L19:
            r7 = r18 | r7
            boolean r8 = r9.f(r2)
            r10 = 32
            if (r8 == 0) goto L25
            r8 = r10
            goto L27
        L25:
            r8 = 16
        L27:
            r7 = r7 | r8
            r8 = r22
            boolean r11 = r9.C(r8)
            if (r11 == 0) goto L33
            r11 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r11 = 128(0x80, float:1.8E-43)
        L35:
            r11 = r11 | r7
            r7 = r11 & 147(0x93, float:2.06E-43)
            r12 = 146(0x92, float:2.05E-43)
            if (r7 != r12) goto L48
            boolean r7 = r9.j()
            if (r7 != 0) goto L43
            goto L48
        L43:
            r9.I()
            goto L1d0
        L48:
            boolean r7 = r4 instanceof Z2.k1.c
            r12 = 10
            if (r7 == 0) goto L5b
            O1.h r0 = new O1.h
            r0.<init>(r2)
            java.util.List r0 = Bd.c.l(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            goto L194
        L5b:
            boolean r7 = r4 instanceof Z2.k1.a
            r14 = 31
            if (r7 == 0) goto L17a
            int r5 = android.os.Build.VERSION.SDK_INT
            java.lang.String r6 = "appWidgetMaxWidth"
            java.lang.String r7 = "appWidgetMinWidth"
            java.lang.String r15 = "appWidgetMaxHeight"
            r16 = 1
            java.lang.String r0 = "appWidgetMinHeight"
            if (r5 < r14) goto L119
            r5 = 291633998(0x1161fb4e, float:1.782681E-28)
            r9.P(r5)
            z0.T r5 = Z2.D.f27626a
            java.lang.Object r5 = r9.y(r5)
            android.os.Bundle r5 = (android.os.Bundle) r5
            r13 = r11 & 112(0x70, float:1.57E-43)
            if (r13 != r10) goto L82
            goto L84
        L82:
            r16 = r1
        L84:
            java.lang.Object r10 = r9.A()
            if (r16 != 0) goto L8e
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r13) goto L96
        L8e:
            Z2.f1 r10 = new Z2.f1
            r10.<init>(r2)
            r9.t(r10)
        L96:
            oi.a r10 = (p308oi.a) r10
            java.lang.String r13 = "appWidgetSizes"
            java.util.ArrayList r13 = r5.getParcelableArrayList(r13)
            if (r13 == 0) goto Ld5
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto La7
            goto Ld5
        La7:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r5 = p042bi.p.A(r13, r12)
            r0.<init>(r5)
            java.util.Iterator r5 = r13.iterator()
        Lb4:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L115
            java.lang.Object r6 = r5.next()
            android.util.SizeF r6 = (android.util.SizeF) r6
            float r7 = r6.getWidth()
            float r6 = r6.getHeight()
            long r6 = Ei.k0.b(r7, r6)
            O1.h r10 = new O1.h
            r10.<init>(r6)
            r0.add(r10)
            goto Lb4
        Ld5:
            int r0 = r5.getInt(r0, r1)
            int r13 = r5.getInt(r15, r1)
            int r7 = r5.getInt(r7, r1)
            int r5 = r5.getInt(r6, r1)
            if (r0 == 0) goto L10d
            if (r13 == 0) goto L10d
            if (r7 == 0) goto L10d
            if (r5 != 0) goto Lee
            goto L10d
        Lee:
            float r6 = (float) r7
            float r7 = (float) r13
            long r6 = Ei.k0.b(r6, r7)
            O1.h r10 = new O1.h
            r10.<init>(r6)
            float r5 = (float) r5
            float r0 = (float) r0
            long r5 = Ei.k0.b(r5, r0)
            O1.h r0 = new O1.h
            r0.<init>(r5)
            O1.h[] r0 = new O1.h[]{r10, r0}
            java.util.List r0 = p042bi.o.t(r0)
            goto L115
        L10d:
            java.lang.Object r0 = r10.invoke()
            java.util.List r0 = Bd.c.l(r0)
        L115:
            r9.Y(r1)
            goto L177
        L119:
            r5 = 291738344(0x116392e8, float:1.7952412E-28)
            r9.P(r5)
            z0.T r5 = Z2.D.f27626a
            java.lang.Object r5 = r9.y(r5)
            android.os.Bundle r5 = (android.os.Bundle) r5
            int r0 = r5.getInt(r0, r1)
            int r6 = r5.getInt(r6, r1)
            if (r0 == 0) goto L140
            if (r6 != 0) goto L134
            goto L140
        L134:
            float r6 = (float) r6
            float r0 = (float) r0
            long r13 = Ei.k0.b(r6, r0)
            O1.h r0 = new O1.h
            r0.<init>(r13)
            goto L141
        L140:
            r0 = 0
        L141:
            int r6 = r5.getInt(r15, r1)
            int r5 = r5.getInt(r7, r1)
            if (r6 == 0) goto L15a
            if (r5 != 0) goto L14e
            goto L15a
        L14e:
            float r5 = (float) r5
            float r6 = (float) r6
            long r5 = Ei.k0.b(r5, r6)
            O1.h r13 = new O1.h
            r13.<init>(r5)
            goto L15b
        L15a:
            r13 = 0
        L15b:
            O1.h[] r0 = new O1.h[]{r0, r13}
            java.util.List r0 = p042bi.n.P(r0)
            boolean r5 = r0.isEmpty()
            if (r5 == 0) goto L172
            O1.h r0 = new O1.h
            r0.<init>(r2)
            java.util.List r0 = Bd.c.l(r0)
        L172:
            java.util.List r0 = (java.util.List) r0
            r9.Y(r1)
        L177:
            java.util.Collection r0 = (java.util.Collection) r0
            goto L194
        L17a:
            r16 = 1
            boolean r0 = r4 instanceof Z2.k1.b
            if (r0 == 0) goto L20a
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r14) goto L1e4
            r0 = 292006649(0x1167aaf9, float:1.8275372E-28)
            r9.P(r0)
            r9.Y(r1)
            r0 = r4
            Z2.k1$b r0 = (Z2.k1.b) r0
            r0.getClass()
            r0 = 0
        L194:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.U(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r5 = p042bi.p.A(r0, r12)
            r1.<init>(r5)
            java.util.Iterator r0 = r0.iterator()
        L1a9:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L1d0
            java.lang.Object r5 = r0.next()
            O1.h r5 = (O1.h) r5
            long r5 = r5.f14399a
            int r7 = r11 << 3
            r7 = r7 & 112(0x70, float:1.57E-43)
            r10 = r11 & 896(0x380, float:1.256E-42)
            r7 = r7 | r10
            r17 = r7
            r7 = r4
            r4 = r17
            b(r4, r5, r7, r8, r9)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r1.add(r4)
            r4 = r21
            r8 = r22
            goto L1a9
        L1d0:
            z0.S0 r6 = r9.a0()
            if (r6 == 0) goto L1e3
            Z2.g1 r0 = new Z2.g1
            r1 = r18
            r4 = r21
            r5 = r22
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
        L1e3:
            return
        L1e4:
            r0 = 292075221(0x1168b6d5, float:1.8357912E-28)
            r9.P(r0)
            r0 = r21
            Z2.k1$b r0 = (Z2.k1.b) r0
            r0.getClass()
            I.V0 r0 = new I.V0
            r0.<init>(r5)
            I.W0 r2 = new I.W0
            r2.<init>(r6)
            oi.l[] r3 = new p308oi.l[r6]
            r3[r1] = r0
            r3[r16] = r2
            di.a r0 = com.apple.android.music.library3.librarypin.o.f(r3)
            r1 = 0
            p042bi.v.E0(r1, r0)
            throw r1
        L20a:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public static final void b(int r6, long r7, Z2.k1 r9, p308oi.p r10, p506z0.InterfaceC6988n r11) {
            r0 = -771692794(0xffffffffd200e706, float:-1.3840794E11)
            z0.q r11 = r11.i(r0)
            boolean r0 = r11.f(r7)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r6
            r1 = r6 & 48
            if (r1 != 0) goto L2a
            r1 = r6 & 64
            if (r1 != 0) goto L1e
            boolean r1 = r11.O(r9)
            goto L22
        L1e:
            boolean r1 = r11.C(r9)
        L22:
            if (r1 == 0) goto L27
            r1 = 32
            goto L29
        L27:
            r1 = 16
        L29:
            r0 = r0 | r1
        L2a:
            boolean r1 = r11.C(r10)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L47
            boolean r0 = r11.j()
            if (r0 != 0) goto L43
            goto L47
        L43:
            r11.I()
            goto L64
        L47:
            z0.E1 r0 = X2.j.f25516a
            O1.h r1 = new O1.h
            r1.<init>(r7)
            z0.P0 r0 = r0.b(r1)
            Z2.h1 r1 = new Z2.h1
            r1.<init>(r10, r7, r9)
            r2 = -367769018(0xffffffffea144a46, float:-4.481794E25)
            r3 = 1
            H0.h r1 = H0.i.c(r2, r3, r1, r11)
            r2 = 56
            p506z0.F.a(r0, r1, r11, r2)
        L64:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L75
            Z2.i1 r0 = new Z2.i1
            r1 = r6
            r2 = r7
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r4, r5)
            r11.f85921d = r0
        L75:
            return
    }
}
