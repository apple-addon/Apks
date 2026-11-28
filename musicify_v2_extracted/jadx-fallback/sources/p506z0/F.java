package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {
    public static final void a(p506z0.P0<?> r10, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = -149765515(0xfffffffff712c275, float:-2.9766383E33)
            z0.q r12 = r12.i(r0)
            z0.J0 r0 = r12.T()
            z0.y0 r1 = p506z0.C7003v.f86190b
            r2 = 201(0xc9, float:2.82E-43)
            r12.A0(r2, r1)
            java.lang.Object r1 = r12.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            r3 = 0
            if (r2 == 0) goto L21
            r1 = r3
            goto L28
        L21:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r1, r2)
            z0.I1 r1 = (p506z0.I1) r1
        L28:
            z0.O0 r2 = r10.f85909a
            z0.I1 r4 = r2.c(r10, r1)
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L37
            r12.t(r4)
        L37:
            boolean r5 = r12.f86139S
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L4f
            boolean r1 = r10.f85914f
            if (r1 != 0) goto L47
            boolean r1 = r0.containsKey(r2)
            if (r1 != 0) goto L4b
        L47:
            H0.l r0 = r0.L0(r2, r4)
        L4b:
            r12.f86130J = r7
        L4d:
            r1 = r6
            goto L8c
        L4f:
            z0.k1 r5 = r12.f86127G
            int r8 = r5.f86055g
            int[] r9 = r5.f86050b
            java.lang.Object r5 = r5.b(r8, r9)
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            kotlin.jvm.internal.l.e(r5, r8)
            z0.J0 r5 = (p506z0.J0) r5
            boolean r8 = r12.j()
            if (r8 == 0) goto L68
            if (r1 != 0) goto L73
        L68:
            boolean r8 = r10.f85914f
            if (r8 != 0) goto L81
            boolean r8 = r0.containsKey(r2)
            if (r8 != 0) goto L73
            goto L81
        L73:
            if (r1 == 0) goto L7a
            boolean r1 = r12.w
            if (r1 != 0) goto L7a
            goto L7f
        L7a:
            boolean r1 = r12.w
            if (r1 == 0) goto L7f
            goto L85
        L7f:
            r0 = r5
            goto L85
        L81:
            H0.l r0 = r0.L0(r2, r4)
        L85:
            boolean r1 = r12.f86164y
            if (r1 != 0) goto L8b
            if (r5 == r0) goto L4d
        L8b:
            r1 = r7
        L8c:
            if (r1 == 0) goto L95
            boolean r2 = r12.f86139S
            if (r2 != 0) goto L95
            r12.q0(r0)
        L95:
            boolean r2 = r12.w
            Ag.b r4 = r12.f86163x
            r4.c(r2)
            r12.w = r1
            r12.f86131K = r0
            z0.y0 r1 = p506z0.C7003v.f86191c
            r2 = 202(0xca, float:2.83E-43)
            r12.y0(r2, r6, r1, r0)
            int r0 = r13 >> 3
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r12, r0)
            r12.Y(r6)
            r12.Y(r6)
            int r0 = r4.b()
            if (r0 == 0) goto Lbf
            r6 = r7
        Lbf:
            r12.w = r6
            r12.f86131K = r3
            z0.S0 r12 = r12.a0()
            if (r12 == 0) goto Ld0
            z0.E r0 = new z0.E
            r0.<init>(r10, r11, r13)
            r12.f85921d = r0
        Ld0:
            return
    }

    public static final void b(p506z0.P0<?>[] r9, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 415205898(0x18bf8a0a, float:4.9511727E-24)
            z0.q r11 = r11.i(r0)
            z0.J0 r0 = r11.T()
            z0.y0 r1 = p506z0.C7003v.f86190b
            r2 = 201(0xc9, float:2.82E-43)
            r11.A0(r2, r1)
            boolean r1 = r11.f86139S
            z0.y0 r2 = p506z0.C7003v.f86192d
            r3 = 1
            r4 = 0
            r5 = 204(0xcc, float:2.86E-43)
            if (r1 == 0) goto L43
            H0.l r1 = H0.l.f5949d
            z0.J0 r1 = p506z0.H.b(r9, r0, r1)
            H0.l$a r0 = r0.r()
            r0.putAll(r1)
            H0.l r0 = r0.i()
            r11.A0(r5, r2)
            r11.k0()
            r11.H0(r0)
            r11.k0()
            r11.H0(r1)
            r11.Y(r4)
            r11.f86130J = r3
        L41:
            r1 = r4
            goto La9
        L43:
            z0.k1 r1 = r11.f86127G
            int r6 = r1.f86055g
            java.lang.Object r1 = r1.h(r6, r4)
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            kotlin.jvm.internal.l.e(r1, r6)
            z0.J0 r1 = (p506z0.J0) r1
            z0.k1 r7 = r11.f86127G
            int r8 = r7.f86055g
            java.lang.Object r7 = r7.h(r8, r3)
            kotlin.jvm.internal.l.e(r7, r6)
            z0.J0 r7 = (p506z0.J0) r7
            z0.J0 r6 = p506z0.H.b(r9, r0, r7)
            boolean r8 = r11.j()
            if (r8 == 0) goto L81
            boolean r8 = r11.f86164y
            if (r8 != 0) goto L81
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L74
            goto L81
        L74:
            int r0 = r11.l
            z0.k1 r2 = r11.f86127G
            int r2 = r2.s()
            int r2 = r2 + r0
            r11.l = r2
            r0 = r1
            goto L41
        L81:
            H0.l$a r0 = r0.r()
            r0.putAll(r6)
            H0.l r0 = r0.i()
            r11.A0(r5, r2)
            r11.k0()
            r11.H0(r0)
            r11.k0()
            r11.H0(r6)
            r11.Y(r4)
            boolean r2 = r11.f86164y
            if (r2 != 0) goto La8
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L41
        La8:
            r1 = r3
        La9:
            if (r1 == 0) goto Lb2
            boolean r2 = r11.f86139S
            if (r2 != 0) goto Lb2
            r11.q0(r0)
        Lb2:
            boolean r2 = r11.w
            Ag.b r5 = r11.f86163x
            r5.c(r2)
            r11.w = r1
            r11.f86131K = r0
            z0.y0 r1 = p506z0.C7003v.f86191c
            r2 = 202(0xca, float:2.83E-43)
            r11.y0(r2, r4, r1, r0)
            int r0 = r12 >> 3
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10.invoke(r11, r0)
            r11.Y(r4)
            r11.Y(r4)
            int r0 = r5.b()
            if (r0 == 0) goto Ldc
            goto Ldd
        Ldc:
            r3 = r4
        Ldd:
            r11.w = r3
            r0 = 0
            r11.f86131K = r0
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto Lf0
            com.apple.mediaservices.amsuikit.modalbottomsheet.d r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.d
            r1 = 2
            r0.<init>(r9, r10, r12, r1)
            r11.f85921d = r0
        Lf0:
            return
    }
}
