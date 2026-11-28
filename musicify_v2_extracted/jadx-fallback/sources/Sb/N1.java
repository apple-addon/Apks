package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N1 {
    public static final void a(float r4, H0.h r5, p506z0.InterfaceC6988n r6, int r7) {
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 1120059151(0x42c2bf0f, float:97.37316)
            z0.q r6 = r6.i(r1)
            r1 = r7 & 6
            if (r1 != 0) goto L18
            boolean r1 = r6.d(r4)
            if (r1 == 0) goto L15
            r1 = 4
            goto L16
        L15:
            r1 = 2
        L16:
            r1 = r1 | r7
            goto L19
        L18:
            r1 = r7
        L19:
            r2 = r7 & 48
            if (r2 != 0) goto L29
            boolean r0 = r6.O(r0)
            if (r0 == 0) goto L26
            r0 = 32
            goto L28
        L26:
            r0 = 16
        L28:
            r1 = r1 | r0
        L29:
            r0 = r7 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L39
            boolean r0 = r6.C(r5)
            if (r0 == 0) goto L36
            r0 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r0 = 128(0x80, float:1.8E-43)
        L38:
            r1 = r1 | r0
        L39:
            r0 = r1 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L4a
            boolean r0 = r6.j()
            if (r0 != 0) goto L46
            goto L4a
        L46:
            r6.I()
            goto L73
        L4a:
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r1 = r6.y(r0)
            O1.c r1 = (O1.c) r1
            float r1 = r1.getDensity()
            O1.d r2 = new O1.d
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r1, r3)
            z0.P0 r0 = r0.b(r2)
            Sb.L1 r1 = new Sb.L1
            r1.<init>(r4, r5)
            r2 = 1576707023(0x5dfaa3cf, float:2.2575633E18)
            r3 = 1
            H0.h r1 = H0.i.c(r2, r3, r1, r6)
            r2 = 56
            p506z0.F.a(r0, r1, r6, r2)
        L73:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L80
            Sb.I1 r0 = new Sb.I1
            r0.<init>(r4, r5, r7)
            r6.f85921d = r0
        L80:
            return
    }

    public static final void b(java.lang.String r4, float r5, O0.i.a r6, p506z0.InterfaceC6988n r7, int r8) {
            java.lang.String r0 = "initials"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1677824784(0x64019310, float:9.560908E21)
            z0.q r7 = r7.i(r0)
            r0 = r8 & 6
            if (r0 != 0) goto L1b
            boolean r0 = r7.O(r4)
            if (r0 == 0) goto L18
            r0 = 4
            goto L19
        L18:
            r0 = 2
        L19:
            r0 = r0 | r8
            goto L1c
        L1b:
            r0 = r8
        L1c:
            r1 = r8 & 48
            if (r1 != 0) goto L2c
            boolean r1 = r7.d(r5)
            if (r1 == 0) goto L29
            r1 = 32
            goto L2b
        L29:
            r1 = 16
        L2b:
            r0 = r0 | r1
        L2c:
            r0 = r0 | 384(0x180, float:5.38E-43)
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L3f
            boolean r1 = r7.j()
            if (r1 != 0) goto L3b
            goto L3f
        L3b:
            r7.I()
            goto L5a
        L3f:
            O0.i$a r6 = O0.i.a.f14365a
            Sb.M1 r1 = new Sb.M1
            r1.<init>(r4)
            r2 = -513853169(0xffffffffe15f390f, float:-2.5735846E20)
            r3 = 1
            H0.h r1 = H0.i.c(r2, r3, r1, r7)
            int r0 = r0 >> 3
            r2 = r0 & 14
            r2 = r2 | 384(0x180, float:5.38E-43)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            a(r5, r1, r7, r0)
        L5a:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L67
            Sb.H1 r0 = new Sb.H1
            r0.<init>(r4, r5, r6, r8)
            r7.f85921d = r0
        L67:
            return
    }
}
