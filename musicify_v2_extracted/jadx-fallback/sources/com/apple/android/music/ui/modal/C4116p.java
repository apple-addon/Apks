package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4116p {
    public static final void a(p308oi.a r21, H0.h r22, O0.i r23, H0.h r24, H0.h r25, H0.h r26, p506z0.InterfaceC6988n r27, int r28, int r29) {
            r0 = r21
            r1 = r28
            java.lang.String r2 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = 1481214963(0x58498bf3, float:8.8641166E14)
            r3 = r27
            z0.q r2 = r3.i(r2)
            r3 = r1 & 6
            if (r3 != 0) goto L21
            boolean r3 = r2.C(r0)
            if (r3 == 0) goto L1e
            r3 = 4
            goto L1f
        L1e:
            r3 = 2
        L1f:
            r3 = r3 | r1
            goto L22
        L21:
            r3 = r1
        L22:
            r4 = r1 & 48
            if (r4 != 0) goto L35
            r4 = r22
            boolean r5 = r2.C(r4)
            if (r5 == 0) goto L31
            r5 = 32
            goto L33
        L31:
            r5 = 16
        L33:
            r3 = r3 | r5
            goto L37
        L35:
            r4 = r22
        L37:
            r5 = r29 & 4
            if (r5 == 0) goto L40
            r3 = r3 | 384(0x180, float:5.38E-43)
        L3d:
            r6 = r23
            goto L52
        L40:
            r6 = r1 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L3d
            r6 = r23
            boolean r7 = r2.O(r6)
            if (r7 == 0) goto L4f
            r7 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r7 = 128(0x80, float:1.8E-43)
        L51:
            r3 = r3 | r7
        L52:
            r7 = r29 & 8
            if (r7 == 0) goto L5b
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L58:
            r8 = r24
            goto L6d
        L5b:
            r8 = r1 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L58
            r8 = r24
            boolean r9 = r2.C(r8)
            if (r9 == 0) goto L6a
            r9 = 2048(0x800, float:2.87E-42)
            goto L6c
        L6a:
            r9 = 1024(0x400, float:1.435E-42)
        L6c:
            r3 = r3 | r9
        L6d:
            r9 = r29 & 16
            if (r9 == 0) goto L76
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
        L73:
            r10 = r25
            goto L88
        L76:
            r10 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L73
            r10 = r25
            boolean r11 = r2.C(r10)
            if (r11 == 0) goto L85
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L87
        L85:
            r11 = 8192(0x2000, float:1.148E-41)
        L87:
            r3 = r3 | r11
        L88:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r1
            if (r11 != 0) goto L9c
            r11 = r26
            boolean r12 = r2.C(r11)
            if (r12 == 0) goto L98
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L9a
        L98:
            r12 = 65536(0x10000, float:9.1835E-41)
        L9a:
            r3 = r3 | r12
            goto L9e
        L9c:
            r11 = r26
        L9e:
            r12 = 74899(0x12493, float:1.04956E-40)
            r12 = r12 & r3
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r12 != r13) goto Lb7
            boolean r12 = r2.j()
            if (r12 != 0) goto Lae
            goto Lb7
        Lae:
            r2.I()
            r17 = r2
            r3 = r6
            r4 = r8
            r5 = r10
            goto L102
        Lb7:
            if (r5 == 0) goto Lbc
            O0.i$a r5 = O0.i.a.f14365a
            goto Lbd
        Lbc:
            r5 = r6
        Lbd:
            r6 = 0
            if (r7 == 0) goto Lc1
            r8 = r6
        Lc1:
            if (r9 == 0) goto Lc4
            r10 = r6
        Lc4:
            z0.E1 r6 = Rb.n.f17011f
            java.lang.Object r6 = r2.y(r6)
            bc.f r6 = (p036bc.f) r6
            a0.g r6 = r6.f35676a
            z0.E1 r7 = Rb.n.f17009d
            java.lang.Object r7 = r2.y(r7)
            bc.a r7 = (p036bc.a) r7
            long r12 = r7.f35659q
            r7 = r3 & 8190(0x1ffe, float:1.1477E-41)
            int r3 = r3 << 3
            r9 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r3
            r7 = r7 | r9
            r9 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r9
            r18 = r7 | r3
            r15 = 0
            r16 = 0
            r4 = r10
            r9 = 0
            r3 = r8
            r7 = r12
            r11 = 0
            r13 = 0
            r19 = 0
            r20 = 15888(0x3e10, float:2.2264E-41)
            r1 = r22
            r17 = r2
            r2 = r5
            r5 = r26
            p446w0.C6456n.a(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r13, r15, r16, r17, r18, r19, r20)
            r5 = r4
            r4 = r3
            r3 = r2
        L102:
            z0.S0 r9 = r17.a0()
            if (r9 == 0) goto L119
            com.apple.android.music.ui.modal.n r0 = new com.apple.android.music.ui.modal.n
            r1 = r21
            r2 = r22
            r6 = r26
            r7 = r28
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L119:
            return
    }

    public static final void b(p308oi.a r14, O0.i r15, S1.H r16, H0.h r17, H0.h r18, H0.h r19, p506z0.InterfaceC6988n r20, int r21, int r22) {
            r7 = r17
            r8 = r19
            r9 = r21
            java.lang.String r1 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r14, r1)
            r1 = -1265588062(0xffffffffb490a8a2, float:-2.6944787E-7)
            r2 = r20
            z0.q r4 = r2.i(r1)
            r1 = r9 & 6
            if (r1 != 0) goto L23
            boolean r1 = r4.C(r14)
            if (r1 == 0) goto L20
            r1 = 4
            goto L21
        L20:
            r1 = 2
        L21:
            r1 = r1 | r9
            goto L24
        L23:
            r1 = r9
        L24:
            r2 = r22 & 2
            if (r2 == 0) goto L2c
            r1 = r1 | 48
        L2a:
            r3 = r15
            goto L3d
        L2c:
            r3 = r9 & 48
            if (r3 != 0) goto L2a
            r3 = r15
            boolean r5 = r4.O(r15)
            if (r5 == 0) goto L3a
            r5 = 32
            goto L3c
        L3a:
            r5 = 16
        L3c:
            r1 = r1 | r5
        L3d:
            r5 = r22 & 4
            if (r5 == 0) goto L46
            r1 = r1 | 384(0x180, float:5.38E-43)
        L43:
            r6 = r16
            goto L58
        L46:
            r6 = r9 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L43
            r6 = r16
            boolean r10 = r4.O(r6)
            if (r10 == 0) goto L55
            r10 = 256(0x100, float:3.59E-43)
            goto L57
        L55:
            r10 = 128(0x80, float:1.8E-43)
        L57:
            r1 = r1 | r10
        L58:
            r10 = r9 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L68
            boolean r10 = r4.C(r7)
            if (r10 == 0) goto L65
            r10 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r10 = 1024(0x400, float:1.435E-42)
        L67:
            r1 = r1 | r10
        L68:
            r10 = r22 & 16
            if (r10 == 0) goto L71
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
        L6e:
            r11 = r18
            goto L83
        L71:
            r11 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L6e
            r11 = r18
            boolean r12 = r4.C(r11)
            if (r12 == 0) goto L80
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L82
        L80:
            r12 = 8192(0x2000, float:1.148E-41)
        L82:
            r1 = r1 | r12
        L83:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r9
            if (r12 != 0) goto L94
            boolean r12 = r4.C(r8)
            if (r12 == 0) goto L91
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L93
        L91:
            r12 = 65536(0x10000, float:9.1835E-41)
        L93:
            r1 = r1 | r12
        L94:
            r12 = 74899(0x12493, float:1.04956E-40)
            r12 = r12 & r1
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r12 != r13) goto Lab
            boolean r12 = r4.j()
            if (r12 != 0) goto La4
            goto Lab
        La4:
            r4.I()
            r2 = r3
            r3 = r6
        La9:
            r5 = r11
            goto Le4
        Lab:
            if (r2 == 0) goto Lb0
            O0.i$a r2 = O0.i.a.f14365a
            goto Lb1
        Lb0:
            r2 = r3
        Lb1:
            if (r5 == 0) goto Lbb
            S1.H r3 = new S1.H
            r5 = 7
            r6 = 0
            r3.<init>(r5, r6, r6)
            goto Lbc
        Lbb:
            r3 = r6
        Lbc:
            if (r10 == 0) goto Lc0
            r5 = 0
            r11 = r5
        Lc0:
            com.apple.android.music.ui.modal.o r5 = new com.apple.android.music.ui.modal.o
            r5.<init>(r7, r11, r8)
            r6 = 2141516456(0x7fa4f2a8, float:NaN)
            r10 = 1
            H0.h r5 = H0.i.c(r6, r10, r5, r4)
            r6 = r1 & 14
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            r10 = r1 & 112(0x70, float:1.57E-43)
            r6 = r6 | r10
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r6
            r6 = 0
            r0 = r5
            r5 = r1
            r1 = r2
            r2 = r3
            r3 = r0
            r0 = r14
            p446w0.C6442l.d(r0, r1, r2, r3, r4, r5, r6)
            r3 = r2
            r2 = r1
            goto La9
        Le4:
            z0.S0 r10 = r4.a0()
            if (r10 == 0) goto Lf7
            cb.u r0 = new cb.u
            r1 = r14
            r4 = r7
            r6 = r8
            r7 = r9
            r8 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.f85921d = r0
        Lf7:
            return
    }
}
