package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I.H0 f6663a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f6664b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p506z0.Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.C0 f6665a;

        public a(I.C0 r1) {
                r0 = this;
                r0.<init>()
                r0.f6665a = r1
                return
        }

        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                I.C0 r0 = r0.f6665a
                r0.h()
                I.b0 r0 = r0.f6558a
                r0.getClass()
                return
        }
    }

    static {
            I.H0 r0 = new I.H0
            r1 = 0
            r0.<init>(r1)
            I.P0.f6663a = r0
            ai.m r0 = p020ai.m.NONE
            I.I0 r1 = new I.I0
            r2 = 0
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            I.P0.f6664b = r0
            return
    }

    public static final <S, T, V extends I.AbstractC1262s> void a(I.C0<S> r7, I.C0<S>.d<T, V> r8, T r9, T r10, I.E<T> r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = 867041821(0x33ae021d, float:8.102891E-8)
            z0.q r12 = r12.i(r0)
            r0 = r13 & 6
            if (r0 != 0) goto L16
            boolean r0 = r12.O(r7)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r13
            goto L17
        L16:
            r0 = r13
        L17:
            r1 = r13 & 48
            if (r1 != 0) goto L27
            boolean r1 = r12.O(r8)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r13 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L40
            r1 = r13 & 512(0x200, float:7.17E-43)
            if (r1 != 0) goto L34
            boolean r1 = r12.O(r9)
            goto L38
        L34:
            boolean r1 = r12.C(r9)
        L38:
            if (r1 == 0) goto L3d
            r1 = 256(0x100, float:3.59E-43)
            goto L3f
        L3d:
            r1 = 128(0x80, float:1.8E-43)
        L3f:
            r0 = r0 | r1
        L40:
            r1 = r13 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L59
            r1 = r13 & 4096(0x1000, float:5.74E-42)
            if (r1 != 0) goto L4d
            boolean r1 = r12.O(r10)
            goto L51
        L4d:
            boolean r1 = r12.C(r10)
        L51:
            if (r1 == 0) goto L56
            r1 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r1 = 1024(0x400, float:1.435E-42)
        L58:
            r0 = r0 | r1
        L59:
            r1 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L74
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r13
            if (r1 != 0) goto L68
            boolean r1 = r12.O(r11)
            goto L6c
        L68:
            boolean r1 = r12.C(r11)
        L6c:
            if (r1 == 0) goto L71
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L73
        L71:
            r1 = 8192(0x2000, float:1.148E-41)
        L73:
            r0 = r0 | r1
        L74:
            r1 = r0 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            r3 = 1
            if (r1 == r2) goto L7d
            r1 = r3
            goto L7e
        L7d:
            r1 = 0
        L7e:
            r0 = r0 & r3
            boolean r0 = r12.s(r0, r1)
            if (r0 == 0) goto L93
            boolean r0 = r7.f()
            if (r0 == 0) goto L8f
            r8.h(r9, r10, r11)
            goto L96
        L8f:
            r8.j(r10, r11)
            goto L96
        L93:
            r12.I()
        L96:
            z0.S0 r12 = r12.a0()
            if (r12 == 0) goto La9
            I.K0 r0 = new I.K0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.f85921d = r0
        La9:
            return
    }

    public static final I.C0.a b(I.C0 r6, I.T0 r7, java.lang.String r8, p506z0.InterfaceC6988n r9, int r10, int r11) {
            r11 = r11 & 2
            if (r11 == 0) goto L6
            java.lang.String r8 = "DeferredAnimation"
        L6:
            r11 = r10 & 14
            r11 = r11 ^ 6
            r0 = 1
            r1 = 0
            r2 = 4
            if (r11 <= r2) goto L15
            boolean r3 = r9.O(r6)
            if (r3 != 0) goto L19
        L15:
            r3 = r10 & 6
            if (r3 != r2) goto L1b
        L19:
            r3 = r0
            goto L1c
        L1b:
            r3 = r1
        L1c:
            java.lang.Object r4 = r9.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L26
            if (r4 != r5) goto L2e
        L26:
            I.C0$a r4 = new I.C0$a
            r4.<init>(r6, r7, r8)
            r9.t(r4)
        L2e:
            I.C0$a r4 = (I.C0.a) r4
            if (r11 <= r2) goto L38
            boolean r7 = r9.O(r6)
            if (r7 != 0) goto L3e
        L38:
            r7 = r10 & 6
            if (r7 != r2) goto L3d
            goto L3e
        L3d:
            r0 = r1
        L3e:
            boolean r7 = r9.C(r4)
            r7 = r7 | r0
            java.lang.Object r8 = r9.A()
            if (r7 != 0) goto L4b
            if (r8 != r5) goto L54
        L4b:
            I.G0 r8 = new I.G0
            r7 = 0
            r8.<init>(r6, r7, r4)
            r9.t(r8)
        L54:
            oi.l r8 = (p308oi.l) r8
            p506z0.V.c(r4, r8, r9)
            boolean r6 = r6.f()
            if (r6 == 0) goto L98
            z0.C0 r6 = r4.f6570b
            java.lang.Object r6 = r6.getValue()
            I.C0$a$a r6 = (I.C0.a.C0066a) r6
            if (r6 == 0) goto L98
            kotlin.jvm.internal.n r7 = r6.f6574c
            I.C0<S> r8 = r4.f6571c
            I.C0$b r9 = r8.e()
            java.lang.Object r9 = r9.e()
            java.lang.Object r7 = r7.invoke(r9)
            kotlin.jvm.internal.n r9 = r6.f6574c
            I.C0$b r10 = r8.e()
            java.lang.Object r10 = r10.b()
            java.lang.Object r9 = r9.invoke(r10)
            kotlin.jvm.internal.n r10 = r6.f6573b
            I.C0$b r8 = r8.e()
            java.lang.Object r8 = r10.invoke(r8)
            I.E r8 = (I.E) r8
            I.C0<S>$d<T, V extends I.s> r6 = r6.f6572a
            r6.h(r7, r9, r8)
        L98:
            return r4
    }

    public static final I.C0.d c(I.C0 r5, java.lang.Object r6, java.lang.Object r7, I.E r8, I.S0 r9, p506z0.InterfaceC6988n r10, int r11) {
            boolean r11 = r10.O(r5)
            java.lang.Object r0 = r10.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != 0) goto Le
            if (r0 != r1) goto L38
        Le:
            M0.g r11 = M0.g.a.a()
            if (r11 == 0) goto L1a
            oi.l r0 = r11.e()
        L18:
            r2 = r0
            goto L1c
        L1a:
            r0 = 0
            goto L18
        L1c:
            M0.g r3 = M0.g.a.b(r11)
            I.C0$d r0 = new I.C0$d     // Catch: java.lang.Throwable -> L62
            oi.l r4 = r9.a()     // Catch: java.lang.Throwable -> L62
            java.lang.Object r4 = r4.invoke(r7)     // Catch: java.lang.Throwable -> L62
            I.s r4 = (I.AbstractC1262s) r4     // Catch: java.lang.Throwable -> L62
            r4.d()     // Catch: java.lang.Throwable -> L62
            r0.<init>(r5, r6, r4, r9)     // Catch: java.lang.Throwable -> L62
            M0.g.a.d(r11, r3, r2)
            r10.t(r0)
        L38:
            I.C0$d r0 = (I.C0.d) r0
            r11 = 0
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r0
            a(r5, r6, r7, r8, r9, r10, r11)
            boolean r7 = r10.O(r5)
            boolean r8 = r10.O(r6)
            r7 = r7 | r8
            java.lang.Object r8 = r10.A()
            if (r7 != 0) goto L53
            if (r8 != r1) goto L5c
        L53:
            D1.h r8 = new D1.h
            r7 = 1
            r8.<init>(r5, r7, r6)
            r10.t(r8)
        L5c:
            oi.l r8 = (p308oi.l) r8
            p506z0.V.c(r6, r8, r10)
            return r6
        L62:
            r0 = move-exception
            r5 = r0
            M0.g.a.d(r11, r3, r2)
            throw r5
    }

    public static final I.C0 d(I.C1230b0 r6, java.lang.String r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = r9 & 14
            r0 = r0 ^ 6
            r1 = 4
            r2 = 0
            if (r0 <= r1) goto Le
            boolean r0 = r8.O(r6)
            if (r0 != 0) goto L12
        Le:
            r9 = r9 & 6
            if (r9 != r1) goto L14
        L12:
            r9 = 1
            goto L15
        L14:
            r9 = r2
        L15:
            java.lang.Object r0 = r8.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            r3 = 0
            if (r9 != 0) goto L20
            if (r0 != r1) goto L3c
        L20:
            M0.g r9 = M0.g.a.a()
            if (r9 == 0) goto L2b
            oi.l r0 = r9.e()
            goto L2c
        L2b:
            r0 = r3
        L2c:
            M0.g r4 = M0.g.a.b(r9)
            I.C0 r5 = new I.C0     // Catch: java.lang.Throwable -> L6b
            r5.<init>(r6, r3, r7)     // Catch: java.lang.Throwable -> L6b
            M0.g.a.d(r9, r4, r0)
            r8.t(r5)
            r0 = r5
        L3c:
            I.C0 r0 = (I.C0) r0
            r7 = -1357145920(0xffffffffaf1b98c0, float:-1.4151436E-10)
            r8.P(r7)
            z0.C0 r6 = r6.f6713c
            java.lang.Object r6 = r6.getValue()
            r0.a(r6, r8, r2)
            r8.J()
            boolean r6 = r8.O(r0)
            java.lang.Object r7 = r8.A()
            if (r6 != 0) goto L5c
            if (r7 != r1) goto L65
        L5c:
            I.E0 r7 = new I.E0
            r6 = 0
            r7.<init>(r0, r6)
            r8.t(r7)
        L65:
            oi.l r7 = (p308oi.l) r7
            p506z0.V.c(r0, r7, r8)
            return r0
        L6b:
            r6 = move-exception
            M0.g.a.d(r9, r4, r0)
            throw r6
    }

    public static final <T> I.C0<T> e(T r3, java.lang.String r4, p506z0.InterfaceC6988n r5, int r6, int r7) {
            r7 = r7 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            java.lang.Object r7 = r5.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r1) goto L1b
            I.C0 r7 = new I.C0
            I.b0 r2 = new I.b0
            r2.<init>(r3)
            r7.<init>(r2, r0, r4)
            r5.t(r7)
        L1b:
            I.C0 r7 = (I.C0) r7
            r4 = r6 & 8
            r4 = r4 | 48
            r6 = r6 & 14
            r4 = r4 | r6
            r7.a(r3, r5, r4)
            java.lang.Object r3 = r5.A()
            if (r3 != r1) goto L36
            D1.g r3 = new D1.g
            r4 = 1
            r3.<init>(r7, r4)
            r5.t(r3)
        L36:
            oi.l r3 = (p308oi.l) r3
            p506z0.V.c(r7, r3, r5)
            return r7
    }
}
