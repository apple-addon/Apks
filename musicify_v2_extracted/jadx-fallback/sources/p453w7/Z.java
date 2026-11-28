package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z {
    public static final void a(long r9, java.lang.String r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = 1883716850(0x70473cf2, float:2.4664478E29)
            z0.q r6 = r12.i(r0)
            boolean r12 = r6.O(r11)
            if (r12 == 0) goto Lf
            r12 = 4
            goto L10
        Lf:
            r12 = 2
        L10:
            r12 = r12 | r13
            r12 = r12 | 48
            r12 = r12 & 19
            r0 = 18
            if (r12 != r0) goto L25
            boolean r12 = r6.j()
            if (r12 != 0) goto L20
            goto L25
        L20:
            r6.I()
        L23:
            r4 = r9
            goto L51
        L25:
            long r9 = V0.C2558y.f23308f
            int r12 = p453w7.i0.f80492a
            V0.C2558y.i(r9)
            z0.E1 r12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r12 = r6.y(r12)
            android.content.Context r12 = (android.content.Context) r12
            i6.g$a r0 = new i6.g$a
            r0.<init>(r12)
            r0.f59616c = r11
            j6.f r12 = p198j6.f.FIT
            r0.f59632t = r12
            i6.g r1 = r0.a()
            m1.k$a$e r4 = p252m1.InterfaceC5453k.a.f64980b
            r5 = 0
            r7 = 1572912(0x180030, float:2.204119E-39)
            r2 = 0
            r3 = 0
            r8 = 4028(0xfbc, float:5.644E-42)
            Y5.r.b(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L23
        L51:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L61
            Sb.O0 r0 = new Sb.O0
            r3 = 1
            r1 = r11
            r2 = r13
            r0.<init>(r1, r2, r3, r4)
            r9.f85921d = r0
        L61:
            return
    }

    public static final void b(int r17, O0.i r18, java.util.List r19, p506z0.InterfaceC6988n r20) {
            r1 = r18
            r2 = r19
            java.lang.String r3 = "modifier"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "legacyArtwork"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = 473023190(0x1c31c2d6, float:5.8816207E-22)
            r4 = r20
            z0.q r3 = r4.i(r3)
            r4 = r17 & 6
            r6 = 4
            if (r4 != 0) goto L28
            boolean r4 = r3.O(r1)
            if (r4 == 0) goto L24
            r4 = r6
            goto L25
        L24:
            r4 = 2
        L25:
            r4 = r17 | r4
            goto L2a
        L28:
            r4 = r17
        L2a:
            r7 = r17 & 48
            if (r7 != 0) goto L3a
            boolean r7 = r3.C(r2)
            if (r7 == 0) goto L37
            r7 = 32
            goto L39
        L37:
            r7 = 16
        L39:
            r4 = r4 | r7
        L3a:
            r4 = r4 & 19
            r7 = 18
            if (r4 != r7) goto L4c
            boolean r4 = r3.j()
            if (r4 != 0) goto L47
            goto L4c
        L47:
            r3.I()
            goto L13e
        L4c:
            int r4 = r2.size()
            if (r4 >= r6) goto L54
            goto L13e
        L54:
            r4 = 180(0xb4, float:2.52E-43)
            float r4 = (float) r4
            O0.i r4 = S.C2062f1.n(r1, r4)
            S.e$l r6 = S.C2057e.f18733c
            O0.e$a r7 = O0.c.a.f14350m
            r8 = 0
            S.z r6 = S.C2099x.a(r6, r7, r3, r8)
            long r9 = r3.f86140T
            int r7 = java.lang.Long.hashCode(r9)
            z0.J0 r9 = r3.T()
            O0.i r4 = O0.h.c(r4, r3)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r3.G()
            boolean r11 = r3.f86139S
            if (r11 == 0) goto L84
            r3.H(r10)
            goto L87
        L84:
            r3.r()
        L87:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r11, r3)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r6, r3)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r3, r7, r9)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r3, r7)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r12, r3)
            O0.i$a r4 = O0.i.a.f14365a
            S.e$k r13 = S.C2057e.f18731a
            O0.e$b r14 = O0.c.a.f14348j
            S.a1 r15 = S.Y0.a(r13, r14, r3, r8)
            r16 = r9
            long r8 = r3.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r3.T()
            O0.i r5 = O0.h.c(r4, r3)
            r3.G()
            boolean r0 = r3.f86139S
            if (r0 == 0) goto Lc9
            r3.H(r10)
            goto Lcc
        Lc9:
            r3.r()
        Lcc:
            p506z0.H1.c(r15, r11, r3)
            p506z0.H1.c(r9, r6, r3)
            r0 = r16
            J3.C1366x.f(r8, r3, r0, r3, r7)
            p506z0.H1.c(r5, r12, r3)
            r5 = 0
            java.lang.Object r8 = r2.get(r5)
            java.lang.String r8 = (java.lang.String) r8
            r16 = r0
            r0 = 0
            a(r0, r8, r3, r5)
            r8 = 1
            java.lang.Object r9 = r2.get(r8)
            java.lang.String r9 = (java.lang.String) r9
            a(r0, r9, r3, r5)
            r3.Y(r8)
            S.a1 r9 = S.Y0.a(r13, r14, r3, r5)
            long r13 = r3.f86140T
            int r5 = java.lang.Long.hashCode(r13)
            z0.J0 r13 = r3.T()
            O0.i r4 = O0.h.c(r4, r3)
            r3.G()
            boolean r14 = r3.f86139S
            if (r14 == 0) goto L112
            r3.H(r10)
            goto L115
        L112:
            r3.r()
        L115:
            p506z0.H1.c(r9, r11, r3)
            p506z0.H1.c(r13, r6, r3)
            r6 = r16
            J3.C1366x.f(r5, r3, r6, r3, r7)
            p506z0.H1.c(r4, r12, r3)
            r4 = 2
            java.lang.Object r4 = r2.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            r5 = 0
            a(r0, r4, r3, r5)
            r4 = 3
            java.lang.Object r4 = r2.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            a(r0, r4, r3, r5)
            r3.Y(r8)
            r3.Y(r8)
        L13e:
            z0.S0 r0 = r3.a0()
            if (r0 == 0) goto L150
            com.apple.mediaservices.amsuikit.modalbottomsheet.l r1 = new com.apple.mediaservices.amsuikit.modalbottomsheet.l
            r3 = 1
            r4 = r17
            r5 = r18
            r1.<init>(r4, r3, r5, r2)
            r0.f85921d = r1
        L150:
            return
    }
}
