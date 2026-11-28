package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J {
    public static final void a(int r12, long r13, O0.i r15, p308oi.a r16, p506z0.InterfaceC6988n r17) {
            r3 = r16
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = -1899958046(0xffffffff8ec0f0e2, float:-4.7563616E-30)
            r1 = r17
            z0.q r10 = r1.i(r0)
            boolean r0 = r10.f(r13)
            if (r0 == 0) goto L18
            r0 = 4
            goto L19
        L18:
            r0 = 2
        L19:
            r0 = r0 | r12
            boolean r1 = r10.C(r3)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
            boolean r1 = r10.O(r15)
            if (r1 == 0) goto L2f
            r1 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r1 = 128(0x80, float:1.8E-43)
        L31:
            r0 = r0 | r1
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L43
            boolean r1 = r10.j()
            if (r1 != 0) goto L3f
            goto L43
        L3f:
            r10.I()
            goto L6f
        L43:
            float r1 = com.apple.android.music.player2.H.f47262a
            float r4 = com.apple.android.music.player2.C3997n.f47442a
            int r1 = r0 << 6
            r5 = 0
            r8 = 0
            r11 = 58
            r6 = r13
            com.apple.android.music.player2.H$a r2 = com.apple.android.music.player2.H.a(r4, r5, r6, r8, r10, r11)
            r4 = 2132017753(0x7f140259, float:1.9673793E38)
            java.lang.String r5 = O1.q.s(r10, r4)
            int r0 = r0 >> 6
            r0 = r0 & 14
            r0 = r0 | 48
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r7 = r0 | r1
            r1 = 2131232334(0x7f08064e, float:1.8080774E38)
            r4 = 0
            r8 = 16
            r0 = r15
            r6 = r10
            com.apple.android.music.player2.G.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L6f:
            z0.S0 r6 = r10.a0()
            if (r6 == 0) goto L81
            com.apple.android.music.player2.I r0 = new com.apple.android.music.player2.I
            r1 = r12
            r2 = r13
            r4 = r15
            r5 = r16
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
        L81:
            return
    }
}
