package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {
    public static final void a(O0.i r14, boolean r15, com.apple.android.music.player2.H.a r16, p308oi.a r17, boolean r18, p506z0.InterfaceC6988n r19, int r20) {
            r3 = r16
            r9 = r17
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 841271352(0x3224c838, float:9.591581E-9)
            r1 = r19
            z0.q r11 = r1.i(r0)
            boolean r0 = r11.O(r14)
            if (r0 == 0) goto L1a
            r0 = 4
            goto L1b
        L1a:
            r0 = 2
        L1b:
            r0 = r20 | r0
            boolean r1 = r11.c(r15)
            if (r1 == 0) goto L26
            r1 = 32
            goto L28
        L26:
            r1 = 16
        L28:
            r0 = r0 | r1
            boolean r1 = r11.O(r3)
            if (r1 == 0) goto L32
            r1 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r1 = 128(0x80, float:1.8E-43)
        L34:
            r0 = r0 | r1
            boolean r1 = r11.C(r9)
            if (r1 == 0) goto L3e
            r1 = 2048(0x800, float:2.87E-42)
            goto L40
        L3e:
            r1 = 1024(0x400, float:1.435E-42)
        L40:
            r0 = r0 | r1
            r5 = r18
            boolean r1 = r11.c(r5)
            if (r1 == 0) goto L4c
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L4e
        L4c:
            r1 = 8192(0x2000, float:1.148E-41)
        L4e:
            r0 = r0 | r1
            r1 = r0 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r1 != r2) goto L60
            boolean r1 = r11.j()
            if (r1 != 0) goto L5c
            goto L60
        L5c:
            r11.I()
            goto L91
        L60:
            r6 = 0
            r8 = 0
            r5 = 0
            r10 = 24
            r4 = r14
            r7 = r18
            O0.i r5 = K.U.b(r4, r5, r6, r7, r8, r9, r10)
            O0.e r7 = O0.c.a.f14343e
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r15)
            com.apple.android.music.player2.A r1 = new com.apple.android.music.player2.A
            r1.<init>(r3)
            r2 = -1318572997(0xffffffffb1682c3b, float:-3.3785585E-9)
            r6 = 1
            H0.h r10 = H0.i.c(r2, r6, r1, r11)
            int r0 = r0 >> 3
            r0 = r0 & 14
            r1 = 1600512(0x186c00, float:2.242795E-39)
            r12 = r0 | r1
            java.lang.String r8 = "play_pause_switcher"
            r9 = 0
            r6 = 0
            r13 = 36
            H.C1155c.b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L91:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto La6
            com.apple.android.music.player2.z r0 = new com.apple.android.music.player2.z
            r1 = r14
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        La6:
            return
    }
}
