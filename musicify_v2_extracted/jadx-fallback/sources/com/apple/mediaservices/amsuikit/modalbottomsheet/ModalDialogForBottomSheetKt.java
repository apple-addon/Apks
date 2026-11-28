package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\u000b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\t*\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"LI/b0;", "", "sheetState", "Lkotlin/Function0;", "", "contents", "ModalDialogForBottomSheet", "(LI/b0;Loi/p;Lz0/n;I)V", "onBackPressed", "LO0/i;", "modifier", "BottomSheet", "(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V", "Landroid/view/Window;", "getDialogWindow", "(Lz0/n;I)Landroid/view/Window;", "amsModalBottomSheetModifier", "(LO0/i;Lz0/n;I)LO0/i;", "LO1/f;", "sheetVerticalPadding", "(Lz0/n;I)F", "LS/t1;", "sheetImeOverlapInsets", "(Lz0/n;I)LS/t1;", "Lz0/O0;", "LocalHasScrim", "Lz0/O0;", "", "animatedAlpha", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModalDialogForBottomSheetKt {
    private static final p506z0.O0<java.lang.Boolean> LocalHasScrim = null;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$BottomSheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass3 implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> $contents;
        final /* synthetic */ O0.i $modifier;
        final /* synthetic */ p308oi.a<kotlin.Unit> $onBackPressed;

        public AnonymousClass3(p308oi.a<kotlin.Unit> r1, O0.i r2, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r3) {
                r0 = this;
                r0.$onBackPressed = r1
                r0.$modifier = r2
                r0.$contents = r3
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p308oi.a r0) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(p308oi.a r0) {
                r0.invoke()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(H.U r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                H.U r1 = (H.U) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r0.invoke(r1, r2, r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(H.U r6, p506z0.InterfaceC6988n r7, int r8) {
                r5 = this;
                java.lang.String r8 = "$this$AnimatedVisibility"
                kotlin.jvm.internal.l.g(r6, r8)
                r6 = 5004770(0x4c5de2, float:7.013177E-39)
                r7.P(r6)
                oi.a<kotlin.Unit> r6 = r5.$onBackPressed
                boolean r6 = r7.O(r6)
                oi.a<kotlin.Unit> r8 = r5.$onBackPressed
                java.lang.Object r0 = r7.A()
                if (r6 != 0) goto L1d
                z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r6) goto L25
            L1d:
                com.apple.mediaservices.amsuikit.modalbottomsheet.f r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.f
                r0.<init>(r8)
                r7.t(r0)
            L25:
                oi.a r0 = (p308oi.a) r0
                r7.J()
                r6 = 0
                r8 = 1
                p110f.d.a(r6, r0, r7, r6, r8)
                O0.i$a r8 = O0.i.a.f14365a
                r0 = 6
                O0.i r8 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.access$amsModalBottomSheetModifier(r8, r7, r0)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme r2 = r1.getModalBottomSheetTheme(r7, r0)
                V0.f0 r2 = r2.getDialogShape()
                O0.i r8 = Kf.f.f(r8, r2)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r1.getColorScheme(r7, r0)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r0 = r0.getAppleColorScheme()
                long r0 = r0.m504getSystemBackgroundSecondary0d7_KjU()
                V0.a0$a r2 = V0.a0.f23213a
                O0.i r8 = K.C1565w.b(r8, r0, r2)
                O0.i r0 = r5.$modifier
                O0.i r8 = r8.d1(r0)
                oi.p<z0.n, java.lang.Integer, kotlin.Unit> r5 = r5.$contents
                O0.e r0 = O0.c.a.f14339a
                m1.a0 r0 = S.C2076l.d(r0, r6)
                long r1 = r7.m()
                int r1 = java.lang.Long.hashCode(r1)
                z0.J0 r2 = r7.q()
                O0.i r8 = O0.h.c(r8, r7)
                o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
                r3.getClass()
                o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r4 = r7.k()
                if (r4 == 0) goto Lb9
                r7.G()
                boolean r4 = r7.g()
                if (r4 == 0) goto L8e
                r7.H(r3)
                goto L91
            L8e:
                r7.r()
            L91:
                o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r3, r7)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r0, r7)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r7, r0, r1)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r7, r0)
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r8, r0, r7)
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                r5.invoke(r7, r6)
                r7.u()
                return
            Lb9:
                Nj.K.g()
                r5 = 0
                throw r5
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> $contents;
        final /* synthetic */ I.C1230b0<java.lang.Boolean> $sheetState;

        public AnonymousClass2(I.C1230b0<java.lang.Boolean> r1, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
                r0 = this;
                r0.$sheetState = r1
                r0.$contents = r2
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(android.view.Window r0) {
                kotlin.Unit r0 = invoke$lambda$2$lambda$1(r0)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$2$lambda$1(android.view.Window r1) {
                if (r1 == 0) goto L12
                r0 = 0
                r1.setWindowAnimations(r0)
                p468x2.T.a(r1, r0)
                r0 = 0
                r1.setDimAmount(r0)
                r0 = 512(0x200, float:7.17E-43)
                r1.addFlags(r0)
            L12:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        private static final float invoke$lambda$4$lambda$3(p506z0.D1<java.lang.Float> r0) {
                java.lang.Object r0 = r0.getValue()
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r0.invoke(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(p506z0.InterfaceC6988n r10, int r11) {
                r9 = this;
                r11 = r11 & 3
                r0 = 2
                if (r11 != r0) goto L10
                boolean r11 = r10.j()
                if (r11 != 0) goto Lc
                goto L10
            Lc:
                r10.I()
                return
            L10:
                r11 = 0
                android.view.Window r0 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.access$getDialogWindow(r10, r11)
                r1 = 5004770(0x4c5de2, float:7.013177E-39)
                r10.P(r1)
                boolean r1 = r10.C(r0)
                java.lang.Object r2 = r10.A()
                if (r1 != 0) goto L29
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r1) goto L31
            L29:
                com.apple.mediaservices.amsuikit.modalbottomsheet.g r2 = new com.apple.mediaservices.amsuikit.modalbottomsheet.g
                r2.<init>(r0)
                r10.t(r2)
            L31:
                oi.a r2 = (p308oi.a) r2
                r10.J()
                z0.S r0 = p506z0.V.f85954a
                r10.D(r2)
                r0 = 1416729761(0x547194a1, float:4.1503228E12)
                r10.P(r0)
                I.b0<java.lang.Boolean> r0 = r9.$sheetState
                z0.O0 r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.access$getLocalHasScrim$p()
                java.lang.Object r1 = r10.y(r1)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                r2 = 1
                if (r1 == 0) goto L58
                long r0 = V0.C2558y.f23310h
                r6 = r10
                goto L94
            L58:
                z0.C0 r0 = r0.f6713c
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                r1 = 1416739104(0x5471b920, float:4.152772E12)
                r10.P(r1)
                if (r0 != r2) goto L79
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r1 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme r0 = r0.getModalBottomSheetTheme(r10, r1)
                float r0 = r0.getBackgroundDimAmount()
            L77:
                r3 = r0
                goto L7d
            L79:
                if (r0 != 0) goto L132
                r0 = 0
                goto L77
            L7d:
                r10.J()
                r4 = 0
                r5 = 0
                r7 = 0
                r8 = 30
                r6 = r10
                z0.D1 r10 = I.C1239g.b(r3, r4, r5, r6, r7, r8)
                long r0 = V0.C2558y.f23304b
                float r10 = invoke$lambda$4$lambda$3(r10)
                long r0 = V0.C2558y.b(r0, r10)
            L94:
                r6.J()
                O0.i$a r10 = O0.i.a.f14365a
                V0.a0$a r3 = V0.a0.f23213a
                O0.i r10 = K.C1565w.b(r10, r0, r3)
                r0 = 1065353216(0x3f800000, float:1.0)
                O0.i r10 = S.C2062f1.d(r10, r0)
                java.util.WeakHashMap<android.view.View, S.w1> r0 = S.w1.f18866x
                S.w1 r0 = S.w1.a.c(r6)
                S.w1 r1 = S.w1.a.c(r6)
                S.H r3 = new S.H
                S.b r1 = r1.f18869c
                S.k1 r0 = r0.l
                r3.<init>(r0, r1)
                O0.i r10 = S.y1.c(r10, r3)
                O0.e r0 = O0.c.a.f14343e
                oi.p<z0.n, java.lang.Integer, kotlin.Unit> r9 = r9.$contents
                m1.a0 r11 = S.C2076l.d(r0, r11)
                long r0 = r6.m()
                int r0 = java.lang.Long.hashCode(r0)
                z0.J0 r1 = r6.q()
                O0.i r10 = O0.h.c(r10, r6)
                o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
                r3.getClass()
                o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r4 = r6.k()
                if (r4 == 0) goto L12d
                r6.G()
                boolean r4 = r6.g()
                if (r4 == 0) goto Lee
                r6.H(r3)
                goto Lf1
            Lee:
                r6.r()
            Lf1:
                o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r11, r3, r6)
                o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r1, r11, r6)
                java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
                o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r6, r11, r0)
                o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r6, r11)
                o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r10, r11, r6)
                z0.O0 r10 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.access$getLocalHasScrim$p()
                java.lang.Boolean r11 = java.lang.Boolean.TRUE
                z0.P0 r10 = r10.b(r11)
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2$2$1 r11 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2$2$1
                r11.<init>(r9)
                r9 = -711305547(0xffffffffd59a56b5, float:-2.121215E13)
                H0.h r9 = H0.i.c(r9, r2, r11, r6)
                r11 = 56
                p506z0.F.a(r10, r9, r6, r11)
                r6.u()
                return
            L12d:
                Nj.K.g()
                r9 = 0
                throw r9
            L132:
                ai.n r9 = new ai.n
                r9.<init>()
                throw r9
        }
    }

    static {
            com.apple.mediaservices.amsuikit.modalbottomsheet.c r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.c
            r1 = 0
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.LocalHasScrim = r1
            return
    }

    public static final void BottomSheet(I.C1230b0<java.lang.Boolean> r22, p308oi.a<kotlin.Unit> r23, O0.i r24, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r25, p506z0.InterfaceC6988n r26, int r27, int r28) {
            r0 = r22
            r8 = r23
            r9 = r25
            r10 = r27
            java.lang.String r1 = "sheetState"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "onBackPressed"
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "contents"
            kotlin.jvm.internal.l.g(r9, r1)
            r1 = -631733531(0xffffffffda5882e5, float:-1.5235629E16)
            r2 = r26
            z0.q r6 = r2.i(r1)
            r1 = r28 & 1
            if (r1 == 0) goto L27
            r1 = r10 | 6
            goto L40
        L27:
            r1 = r10 & 6
            if (r1 != 0) goto L3f
            r1 = r10 & 8
            if (r1 != 0) goto L34
            boolean r1 = r6.O(r0)
            goto L38
        L34:
            boolean r1 = r6.C(r0)
        L38:
            if (r1 == 0) goto L3c
            r1 = 4
            goto L3d
        L3c:
            r1 = 2
        L3d:
            r1 = r1 | r10
            goto L40
        L3f:
            r1 = r10
        L40:
            r2 = r28 & 2
            if (r2 == 0) goto L47
            r1 = r1 | 48
            goto L57
        L47:
            r2 = r10 & 48
            if (r2 != 0) goto L57
            boolean r2 = r6.C(r8)
            if (r2 == 0) goto L54
            r2 = 32
            goto L56
        L54:
            r2 = 16
        L56:
            r1 = r1 | r2
        L57:
            r2 = r28 & 4
            if (r2 == 0) goto L60
            r1 = r1 | 384(0x180, float:5.38E-43)
        L5d:
            r3 = r24
            goto L72
        L60:
            r3 = r10 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L5d
            r3 = r24
            boolean r4 = r6.O(r3)
            if (r4 == 0) goto L6f
            r4 = 256(0x100, float:3.59E-43)
            goto L71
        L6f:
            r4 = 128(0x80, float:1.8E-43)
        L71:
            r1 = r1 | r4
        L72:
            r4 = r28 & 8
            if (r4 == 0) goto L79
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L89
        L79:
            r4 = r10 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L89
            boolean r4 = r6.C(r9)
            if (r4 == 0) goto L86
            r4 = 2048(0x800, float:2.87E-42)
            goto L88
        L86:
            r4 = 1024(0x400, float:1.435E-42)
        L88:
            r1 = r1 | r4
        L89:
            r4 = r1 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r4 != r5) goto L9b
            boolean r4 = r6.j()
            if (r4 != 0) goto L96
            goto L9b
        L96:
            r6.I()
            goto L14c
        L9b:
            if (r2 == 0) goto La1
            O0.i$a r2 = O0.i.a.f14365a
            r11 = r2
            goto La2
        La1:
            r11 = r3
        La2:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r2 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r3 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme r2 = r2.getModalBottomSheetTheme(r6, r3)
            r3 = 0
            boolean r2 = r2.isTablet(r6, r3)
            r4 = -1505523319(0xffffffffa6438989, float:-6.784061E-16)
            r6.P(r4)
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            r5 = 1
            r7 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r12 = 3
            r13 = 0
            if (r2 != r5) goto Lc3
            H.N0 r14 = H.C1182p0.e(r13, r12)
            goto Le0
        Lc3:
            if (r2 != 0) goto L167
            r6.P(r7)
            java.lang.Object r14 = r6.A()
            if (r14 != r4) goto Ld7
            I.e1 r14 = new I.e1
            r15 = 5
            r14.<init>(r15)
            r6.t(r14)
        Ld7:
            oi.l r14 = (p308oi.l) r14
            r6.Y(r3)
            H.N0 r14 = H.C1182p0.k(r14, r5)
        Le0:
            r6.Y(r3)
            r15 = -1505518174(0xffffffffa6439da2, float:-6.786785E-16)
            r6.P(r15)
            if (r2 != r5) goto Lf0
            H.P0 r2 = H.C1182p0.f(r13, r12)
            goto L12f
        Lf0:
            if (r2 != 0) goto L161
            r2 = 7
            I.R0 r2 = I.C1251m.f(r3, r3, r13, r2)
            r6.P(r7)
            java.lang.Object r7 = r6.A()
            if (r7 != r4) goto L109
            I.f1 r7 = new I.f1
            r4 = 4
            r7.<init>(r4)
            r6.t(r7)
        L109:
            oi.l r7 = (p308oi.l) r7
            r6.Y(r3)
            H.K0 r4 = new H.K0
            r4.<init>(r7)
            H.P0 r7 = new H.P0
            H.f1 r15 = new H.f1
            H.c1 r12 = new H.c1
            r12.<init>(r4, r2)
            r19 = 0
            r20 = 0
            r16 = 0
            r18 = 0
            r21 = 125(0x7d, float:1.75E-43)
            r17 = r12
            r15.<init>(r16, r17, r18, r19, r20, r21)
            r7.<init>(r15)
            r2 = r7
        L12f:
            r6.Y(r3)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$BottomSheet$3 r3 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$BottomSheet$3
            r3.<init>(r8, r11, r9)
            r4 = -145182451(0xfffffffff758b10d, float:-4.395028E33)
            H0.h r5 = H0.i.c(r4, r5, r3, r6)
            r1 = r1 & 14
            r3 = 196608(0x30000, float:2.75506E-40)
            r7 = r3 | r1
            r1 = 0
            r4 = 0
            r3 = r2
            r2 = r14
            H.S.b(r0, r1, r2, r3, r4, r5, r6, r7)
            r3 = r11
        L14c:
            z0.S0 r7 = r6.a0()
            if (r7 == 0) goto L160
            com.apple.mediaservices.amsuikit.modalbottomsheet.e r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.e
            r1 = r22
            r6 = r28
            r2 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L160:
            return
        L161:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L167:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    private static final int BottomSheet$lambda$5$lambda$4(int r0) {
            return r0
    }

    private static final int BottomSheet$lambda$7$lambda$6(int r0) {
            return r0
    }

    private static final kotlin.Unit BottomSheet$lambda$8(I.C1230b0 r7, p308oi.a r8, O0.i r9, p308oi.p r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r4 = r13
            BottomSheet(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private static final boolean LocalHasScrim$lambda$0() {
            r0 = 0
            return r0
    }

    @android.annotation.SuppressLint({"ResourceType"})
    public static final void ModalDialogForBottomSheet(I.C1230b0<java.lang.Boolean> r9, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "sheetState"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "contents"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1911969704(0xffffffff8e09a858, float:-1.6967608E-30)
            z0.q r11 = r11.i(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L29
            r0 = r12 & 8
            if (r0 != 0) goto L1e
            boolean r0 = r11.O(r9)
            goto L22
        L1e:
            boolean r0 = r11.C(r9)
        L22:
            if (r0 == 0) goto L26
            r0 = 4
            goto L27
        L26:
            r0 = 2
        L27:
            r0 = r0 | r12
            goto L2a
        L29:
            r0 = r12
        L2a:
            r1 = r12 & 48
            if (r1 != 0) goto L3a
            boolean r1 = r11.C(r10)
            if (r1 == 0) goto L37
            r1 = 32
            goto L39
        L37:
            r1 = 16
        L39:
            r0 = r0 | r1
        L3a:
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L4b
            boolean r0 = r11.j()
            if (r0 != 0) goto L47
            goto L4b
        L47:
            r11.I()
            goto L86
        L4b:
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r11.P(r0)
            java.lang.Object r0 = r11.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L62
            Sa.i r0 = new Sa.i
            r1 = 4
            r0.<init>(r1)
            r11.t(r0)
        L62:
            oi.a r0 = (p308oi.a) r0
            r1 = 0
            r11.Y(r1)
            S1.H r2 = new S1.H
            r6 = 0
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = 36
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2 r1 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2
            r1.<init>(r9, r10)
            r3 = -1138189329(0xffffffffbc289bef, float:-0.010291084)
            r4 = 1
            H0.h r1 = H0.i.c(r3, r4, r1, r11)
            r3 = 438(0x1b6, float:6.14E-43)
            S1.C2115j.a(r0, r2, r1, r11, r3)
        L86:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L94
            com.apple.mediaservices.amsuikit.modalbottomsheet.d r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.d
            r1 = 0
            r0.<init>(r9, r10, r12, r1)
            r11.f85921d = r0
        L94:
            return
    }

    private static final kotlin.Unit ModalDialogForBottomSheet$lambda$2$lambda$1() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit ModalDialogForBottomSheet$lambda$3(I.C1230b0 r0, p308oi.p r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            ModalDialogForBottomSheet(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ boolean a() {
            boolean r0 = LocalHasScrim$lambda$0()
            return r0
    }

    public static final /* synthetic */ O0.i access$amsModalBottomSheetModifier(O0.i r0, p506z0.InterfaceC6988n r1, int r2) {
            O0.i r0 = amsModalBottomSheetModifier(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ android.view.Window access$getDialogWindow(p506z0.InterfaceC6988n r0, int r1) {
            android.view.Window r0 = getDialogWindow(r0, r1)
            return r0
    }

    public static final /* synthetic */ p506z0.O0 access$getLocalHasScrim$p() {
            z0.O0<java.lang.Boolean> r0 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.LocalHasScrim
            return r0
    }

    @android.annotation.SuppressLint({"ConfigurationScreenWidthHeight"})
    private static final O0.i amsModalBottomSheetModifier(O0.i r3, p506z0.InterfaceC6988n r4, int r5) {
            r5 = 1900132906(0x7141ba2a, float:9.5929065E29)
            r4.P(r5)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r5 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r0 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme r5 = r5.getModalBottomSheetTheme(r4, r0)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$TabletMode r5 = r5.getTabletMode()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$TabletMode$NotTablet r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme.TabletMode.NotTablet.INSTANCE
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            if (r0 == 0) goto L23
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.c(r3, r5)
            r4.J()
            return r3
        L23:
            boolean r0 = r5 instanceof com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme.TabletMode.Tablet
            if (r0 == 0) goto L5c
            r0 = 0
            float r0 = sheetVerticalPadding(r4, r0)
            r1 = 0
            r2 = 1
            O0.i r3 = S.O0.h(r3, r1, r0, r2)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$TabletMode$Tablet r5 = (com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme.TabletMode.Tablet) r5
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$DialogSize r0 = r5.getDialogSize()
            float r0 = r0.m447getMaxHeightD9Ej5fM()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$DialogSize r1 = r5.getDialogSize()
            float r1 = r1.m449getMinHeightD9Ej5fM()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$DialogSize r2 = r5.getDialogSize()
            float r2 = r2.m448getMaxWidthD9Ej5fM()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$DialogSize r5 = r5.getDialogSize()
            float r5 = r5.m451getMinWidthD9Ej5fM()
            O0.i r3 = S.C2062f1.q(r3, r5, r1, r2, r0)
            r4.J()
            return r3
        L5c:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
    }

    public static /* synthetic */ kotlin.Unit b() {
            kotlin.Unit r0 = ModalDialogForBottomSheet$lambda$2$lambda$1()
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(I.C1230b0 r0, p308oi.a r1, O0.i r2, p308oi.p r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = BottomSheet$lambda$8(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ int d(int r0) {
            int r0 = BottomSheet$lambda$7$lambda$6(r0)
            return r0
    }

    public static /* synthetic */ int e(int r0) {
            int r0 = BottomSheet$lambda$5$lambda$4(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(I.C1230b0 r0, p308oi.p r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = ModalDialogForBottomSheet$lambda$3(r0, r1, r2, r3, r4)
            return r0
    }

    private static final android.view.Window getDialogWindow(p506z0.InterfaceC6988n r1, int r2) {
            z0.E1 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r1 = r1.y(r2)
            android.view.View r1 = (android.view.View) r1
            android.view.ViewParent r1 = r1.getParent()
            boolean r2 = r1 instanceof S1.I
            r0 = 0
            if (r2 == 0) goto L14
            S1.I r1 = (S1.I) r1
            goto L15
        L14:
            r1 = r0
        L15:
            if (r1 == 0) goto L1c
            android.view.Window r1 = r1.getWindow()
            return r1
        L1c:
            return r0
    }

    public static final S.t1 sheetImeOverlapInsets(p506z0.InterfaceC6988n r3, int r4) {
            r4 = -263572310(0xfffffffff04a34aa, float:-2.5031856E29)
            r3.P(r4)
            java.util.WeakHashMap<android.view.View, S.w1> r4 = S.w1.f18866x
            S.w1 r4 = S.w1.a.c(r3)
            r0 = 0
            float r0 = sheetVerticalPadding(r3, r0)
            r1 = 7
            r2 = 0
            S.K r0 = S.x1.a(r2, r0, r1)
            S.H r1 = new S.H
            S.b r4 = r4.f18869c
            r1.<init>(r4, r0)
            r3.J()
            return r1
    }

    @android.annotation.SuppressLint({"ConfigurationScreenWidthHeight"})
    private static final float sheetVerticalPadding(p506z0.InterfaceC6988n r2, int r3) {
            r3 = 501468813(0x1de3ce8d, float:6.029997E-21)
            r2.P(r3)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r3 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r0 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme r3 = r3.getModalBottomSheetTheme(r2, r0)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$TabletMode r3 = r3.getTabletMode()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$TabletMode$NotTablet r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme.TabletMode.NotTablet.INSTANCE
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L1c
            r3 = 0
            float r3 = (float) r3
            goto L45
        L1c:
            boolean r0 = r3 instanceof com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme.TabletMode.Tablet
            if (r0 == 0) goto L49
            z0.T r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r0 = r2.y(r0)
            android.content.res.Configuration r0 = (android.content.res.Configuration) r0
            int r0 = r0.screenHeightDp
            float r0 = (float) r0
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$TabletMode$Tablet r3 = (com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme.TabletMode.Tablet) r3
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$DialogSize r1 = r3.getDialogSize()
            float r1 = r1.m447getMaxHeightD9Ej5fM()
            float r0 = r0 - r1
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme$DialogSize r3 = r3.getDialogSize()
            float r3 = r3.m450getMinVerticalPaddingD9Ej5fM()
            float r3 = java.lang.Math.max(r0, r3)
        L45:
            r2.J()
            return r3
        L49:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }
}
