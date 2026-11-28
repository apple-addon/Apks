package p357r7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends Zb.f {
    @Override // Zb.f, Zb.g
    public final void a(O0.i r35, int r36, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r37, W8.d r38, boolean r39, java.lang.String r40, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r41, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r42, boolean r43, p506z0.InterfaceC6988n r44, int r45) {
            r34 = this;
            r4 = r34
            r2 = r36
            r3 = r37
            r6 = r40
            r1 = r41
            r0 = r42
            r7 = r44
            java.lang.String r5 = "modifier"
            r8 = r35
            kotlin.jvm.internal.l.g(r8, r5)
            java.lang.String r5 = "entities"
            kotlin.jvm.internal.l.g(r3, r5)
            java.lang.String r5 = "gridType"
            r9 = r38
            kotlin.jvm.internal.l.g(r9, r5)
            java.lang.String r5 = "onClicked"
            kotlin.jvm.internal.l.g(r1, r5)
            java.lang.String r5 = "onLongClicked"
            kotlin.jvm.internal.l.g(r0, r5)
            r5 = -2045703789(0xffffffff86110993, float:-2.7278503E-35)
            r7.P(r5)
            java.lang.Object r5 = r3.get(r2)
            r15 = r5
            com.apple.android.music.mediaapi.models.MediaEntity r15 = (com.apple.android.music.mediaapi.models.MediaEntity) r15
            java.lang.String r5 = r15.getType()
            if (r5 != 0) goto L42
            r7.J()
            return
        L42:
            z0.E1 r9 = p312p1.C5675o0.l
            java.lang.Object r9 = r7.y(r9)
            d1.a r9 = (p069d1.a) r9
            com.apple.android.music.mediaapi.models.Type r16 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r10 = r16.getType()
            boolean r10 = r5.equals(r10)
            r11 = 37
            if (r10 != 0) goto L5c
            int r10 = r15.getContentType()
        L5c:
            Vb.I r22 = Vb.J.a(r7)
            java.lang.String r10 = r15.getArtworkBGColor()
            if (r10 == 0) goto L76
            int r10 = com.apple.android.music.utils.F.o(r10)
            long r12 = F3.m.c(r10)
            V0.y r10 = new V0.y
            r10.<init>(r12)
        L73:
            r17 = r10
            goto L78
        L76:
            r10 = 0
            goto L73
        L78:
            r10 = 1654335687(0x629b28c7, float:1.4310918E21)
            r7.P(r10)
            java.lang.Object r10 = r7.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r12) goto L8a
            Q.l r10 = H4.b.b(r7)
        L8a:
            Q.k r10 = (Q.k) r10
            r7.J()
            r13 = 1654330065(0x629b12d1, float:1.4303006E21)
            r7.P(r13)
            boolean r13 = r7.C(r9)
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r45 & r14
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r14 = r14 ^ r18
            r11 = 8388608(0x800000, float:1.1754944E-38)
            r30 = 1
            r31 = 0
            if (r14 <= r11) goto Laf
            boolean r14 = r7.O(r0)
            if (r14 != 0) goto Lb3
        Laf:
            r14 = r45 & r18
            if (r14 != r11) goto Lb6
        Lb3:
            r11 = r30
            goto Lb8
        Lb6:
            r11 = r31
        Lb8:
            r11 = r11 | r13
            r13 = r45 & 112(0x70, float:1.57E-43)
            r13 = r13 ^ 48
            r14 = 32
            if (r13 <= r14) goto Lc7
            boolean r18 = r7.e(r2)
            if (r18 != 0) goto Lcb
        Lc7:
            r8 = r45 & 48
            if (r8 != r14) goto Lce
        Lcb:
            r8 = r30
            goto Ld0
        Lce:
            r8 = r31
        Ld0:
            r8 = r8 | r11
            boolean r11 = r7.C(r3)
            r8 = r8 | r11
            java.lang.Object r11 = r7.A()
            if (r8 != 0) goto Lde
            if (r11 != r12) goto Le6
        Lde:
            r7.a r11 = new r7.a
            r11.<init>(r9, r0, r2, r3)
            r7.t(r11)
        Le6:
            oi.a r11 = (p308oi.a) r11
            r7.J()
            r0 = 1654326358(0x629b0456, float:1.4297789E21)
            r7.P(r0)
            r0 = 3670016(0x380000, float:5.142788E-39)
            r0 = r45 & r0
            r8 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 ^ r8
            r9 = 1048576(0x100000, float:1.469368E-39)
            if (r0 <= r9) goto L102
            boolean r0 = r7.O(r1)
            if (r0 != 0) goto L106
        L102:
            r0 = r45 & r8
            if (r0 != r9) goto L109
        L106:
            r0 = r30
            goto L10b
        L109:
            r0 = r31
        L10b:
            if (r13 <= r14) goto L113
            boolean r8 = r7.e(r2)
            if (r8 != 0) goto L117
        L113:
            r8 = r45 & 48
            if (r8 != r14) goto L11a
        L117:
            r8 = r30
            goto L11c
        L11a:
            r8 = r31
        L11c:
            r0 = r0 | r8
            boolean r8 = r7.C(r3)
            r0 = r0 | r8
            r8 = 1879048192(0x70000000, float:1.5845633E29)
            r8 = r45 & r8
            r32 = 805306368(0x30000000, float:4.656613E-10)
            r8 = r8 ^ r32
            r9 = 536870912(0x20000000, float:1.0842022E-19)
            if (r8 <= r9) goto L134
            boolean r18 = r7.O(r4)
            if (r18 != 0) goto L138
        L134:
            r14 = r45 & r32
            if (r14 != r9) goto L13b
        L138:
            r14 = r30
            goto L13d
        L13b:
            r14 = r31
        L13d:
            r0 = r0 | r14
            boolean r14 = r7.O(r5)
            r0 = r0 | r14
            java.lang.Object r14 = r7.A()
            if (r0 != 0) goto L14b
            if (r14 != r12) goto L154
        L14b:
            r7.b r0 = new r7.b
            r0.<init>(r1, r2, r3, r4, r5)
            r7.t(r0)
            r14 = r0
        L154:
            oi.a r14 = (p308oi.a) r14
            r7.J()
            r0 = r9
            r9 = r10
            r10 = 0
            r1 = r12
            r12 = r11
            r11 = 0
            r2 = r13
            r13 = r14
            r14 = 444(0x1bc, float:6.22E-43)
            r4 = r8
            r0 = 37
            r3 = 32
            r8 = r35
            O0.i r8 = K.U.d(r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r9 = r16.getType()
            boolean r5 = r5.equals(r9)
            if (r5 == 0) goto L1b6
            r0 = -255051182(0xfffffffff0cc3a52, float:-5.0564358E29)
            r7.P(r0)
            java.lang.String r9 = r15.getTitle()
            java.lang.String r10 = r15.getImageUrl()
            int r14 = com.apple.android.music.utils.C4170q0.c(r15)
            r5 = r15
            boolean r15 = r5.isFavorite()
            r19 = 0
            r21 = 0
            r0 = r8
            r8 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r18 = 0
            r11 = r17
            r17 = r22
            r22 = 6754(0x1a62, float:9.464E-42)
            r20 = r7
            r7 = r0
            Vb.C2564b.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r7 = r20
            r7.J()
            r0 = r1
            r1 = r2
            r33 = r4
            r4 = r34
            r2 = r36
            goto L28c
        L1b6:
            r5 = r15
            r11 = r17
            r17 = r22
            int r9 = r5.getContentType()
            if (r9 != r0) goto L1f1
            r0 = -254559522(0xfffffffff0d3bade, float:-5.2421797E29)
            r7.P(r0)
            java.lang.String r0 = r5.getTitle()
            if (r0 != 0) goto L1cf
            java.lang.String r0 = ""
        L1cf:
            r9 = r2
            java.lang.String r2 = r5.getImageUrl()
            r10 = r5
            r5 = 0
            r11 = r3
            r3 = 0
            r12 = r4
            r4 = r7
            r7 = r1
            r1 = r0
            r0 = r8
            r8 = r11
            Vb.u0.a(r0, r1, r2, r3, r4, r5)
            r4.J()
            r2 = r36
            r0 = r7
            r3 = r8
            r1 = r9
            r5 = r10
            r33 = r12
            r7 = r4
            r4 = r34
            goto L28c
        L1f1:
            r9 = r2
            r12 = r4
            r10 = r5
            r4 = r7
            r0 = r8
            r7 = r1
            r8 = r3
            r1 = -254288551(0xfffffffff0d7dd59, float:-5.3445496E29)
            r4.P(r1)
            r1 = 1654365661(0x629b9ddd, float:1.4353103E21)
            r4.P(r1)
            z0.E1 r1 = Rb.n.f17019o
            java.lang.Object r1 = r4.y(r1)
            Rb.A r1 = (Rb.A) r1
            java.lang.String r1 = r1.f16963a
            java.lang.String r2 = "other-versions"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L239
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r10.getAttributes()
            if (r1 == 0) goto L227
            java.lang.Integer r1 = r1.getTrackCount()
            if (r1 == 0) goto L227
            int r1 = r1.intValue()
            goto L229
        L227:
            r1 = r31
        L229:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886128(0x7f120030, float:1.9406826E38)
            java.lang.String r1 = O1.q.q(r3, r1, r2, r4)
            goto L23d
        L239:
            java.lang.String r1 = r10.getSubtitle()
        L23d:
            r4.J()
            r5 = r10
            java.lang.String r10 = r5.getTitle()
            java.lang.String r13 = r5.getImageUrl()
            float r16 = r5.getImageAspectRatio()
            int r20 = com.apple.android.music.utils.C4170q0.c(r5)
            boolean r18 = r5.isExplicit()
            boolean r19 = r5.isFavorite()
            r25 = 0
            r27 = 0
            r3 = r8
            r8 = 0
            r2 = r9
            r9 = 0
            r14 = r12
            r12 = 0
            r15 = r14
            r14 = 0
            r22 = r17
            r17 = 0
            r21 = 0
            r23 = 2
            r24 = 0
            r28 = 1572864(0x180000, float:2.204052E-39)
            r29 = 410790(0x644a6, float:5.7564E-40)
            r26 = r7
            r7 = r0
            r0 = r26
            r26 = r4
            r33 = r15
            r4 = r34
            r15 = r11
            r11 = r1
            r1 = r2
            r2 = r36
            Vb.x0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r7 = r26
            r7.J()
        L28c:
            z0.E1 r8 = Rb.n.f17014i
            java.lang.Object r8 = r7.y(r8)
            N8.q r8 = (N8.q) r8
            N8.d r8 = r8.getMetricImpressionLogger()
            java.lang.String r9 = r5.getId()
            if (r9 == 0) goto L395
            if (r6 == 0) goto L2a7
            java.lang.String r10 = "#"
            java.lang.String r10 = J3.C1334e.a(r9, r10, r6)
            goto L2a8
        L2a7:
            r10 = r9
        L2a8:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r11, r6)
            r11 = 1654417118(0x629c66de, float:1.4425522E21)
            r7.P(r11)
            if (r1 <= r3) goto L2bf
            boolean r11 = r7.e(r2)
            if (r11 != 0) goto L2c3
        L2bf:
            r11 = r45 & 48
            if (r11 != r3) goto L2c6
        L2c3:
            r11 = r30
            goto L2c8
        L2c6:
            r11 = r31
        L2c8:
            java.lang.Object r13 = r7.A()
            if (r11 != 0) goto L2d0
            if (r13 != r0) goto L2d8
        L2d0:
            r7.c r13 = new r7.c
            r13.<init>(r2)
            r7.t(r13)
        L2d8:
            oi.a r13 = (p308oi.a) r13
            r7.J()
            r11 = 1654420308(0x629c7354, float:1.4430012E21)
            r7.P(r11)
            boolean r11 = r7.C(r5)
            boolean r14 = r7.O(r9)
            r11 = r11 | r14
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r45 & r14
            r15 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 ^ r15
            r35 = r15
            r15 = 131072(0x20000, float:1.83671E-40)
            if (r14 <= r15) goto L2ff
            boolean r14 = r7.O(r6)
            if (r14 != 0) goto L303
        L2ff:
            r14 = r45 & r35
            if (r14 != r15) goto L306
        L303:
            r14 = r30
            goto L308
        L306:
            r14 = r31
        L308:
            r11 = r11 | r14
            if (r1 <= r3) goto L311
            boolean r1 = r7.e(r2)
            if (r1 != 0) goto L315
        L311:
            r1 = r45 & 48
            if (r1 != r3) goto L318
        L315:
            r1 = r30
            goto L31a
        L318:
            r1 = r31
        L31a:
            r1 = r1 | r11
            boolean r3 = r7.C(r8)
            r1 = r1 | r3
            r14 = r33
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            if (r14 <= r3) goto L32c
            boolean r11 = r7.O(r4)
            if (r11 != 0) goto L333
        L32c:
            r11 = r45 & r32
            if (r11 != r3) goto L331
            goto L333
        L331:
            r30 = r31
        L333:
            r1 = r1 | r30
            java.lang.Object r3 = r7.A()
            if (r1 != 0) goto L33d
            if (r3 != r0) goto L33f
        L33d:
            r1 = r0
            goto L343
        L33f:
            r5 = r8
            r2 = r9
            r8 = r0
            goto L354
        L343:
            r7.d r0 = new r7.d
            r3 = r8
            r8 = r1
            r1 = r5
            r5 = r3
            r3 = r6
            r6 = r4
            r4 = r2
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.t(r0)
            r3 = r0
        L354:
            oi.a r3 = (p308oi.a) r3
            r7.J()
            r0 = 1654454186(0x629cf7aa, float:1.4477691E21)
            r7.P(r0)
            boolean r0 = r7.C(r5)
            boolean r1 = r7.O(r10)
            r0 = r0 | r1
            java.lang.Object r1 = r7.A()
            if (r0 != 0) goto L370
            if (r1 != r8) goto L379
        L370:
            K.x r1 = new K.x
            r0 = 4
            r1.<init>(r5, r0, r10)
            r7.t(r1)
        L379:
            oi.a r1 = (p308oi.a) r1
            r7.J()
            r0 = 0
            r4 = 0
            r41 = r0
            r39 = r1
            r35 = r2
            r38 = r3
            r42 = r4
            r34 = r5
            r40 = r7
            r36 = r12
            r37 = r13
            G.b.b(r34, r35, r36, r37, r38, r39, r40, r41, r42)
        L395:
            r44.J()
            return
    }
}
