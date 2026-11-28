package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 {
    public static final void a(O0.i r25, long r26, p506z0.InterfaceC6988n r28, int r29) {
            r1 = r25
            r2 = r26
            r0 = -710382361(0xffffffffd5a86ce7, float:-2.314821E13)
            r4 = r28
            z0.q r0 = r4.i(r0)
            boolean r4 = r0.O(r1)
            if (r4 == 0) goto L15
            r4 = 4
            goto L16
        L15:
            r4 = 2
        L16:
            r4 = r29 | r4
            boolean r5 = r0.f(r2)
            if (r5 == 0) goto L21
            r5 = 32
            goto L23
        L21:
            r5 = 16
        L23:
            r4 = r4 | r5
            r5 = r4 & 19
            r6 = 18
            if (r5 != r6) goto L38
            boolean r5 = r0.j()
            if (r5 != 0) goto L31
            goto L38
        L31:
            r0.I()
            r21 = r0
            goto Lc6
        L38:
            androidx.lifecycle.g0 r5 = p393t3.a.a(r0)
            if (r5 == 0) goto Ld8
            boolean r6 = r5 instanceof androidx.lifecycle.InterfaceC2919q
            if (r6 == 0) goto L4a
            r6 = r5
            androidx.lifecycle.q r6 = (androidx.lifecycle.InterfaceC2919q) r6
            s3.a r6 = r6.getDefaultViewModelCreationExtras()
            goto L4c
        L4a:
            s3.a$a r6 = p374s3.a.C0822a.f75177b
        L4c:
            kotlin.jvm.internal.H r7 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player2.FullScreenVideoViewModel> r8 = com.apple.android.music.player2.FullScreenVideoViewModel.class
            vi.d r7 = r7.b(r8)
            androidx.lifecycle.b0 r5 = p393t3.b.a(r7, r5, r6, r0)
            com.apple.android.music.player2.FullScreenVideoViewModel r5 = (com.apple.android.music.player2.FullScreenVideoViewModel) r5
            int r6 = Hj.a.f6551d
            long r6 = r5.getTotalDurationMillis()
            long r6 = r6 - r2
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 >= 0) goto L68
            r6 = r8
        L68:
            Hj.c r8 = Hj.c.MILLISECONDS
            long r6 = Gj.C1149a.v(r6, r8)
            com.apple.android.music.utils.U0 r5 = r5.getFormattedTimePattern()
            java.lang.String r5 = com.apple.android.music.utils.ExtensionsKt.z(r6, r5, r0)
            java.lang.String r6 = "-"
            java.lang.String r5 = r6.concat(r5)
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r0.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r7 = r6.f35721z
            r10 = 0
            r12 = 31
            r8 = 0
            g8.a r6 = p140g8.a.a(r7, r8, r10, r12)
            java.lang.String r7 = "tnum"
            r6.f58667e = r7
            z1.X r20 = r6.d(r0)
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r6 = r0.y(r6)
            bc.a r6 = (p036bc.a) r6
            long r6 = r6.f35614A
            int r4 = r4 << 3
            r22 = r4 & 112(0x70, float:1.57E-43)
            r18 = 0
            r19 = 0
            r21 = r0
            r0 = r5
            r4 = 0
            r2 = r6
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r23 = 0
            r24 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        Lc6:
            z0.S0 r0 = r21.a0()
            if (r0 == 0) goto Ld7
            com.apple.android.music.player2.q0 r2 = new com.apple.android.music.player2.q0
            r3 = r26
            r5 = r29
            r2.<init>(r1, r3, r5)
            r0.f85921d = r2
        Ld7:
            return
        Ld8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
