package p024b0;

/* JADX INFO: renamed from: b0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3007h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.Pair<java.util.List<p507z1.C7015c.d<p507z1.A>>, java.util.List<p507z1.C7015c.d<p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit>>>> f34519a = null;

    /* JADX INFO: renamed from: b0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p252m1.InterfaceC5434a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p024b0.C3007h.a f34520a = null;

        static {
                b0.h$a r0 = new b0.h$a
                r0.<init>()
                p024b0.C3007h.a.f34520a = r0
                return
        }

        @Override // p252m1.InterfaceC5434a0
        public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r4, java.util.List<? extends p252m1.Z> r5, long r6) {
                r3 = this;
                java.util.ArrayList r3 = new java.util.ArrayList
                int r0 = r5.size()
                r3.<init>(r0)
                r0 = r5
                java.util.Collection r0 = (java.util.Collection) r0
                int r0 = r0.size()
                r1 = 0
            L11:
                if (r1 >= r0) goto L23
                java.lang.Object r2 = r5.get(r1)
                m1.Z r2 = (p252m1.Z) r2
                m1.y0 r2 = r2.z(r6)
                r3.add(r2)
                int r1 = r1 + 1
                goto L11
            L23:
                int r5 = O1.a.h(r6)
                int r6 = O1.a.g(r6)
                S.B0 r7 = new S.B0
                r0 = 2
                r7.<init>(r3, r0)
                bi.y r3 = p042bi.y.f36259a
                m1.b0 r3 = r4.G0(r5, r6, r3, r7)
                return r3
        }
    }

    static {
            kotlin.Pair r0 = new kotlin.Pair
            bi.x r1 = p042bi.x.f36258a
            r0.<init>(r1, r1)
            p024b0.C3007h.f34519a = r0
            return
    }

    public static final void a(p507z1.C7015c r12, java.util.List<p507z1.C7015c.d<p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit>>> r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = -1794596951(0xffffffff95089fa9, float:-2.759093E-26)
            z0.q r14 = r14.i(r0)
            r0 = r15 & 6
            if (r0 != 0) goto L16
            boolean r0 = r14.O(r12)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r15
            goto L17
        L16:
            r0 = r15
        L17:
            r1 = r15 & 48
            if (r1 != 0) goto L27
            boolean r1 = r14.C(r13)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r0 & 19
            r2 = 1
            r3 = 18
            r4 = 0
            if (r1 == r3) goto L31
            r1 = r2
            goto L32
        L31:
            r1 = r4
        L32:
            r0 = r0 & r2
            boolean r0 = r14.s(r0, r1)
            if (r0 == 0) goto Lb5
            r0 = r13
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = r4
        L41:
            if (r1 >= r0) goto Lb8
            java.lang.Object r3 = r13.get(r1)
            z1.c$d r3 = (p507z1.C7015c.d) r3
            T r5 = r3.f86357a
            oi.q r5 = (p308oi.q) r5
            java.lang.Object r6 = r14.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r7) goto L5a
            b0.h$a r6 = p024b0.C3007h.a.f34520a
            r14.t(r6)
        L5a:
            m1.a0 r6 = (p252m1.InterfaceC5434a0) r6
            O0.i$a r7 = O0.i.a.f14365a
            long r8 = r14.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r14.T()
            O0.i r7 = O0.h.c(r7, r14)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r11 = r14.f86139S
            if (r11 == 0) goto L7e
            r14.H(r10)
            goto L81
        L7e:
            r14.r()
        L81:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r10, r14)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r6, r14)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r6, r8)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r6, r14)
            int r6 = r3.f86358b
            int r3 = r3.f86359c
            z1.c r3 = r12.d(r6, r3)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            java.lang.String r3 = r3.f86347b
            r5.invoke(r3, r14, r6)
            r14.Y(r2)
            int r1 = r1 + 1
            goto L41
        Lb5:
            r14.I()
        Lb8:
            z0.S0 r14 = r14.a0()
            if (r14 == 0) goto Lc6
            Z2.c r0 = new Z2.c
            r1 = 1
            r0.<init>(r15, r1, r12, r13)
            r14.f85921d = r0
        Lc6:
            return
    }
}
