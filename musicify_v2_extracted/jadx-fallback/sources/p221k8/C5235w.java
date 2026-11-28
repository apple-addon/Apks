package p221k8;

/* JADX INFO: renamed from: k8.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5235w {
    public static final void a(O0.i.a r26, java.lang.String r27, V0.C2558y r28, java.time.LocalDateTime r29, java.lang.String r30, p506z0.InterfaceC6988n r31, int r32) {
            r0 = r30
            r1 = 502249380(0x1defb7a4, float:6.3452653E-21)
            r2 = r31
            z0.q r14 = r2.i(r1)
            r1 = r32 | 6
            r2 = r27
            boolean r3 = r14.O(r2)
            if (r3 == 0) goto L18
            r3 = 32
            goto L1a
        L18:
            r3 = 16
        L1a:
            r1 = r1 | r3
            r9 = r28
            boolean r3 = r14.O(r9)
            if (r3 == 0) goto L26
            r3 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r3 = 128(0x80, float:1.8E-43)
        L28:
            r1 = r1 | r3
            r3 = r29
            boolean r4 = r14.C(r3)
            if (r4 == 0) goto L34
            r4 = 2048(0x800, float:2.87E-42)
            goto L36
        L34:
            r4 = 1024(0x400, float:1.435E-42)
        L36:
            r1 = r1 | r4
            boolean r4 = r14.O(r0)
            if (r4 == 0) goto L40
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L42
        L40:
            r4 = 8192(0x2000, float:1.148E-41)
        L42:
            r1 = r1 | r4
            r4 = r1 & 9363(0x2493, float:1.312E-41)
            r5 = 9362(0x2492, float:1.3119E-41)
            if (r4 != r5) goto L57
            boolean r4 = r14.j()
            if (r4 != 0) goto L50
            goto L57
        L50:
            r14.I()
            r1 = r26
            goto L1bc
        L57:
            O0.i$a r4 = O0.i.a.f14365a
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r4, r5)
            java.lang.String r6 = "concert_details_header"
            O0.i r5 = com.apple.android.music.utils.ExtensionsKt.b(r5, r6, r14)
            O0.e$a r6 = O0.c.a.f14351n
            S.e$l r7 = S.C2057e.f18733c
            r8 = 48
            S.z r6 = S.C2099x.a(r7, r6, r14, r8)
            long r7 = r14.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r14.T()
            O0.i r5 = O0.h.c(r5, r14)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r11 = r14.f86139S
            if (r11 == 0) goto L8f
            r14.H(r10)
            goto L92
        L8f:
            r14.r()
        L92:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r11, r14)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r6, r14)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r7)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r12, r14)
            O0.e r5 = O0.c.a.f14339a
            r13 = 0
            m1.a0 r5 = S.C2076l.d(r5, r13)
            r31 = r1
            long r0 = r14.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r14.T()
            O0.i r15 = O0.h.c(r4, r14)
            r14.G()
            boolean r13 = r14.f86139S
            if (r13 == 0) goto Ld1
            r14.H(r10)
            goto Ld4
        Ld1:
            r14.r()
        Ld4:
            p506z0.H1.c(r5, r11, r14)
            p506z0.H1.c(r1, r6, r14)
            J3.C1366x.f(r0, r14, r8, r14, r7)
            p506z0.H1.c(r15, r12, r14)
            S.q r0 = S.C2086q.f18836a
            float r1 = p221k8.C5238x.f62550a
            O0.i r15 = S.C2062f1.n(r4, r1)
            float r18 = p221k8.C5238x.f62551b
            r16 = 0
            r17 = 0
            r20 = 3
            r19 = r18
            O0.i r1 = S.O0.j(r15, r16, r17, r18, r19, r20)
            java.lang.String r5 = "concert_details_artwork"
            O0.i r1 = com.apple.android.music.utils.ExtensionsKt.b(r1, r5, r14)
            j7.a r5 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r8 = r5.a()
            a0.g r6 = p003a0.h.f28635a
            r5 = r31 & 112(0x70, float:1.57E-43)
            r7 = 199680(0x30c00, float:2.79811E-40)
            r5 = r5 | r7
            int r7 = r31 << 15
            r10 = 29360128(0x1c00000, float:7.052966E-38)
            r7 = r7 & r10
            r15 = r5 | r7
            r12 = 0
            r13 = 0
            r5 = r4
            r4 = 0
            r7 = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r10 = r7
            r7 = 1
            r11 = r10
            r10 = 0
            r16 = r11
            r11 = 0
            r17 = r16
            r16 = 0
            r18 = r17
            r17 = 3844(0xf04, float:5.387E-42)
            r3 = r2
            r2 = r1
            r1 = r18
            Sb.G1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            O0.e r2 = O0.c.a.f14347i
            O0.i r0 = r0.a(r1, r2)
            java.lang.String r2 = "concert_details_calendar_badge"
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.b(r0, r2, r14)
            Sb.V$a r4 = Sb.V.a(r14)
            int r0 = r31 >> 6
            r7 = r0 & 112(0x70, float:1.57E-43)
            r8 = 8
            r5 = 0
            r3 = r29
            r6 = r14
            Sb.U.a(r2, r3, r4, r5, r6, r7, r8)
            r0 = 1
            r14.Y(r0)
            r2 = -1087833490(0xffffffffbf28fa6e, float:-0.66007125)
            r14.P(r2)
            if (r30 == 0) goto L1b0
            float r7 = p221k8.C5238x.f62552c
            r8 = 0
            r9 = 0
            r6 = 0
            r10 = 13
            r5 = r1
            O0.i r1 = S.O0.j(r5, r6, r7, r8, r9, r10)
            r25 = r5
            java.lang.String r2 = "concert_details_artist_name"
            O0.i r1 = com.apple.android.music.utils.ExtensionsKt.b(r1, r2, r14)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r14.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35667z
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r14.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35699b
            z1.X r20 = r4.d(r14)
            K1.h r12 = new K1.h
            r4 = 3
            r12.<init>(r4)
            int r4 = r31 >> 12
            r22 = r4 & 14
            r18 = 0
            r19 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r21 = r14
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r23 = 0
            r24 = 130040(0x1fbf8, float:1.82225E-40)
            r0 = r30
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r14 = r21
        L1ae:
            r0 = 0
            goto L1b3
        L1b0:
            r25 = r1
            goto L1ae
        L1b3:
            r14.Y(r0)
            r0 = 1
            r14.Y(r0)
            r1 = r25
        L1bc:
            z0.S0 r7 = r14.a0()
            if (r7 == 0) goto L1d3
            k8.v r0 = new k8.v
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L1d3:
            return
    }
}
