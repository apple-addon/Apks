package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4135z {
    public static final void a(java.lang.String r31, java.lang.String r32, java.lang.String r33, boolean r34, boolean r35, p308oi.a r36, p308oi.a r37, p308oi.a r38, p506z0.InterfaceC6988n r39, int r40, int r41) {
            r2 = r32
            r3 = r33
            r4 = r34
            r6 = r36
            r7 = r37
            r9 = r40
            java.lang.String r0 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "onPositiveClick"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = -629729622(0xffffffffda7716aa, float:-1.738731E16)
            r1 = r39
            z0.q r0 = r1.i(r0)
            r1 = r41 & 1
            if (r1 == 0) goto L29
            r5 = r9 | 6
            r8 = r5
            r5 = r31
            goto L3d
        L29:
            r5 = r9 & 6
            if (r5 != 0) goto L3a
            r5 = r31
            boolean r8 = r0.O(r5)
            if (r8 == 0) goto L37
            r8 = 4
            goto L38
        L37:
            r8 = 2
        L38:
            r8 = r8 | r9
            goto L3d
        L3a:
            r5 = r31
            r8 = r9
        L3d:
            r10 = r9 & 48
            r11 = 16
            if (r10 != 0) goto L4e
            boolean r10 = r0.O(r2)
            if (r10 == 0) goto L4c
            r10 = 32
            goto L4d
        L4c:
            r10 = r11
        L4d:
            r8 = r8 | r10
        L4e:
            r10 = r9 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L5e
            boolean r10 = r0.O(r3)
            if (r10 == 0) goto L5b
            r10 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r10 = 128(0x80, float:1.8E-43)
        L5d:
            r8 = r8 | r10
        L5e:
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            r10 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L70
            boolean r10 = r0.c(r4)
            if (r10 == 0) goto L6d
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L6f
        L6d:
            r10 = 8192(0x2000, float:1.148E-41)
        L6f:
            r8 = r8 | r10
        L70:
            r10 = r41 & 32
            r12 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto L7a
            r8 = r8 | r12
        L77:
            r12 = r35
            goto L8b
        L7a:
            r12 = r12 & r9
            if (r12 != 0) goto L77
            r12 = r35
            boolean r13 = r0.c(r12)
            if (r13 == 0) goto L88
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L8a
        L88:
            r13 = 65536(0x10000, float:9.1835E-41)
        L8a:
            r8 = r8 | r13
        L8b:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r9
            if (r13 != 0) goto L9c
            boolean r13 = r0.C(r6)
            if (r13 == 0) goto L99
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L9b
        L99:
            r13 = 524288(0x80000, float:7.34684E-40)
        L9b:
            r8 = r8 | r13
        L9c:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r9
            if (r13 != 0) goto Lad
            boolean r13 = r0.C(r7)
            if (r13 == 0) goto Laa
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto Lac
        Laa:
            r13 = 4194304(0x400000, float:5.877472E-39)
        Lac:
            r8 = r8 | r13
        Lad:
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r8 = r8 | r13
            r13 = 38347923(0x2492493, float:1.4777644E-37)
            r13 = r13 & r8
            r15 = 38347922(0x2492492, float:1.4777643E-37)
            if (r13 != r15) goto Lcb
            boolean r13 = r0.j()
            if (r13 != 0) goto Lc0
            goto Lcb
        Lc0:
            r0.I()
            r8 = r38
            r27 = r0
            r1 = r5
            r5 = r12
            goto L1a9
        Lcb:
            if (r1 == 0) goto Lcf
            r1 = 0
            r5 = r1
        Lcf:
            r1 = 0
            if (r10 == 0) goto Ld4
            r10 = r1
            goto Ld5
        Ld4:
            r10 = r12
        Ld5:
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            r13 = 2095705254(0x7ce9eca6, float:9.71684E36)
            r0.P(r13)
            java.lang.Object r13 = r0.A()
            if (r13 != r12) goto Lec
            Y9.e r13 = new Y9.e
            r15 = 3
            r13.<init>(r15)
            r0.t(r13)
        Lec:
            oi.a r13 = (p308oi.a) r13
            r0.Y(r1)
            z0.E1 r15 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r15 = r0.y(r15)
            android.content.Context r15 = (android.content.Context) r15
            float r11 = (float) r11
            a0.g r16 = p003a0.h.a(r11)
            O0.i$a r1 = O0.i.a.f14365a
            r14 = 1061997773(0x3f4ccccd, float:0.8)
            O0.i r1 = S.C2062f1.e(r1, r14)
            a0.g r14 = p003a0.h.a(r11)
            O0.i r1 = Kf.f.f(r1, r14)
            r14 = r8
            long r8 = V0.C2558y.f23310h
            a0.g r11 = p003a0.h.a(r11)
            O0.i r1 = K.C1565w.b(r1, r8, r11)
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r0.y(r8)
            bc.l r8 = (p036bc.l) r8
            boolean r8 = r8.f35819d
            S1.H r9 = new S1.H
            r11 = 1
            r9.<init>(r11, r11, r8)
            r8 = 2095722542(0x7cea302e, float:9.7277973E36)
            r0.P(r8)
            r8 = 3670016(0x380000, float:5.142788E-39)
            r8 = r8 & r14
            r14 = 1048576(0x100000, float:1.469368E-39)
            if (r8 != r14) goto L139
            r8 = r11
            goto L13a
        L139:
            r8 = 0
        L13a:
            java.lang.Object r14 = r0.A()
            if (r8 != 0) goto L142
            if (r14 != r12) goto L14b
        L142:
            cb.v0 r14 = new cb.v0
            r8 = 1
            r14.<init>(r8, r6)
            r0.t(r14)
        L14b:
            oi.a r14 = (p308oi.a) r14
            r8 = 0
            r0.Y(r8)
            com.apple.android.music.ui.modal.t r8 = new com.apple.android.music.ui.modal.t
            r8.<init>(r7, r3, r15, r10)
            r12 = -567731870(0xffffffffde291962, float:-3.0462195E18)
            H0.h r8 = H0.i.c(r12, r11, r8, r0)
            com.apple.android.music.ui.modal.w r12 = new com.apple.android.music.ui.modal.w
            r12.<init>(r4, r13, r6, r15)
            r15 = -2070830176(0xffffffff8491a3a0, float:-3.4239602E-36)
            H0.h r12 = H0.i.c(r15, r11, r12, r0)
            com.apple.android.music.ui.modal.x r15 = new com.apple.android.music.ui.modal.x
            r11 = 0
            r15.<init>(r5, r11)
            r11 = 721038814(0x2afa2dde, float:4.4440748E-13)
            r35 = r1
            r1 = 1
            H0.h r11 = H0.i.c(r11, r1, r15, r0)
            com.apple.android.music.ui.modal.y r15 = new com.apple.android.music.ui.modal.y
            r15.<init>(r2)
            r2 = -30510339(0xfffffffffe2e72fd, float:-5.797068E37)
            H0.h r15 = H0.i.c(r2, r1, r15, r0)
            r25 = 0
            r28 = 1772592(0x1b0c30, float:2.48393E-39)
            r17 = 0
            r19 = 0
            r21 = 0
            r23 = 0
            r29 = 0
            r30 = 7952(0x1f10, float:1.1143E-41)
            r27 = r0
            r26 = r9
            r1 = r10
            r0 = r13
            r10 = r14
            r14 = r11
            r13 = r12
            r12 = r35
            r11 = r8
            p446w0.C6456n.a(r10, r11, r12, r13, r14, r15, r16, r17, r19, r21, r23, r25, r26, r27, r28, r29, r30)
            r8 = r5
            r5 = r1
            r1 = r8
            r8 = r0
        L1a9:
            z0.S0 r11 = r27.a0()
            if (r11 == 0) goto L1bc
            com.apple.android.music.ui.modal.q r0 = new com.apple.android.music.ui.modal.q
            r2 = r32
            r9 = r40
            r10 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L1bc:
            return
    }
}
