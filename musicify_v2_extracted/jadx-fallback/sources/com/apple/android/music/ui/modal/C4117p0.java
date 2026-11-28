package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4117p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f50993a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f50994b = 0.0f;

    static {
            r0 = 340(0x154, float:4.76E-43)
            float r0 = (float) r0
            com.apple.android.music.ui.modal.C4117p0.f50993a = r0
            r0 = 78
            float r0 = (float) r0
            com.apple.android.music.ui.modal.C4117p0.f50994b = r0
            return
    }

    public static final void a(O0.i r24, p482xh.Q r25, long r26, H0.h r28, long r29, H0.h r31, H0.h r32, p506z0.InterfaceC6988n r33, int r34) {
            r1 = r24
            r0 = r25
            java.lang.String r2 = "modifier"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "sheetState"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = -683982239(0xffffffffd73b4261, float:-2.0589377E14)
            r3 = r33
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.O(r1)
            if (r3 == 0) goto L1f
            r3 = 4
            goto L20
        L1f:
            r3 = 2
        L20:
            r3 = r34 | r3
            boolean r4 = r2.O(r0)
            if (r4 == 0) goto L2b
            r4 = 32
            goto L2d
        L2b:
            r4 = 16
        L2d:
            r3 = r3 | r4
            r5 = r26
            boolean r4 = r2.f(r5)
            if (r4 == 0) goto L39
            r4 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r4 = 128(0x80, float:1.8E-43)
        L3b:
            r3 = r3 | r4
            r4 = 599187(0x92493, float:8.3964E-40)
            r4 = r4 & r3
            r7 = 599186(0x92492, float:8.39638E-40)
            if (r4 != r7) goto L52
            boolean r4 = r2.j()
            if (r4 != 0) goto L4c
            goto L52
        L4c:
            r2.I()
            r20 = r2
            goto La9
        L52:
            r2.z0()
            r4 = r34 & 1
            if (r4 == 0) goto L63
            boolean r4 = r2.g0()
            if (r4 == 0) goto L60
            goto L63
        L60:
            r2.I()
        L63:
            r2.Z()
            r4 = r0
            xh.P r0 = p482xh.N.d(r4, r2)
            com.apple.android.music.ui.modal.j0 r7 = new com.apple.android.music.ui.modal.j0
            r8 = 0
            r9 = r28
            r7.<init>(r8, r9)
            r8 = -1493873713(0xffffffffa6f54bcf, float:-1.7020838E-15)
            r10 = 1
            H0.h r7 = H0.i.c(r8, r10, r7, r2)
            H0.h r11 = com.apple.android.music.ui.modal.O.f50743a
            int r8 = r3 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r10 = 805306416(0x30000030, float:4.6566395E-10)
            r8 = r8 | r10
            int r3 = r3 << 9
            r10 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r10
            r21 = r8 | r3
            r14 = 0
            r17 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            r7 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r22 = 199728(0x30c30, float:2.79879E-40)
            r23 = 21976(0x55d8, float:3.0795E-41)
            r15 = r29
            r13 = r31
            r19 = r32
            r20 = r2
            r2 = r24
            p482xh.N.a(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r17, r19, r20, r21, r22, r23)
        La9:
            z0.S0 r11 = r20.a0()
            if (r11 == 0) goto Lc6
            com.apple.android.music.ui.modal.f0 r0 = new com.apple.android.music.ui.modal.f0
            r1 = r24
            r2 = r25
            r3 = r26
            r5 = r28
            r6 = r29
            r8 = r31
            r9 = r32
            r10 = r34
            r0.<init>(r1, r2, r3, r5, r6, r8, r9, r10)
            r11.f85921d = r0
        Lc6:
            return
    }

    public static final void b(int r15, int r16, long r17, O0.i r19, p506z0.InterfaceC6988n r20) {
            r0 = -747717841(0xffffffffd36ebb2f, float:-1.02534264E12)
            r1 = r20
            z0.q r11 = r1.i(r0)
            r0 = r15 & 48
            if (r0 != 0) goto L22
            r0 = r16 & 2
            if (r0 != 0) goto L1c
            r0 = r17
            boolean r2 = r11.f(r0)
            if (r2 == 0) goto L1e
            r2 = 32
            goto L20
        L1c:
            r0 = r17
        L1e:
            r2 = 16
        L20:
            r2 = r2 | r15
            goto L25
        L22:
            r0 = r17
            r2 = r15
        L25:
            r3 = r2 & 19
            r4 = 18
            if (r3 != r4) goto L3a
            boolean r3 = r11.j()
            if (r3 != 0) goto L32
            goto L3a
        L32:
            r11.I()
            r14 = r19
            r8 = r0
            goto Led
        L3a:
            r11.z0()
            r3 = r15 & 1
            if (r3 == 0) goto L53
            boolean r3 = r11.g0()
            if (r3 == 0) goto L48
            goto L53
        L48:
            r11.I()
            r3 = r16 & 2
            if (r3 == 0) goto L51
        L4f:
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L51:
            r3 = r0
            goto L62
        L53:
            r3 = r16 & 2
            if (r3 == 0) goto L51
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r11.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35617D
            goto L4f
        L62:
            r11.Z()
            r0 = 0
            r1 = 3
            r14 = r19
            O0.i r0 = S.C2062f1.v(r14, r0, r1)
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r0, r5)
            O0.e r5 = O0.c.a.f14343e
            r6 = 0
            m1.a0 r5 = S.C2076l.d(r5, r6)
            long r6 = r11.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r11.T()
            O0.i r0 = O0.h.c(r0, r11)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r9 = r11.f86139S
            if (r9 == 0) goto L9a
            r11.H(r8)
            goto L9d
        L9a:
            r11.r()
        L9d:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r8, r11)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r11)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r5, r11)
            O0.i$a r0 = O0.i.a.f14365a
            r5 = 1036831949(0x3dcccccd, float:0.1)
            O0.i r0 = S.C2062f1.e(r0, r5)
            r5 = 1045220557(0x3e4ccccd, float:0.2)
            O0.i r0 = S.C2062f1.c(r0, r5)
            r5 = 12
            float r5 = (float) r5
            a0.g r5 = p003a0.h.a(r5)
            H0.h r10 = com.apple.android.music.ui.modal.O.f50744b
            int r1 = r2 << 3
            r1 = r1 & 896(0x380, float:1.256E-42)
            r2 = 12582918(0xc00006, float:1.7632424E-38)
            r12 = r1 | r2
            r8 = 0
            r9 = 0
            r2 = r5
            r5 = 0
            r7 = 0
            r13 = 120(0x78, float:1.68E-43)
            r1 = r0
            p446w0.C6455m5.a(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13)
            r0 = 1
            r11.Y(r0)
            r8 = r3
        Led:
            z0.S0 r0 = r11.a0()
            if (r0 == 0) goto Lfe
            com.apple.android.music.ui.modal.i0 r5 = new com.apple.android.music.ui.modal.i0
            r6 = r15
            r7 = r16
            r10 = r14
            r5.<init>(r6, r7, r8, r10)
            r0.f85921d = r5
        Lfe:
            return
    }
}
