package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68975a = null;

        static {
                q0.F0[] r0 = p331q0.F0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                q0.F0 r1 = p331q0.F0.Indefinite     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                q0.F0 r1 = p331q0.F0.Long     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                q0.F0 r1 = p331q0.F0.Short     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                q0.K0.a.f68975a = r0
                return
        }
    }

    public static final void a(p331q0.E0 r16, O0.i r17, p506z0.InterfaceC6988n r18, int r19) {
            r2 = r16
            r6 = r17
            r7 = r19
            H0.h r0 = p331q0.C5788v.f69301a
            r1 = 1354335728(0x50b985f0, float:2.4900502E10)
            r3 = r18
            z0.q r8 = r3.i(r1)
            r1 = r7 & 6
            if (r1 != 0) goto L29
            r1 = r7 & 8
            if (r1 != 0) goto L1e
            boolean r1 = r8.O(r2)
            goto L22
        L1e:
            boolean r1 = r8.C(r2)
        L22:
            if (r1 == 0) goto L26
            r1 = 4
            goto L27
        L26:
            r1 = 2
        L27:
            r1 = r1 | r7
            goto L2a
        L29:
            r1 = r7
        L2a:
            r3 = r7 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r8.O(r6)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r1 = r1 | r3
        L3a:
            r3 = r7 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L4a
            boolean r0 = r8.C(r0)
            if (r0 == 0) goto L47
            r0 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r0 = 128(0x80, float:1.8E-43)
        L49:
            r1 = r1 | r0
        L4a:
            r0 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r9 = 1
            if (r0 == r3) goto L53
            r0 = r9
            goto L54
        L53:
            r0 = 0
        L54:
            r1 = r1 & r9
            boolean r0 = r8.s(r1, r0)
            if (r0 == 0) goto L19d
            java.lang.Object r0 = r8.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L6b
            q0.U r0 = new q0.U
            r0.<init>()
            r8.t(r0)
        L6b:
            r4 = r0
            q0.U r4 = (p331q0.U) r4
            z0.T r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            r8.y(r0)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r8.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2132018894(0x7f1406ce, float:1.9676108E38)
            java.lang.String r5 = r0.getString(r1)
            java.lang.Object r0 = r4.f69025a
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            java.util.ArrayList r11 = r4.f69026b
            if (r0 != 0) goto Lf4
            r0 = 93279711(0x58f55df, float:1.34792E-35)
            r8.P(r0)
            r4.f69025a = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            int r1 = r11.size()
            r3 = 0
        La6:
            if (r3 >= r1) goto Lb6
            java.lang.Object r12 = r11.get(r3)
            q0.T r12 = (p331q0.T) r12
            q0.E0 r12 = r12.f69023a
            r0.add(r12)
            int r3 = r3 + 1
            goto La6
        Lb6:
            java.util.ArrayList r3 = p042bi.v.O0(r0)
            boolean r0 = r3.contains(r2)
            if (r0 != 0) goto Lc3
            r3.add(r2)
        Lc3:
            r11.clear()
            java.util.ArrayList r12 = Q1.a.a(r3)
            int r13 = r12.size()
            r14 = 0
        Lcf:
            if (r14 >= r13) goto Lef
            java.lang.Object r0 = r12.get(r14)
            r1 = r0
            q0.E0 r1 = (p331q0.E0) r1
            q0.T r15 = new q0.T
            q0.H0 r0 = new q0.H0
            r0.<init>(r1, r2, r3, r4, r5)
            r10 = -1032415134(0xffffffffc2769862, float:-61.64881)
            H0.h r0 = H0.i.c(r10, r9, r0, r8)
            r15.<init>(r1, r0)
            r11.add(r15)
            int r14 = r14 + 1
            goto Lcf
        Lef:
            r0 = 0
        Lf0:
            r8.Y(r0)
            goto Lfc
        Lf4:
            r0 = 0
            r1 = 83728146(0x4fd9712, float:5.961875E-36)
            r8.P(r1)
            goto Lf0
        Lfc:
            O0.e r1 = O0.c.a.f14339a
            m1.a0 r1 = S.C2076l.d(r1, r0)
            int r0 = r8.K()
            z0.J0 r3 = r8.T()
            O0.i r5 = O0.h.c(r6, r8)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r12 = r8.f86139S
            if (r12 == 0) goto L120
            r8.H(r10)
            goto L123
        L120:
            r8.r()
        L123:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r10, r8)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r8)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            boolean r3 = r8.f86139S
            if (r3 != 0) goto L141
            java.lang.Object r3 = r8.A()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r10)
            if (r3 != 0) goto L144
        L141:
            F9.b.b(r0, r8, r0, r1)
        L144:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r0, r8)
            z0.S0 r0 = r8.w()
            if (r0 == 0) goto L195
            r8.o(r0)
            r4.f69027c = r0
            r0 = -1757732554(0xffffffff973b2136, float:-6.0464877E-25)
            r8.P(r0)
            int r0 = r11.size()
            r1 = 0
        L15f:
            if (r1 >= r0) goto L18d
            java.lang.Object r3 = r11.get(r1)
            q0.T r3 = (p331q0.T) r3
            q0.E0 r4 = r3.f69023a
            r5 = -1515535286(0xffffffffa5aac44a, float:-2.962331E-16)
            r8.F(r5, r4)
            b0.R1 r5 = new b0.R1
            r10 = 3
            r5.<init>(r4, r10)
            r4 = 2017516783(0x7840dcef, float:1.5646907E34)
            H0.h r4 = H0.i.c(r4, r9, r5, r8)
            r5 = 6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            H0.h r3 = r3.f69024b
            r3.invoke(r4, r8, r5)
            r3 = 0
            r8.Y(r3)
            int r1 = r1 + 1
            goto L15f
        L18d:
            r3 = 0
            r8.Y(r3)
            r8.Y(r9)
            goto L1a0
        L195:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "no recompose scope found"
            r0.<init>(r1)
            throw r0
        L19d:
            r8.I()
        L1a0:
            z0.S0 r0 = r8.a0()
            if (r0 == 0) goto L1ae
            com.apple.android.music.ui.modal.C0 r1 = new com.apple.android.music.ui.modal.C0
            r3 = 1
            r1.<init>(r7, r3, r2, r6)
            r0.f85921d = r1
        L1ae:
            return
    }

    public static final void b(p331q0.N0 r5, O0.i.a r6, H0.h r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = 1351125615(0x50888a6f, float:1.832619E10)
            z0.q r8 = r8.i(r0)
            r0 = r9 & 6
            if (r0 != 0) goto L16
            boolean r0 = r8.O(r5)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r9
            goto L17
        L16:
            r0 = r9
        L17:
            r0 = r0 | 432(0x1b0, float:6.05E-43)
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 == r2) goto L21
            r1 = 1
            goto L22
        L21:
            r1 = 0
        L22:
            r2 = r0 & 1
            boolean r1 = r8.s(r2, r1)
            if (r1 == 0) goto L6d
            O0.i$a r6 = O0.i.a.f14365a
            H0.h r7 = p331q0.C5788v.f69301a
            z0.C0 r1 = r5.f68989a
            java.lang.Object r1 = r1.getValue()
            q0.E0 r1 = (p331q0.E0) r1
            z0.E1 r2 = p312p1.C5675o0.f67959a
            java.lang.Object r2 = r8.y(r2)
            p1.g r2 = (p312p1.InterfaceC5658g) r2
            boolean r3 = r8.C(r1)
            boolean r4 = r8.C(r2)
            r3 = r3 | r4
            java.lang.Object r4 = r8.A()
            if (r3 != 0) goto L51
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L5a
        L51:
            q0.J0 r4 = new q0.J0
            r3 = 0
            r4.<init>(r1, r2, r3)
            r8.t(r4)
        L5a:
            oi.p r4 = (p308oi.p) r4
            p506z0.V.g(r1, r4, r8)
            z0.C0 r1 = r5.f68989a
            java.lang.Object r1 = r1.getValue()
            q0.E0 r1 = (p331q0.E0) r1
            r0 = r0 & 1008(0x3f0, float:1.413E-42)
            a(r1, r6, r8, r0)
            goto L70
        L6d:
            r8.I()
        L70:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L7d
            q0.G0 r0 = new q0.G0
            r0.<init>(r5, r6, r7, r9)
            r8.f85921d = r0
        L7d:
            return
    }
}
