package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c2 {
    public static final void a(O0.i r20, java.lang.String r21, V0.C2558y r22, int r23, java.lang.String r24, java.lang.String r25, p308oi.a r26, p308oi.a r27, p506z0.InterfaceC6988n r28, int r29) {
            r7 = r26
            r8 = r27
            java.lang.String r0 = "onCardClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onSetListPlayed"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 582463666(0x22b7b0b2, float:4.9789333E-18)
            r1 = r28
            z0.q r13 = r1.i(r0)
            r0 = r29 | 6
            r1 = r21
            boolean r2 = r13.O(r1)
            if (r2 == 0) goto L24
            r2 = 32
            goto L26
        L24:
            r2 = 16
        L26:
            r0 = r0 | r2
            r2 = r22
            boolean r3 = r13.O(r2)
            if (r3 == 0) goto L32
            r3 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r3 = 128(0x80, float:1.8E-43)
        L34:
            r0 = r0 | r3
            r3 = r23
            boolean r4 = r13.e(r3)
            if (r4 == 0) goto L40
            r4 = 2048(0x800, float:2.87E-42)
            goto L42
        L40:
            r4 = 1024(0x400, float:1.435E-42)
        L42:
            r0 = r0 | r4
            r5 = r24
            boolean r4 = r13.O(r5)
            if (r4 == 0) goto L4e
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L50
        L4e:
            r4 = 8192(0x2000, float:1.148E-41)
        L50:
            r0 = r0 | r4
            r6 = r25
            boolean r4 = r13.O(r6)
            if (r4 == 0) goto L5c
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L5e
        L5c:
            r4 = 65536(0x10000, float:9.1835E-41)
        L5e:
            r0 = r0 | r4
            boolean r4 = r13.C(r7)
            r9 = 1048576(0x100000, float:1.469368E-39)
            if (r4 == 0) goto L69
            r4 = r9
            goto L6b
        L69:
            r4 = 524288(0x80000, float:7.34684E-40)
        L6b:
            r0 = r0 | r4
            boolean r4 = r13.C(r8)
            if (r4 == 0) goto L75
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto L77
        L75:
            r4 = 4194304(0x400000, float:5.877472E-39)
        L77:
            r0 = r0 | r4
            r4 = 4793491(0x492493, float:6.717112E-39)
            r4 = r4 & r0
            r10 = 4793490(0x492492, float:6.71711E-39)
            if (r4 != r10) goto L8f
            boolean r4 = r13.j()
            if (r4 != 0) goto L88
            goto L8f
        L88:
            r13.I()
            r1 = r20
            goto L121
        L8f:
            O0.i$a r14 = O0.i.a.f14365a
            r4 = -749135943(0xffffffffd35917b9, float:-9.324059E11)
            r13.P(r4)
            r4 = 3670016(0x380000, float:5.142788E-39)
            r0 = r0 & r4
            r4 = 0
            r10 = 1
            if (r0 != r9) goto La0
            r0 = r10
            goto La1
        La0:
            r0 = r4
        La1:
            java.lang.Object r9 = r13.A()
            if (r0 != 0) goto Lab
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r0) goto Lb4
        Lab:
            com.apple.mediaservices.amsuikit.pageview.controls.f r9 = new com.apple.mediaservices.amsuikit.pageview.controls.f
            r0 = 1
            r9.<init>(r0, r7)
            r13.t(r9)
        Lb4:
            r18 = r9
            oi.a r18 = (p308oi.a) r18
            r13.Y(r4)
            r16 = 0
            r17 = 0
            r15 = 0
            r19 = 15
            O0.i r0 = K.U.c(r14, r15, r16, r17, r18, r19)
            r17 = r14
            java.lang.String r4 = "concert_set_list_card"
            O0.i r16 = com.apple.android.music.utils.ExtensionsKt.b(r0, r4, r13)
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r13.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35685j
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r9 = r13.y(r4)
            bc.a r9 = (p036bc.a) r9
            long r11 = r9.f35641a0
            r15 = 14
            r14 = r10
            r9 = r11
            r11 = 0
            r18 = r14
            r14 = 0
            r7 = r18
            w0.N r10 = p446w0.O.a(r9, r11, r13, r14, r15)
            r9 = 2131166736(0x7f070610, float:1.7947726E38)
            float r9 = E1.M.f(r13, r9)
            java.lang.Object r4 = r13.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r11 = r4.f35629P
            K.M r12 = Bd.c.b(r11, r9)
            r9 = r0
            k8.b2 r0 = new k8.b2
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = -904442460(0xffffffffca174da4, float:-2478953.0)
            H0.h r0 = H0.i.c(r1, r7, r0, r13)
            r8 = r16
            r16 = 8
            r11 = 0
            r15 = 196608(0x30000, float:2.75506E-40)
            r14 = r13
            r13 = r0
            p446w0.T.a(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r13 = r14
            r1 = r17
        L121:
            z0.S0 r10 = r13.a0()
            if (r10 == 0) goto L13e
            k8.a2 r0 = new k8.a2
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L13e:
            return
    }
}
