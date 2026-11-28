package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 {
    public static final void a(int r14, long r15, O0.i r17, p308oi.a r18, p506z0.InterfaceC6988n r19) {
            r2 = r15
            r5 = r18
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = -2062202098(0xffffffff85154b0e, float:-7.019732E-36)
            r1 = r19
            z0.q r11 = r1.i(r0)
            r4 = r17
            boolean r0 = r11.O(r4)
            r1 = 2
            if (r0 == 0) goto L1c
            r0 = 4
            goto L1d
        L1c:
            r0 = r1
        L1d:
            r0 = r0 | r14
            boolean r6 = r11.f(r2)
            if (r6 == 0) goto L27
            r6 = 32
            goto L29
        L27:
            r6 = 16
        L29:
            r0 = r0 | r6
            boolean r6 = r11.C(r5)
            if (r6 == 0) goto L33
            r6 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r6 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r6
            r0 = r0 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r0 != r6) goto L47
            boolean r0 = r11.j()
            if (r0 != 0) goto L43
            goto L47
        L43:
            r11.I()
            goto Lb3
        L47:
            androidx.lifecycle.g0 r0 = p393t3.a.a(r11)
            if (r0 == 0) goto Lc6
            boolean r6 = r0 instanceof androidx.lifecycle.InterfaceC2919q
            if (r6 == 0) goto L59
            r6 = r0
            androidx.lifecycle.q r6 = (androidx.lifecycle.InterfaceC2919q) r6
            s3.a r6 = r6.getDefaultViewModelCreationExtras()
            goto L5b
        L59:
            s3.a$a r6 = p374s3.a.C0822a.f75177b
        L5b:
            kotlin.jvm.internal.H r7 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player2.FullScreenVideoViewModel> r8 = com.apple.android.music.player2.FullScreenVideoViewModel.class
            vi.d r7 = r7.b(r8)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r7, r0, r6, r11)
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = (com.apple.android.music.player2.FullScreenVideoViewModel) r0
            r6 = 0
            r7 = 0
            w0.D3 r6 = p446w0.C3.a(r6, r1, r2, r7)
            r1 = 450753709(0x1addf4ad, float:9.179875E-23)
            r11.P(r1)
            java.lang.Object r1 = r11.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r8) goto L81
            Q.l r1 = J3.C1344j.c(r11)
        L81:
            Q.k r1 = (Q.k) r1
            r11.Y(r7)
            r7 = 0
            r8 = 0
            r10 = 28
            r9 = r5
            r5 = r1
            O0.i r5 = K.U.b(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r0.isMuteDisplayed()
            O0.e r7 = O0.c.a.f14343e
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.player2.v0 r1 = new com.apple.android.music.player2.v0
            r1.<init>(r2, r0)
            r0 = -303937839(0xffffffffede246d1, float:-8.753653E27)
            r6 = 1
            H0.h r10 = H0.i.c(r0, r6, r1, r11)
            java.lang.String r8 = "volume_mute_switcher"
            r9 = 0
            r6 = 0
            r12 = 1600512(0x186c00, float:2.242795E-39)
            r13 = 36
            H.C1155c.b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        Lb3:
            z0.S0 r6 = r11.a0()
            if (r6 == 0) goto Lc5
            com.apple.android.music.player2.u0 r0 = new com.apple.android.music.player2.u0
            r1 = r14
            r4 = r17
            r5 = r18
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
        Lc5:
            return
        Lc6:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r14.<init>(r0)
            throw r14
    }
}
