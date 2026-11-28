package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X {
    public static final void a(com.apple.android.music.concerts.l r20, p506z0.InterfaceC7000t0 r21, p308oi.l r22, p308oi.s r23, p308oi.l r24, p308oi.l r25, p308oi.l r26, p308oi.p r27, p308oi.q r28, p308oi.q r29, java.util.List r30, p308oi.a r31, p506z0.InterfaceC6988n r32, int r33) {
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r12 = r31
            java.lang.String r0 = "uiState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "showTicketSheetState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onLinkClicked"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onAddToCalendarClicked"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onVenueLocationClicked"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onSetListCardClicked"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "onPlayableContentPlayed"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onHeaderClicked"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "onClickOptionOverflow"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = 1298846143(0x4d6ad1bf, float:2.462259E8)
            r11 = r32
            z0.q r0 = r11.i(r0)
            boolean r11 = r0.O(r1)
            if (r11 == 0) goto L5e
            r11 = 4
            goto L5f
        L5e:
            r11 = 2
        L5f:
            r11 = r33 | r11
            boolean r15 = r0.O(r2)
            r16 = 16
            if (r15 == 0) goto L6c
            r15 = 32
            goto L6e
        L6c:
            r15 = r16
        L6e:
            r11 = r11 | r15
            boolean r15 = r0.C(r3)
            if (r15 == 0) goto L78
            r15 = 256(0x100, float:3.59E-43)
            goto L7a
        L78:
            r15 = 128(0x80, float:1.8E-43)
        L7a:
            r11 = r11 | r15
            boolean r15 = r0.C(r4)
            if (r15 == 0) goto L84
            r15 = 2048(0x800, float:2.87E-42)
            goto L86
        L84:
            r15 = 1024(0x400, float:1.435E-42)
        L86:
            r11 = r11 | r15
            boolean r15 = r0.C(r5)
            if (r15 == 0) goto L90
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L92
        L90:
            r15 = 8192(0x2000, float:1.148E-41)
        L92:
            r11 = r11 | r15
            boolean r15 = r0.C(r6)
            if (r15 == 0) goto L9c
            r15 = 131072(0x20000, float:1.83671E-40)
            goto L9e
        L9c:
            r15 = 65536(0x10000, float:9.1835E-41)
        L9e:
            r11 = r11 | r15
            boolean r15 = r0.C(r7)
            if (r15 == 0) goto La8
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Laa
        La8:
            r15 = 524288(0x80000, float:7.34684E-40)
        Laa:
            r11 = r11 | r15
            boolean r15 = r0.C(r8)
            if (r15 == 0) goto Lb4
            r15 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb6
        Lb4:
            r15 = 4194304(0x400000, float:5.877472E-39)
        Lb6:
            r11 = r11 | r15
            boolean r15 = r0.C(r9)
            if (r15 == 0) goto Lc0
            r15 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc2
        Lc0:
            r15 = 33554432(0x2000000, float:9.403955E-38)
        Lc2:
            r11 = r11 | r15
            boolean r15 = r0.C(r10)
            if (r15 == 0) goto Lcc
            r15 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lce
        Lcc:
            r15 = 268435456(0x10000000, float:2.524355E-29)
        Lce:
            r11 = r11 | r15
            r15 = r30
            boolean r17 = r0.C(r15)
            if (r17 == 0) goto Lda
            r17 = 4
            goto Ldc
        Lda:
            r17 = 2
        Ldc:
            boolean r18 = r0.C(r12)
            if (r18 == 0) goto Le4
            r16 = 32
        Le4:
            r16 = r17 | r16
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r14 = r11 & r17
            r13 = 306783378(0x12492492, float:6.3469493E-28)
            if (r14 != r13) goto L103
            r13 = r16 & 19
            r14 = 18
            if (r13 != r14) goto L103
            boolean r13 = r0.j()
            if (r13 != 0) goto Lfd
            goto L103
        Lfd:
            r0.I()
        L100:
            r11 = r0
            goto L1de
        L103:
            z0.E1 r13 = Rb.n.f17014i
            java.lang.Object r13 = r0.y(r13)
            N8.q r13 = (N8.q) r13
            N8.d r10 = r13.getMetricImpressionLogger()
            java.lang.Object r14 = r2.getValue()
            r3 = 1644804965(0x6209bb65, float:6.351768E20)
            r0.P(r3)
            r3 = r11 & 112(0x70, float:1.57E-43)
            r11 = 32
            if (r3 != r11) goto L121
            r3 = 1
            goto L122
        L121:
            r3 = 0
        L122:
            boolean r11 = r0.C(r13)
            r3 = r3 | r11
            java.lang.Object r11 = r0.A()
            r17 = r3
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r17 != 0) goto L133
            if (r11 != r3) goto L13c
        L133:
            V.F r11 = new V.F
            r4 = 3
            r11.<init>(r2, r4, r13)
            r0.t(r11)
        L13c:
            oi.l r11 = (p308oi.l) r11
            r4 = 0
            r0.Y(r4)
            p506z0.V.c(r14, r11, r0)
            r4 = 1644817353(0x6209ebc9, float:6.360485E20)
            r0.P(r4)
            java.lang.Object r4 = r0.A()
            r11 = 0
            if (r4 != r3) goto L164
            java.lang.Class<k8.V> r3 = p221k8.V.class
            java.lang.reflect.Method r3 = r3.getEnclosingMethod()
            if (r3 == 0) goto L160
            java.lang.String r3 = r3.getName()
            r4 = r3
            goto L161
        L160:
            r4 = r11
        L161:
            r0.t(r4)
        L164:
            java.lang.String r4 = (java.lang.String) r4
            r4 = 0
            r0.Y(r4)
            boolean r3 = r1 instanceof com.apple.android.music.concerts.l.b
            if (r3 == 0) goto L184
            r3 = -550136679(0xffffffffdf359499, float:-1.3084251E19)
            r0.P(r3)
            O0.i$a r3 = O0.i.a.f14365a
            java.lang.String r10 = "concert_details_loading_state"
            O0.i r3 = com.apple.android.music.utils.ExtensionsKt.b(r3, r10, r0)
            Sb.E1.a(r3, r0, r4, r4)
            r0.Y(r4)
            goto L100
        L184:
            boolean r3 = r1 instanceof com.apple.android.music.concerts.l.a
            if (r3 == 0) goto L19c
            r3 = -549936233(0xffffffffdf38a397, float:-1.3304644E19)
            r0.P(r3)
            r3 = r1
            com.apple.android.music.concerts.l$a r3 = (com.apple.android.music.concerts.l.a) r3
            java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f42878a
            r10 = 2
            Sb.C2189f1.d(r3, r11, r0, r4, r10)
            r0.Y(r4)
            goto L100
        L19c:
            boolean r3 = r1 instanceof com.apple.android.music.concerts.l.c
            if (r3 == 0) goto L206
            r3 = -549320015(0xffffffffdf420ab1, float:-1.3982183E19)
            r0.P(r3)
            r3 = 3
            U.L r3 = U.O.a(r4, r0, r3)
            Ba.j0 r11 = Ba.j0.f1143a
            r14 = 432(0x1b0, float:6.05E-43)
            r11.g(r3, r0, r14)
            r11 = r0
            k8.U r0 = new k8.U
            r4 = r3
            r3 = r2
            r2 = r4
            r19 = r11
            r4 = r13
            r14 = r15
            r13 = r29
            r11 = r8
            r15 = r12
            r8 = r5
            r12 = r9
            r5 = r22
            r9 = r6
            r6 = r7
            r7 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = 965280145(0x39890191, float:2.6131843E-4)
            r11 = r19
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r11)
            r1 = 54
            r4 = 0
            p036bc.e.b(r2, r0, r11, r1, r4)
            r11.Y(r4)
        L1de:
            z0.S0 r14 = r11.a0()
            if (r14 == 0) goto L205
            k8.D r0 = new k8.D
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L205:
            return
        L206:
            r11 = r0
            r0 = 1644835343(0x620a320f, float:6.3731445E20)
            ai.n r0 = J3.A.a(r0, r11, r4)
            throw r0
    }
}
