package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h1 {
    public static final void a(int r25, O0.i r26, java.lang.String r27, p308oi.a r28, p506z0.InterfaceC6988n r29, boolean r30) {
            r3 = r27
            r4 = r28
            r0 = r30
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "onDismiss"
            kotlin.jvm.internal.l.g(r4, r1)
            r1 = 1632277183(0x614a92bf, float:2.3355103E20)
            r2 = r29
            z0.q r1 = r2.i(r1)
            r2 = r26
            boolean r5 = r1.O(r2)
            r6 = 2
            if (r5 == 0) goto L24
            r5 = 4
            goto L25
        L24:
            r5 = r6
        L25:
            r5 = r25 | r5
            r7 = 0
            boolean r7 = r1.O(r7)
            if (r7 == 0) goto L31
            r7 = 32
            goto L33
        L31:
            r7 = 16
        L33:
            r5 = r5 | r7
            boolean r7 = r1.O(r3)
            if (r7 == 0) goto L3d
            r7 = 256(0x100, float:3.59E-43)
            goto L3f
        L3d:
            r7 = 128(0x80, float:1.8E-43)
        L3f:
            r5 = r5 | r7
            boolean r7 = r1.c(r0)
            if (r7 == 0) goto L49
            r7 = 2048(0x800, float:2.87E-42)
            goto L4b
        L49:
            r7 = 1024(0x400, float:1.435E-42)
        L4b:
            r5 = r5 | r7
            boolean r7 = r1.C(r4)
            if (r7 == 0) goto L55
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L57
        L55:
            r7 = 8192(0x2000, float:1.148E-41)
        L57:
            r5 = r5 | r7
            r7 = r5 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r7 != r8) goto L6b
            boolean r7 = r1.j()
            if (r7 != 0) goto L65
            goto L6b
        L65:
            r1.I()
            r21 = r1
            goto La4
        L6b:
            int r7 = r5 >> 9
            r7 = r7 & 14
            w0.n4 r6 = p446w0.N2.f(r0, r1, r7, r6)
            com.apple.android.music.ui.modal.g1 r7 = new com.apple.android.music.ui.modal.g1
            r7.<init>(r3)
            r8 = -133088479(0xfffffffff8113b21, float:-1.1782536E34)
            r9 = 1
            H0.h r20 = H0.i.c(r8, r9, r7, r1)
            int r7 = r5 >> 12
            r7 = r7 & 14
            int r5 = r5 << 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            r22 = r7 | r5
            r18 = 0
            r19 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r23 = 3072(0xc00, float:4.305E-42)
            r24 = 8184(0x1ff8, float:1.1468E-41)
            r21 = r1
            r5 = r2
            p446w0.N2.a(r4, r5, r6, r7, r8, r9, r10, r12, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24)
        La4:
            z0.S0 r6 = r21.a0()
            if (r6 == 0) goto Lb9
            com.apple.android.music.ui.modal.f1 r0 = new com.apple.android.music.ui.modal.f1
            r1 = r25
            r2 = r26
            r4 = r28
            r5 = r30
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Lb9:
            return
    }
}
