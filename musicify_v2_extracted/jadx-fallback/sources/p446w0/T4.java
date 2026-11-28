package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T4 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78624a = null;

        static {
                w0.O4[] r0 = p446w0.O4.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                w0.O4 r1 = p446w0.O4.Indefinite     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                w0.O4 r1 = p446w0.O4.Long     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                w0.O4 r1 = p446w0.O4.Short     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                w0.T4.a.f78624a = r0
                return
        }
    }

    public static final void a(p446w0.N4 r12, O0.i r13, p506z0.InterfaceC6988n r14, int r15) {
            H0.h r0 = p446w0.C6505u0.f79792a
            r1 = -977568115(0xffffffffc5bb7e8d, float:-5999.819)
            z0.q r14 = r14.i(r1)
            r1 = r15 & 6
            if (r1 != 0) goto L18
            boolean r1 = r14.O(r12)
            if (r1 == 0) goto L15
            r1 = 4
            goto L16
        L15:
            r1 = 2
        L16:
            r1 = r1 | r15
            goto L19
        L18:
            r1 = r15
        L19:
            r2 = r15 & 48
            if (r2 != 0) goto L29
            boolean r2 = r14.O(r13)
            if (r2 == 0) goto L26
            r2 = 32
            goto L28
        L26:
            r2 = 16
        L28:
            r1 = r1 | r2
        L29:
            r2 = r15 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L39
            boolean r0 = r14.C(r0)
            if (r0 == 0) goto L36
            r0 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r0 = 128(0x80, float:1.8E-43)
        L38:
            r1 = r1 | r0
        L39:
            r0 = r1 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 1
            r4 = 0
            if (r0 == r2) goto L43
            r0 = r3
            goto L44
        L43:
            r0 = r4
        L44:
            r1 = r1 & r3
            boolean r0 = r14.s(r1, r0)
            if (r0 == 0) goto L177
            r0 = 2132018836(0x7f140694, float:1.967599E38)
            java.lang.String r0 = B3.h.l(r14, r0)
            java.lang.Object r1 = r14.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L62
            w0.F1 r1 = new w0.F1
            r1.<init>()
            r14.t(r1)
        L62:
            w0.F1 r1 = (p446w0.F1) r1
            java.lang.Object r2 = r1.f78157a
            boolean r2 = kotlin.jvm.internal.l.c(r12, r2)
            java.util.ArrayList r5 = r1.f78158b
            if (r2 != 0) goto Ld0
            r2 = 1154891761(0x44d63ff1, float:1713.9982)
            r14.P(r2)
            r1.f78157a = r12
            java.util.ArrayList r2 = new java.util.ArrayList
            int r6 = r5.size()
            r2.<init>(r6)
            int r6 = r5.size()
            r7 = r4
        L84:
            if (r7 >= r6) goto L94
            java.lang.Object r8 = r5.get(r7)
            w0.E1 r8 = (p446w0.E1) r8
            w0.N4 r8 = r8.f78096a
            r2.add(r8)
            int r7 = r7 + 1
            goto L84
        L94:
            java.util.ArrayList r2 = p042bi.v.O0(r2)
            boolean r6 = r2.contains(r12)
            if (r6 != 0) goto La1
            r2.add(r12)
        La1:
            r5.clear()
            java.util.ArrayList r2 = Q1.a.a(r2)
            int r6 = r2.size()
            r7 = r4
        Lad:
            if (r7 >= r6) goto Lcc
            java.lang.Object r8 = r2.get(r7)
            w0.N4 r8 = (p446w0.N4) r8
            w0.E1 r9 = new w0.E1
            w0.R4 r10 = new w0.R4
            r10.<init>(r8, r12, r1, r0)
            r11 = -1952400805(0xffffffff8ba0ba5b, float:-6.1910155E-32)
            H0.h r10 = H0.i.c(r11, r3, r10, r14)
            r9.<init>(r8, r10)
            r5.add(r9)
            int r7 = r7 + 1
            goto Lad
        Lcc:
            r14.Y(r4)
            goto Ld9
        Ld0:
            r0 = 1443908949(0x56104d55, float:3.9665453E13)
            r14.P(r0)
            r14.Y(r4)
        Ld9:
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r4)
            int r2 = r14.K()
            z0.J0 r6 = r14.T()
            O0.i r7 = O0.h.c(r13, r14)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r9 = r14.f86139S
            if (r9 == 0) goto Lfd
            r14.H(r8)
            goto L100
        Lfd:
            r14.r()
        L100:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r8, r14)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r0, r14)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r6 = r14.f86139S
            if (r6 != 0) goto L11e
            java.lang.Object r6 = r14.A()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            if (r6 != 0) goto L121
        L11e:
            F9.b.b(r2, r14, r2, r0)
        L121:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r0, r14)
            z0.S0 r0 = r14.w()
            if (r0 == 0) goto L16f
            r14.o(r0)
            r1.f78159c = r0
            r0 = -1888182177(0xffffffff8f74a05f, float:-1.2061015E-29)
            r14.P(r0)
            int r0 = r5.size()
            r1 = r4
        L13c:
            if (r1 >= r0) goto L168
            java.lang.Object r2 = r5.get(r1)
            w0.E1 r2 = (p446w0.E1) r2
            w0.N4 r6 = r2.f78096a
            r7 = 1325010085(0x4efa0ca5, float:2.0975663E9)
            r14.F(r7, r6)
            X6.g r7 = new X6.g
            r7.<init>(r6)
            r6 = -1893791890(0xffffffff8f1f076e, float:-7.840736E-30)
            H0.h r6 = H0.i.c(r6, r3, r7, r14)
            r7 = 6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            H0.h r2 = r2.f78097b
            r2.invoke(r6, r14, r7)
            r14.Y(r4)
            int r1 = r1 + 1
            goto L13c
        L168:
            r14.Y(r4)
            r14.Y(r3)
            goto L17a
        L16f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "no recompose scope found"
            r12.<init>(r13)
            throw r12
        L177:
            r14.I()
        L17a:
            z0.S0 r14 = r14.a0()
            if (r14 == 0) goto L187
            Ta.V r0 = new Ta.V
            r0.<init>(r12, r13, r15)
            r14.f85921d = r0
        L187:
            return
    }

    public static final void b(p446w0.W4 r8, O0.i r9, H0.h r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            r0 = -1077081618(0xffffffffbfcd09ee, float:-1.6018655)
            z0.q r11 = r11.i(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L16
            boolean r0 = r11.O(r8)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r12
            goto L17
        L16:
            r0 = r12
        L17:
            r1 = r13 & 2
            if (r1 == 0) goto L1e
            r0 = r0 | 48
            goto L2e
        L1e:
            r2 = r12 & 48
            if (r2 != 0) goto L2e
            boolean r2 = r11.O(r9)
            if (r2 == 0) goto L2b
            r2 = 32
            goto L2d
        L2b:
            r2 = 16
        L2d:
            r0 = r0 | r2
        L2e:
            r0 = r0 | 384(0x180, float:5.38E-43)
            r2 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 == r3) goto L38
            r2 = 1
            goto L39
        L38:
            r2 = 0
        L39:
            r3 = r0 & 1
            boolean r2 = r11.s(r3, r2)
            if (r2 == 0) goto L88
            if (r1 == 0) goto L45
            O0.i$a r9 = O0.i.a.f14365a
        L45:
            H0.h r10 = p446w0.C6505u0.f79792a
            z0.C0 r1 = r8.f78732b
            java.lang.Object r1 = r1.getValue()
            w0.N4 r1 = (p446w0.N4) r1
            z0.E1 r2 = p312p1.C5675o0.f67959a
            java.lang.Object r2 = r11.y(r2)
            p1.g r2 = (p312p1.InterfaceC5658g) r2
            boolean r3 = r11.O(r1)
            boolean r4 = r11.C(r2)
            r3 = r3 | r4
            java.lang.Object r4 = r11.A()
            if (r3 != 0) goto L6a
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L73
        L6a:
            w0.S4 r4 = new w0.S4
            r3 = 0
            r4.<init>(r1, r2, r3)
            r11.t(r4)
        L73:
            oi.p r4 = (p308oi.p) r4
            p506z0.V.g(r1, r4, r11)
            z0.C0 r1 = r8.f78732b
            java.lang.Object r1 = r1.getValue()
            w0.N4 r1 = (p446w0.N4) r1
            r0 = r0 & 1008(0x3f0, float:1.413E-42)
            a(r1, r9, r11, r0)
        L85:
            r4 = r9
            r5 = r10
            goto L8c
        L88:
            r11.I()
            goto L85
        L8c:
            z0.S0 r9 = r11.a0()
            if (r9 == 0) goto L9c
            w0.P4 r2 = new w0.P4
            r3 = r8
            r6 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r9.f85921d = r2
        L9c:
            return
    }
}
