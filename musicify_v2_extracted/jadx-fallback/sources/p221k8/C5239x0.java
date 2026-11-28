package p221k8;

/* JADX INFO: renamed from: k8.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5239x0 {
    public static final void a(O0.i r12, H0.h r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = -374873068(0xffffffffe9a7e414, float:-2.537096E25)
            z0.q r8 = r14.i(r0)
            r14 = r15 & 6
            if (r14 != 0) goto L16
            boolean r14 = r8.O(r12)
            if (r14 == 0) goto L13
            r14 = 4
            goto L14
        L13:
            r14 = 2
        L14:
            r14 = r14 | r15
            goto L17
        L16:
            r14 = r15
        L17:
            r14 = r14 & 19
            r0 = 18
            if (r14 != r0) goto L29
            boolean r14 = r8.j()
            if (r14 != 0) goto L24
            goto L29
        L24:
            r8.I()
            goto Lb4
        L29:
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r14 = S.C2062f1.e(r12, r14)
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r1 = r8.y(r0)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35817b
            O0.i r14 = S.O0.f(r14, r1)
            java.lang.String r1 = "concert_hub_filter_bottom_sheet_options"
            O0.i r14 = com.apple.android.music.utils.ExtensionsKt.b(r14, r1, r8)
            O0.e r1 = O0.c.a.f14339a
            r2 = 0
            m1.a0 r1 = S.C2076l.d(r1, r2)
            long r2 = r8.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r8.T()
            O0.i r14 = O0.h.c(r14, r8)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r5 = r8.f86139S
            if (r5 == 0) goto L6a
            r8.H(r4)
            goto L6d
        L6a:
            r8.r()
        L6d:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r4, r8)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r1, r8)
            S.e$k r14 = S.C2057e.f18731a
            java.lang.Object r14 = r8.y(r0)
            bc.l r14 = (p036bc.l) r14
            float r14 = r14.f35820e
            S.e$j r2 = S.C2057e.g(r14)
            k8.w0 r14 = new k8.w0
            r14.<init>(r13)
            r0 = 200102409(0xbed5209, float:9.141251E-32)
            r11 = 1
            H0.h r7 = H0.i.c(r0, r11, r14, r8)
            r5 = 0
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r9 = 1572864(0x180000, float:2.204052E-39)
            r10 = 61
            S.S.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r8.Y(r11)
        Lb4:
            z0.S0 r14 = r8.a0()
            if (r14 == 0) goto Lc1
            k8.v0 r0 = new k8.v0
            r0.<init>(r12, r13, r15)
            r14.f85921d = r0
        Lc1:
            return
    }
}
