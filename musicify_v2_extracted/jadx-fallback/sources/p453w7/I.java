package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f80369a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f80370b = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f80371a;

        public a(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f80371a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L3a
            L19:
                r9 = 2131232686(0x7f0807ae, float:1.8081488E38)
                r10 = 54
                b1.d r0 = p411u1.f.b(r9, r5, r10)
                boolean r8 = r8.f80371a
                if (r8 == 0) goto L2a
                long r8 = p453w7.I.f80369a
            L28:
                r3 = r8
                goto L2d
            L2a:
                long r8 = p453w7.I.f80370b
                goto L28
            L2d:
                r8 = 2132019307(0x7f14086b, float:1.9676945E38)
                java.lang.String r1 = O1.q.s(r5, r8)
                r2 = 0
                r6 = 0
                r7 = 4
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            L3a:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f80372a;

        public b(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f80372a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L3a
            L19:
                r9 = 2131232687(0x7f0807af, float:1.808149E38)
                r10 = 54
                b1.d r0 = p411u1.f.b(r9, r5, r10)
                boolean r8 = r8.f80372a
                if (r8 == 0) goto L2a
                long r8 = p453w7.I.f80369a
            L28:
                r3 = r8
                goto L2d
            L2a:
                long r8 = p453w7.I.f80370b
                goto L28
            L2d:
                r8 = 2132020077(0x7f140b6d, float:1.9678507E38)
                java.lang.String r1 = O1.q.s(r5, r8)
                r2 = 0
                r6 = 0
                r7 = 4
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            L3a:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            int r0 = V0.C2558y.f23312j
            long r0 = V0.C2558y.f23307e
            p453w7.I.f80369a = r0
            long r0 = p036bc.h.f35771i
            p453w7.I.f80370b = r0
            return
    }

    public static final void a(p308oi.a<kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11) {
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -1608144775(0xffffffffa025a879, float:-1.4031787E-19)
            z0.q r6 = r10.i(r0)
            boolean r10 = r6.C(r9)
            r0 = 2
            if (r10 == 0) goto L15
            r10 = 4
            goto L16
        L15:
            r10 = r0
        L16:
            r10 = r10 | r11
            r1 = r10 & 3
            if (r1 != r0) goto L27
            boolean r0 = r6.j()
            if (r0 != 0) goto L22
            goto L27
        L22:
            r6.I()
            r2 = r9
            goto L38
        L27:
            H0.h r1 = p453w7.C6565b.f80451a
            int r10 = r10 << 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r7 = r10 | 6
            r3 = 0
            r4 = 0
            r8 = 12
            r2 = r9
            Sb.C2208i.a(r1, r2, r3, r4, r6, r7, r8)
        L38:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L45
            w7.G r10 = new w7.G
            r10.<init>(r11, r2)
            r9.f85921d = r10
        L45:
            return
    }

    public static final void b(p308oi.a<kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11) {
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -1003398763(0xffffffffc4315995, float:-709.3997)
            z0.q r6 = r10.i(r0)
            boolean r10 = r6.C(r9)
            r0 = 2
            if (r10 == 0) goto L15
            r10 = 4
            goto L16
        L15:
            r10 = r0
        L16:
            r10 = r10 | r11
            r1 = r10 & 3
            if (r1 != r0) goto L27
            boolean r0 = r6.j()
            if (r0 != 0) goto L22
            goto L27
        L22:
            r6.I()
            r2 = r9
            goto L38
        L27:
            H0.h r1 = p453w7.C6565b.f80452b
            int r10 = r10 << 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r7 = r10 | 6
            r3 = 0
            r4 = 0
            r8 = 12
            r2 = r9
            Sb.C2208i.a(r1, r2, r3, r4, r6, r7, r8)
        L38:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L46
            O.W0 r10 = new O.W0
            r0 = 2
            r10.<init>(r2, r11, r0)
            r9.f85921d = r10
        L46:
            return
    }

    public static final void c(boolean r9, p308oi.a r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1388124871(0xffffffffad42e539, float:-1.1078521E-11)
            z0.q r6 = r11.i(r0)
            r11 = 0
            boolean r11 = r6.c(r11)
            if (r11 == 0) goto L15
            r11 = 4
            goto L16
        L15:
            r11 = 2
        L16:
            r11 = r11 | r12
            boolean r0 = r6.c(r9)
            if (r0 == 0) goto L20
            r0 = 32
            goto L22
        L20:
            r0 = 16
        L22:
            r11 = r11 | r0
            boolean r0 = r6.C(r10)
            if (r0 == 0) goto L2c
            r0 = 256(0x100, float:3.59E-43)
            goto L2e
        L2c:
            r0 = 128(0x80, float:1.8E-43)
        L2e:
            r11 = r11 | r0
            r0 = r11 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L42
            boolean r0 = r6.j()
            if (r0 != 0) goto L3c
            goto L42
        L3c:
            r6.I()
        L3f:
            r3 = r9
            r2 = r10
            goto L6d
        L42:
            if (r9 == 0) goto L3f
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r6.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r4 = r0.l
            w7.H r0 = new w7.H
            r0.<init>(r9)
            r1 = -1264219180(0xffffffffb4a58bd4, float:-3.0835383E-7)
            r2 = 1
            H0.h r1 = H0.i.c(r1, r2, r0, r6)
            int r0 = r11 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 6
            int r11 = r11 << 3
            r11 = r11 & 896(0x380, float:1.256E-42)
            r7 = r0 | r11
            r8 = 0
            r3 = r9
            r2 = r10
            Sb.C2208i.a(r1, r2, r3, r4, r6, r7, r8)
        L6d:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L7a
            w7.E r10 = new w7.E
            r10.<init>(r3, r2, r12)
            r9.f85921d = r10
        L7a:
            return
    }

    public static final void d(boolean r9, p308oi.a<kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "redo"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1301875222(0xffffffffb266f5ea, float:-1.3443676E-8)
            z0.q r6 = r11.i(r0)
            boolean r11 = r6.c(r9)
            if (r11 == 0) goto L14
            r11 = 4
            goto L15
        L14:
            r11 = 2
        L15:
            r11 = r11 | r12
            boolean r0 = r6.C(r10)
            r1 = 32
            if (r0 == 0) goto L20
            r0 = r1
            goto L22
        L20:
            r0 = 16
        L22:
            r11 = r11 | r0
            r0 = r11 & 19
            r2 = 18
            if (r0 != r2) goto L35
            boolean r0 = r6.j()
            if (r0 != 0) goto L30
            goto L35
        L30:
            r6.I()
            r3 = r9
            goto L77
        L35:
            w7.I$a r0 = new w7.I$a
            r0.<init>(r9)
            r2 = -883519040(0xffffffffcb5691c0, float:-1.4062016E7)
            r3 = 1
            H0.h r0 = H0.i.c(r2, r3, r0, r6)
            r2 = -2006619118(0xffffffff88656c12, float:-6.9039217E-34)
            r6.P(r2)
            r2 = r11 & 112(0x70, float:1.57E-43)
            r4 = 0
            if (r2 != r1) goto L4e
            goto L4f
        L4e:
            r3 = r4
        L4f:
            java.lang.Object r1 = r6.A()
            if (r3 != 0) goto L59
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L62
        L59:
            F7.o r1 = new F7.o
            r2 = 7
            r1.<init>(r10, r2)
            r6.t(r1)
        L62:
            r2 = r1
            oi.a r2 = (p308oi.a) r2
            r6.Y(r4)
            int r11 = r11 << 6
            r11 = r11 & 896(0x380, float:1.256E-42)
            r7 = r11 | 6
            r8 = 8
            r4 = 0
            r3 = r9
            r1 = r0
            Sb.C2208i.a(r1, r2, r3, r4, r6, r7, r8)
        L77:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L84
            b0.o0 r11 = new b0.o0
            r11.<init>(r3, r10, r12)
            r9.f85921d = r11
        L84:
            return
    }

    public static final void e(boolean r9, p308oi.a<kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "undo"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1060458300(0xffffffffc0cab0c4, float:-6.334078)
            z0.q r6 = r11.i(r0)
            boolean r11 = r6.c(r9)
            if (r11 == 0) goto L14
            r11 = 4
            goto L15
        L14:
            r11 = 2
        L15:
            r11 = r11 | r12
            boolean r0 = r6.C(r10)
            r1 = 32
            if (r0 == 0) goto L20
            r0 = r1
            goto L22
        L20:
            r0 = 16
        L22:
            r11 = r11 | r0
            r0 = r11 & 19
            r2 = 18
            if (r0 != r2) goto L35
            boolean r0 = r6.j()
            if (r0 != 0) goto L30
            goto L35
        L30:
            r6.I()
            r3 = r9
            goto L78
        L35:
            w7.I$b r0 = new w7.I$b
            r0.<init>(r9)
            r2 = -642102118(0xffffffffd9ba4c9a, float:-6.554821E15)
            r3 = 1
            H0.h r0 = H0.i.c(r2, r3, r0, r6)
            r2 = -612083976(0xffffffffdb8456f8, float:-7.450064E16)
            r6.P(r2)
            r2 = r11 & 112(0x70, float:1.57E-43)
            r4 = 0
            if (r2 != r1) goto L4e
            goto L4f
        L4e:
            r3 = r4
        L4f:
            java.lang.Object r1 = r6.A()
            if (r3 != 0) goto L59
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L63
        L59:
            O4.z r1 = new O4.z
            r2 = 8
            r1.<init>(r10, r2)
            r6.t(r1)
        L63:
            r2 = r1
            oi.a r2 = (p308oi.a) r2
            r6.Y(r4)
            int r11 = r11 << 6
            r11 = r11 & 896(0x380, float:1.256E-42)
            r7 = r11 | 6
            r8 = 8
            r4 = 0
            r3 = r9
            r1 = r0
            Sb.C2208i.a(r1, r2, r3, r4, r6, r7, r8)
        L78:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L85
            w7.F r11 = new w7.F
            r11.<init>(r3, r10, r12)
            r9.f85921d = r11
        L85:
            return
    }
}
