package p221k8;

/* JADX INFO: renamed from: k8.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5221r0 {
    public static final void a(O0.i r35, p308oi.a<kotlin.Unit> r36, p506z0.InterfaceC6988n r37, int r38, int r39) {
            r0 = r35
            r2 = r39
            r3 = 2
            r4 = -109075641(0xfffffffff97fa347, float:-8.295921E34)
            r5 = r37
            z0.q r13 = r5.i(r4)
            r4 = r38 & 6
            if (r4 != 0) goto L1e
            boolean r4 = r13.O(r0)
            if (r4 == 0) goto L1a
            r4 = 4
            goto L1b
        L1a:
            r4 = r3
        L1b:
            r4 = r38 | r4
            goto L20
        L1e:
            r4 = r38
        L20:
            r5 = r2 & 2
            r14 = 32
            if (r5 == 0) goto L2b
            r4 = r4 | 48
        L28:
            r6 = r36
            goto L3c
        L2b:
            r6 = r38 & 48
            if (r6 != 0) goto L28
            r6 = r36
            boolean r7 = r13.C(r6)
            if (r7 == 0) goto L39
            r7 = r14
            goto L3b
        L39:
            r7 = 16
        L3b:
            r4 = r4 | r7
        L3c:
            r7 = r4 & 19
            r8 = 18
            if (r7 != r8) goto L50
            boolean r7 = r13.j()
            if (r7 != 0) goto L49
            goto L50
        L49:
            r13.I()
            r4 = r6
            r10 = r13
            goto L248
        L50:
            if (r5 == 0) goto L55
            r5 = 0
            r15 = r5
            goto L56
        L55:
            r15 = r6
        L56:
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r0, r5)
            float r6 = p221k8.C5224s0.f62516c
            r7 = 0
            O0.i r3 = S.O0.h(r5, r6, r7, r3)
            K.p1 r5 = K.i1.b(r13)
            r6 = 1
            O0.i r3 = K.i1.c(r3, r5, r6, r6)
            java.lang.String r5 = "concert_hub_empty_state"
            O0.i r3 = com.apple.android.music.utils.ExtensionsKt.b(r3, r5, r13)
            O0.e$a r5 = O0.c.a.f14351n
            S.e$c r7 = S.C2057e.f18735e
            r8 = 54
            S.z r5 = S.C2099x.a(r7, r5, r13, r8)
            long r9 = r13.f86140T
            int r7 = java.lang.Long.hashCode(r9)
            z0.J0 r9 = r13.T()
            O0.i r3 = O0.h.c(r3, r13)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r11 = r13.f86139S
            if (r11 == 0) goto L9c
            r13.H(r10)
            goto L9f
        L9c:
            r13.r()
        L9f:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r10, r13)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r5, r13)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r5, r7)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r5, r13)
            O0.i$a r3 = O0.i.a.f14365a
            java.lang.String r5 = "concert_hub_empty_state_icon"
            O0.i r7 = com.apple.android.music.utils.ExtensionsKt.b(r3, r5, r13)
            r5 = 2131231993(0x7f0804f9, float:1.8080083E38)
            b1.d r5 = p411u1.f.b(r5, r13, r8)
            z0.E1 r8 = Rb.n.f17009d
            java.lang.Object r9 = r13.y(r8)
            bc.a r9 = (p036bc.a) r9
            long r9 = r9.f35614A
            r12 = 0
            r11 = r6
            r6 = 0
            r16 = r11
            r11 = 48
            r34 = r13
            r13 = r8
            r8 = r9
            r10 = r34
            p446w0.R1.c(r5, r6, r7, r8, r10, r11, r12)
            float r18 = p221k8.C5224s0.f62514a
            r19 = 0
            r20 = 0
            r17 = 0
            r21 = 13
            r16 = r3
            O0.i r3 = S.O0.j(r16, r17, r18, r19, r20, r21)
            java.lang.String r5 = "concert_hub_empty_state_title"
            O0.i r6 = com.apple.android.music.utils.ExtensionsKt.b(r3, r5, r10)
            r3 = 2132019081(0x7f140789, float:1.9676487E38)
            java.lang.String r5 = O1.q.s(r10, r3)
            java.lang.Object r3 = r10.y(r13)
            bc.a r3 = (p036bc.a) r3
            long r7 = r3.f35667z
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r9 = r10.y(r3)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35706i
            z1.X r25 = r9.d(r10)
            r24 = 0
            r27 = 0
            r26 = r10
            r9 = 0
            r11 = 0
            r12 = 0
            r17 = r13
            r13 = 0
            r18 = r14
            r19 = r15
            r14 = 0
            r20 = r16
            r16 = 0
            r21 = r17
            r17 = 0
            r22 = r18
            r23 = r19
            r18 = 0
            r28 = r20
            r20 = 0
            r29 = r21
            r21 = 0
            r30 = r22
            r22 = 0
            r31 = r23
            r23 = 0
            r32 = r28
            r28 = 0
            r33 = r29
            r29 = 131064(0x1fff8, float:1.8366E-40)
            r37 = r4
            r4 = r31
            r0 = r32
            r1 = r33
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r10 = r26
            r5 = 0
            if (r4 != 0) goto L16d
            r6 = -496139050(0xffffffffe26d84d6, float:-1.09536255E21)
            r7 = 2132018338(0x7f1404a2, float:1.967498E38)
            java.lang.String r6 = I.W.c(r10, r6, r7, r10, r5)
            goto L177
        L16d:
            r6 = -496043849(0xffffffffe26ef8b7, float:-1.1020617E21)
            r7 = 2132018337(0x7f1404a1, float:1.9674978E38)
            java.lang.String r6 = I.W.c(r10, r6, r7, r10, r5)
        L177:
            java.lang.String r7 = "concert_hub_empty_state_description"
            O0.i r7 = com.apple.android.music.utils.ExtensionsKt.b(r0, r7, r10)
            java.lang.Object r8 = r10.y(r1)
            bc.a r8 = (p036bc.a) r8
            long r8 = r8.f35614A
            java.lang.Object r3 = r10.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35716t
            z1.X r25 = r3.d(r10)
            K1.h r3 = new K1.h
            r11 = 3
            r3.<init>(r11)
            r24 = 0
            r27 = 0
            r11 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r26 = r10
            r9 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r14 = r13
            r13 = 0
            r16 = r14
            r14 = 0
            r17 = r16
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r28 = 0
            r29 = 130040(0x1fbf8, float:1.82225E-40)
            r34 = r17
            r17 = r3
            r3 = r34
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r10 = r26
            r5 = 1646581307(0x6224d63b, float:7.6017574E20)
            r10.P(r5)
            if (r4 == 0) goto L241
            float r18 = p221k8.C5224s0.f62515b
            r19 = 0
            r20 = 0
            r17 = 0
            r21 = 13
            r16 = r0
            O0.i r0 = S.O0.j(r16, r17, r18, r19, r20, r21)
            java.lang.String r5 = "concert_hub_remove_filters_button"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r0, r5, r10)
            S.T0 r5 = p446w0.C.f78010a
            java.lang.Object r1 = r10.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r5 = r1.f35665x
            r26 = r10
            r9 = 0
            r11 = 0
            r7 = 0
            r14 = 14
            r13 = r26
            w0.B r9 = p446w0.C.a(r5, r7, r9, r11, r13, r14)
            r10 = r13
            r1 = 1646589842(0x6224f792, float:7.6077634E20)
            r10.P(r1)
            r1 = r37 & 112(0x70, float:1.57E-43)
            r5 = 32
            if (r1 != r5) goto L212
            r6 = 1
            goto L213
        L212:
            r6 = r3
        L213:
            java.lang.Object r1 = r10.A()
            if (r6 != 0) goto L21d
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r5) goto L226
        L21d:
            N5.Y r1 = new N5.Y
            r5 = 7
            r1.<init>(r4, r5)
            r10.t(r1)
        L226:
            r5 = r1
            oi.a r5 = (p308oi.a) r5
            r10.Y(r3)
            H0.h r14 = p221k8.C5203l.f62417a
            r12 = 0
            r13 = 0
            r7 = 0
            r8 = 0
            r26 = r10
            r10 = 0
            r11 = 0
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r17 = 492(0x1ec, float:6.9E-43)
            r6 = r0
            r15 = r26
            p446w0.L.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r10 = r15
        L241:
            r10.Y(r3)
            r11 = 1
            r10.Y(r11)
        L248:
            z0.S0 r0 = r10.a0()
            if (r0 == 0) goto L259
            k8.q0 r1 = new k8.q0
            r3 = r35
            r5 = r38
            r1.<init>(r3, r4, r5, r2)
            r0.f85921d = r1
        L259:
            return
    }
}
