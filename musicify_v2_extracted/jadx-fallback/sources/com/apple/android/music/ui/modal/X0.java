package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f50822a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f50823b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f50824c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f50825d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f50826e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f50827f = 0.0f;

    static {
            r0 = 10
            float r0 = (float) r0
            com.apple.android.music.ui.modal.X0.f50822a = r0
            r1 = 16
            float r1 = (float) r1
            com.apple.android.music.ui.modal.X0.f50823b = r1
            com.apple.android.music.ui.modal.X0.f50824c = r1
            r2 = 1
            float r2 = (float) r2
            com.apple.android.music.ui.modal.X0.f50825d = r2
            com.apple.android.music.ui.modal.X0.f50826e = r1
            com.apple.android.music.ui.modal.X0.f50827f = r0
            return
    }

    public static final void a(java.lang.String r18, p308oi.l r19, p308oi.a r20, O0.i.a r21, java.lang.String r22, boolean r23, int r24, p506z0.InterfaceC6988n r25, int r26) {
            r1 = r18
            r2 = r19
            r0 = r20
            r9 = r22
            r10 = r23
            java.lang.String r3 = "title"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "onPinEntered"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = 1466511095(0x57692ef7, float:2.5638792E14)
            r4 = r25
            z0.q r8 = r4.i(r3)
            boolean r3 = r8.O(r1)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r26 | r3
            boolean r4 = r8.C(r2)
            if (r4 == 0) goto L36
            r4 = 32
            goto L38
        L36:
            r4 = 16
        L38:
            r3 = r3 | r4
            boolean r4 = r8.C(r0)
            if (r4 == 0) goto L42
            r4 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r4 = 128(0x80, float:1.8E-43)
        L44:
            r3 = r3 | r4
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            boolean r4 = r8.O(r9)
            if (r4 == 0) goto L50
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L52
        L50:
            r4 = 8192(0x2000, float:1.148E-41)
        L52:
            r3 = r3 | r4
            boolean r4 = r8.c(r10)
            if (r4 == 0) goto L5c
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L5e
        L5c:
            r4 = 65536(0x10000, float:9.1835E-41)
        L5e:
            r3 = r3 | r4
            r11 = r24
            boolean r4 = r8.e(r11)
            r6 = 1048576(0x100000, float:1.469368E-39)
            if (r4 == 0) goto L6b
            r4 = r6
            goto L6d
        L6b:
            r4 = 524288(0x80000, float:7.34684E-40)
        L6d:
            r12 = r3 | r4
            r3 = 599187(0x92493, float:8.3964E-40)
            r3 = r3 & r12
            r4 = 599186(0x92492, float:8.39638E-40)
            if (r3 != r4) goto L87
            boolean r3 = r8.j()
            if (r3 != 0) goto L7f
            goto L87
        L7f:
            r8.I()
            r4 = r21
            r6 = r8
            goto L1d8
        L87:
            O0.i$a r13 = O0.i.a.f14365a
            r3 = -1682494952(0xffffffff9bb72a18, float:-3.0302013E-22)
            r8.P(r3)
            r3 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r12
            r4 = 0
            if (r3 != r6) goto L97
            r3 = 1
            goto L98
        L97:
            r3 = r4
        L98:
            java.lang.Object r6 = r8.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto La2
            if (r6 != r7) goto Lab
        La2:
            java.lang.String r3 = ""
            z0.C0 r6 = C4.f.h(r3)
            r8.t(r6)
        Lab:
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            r3 = -1682492696(0xffffffff9bb732e8, float:-3.0307708E-22)
            java.lang.Object r3 = J3.C.d(r3, r8, r4)
            if (r3 != r7) goto Lbe
            T0.A r3 = new T0.A
            r3.<init>()
            r8.t(r3)
        Lbe:
            T0.A r3 = (T0.A) r3
            r8.Y(r4)
            z0.E1 r15 = p312p1.C5675o0.f67973p
            java.lang.Object r15 = r8.y(r15)
            p1.a1 r15 = (p312p1.InterfaceC5645a1) r15
            r14 = -1682488826(0xffffffff9bb74206, float:-3.0317477E-22)
            r8.P(r14)
            java.lang.Object r14 = r8.A()
            if (r14 != r7) goto Ldf
            r14 = 0
            I.c r14 = I.C1235e.a(r14)
            r8.t(r14)
        Ldf:
            I.c r14 = (I.C1231c) r14
            r8.Y(r4)
            z0.E1 r5 = p312p1.C5675o0.f67966h
            java.lang.Object r5 = r8.y(r5)
            O1.c r5 = (O1.c) r5
            float r4 = com.apple.android.music.ui.modal.X0.f50822a
            float r4 = r5.A1(r4)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            r0 = -1682473765(0xffffffff9bb77cdb, float:-3.0355496E-22)
            r8.P(r0)
            boolean r0 = r8.O(r15)
            r17 = r0
            java.lang.Object r0 = r8.A()
            r2 = 0
            if (r17 != 0) goto L109
            if (r0 != r7) goto L111
        L109:
            com.apple.android.music.ui.modal.R0 r0 = new com.apple.android.music.ui.modal.R0
            r0.<init>(r3, r15, r2)
            r8.t(r0)
        L111:
            oi.p r0 = (p308oi.p) r0
            r2 = 0
            r8.Y(r2)
            p506z0.V.g(r5, r0, r8)
            r0 = -1682464701(0xffffffff9bb7a043, float:-3.0378377E-22)
            r8.P(r0)
            boolean r0 = r8.O(r15)
            java.lang.Object r2 = r8.A()
            if (r0 != 0) goto L12c
            if (r2 != r7) goto L135
        L12c:
            Ck.v r2 = new Ck.v
            r0 = 6
            r2.<init>(r15, r0)
            r8.t(r2)
        L135:
            oi.l r2 = (p308oi.l) r2
            r0 = 0
            r8.Y(r0)
            p506z0.V.c(r5, r2, r8)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r2 = -1682461460(0xffffffff9bb7acec, float:-3.0386559E-22)
            r8.P(r2)
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r12
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r2 != r5) goto L151
            r2 = 1
            goto L152
        L151:
            r2 = 0
        L152:
            boolean r5 = r8.C(r14)
            r2 = r2 | r5
            boolean r5 = r8.d(r4)
            r2 = r2 | r5
            java.lang.Object r5 = r8.A()
            if (r2 != 0) goto L167
            if (r5 != r7) goto L165
            goto L167
        L165:
            r2 = 0
            goto L170
        L167:
            com.apple.android.music.ui.modal.S0 r5 = new com.apple.android.music.ui.modal.S0
            r2 = 0
            r5.<init>(r10, r14, r4, r2)
            r8.t(r5)
        L170:
            oi.p r5 = (p308oi.p) r5
            r4 = 0
            r8.Y(r4)
            p506z0.V.g(r0, r5, r8)
            r0 = -1682447139(0xffffffff9bb7e4dd, float:-3.042271E-22)
            r8.P(r0)
            if (r9 != 0) goto L186
            r4 = 1
        L182:
            r16 = r2
            r0 = 0
            goto L194
        L186:
            com.apple.android.music.ui.modal.V0 r0 = new com.apple.android.music.ui.modal.V0
            r0.<init>(r9, r10)
            r2 = -36639175(0xfffffffffdd0ee39, float:-3.4714543E37)
            r4 = 1
            H0.h r2 = H0.i.c(r2, r4, r0, r8)
            goto L182
        L194:
            r8.Y(r0)
            S1.H r2 = new S1.H
            r5 = 5
            r2.<init>(r5, r0, r0)
            Sb.t4 r0 = new Sb.t4
            r5 = 1
            r0.<init>(r1, r5)
            r5 = 1114908893(0x427428dd, float:61.039906)
            H0.h r17 = H0.i.c(r5, r4, r0, r8)
            com.apple.android.music.ui.modal.T0 r0 = new com.apple.android.music.ui.modal.T0
            r5 = r1
            r7 = r15
            r1 = r20
            r15 = r2
            r2 = r6
            r6 = r14
            r14 = r4
            r4 = r3
            r3 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = -1064860405(0xffffffffc087850b, float:-4.2349906)
            H0.h r5 = H0.i.c(r1, r14, r0, r8)
            int r0 = r12 >> 6
            r0 = r0 & 14
            r1 = 200112(0x30db0, float:2.80417E-40)
            r7 = r0 | r1
            r6 = r8
            r8 = 0
            r0 = r20
            r1 = r13
            r2 = r15
            r4 = r16
            r3 = r17
            com.apple.android.music.ui.modal.C4116p.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r4 = r1
        L1d8:
            z0.S0 r12 = r6.a0()
            if (r12 == 0) goto L1f0
            com.apple.android.music.ui.modal.P0 r0 = new com.apple.android.music.ui.modal.P0
            r1 = r18
            r2 = r19
            r3 = r20
            r8 = r26
            r5 = r9
            r6 = r10
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r12.f85921d = r0
        L1f0:
            return
    }

    public static final void b(O0.i r4, p506z0.InterfaceC6988n r5, int r6, int r7) {
            r0 = 366214278(0x15d3fc86, float:8.562063E-26)
            z0.q r5 = r5.i(r0)
            boolean r0 = r5.e(r6)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r7
            boolean r1 = r5.O(r4)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L2e
            boolean r0 = r5.j()
            if (r0 != 0) goto L2a
            goto L2e
        L2a:
            r5.I()
            goto L48
        L2e:
            z0.E1 r0 = p312p1.C5675o0.f67971n
            O1.n r1 = O1.n.Ltr
            z0.P0 r0 = r0.b(r1)
            com.apple.android.music.ui.modal.W0 r1 = new com.apple.android.music.ui.modal.W0
            r1.<init>(r4, r6)
            r2 = 480907206(0x1caa0fc6, float:1.1253734E-21)
            r3 = 1
            H0.h r1 = H0.i.c(r2, r3, r1, r5)
            r2 = 56
            p506z0.F.a(r0, r1, r5, r2)
        L48:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L55
            com.apple.android.music.ui.modal.Q0 r0 = new com.apple.android.music.ui.modal.Q0
            r0.<init>(r6, r7, r4)
            r5.f85921d = r0
        L55:
            return
    }
}
