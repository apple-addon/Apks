package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m1.K0.a f64843a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f64844b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "ReusedSlotId"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f64845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<p252m1.N0, O1.a, p252m1.InterfaceC5436b0> f64846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f64847c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f64848d;

        public b(O0.i r1, p308oi.p<? super p252m1.N0, ? super O1.a, ? extends p252m1.InterfaceC5436b0> r2, int r3, int r4) {
                r0 = this;
                r0.f64845a = r1
                r0.f64846b = r2
                r0.f64847c = r3
                r0.f64848d = r4
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                r4.intValue()
                int r4 = r2.f64847c
                r4 = r4 | 1
                int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
                oi.p<m1.N0, O1.a, m1.b0> r0 = r2.f64846b
                int r1 = r2.f64848d
                O0.i r2 = r2.f64845a
                p252m1.K0.a(r2, r0, r3, r4, r1)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            m1.K0$a r0 = new m1.K0$a
            r0.<init>()
            p252m1.K0.f64843a = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p252m1.K0.f64844b = r0
            return
    }

    public static final void a(O0.i r4, p308oi.p<? super p252m1.N0, ? super O1.a, ? extends p252m1.InterfaceC5436b0> r5, p506z0.InterfaceC6988n r6, int r7, int r8) {
            r0 = -1298353104(0xffffffffb29cb430, float:-1.824273E-8)
            z0.q r6 = r6.i(r0)
            r0 = r8 & 1
            if (r0 == 0) goto Le
            r1 = r7 | 6
            goto L1e
        Le:
            r1 = r7 & 6
            if (r1 != 0) goto L1d
            boolean r1 = r6.O(r4)
            if (r1 == 0) goto L1a
            r1 = 4
            goto L1b
        L1a:
            r1 = 2
        L1b:
            r1 = r1 | r7
            goto L1e
        L1d:
            r1 = r7
        L1e:
            r2 = r7 & 48
            if (r2 != 0) goto L2e
            boolean r2 = r6.C(r5)
            if (r2 == 0) goto L2b
            r2 = 32
            goto L2d
        L2b:
            r2 = 16
        L2d:
            r1 = r1 | r2
        L2e:
            r2 = r1 & 19
            r3 = 18
            if (r2 == r3) goto L36
            r2 = 1
            goto L37
        L36:
            r2 = 0
        L37:
            r3 = r1 & 1
            boolean r2 = r6.s(r3, r2)
            if (r2 == 0) goto L5d
            if (r0 == 0) goto L43
            O0.i$a r4 = O0.i.a.f14365a
        L43:
            java.lang.Object r0 = r6.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r2) goto L53
            m1.M0 r0 = new m1.M0
            r0.<init>()
            r6.t(r0)
        L53:
            m1.M0 r0 = (p252m1.M0) r0
            int r1 = r1 << 3
            r1 = r1 & 1008(0x3f0, float:1.413E-42)
            b(r0, r4, r5, r6, r1)
            goto L60
        L5d:
            r6.I()
        L60:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L6d
            m1.K0$b r0 = new m1.K0$b
            r0.<init>(r4, r5, r7, r8)
            r6.f85921d = r0
        L6d:
            return
    }

    public static final void b(p252m1.M0 r8, O0.i r9, p308oi.p r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 1
            r1 = -511989831(0xffffffffe17ba7b9, float:-2.9013865E20)
            z0.q r11 = r11.i(r1)
            r1 = r12 & 6
            if (r1 != 0) goto L17
            boolean r1 = r11.C(r8)
            if (r1 == 0) goto L14
            r1 = 4
            goto L15
        L14:
            r1 = 2
        L15:
            r1 = r1 | r12
            goto L18
        L17:
            r1 = r12
        L18:
            r2 = r12 & 48
            if (r2 != 0) goto L28
            boolean r2 = r11.O(r9)
            if (r2 == 0) goto L25
            r2 = 32
            goto L27
        L25:
            r2 = 16
        L27:
            r1 = r1 | r2
        L28:
            r2 = r12 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L38
            boolean r2 = r11.C(r10)
            if (r2 == 0) goto L35
            r2 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r2 = 128(0x80, float:1.8E-43)
        L37:
            r1 = r1 | r2
        L38:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 0
            if (r2 == r3) goto L41
            r2 = r0
            goto L42
        L41:
            r2 = r4
        L42:
            r1 = r1 & r0
            boolean r1 = r11.s(r1, r2)
            if (r1 == 0) goto Lce
            long r1 = r11.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.q$b r2 = r11.L()
            O0.i r3 = O0.h.c(r9, r11)
            z0.J0 r5 = r11.T()
            o1.E$a r6 = p291o1.E.f66464v0
            r11.G()
            boolean r7 = r11.f86139S
            if (r7 == 0) goto L68
            r11.H(r6)
            goto L6b
        L68:
            r11.r()
        L6b:
            m1.M0$e r6 = r8.f64855c
            p506z0.H1.c(r8, r6, r11)
            m1.M0$c r6 = r8.f64856d
            p506z0.H1.c(r2, r6, r11)
            m1.M0$d r2 = r8.f64857e
            p506z0.H1.c(r10, r2, r11)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r11)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r2, r11)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r1, r2)
            r11.Y(r0)
            boolean r1 = r11.j()
            if (r1 != 0) goto Lc7
            r1 = -1259244916(0xffffffffb4f1728c, float:-4.4973092E-7)
            r11.P(r1)
            boolean r1 = r11.C(r8)
            java.lang.Object r2 = r11.A()
            if (r1 != 0) goto Lb4
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto Lbc
        Lb4:
            bh.a r2 = new bh.a
            r2.<init>(r8, r0)
            r11.t(r2)
        Lbc:
            oi.a r2 = (p308oi.a) r2
            z0.S r0 = p506z0.V.f85954a
            r11.D(r2)
        Lc3:
            r11.Y(r4)
            goto Ld1
        Lc7:
            r0 = -1266202711(0xffffffffb48747a9, float:-2.519785E-7)
            r11.P(r0)
            goto Lc3
        Lce:
            r11.I()
        Ld1:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto Lde
            m1.L0 r0 = new m1.L0
            r0.<init>(r8, r9, r10, r12)
            r11.f85921d = r0
        Lde:
            return
    }
}
