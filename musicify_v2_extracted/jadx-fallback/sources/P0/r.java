package P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.ViewStructure f15277a;

        public a(android.view.ViewStructure r1) {
                r0 = this;
                r0.f15277a = r1
                r1 = 4
                r0.<init>(r1)
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(java.lang.Integer r8, java.lang.Integer r9, java.lang.Integer r10, java.lang.Integer r11) {
                r7 = this;
                java.lang.Number r8 = (java.lang.Number) r8
                int r1 = r8.intValue()
                java.lang.Number r9 = (java.lang.Number) r9
                int r2 = r9.intValue()
                java.lang.Number r10 = (java.lang.Number) r10
                int r8 = r10.intValue()
                java.lang.Number r11 = (java.lang.Number) r11
                int r9 = r11.intValue()
                int r5 = r8 - r1
                int r6 = r9 - r2
                r4 = 0
                android.view.ViewStructure r0 = r7.f15277a
                r3 = 0
                r0.setDimens(r1, r2, r3, r4, r5, r6)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public static final void a(android.view.ViewStructure r39, p447w1.InterfaceC6563s r40, android.view.autofill.AutofillId r41, java.lang.String r42, p467x1.d r43) {
            r0 = r39
            w1.K<java.util.List<java.lang.String>> r1 = p447w1.D.f80066a
            w1.K<w1.a<oi.l<java.util.List<z1.Q>, java.lang.Boolean>>> r1 = p447w1.C6561p.f80153a
            w1.q r1 = r40.u()
            r7 = 2
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r10 = 8
            r13 = 1
            if (r1 == 0) goto L1be
            F.K<w1.K<?>, java.lang.Object> r1 = r1.f80178a
            if (r1 == 0) goto L1be
            java.lang.Object[] r14 = r1.f3548b
            java.lang.Object[] r15 = r1.f3549c
            long[] r1 = r1.f3547a
            r16 = 128(0x80, double:6.3E-322)
            int r2 = r1.length
            int r2 = r2 - r7
            if (r2 < 0) goto L197
            r27 = r13
            r3 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 255(0xff, double:1.26E-321)
        L3e:
            r4 = r1[r3]
            r32 = r7
            r31 = 7
            long r6 = ~r4
            long r6 = r6 << r31
            long r6 = r6 & r4
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L18c
            int r6 = r3 - r2
            int r6 = ~r6
            int r6 = r6 >>> 31
            int r6 = 8 - r6
            r7 = 0
        L55:
            if (r7 >= r6) goto L187
            long r33 = r4 & r29
            int r33 = (r33 > r16 ? 1 : (r33 == r16 ? 0 : -1))
            if (r33 >= 0) goto L17f
            int r33 = r3 << 3
            int r33 = r33 + r7
            r34 = r14[r33]
            r35 = r8
            r8 = r15[r33]
            r9 = r34
            w1.K r9 = (p447w1.K) r9
            w1.K<P0.m> r11 = p447w1.D.f80082r
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto L7e
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType"
            kotlin.jvm.internal.l.e(r8, r9)
            r18 = r8
            P0.m r18 = (P0.m) r18
            goto L181
        L7e:
            w1.K<java.util.List<java.lang.String>> r11 = p447w1.D.f80066a
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto L9a
            java.lang.String r9 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"
            kotlin.jvm.internal.l.e(r8, r9)
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r8 = p042bi.v.d0(r8)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L181
            r0.setContentDescription(r8)
            goto L181
        L9a:
            w1.K<P0.n> r11 = p447w1.D.f80081q
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto Lad
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType"
            kotlin.jvm.internal.l.e(r8, r9)
            r23 = r8
            P0.n r23 = (P0.n) r23
            goto L181
        Lad:
            w1.K<P0.p> r11 = p447w1.D.f80083s
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto Lc0
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidFillableData"
            kotlin.jvm.internal.l.e(r8, r9)
            r22 = r8
            P0.g r22 = (P0.g) r22
            goto L181
        Lc0:
            w1.K<z1.c> r11 = p447w1.D.f80055F
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto Ld3
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString"
            kotlin.jvm.internal.l.e(r8, r9)
            r21 = r8
            z1.c r21 = (p507z1.C7015c) r21
            goto L181
        Ld3:
            w1.K<java.lang.Boolean> r11 = p447w1.D.f80076k
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            java.lang.String r12 = "null cannot be cast to non-null type kotlin.Boolean"
            if (r11 == 0) goto Leb
            kotlin.jvm.internal.l.e(r8, r12)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r0.setFocused(r8)
            goto L181
        Leb:
            w1.K<java.lang.Integer> r11 = p447w1.D.f80064O
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto Lfe
            java.lang.String r9 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r8, r9)
            r28 = r8
            java.lang.Integer r28 = (java.lang.Integer) r28
            goto L181
        Lfe:
            w1.K<kotlin.Unit> r11 = p447w1.D.f80060K
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto L10a
            r26 = r13
            goto L181
        L10a:
            w1.K<java.lang.Boolean> r11 = p447w1.D.f80078n
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto L11c
            kotlin.jvm.internal.l.e(r8, r12)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r27 = r8.booleanValue()
            goto L181
        L11c:
            w1.K<w1.l> r11 = p447w1.D.f80088y
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto L12e
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.ui.semantics.Role"
            kotlin.jvm.internal.l.e(r8, r9)
            r25 = r8
            w1.l r25 = (p447w1.C6557l) r25
            goto L181
        L12e:
            w1.K<java.lang.Boolean> r11 = p447w1.D.f80058I
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto L13e
            kotlin.jvm.internal.l.e(r8, r12)
            r24 = r8
            java.lang.Boolean r24 = (java.lang.Boolean) r24
            goto L181
        L13e:
            w1.K<y1.a> r11 = p447w1.D.f80059J
            boolean r11 = kotlin.jvm.internal.l.c(r9, r11)
            if (r11 == 0) goto L150
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState"
            kotlin.jvm.internal.l.e(r8, r9)
            r20 = r8
            y1.a r20 = (p487y1.a) r20
            goto L181
        L150:
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r8 = p447w1.C6561p.f80154b
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 == 0) goto L15c
            r0.setClickable(r13)
            goto L181
        L15c:
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r8 = p447w1.C6561p.f80155c
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 == 0) goto L168
            r0.setLongClickable(r13)
            goto L181
        L168:
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r8 = p447w1.C6561p.w
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 == 0) goto L174
            r0.setFocusable(r13)
            goto L181
        L174:
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r8 = p447w1.C6561p.f80163k
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 == 0) goto L181
            r19 = r13
            goto L181
        L17f:
            r35 = r8
        L181:
            long r4 = r4 >> r10
            int r7 = r7 + r13
            r8 = r35
            goto L55
        L187:
            r35 = r8
            if (r6 != r10) goto L1b5
            goto L18e
        L18c:
            r35 = r8
        L18e:
            if (r3 == r2) goto L1b5
            int r3 = r3 + r13
            r7 = r32
            r8 = r35
            goto L3e
        L197:
            r32 = r7
            r35 = r8
            r29 = 255(0xff, double:1.26E-321)
            r31 = 7
            r27 = r13
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
        L1b5:
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r25
            goto L1da
        L1be:
            r32 = r7
            r35 = r8
            r16 = 128(0x80, double:6.3E-322)
            r29 = 255(0xff, double:1.26E-321)
            r31 = 7
            r27 = r13
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r18 = 0
            r19 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r28 = 0
        L1da:
            w1.q r5 = r40.u()
            if (r5 == 0) goto L22a
            boolean r6 = r5.f80180c
            if (r6 == 0) goto L22a
            boolean r6 = r5.f80181d
            if (r6 == 0) goto L1e9
            goto L22a
        L1e9:
            w1.q r5 = r5.f()
            F.H r6 = new F.H
            java.util.List r7 = r40.w()
            int r7 = r7.size()
            r6.<init>(r7)
            java.util.List r7 = r40.w()
            r6.i(r7)
        L201:
            boolean r7 = r6.e()
            if (r7 == 0) goto L22a
            int r7 = r6.f3527b
            int r7 = r7 - r13
            java.lang.Object r7 = r6.l(r7)
            w1.s r7 = (p447w1.InterfaceC6563s) r7
            w1.q r8 = r7.u()
            if (r8 == 0) goto L201
            boolean r9 = r8.f80180c
            if (r9 == 0) goto L21b
            goto L201
        L21b:
            r5.s(r8)
            boolean r8 = r8.f80181d
            if (r8 != 0) goto L201
            java.util.List r7 = r7.w()
            r6.i(r7)
            goto L201
        L22a:
            if (r5 == 0) goto L2c1
            F.K<w1.K<?>, java.lang.Object> r5 = r5.f80178a
            if (r5 == 0) goto L2c1
            java.lang.Object[] r6 = r5.f3548b
            java.lang.Object[] r7 = r5.f3549c
            long[] r5 = r5.f3547a
            int r8 = r5.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L2c1
            r9 = 0
            r11 = 0
        L23d:
            r14 = r5[r9]
            r12 = r10
            r20 = r11
            long r10 = ~r14
            long r10 = r10 << r31
            long r10 = r10 & r14
            long r10 = r10 & r35
            int r10 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            if (r10 == 0) goto L2ac
            int r10 = r9 - r8
            int r10 = ~r10
            int r10 = r10 >>> 31
            int r10 = 8 - r10
            r21 = r12
            r11 = r20
            r12 = 0
        L258:
            if (r12 >= r10) goto L2a1
            long r37 = r14 & r29
            int r20 = (r37 > r16 ? 1 : (r37 == r16 ? 0 : -1))
            if (r20 >= 0) goto L290
            int r20 = r9 << 3
            int r20 = r20 + r12
            r22 = r6[r20]
            r25 = r13
            r13 = r7[r20]
            r37 = r5
            r5 = r22
            w1.K r5 = (p447w1.K) r5
            r22 = r6
            w1.K<kotlin.Unit> r6 = p447w1.D.f80074i
            boolean r6 = kotlin.jvm.internal.l.c(r5, r6)
            if (r6 == 0) goto L27f
            r6 = 0
            r0.setEnabled(r6)
            goto L296
        L27f:
            w1.K<java.util.List<z1.c>> r6 = p447w1.D.f80051B
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L296
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>"
            kotlin.jvm.internal.l.e(r13, r5)
            r11 = r13
            java.util.List r11 = (java.util.List) r11
            goto L296
        L290:
            r37 = r5
            r22 = r6
            r25 = r13
        L296:
            long r14 = r14 >> r21
            int r12 = r12 + 1
            r6 = r22
            r13 = r25
            r5 = r37
            goto L258
        L2a1:
            r37 = r5
            r22 = r6
            r25 = r13
            r12 = r21
            if (r10 != r12) goto L2c4
            goto L2b4
        L2ac:
            r37 = r5
            r22 = r6
            r25 = r13
            r11 = r20
        L2b4:
            if (r9 == r8) goto L2c4
            int r9 = r9 + 1
            r10 = r12
            r6 = r22
            r13 = r25
            r5 = r37
            goto L23d
        L2c1:
            r25 = r13
            r11 = 0
        L2c4:
            int r5 = r40.c()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            o1.E r6 = r40.v()
            if (r6 != 0) goto L2d3
            r5 = 0
        L2d3:
            if (r5 == 0) goto L2dc
            int r5 = r5.intValue()
        L2d9:
            r6 = r41
            goto L2de
        L2dc:
            r5 = -1
            goto L2d9
        L2de:
            r0.setAutofillId(r6, r5)
            r6 = r42
            r7 = 0
            r0.setId(r5, r6, r7, r7)
            if (r18 == 0) goto L2f4
            r5 = r18
            P0.e r5 = (P0.e) r5
            int r5 = r5.f15263a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L303
        L2f4:
            if (r19 == 0) goto L2fb
            java.lang.Integer r5 = java.lang.Integer.valueOf(r25)
            goto L303
        L2fb:
            if (r1 == 0) goto L302
            java.lang.Integer r5 = java.lang.Integer.valueOf(r32)
            goto L303
        L302:
            r5 = r7
        L303:
            if (r5 == 0) goto L30c
            int r5 = r5.intValue()
            r0.setAutofillType(r5)
        L30c:
            if (r2 == 0) goto L317
            java.lang.String r2 = r2.f86347b
            android.view.autofill.AutofillValue r2 = android.view.autofill.AutofillValue.forText(r2)
            r0.setAutofillValue(r2)
        L317:
            if (r3 == 0) goto L31e
            android.view.autofill.AutofillValue r2 = r3.f15265a
            r0.setAutofillValue(r2)
        L31e:
            if (r23 == 0) goto L329
            java.lang.String[] r2 = P0.o.i(r23)
            if (r2 == 0) goto L329
            r0.setAutofillHints(r2)
        L329:
            r2 = r43
            x1.a r2 = r2.f82750a
            int r3 = r40.c()
            P0.r$a r5 = new P0.r$a
            r5.<init>(r0)
            r2.e(r3, r5)
            if (r24 == 0) goto L342
            boolean r2 = r24.booleanValue()
            r0.setSelected(r2)
        L342:
            r2 = 4
            if (r1 == 0) goto L355
            r3 = r25
            r0.setCheckable(r3)
            y1.a r3 = p487y1.a.On
            if (r1 != r3) goto L350
            r1 = 1
            goto L351
        L350:
            r1 = 0
        L351:
            r0.setChecked(r1)
            goto L36a
        L355:
            if (r24 == 0) goto L36a
            if (r4 != 0) goto L35b
        L359:
            r3 = 1
            goto L360
        L35b:
            int r1 = r4.f80145a
            if (r1 != r2) goto L359
            goto L36a
        L360:
            r0.setCheckable(r3)
            boolean r1 = r24.booleanValue()
            r0.setChecked(r1)
        L36a:
            P0.n$a r1 = P0.n.f15270a
            r1.getClass()
            P0.f r1 = P0.n.a.f15272b
            java.lang.String[] r1 = P0.o.i(r1)
            java.lang.Object r1 = p042bi.n.Q(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r23 == 0) goto L38c
            java.lang.String[] r3 = P0.o.i(r23)
            if (r3 == 0) goto L38c
            boolean r1 = p042bi.n.N(r3, r1)
            r3 = 1
            if (r1 != r3) goto L38c
            r3 = 1
            goto L38d
        L38c:
            r3 = 0
        L38d:
            if (r26 != 0) goto L394
            if (r3 == 0) goto L392
            goto L394
        L392:
            r3 = 0
            goto L395
        L394:
            r3 = 1
        L395:
            if (r3 != 0) goto L39c
            if (r27 == 0) goto L39a
            goto L39c
        L39a:
            r1 = 0
            goto L39d
        L39c:
            r1 = 1
        L39d:
            r0.setDataIsSensitive(r1)
            boolean r1 = r40.x()
            if (r1 == 0) goto L3a7
            goto L3a8
        L3a7:
            r2 = 0
        L3a8:
            r0.setVisibility(r2)
            if (r11 == 0) goto L3d8
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            java.lang.String r2 = ""
            r12 = 0
        L3b7:
            if (r12 >= r1) goto L3d0
            java.lang.Object r5 = r11.get(r12)
            z1.c r5 = (p507z1.C7015c) r5
            java.lang.StringBuilder r2 = G3.f.c(r2)
            java.lang.String r5 = r5.f86347b
            r6 = 10
            java.lang.String r2 = H.C1151a.f(r2, r5, r6)
            r25 = 1
            int r12 = r12 + 1
            goto L3b7
        L3d0:
            r0.setText(r2)
            java.lang.String r1 = "android.widget.TextView"
            r0.setClassName(r1)
        L3d8:
            java.util.List r1 = r40.w()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L3ef
            if (r4 == 0) goto L3ef
            int r1 = r4.f80145a
            java.lang.String r1 = p312p1.Y0.d(r1)
            if (r1 == 0) goto L3ef
            r0.setClassName(r1)
        L3ef:
            if (r19 == 0) goto L406
            java.lang.String r1 = "android.widget.EditText"
            r0.setClassName(r1)
            if (r28 == 0) goto L3ff
            int r1 = r28.intValue()
            r0.setMaxTextLength(r1)
        L3ff:
            if (r3 == 0) goto L406
            r1 = 129(0x81, float:1.81E-43)
            r0.setInputType(r1)
        L406:
            return
    }
}
