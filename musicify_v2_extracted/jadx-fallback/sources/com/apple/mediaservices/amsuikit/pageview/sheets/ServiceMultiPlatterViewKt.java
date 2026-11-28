package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001aI\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001aG\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\f\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"\"\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"\"\u0014\u0010&\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\"¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", "page", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "Lkotlin/Function0;", "", "onDismissRequest", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "onComplete", "ServiceMultiPlatterView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Loi/l;Lz0/n;I)V", "", "onSelectPlan", "onContinue", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Loi/a;Loi/l;Loi/a;Lz0/n;I)V", "HeaderView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "plan", "index", "", "isSelected", "enabled", "onClick", "PlatterView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;IZZLoi/a;Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "LO1/f;", "SHEET_MARGIN", "F", "PLATTER_CORNER_RADIUS", "PLATTER_BORDER_WIDTH", "", "LONG_TITLE_FONT_SCALE", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ServiceMultiPlatterViewKt {
    private static final float LONG_TITLE_FONT_SCALE = 0.77f;
    private static final float PLATTER_BORDER_WIDTH = 0.0f;
    private static final float PLATTER_CORNER_RADIUS = 0.0f;
    private static final float SHEET_MARGIN = 0.0f;
    private static final java.lang.String TAG = "ServiceMultiPlatterView";


    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass6 implements p308oi.q<S.R0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ long $background;
        final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> $onSelectPlan;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter $page;
        final /* synthetic */ K.p1 $verticalScroll;

        public AnonymousClass6(long r1, K.p1 r3, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r4, p308oi.l<? super java.lang.Integer, kotlin.Unit> r5) {
                r0 = this;
                r0.$background = r1
                r0.$verticalScroll = r3
                r0.$page = r4
                r0.$onSelectPlan = r5
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p308oi.l r0, int r1) {
                kotlin.Unit r0 = invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(r0, r1)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(p308oi.l r0, int r1) {
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.invoke(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(S.R0 r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                S.R0 r1 = (S.R0) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r0.invoke(r1, r2, r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(S.R0 r19, p506z0.InterfaceC6988n r20, int r21) {
                r18 = this;
                r0 = r18
                r1 = r19
                r5 = r20
                java.lang.String r2 = "padding"
                kotlin.jvm.internal.l.g(r1, r2)
                r2 = r21 & 6
                r3 = 2
                if (r2 != 0) goto L1c
                boolean r2 = r5.O(r1)
                if (r2 == 0) goto L18
                r2 = 4
                goto L19
            L18:
                r2 = r3
            L19:
                r2 = r21 | r2
                goto L1e
            L1c:
                r2 = r21
            L1e:
                r2 = r2 & 19
                r4 = 18
                if (r2 != r4) goto L2f
                boolean r2 = r5.j()
                if (r2 != 0) goto L2b
                goto L2f
            L2b:
                r5.I()
                return
            L2f:
                O0.i$a r7 = O0.i.a.f14365a
                r2 = 1065353216(0x3f800000, float:1.0)
                O0.i r2 = S.C2062f1.d(r7, r2)
                long r8 = r0.$background
                V0.a0$a r4 = V0.a0.f23213a
                O0.i r2 = K.C1565w.b(r2, r8, r4)
                K.p1 r4 = r0.$verticalScroll
                r8 = 1
                O0.i r2 = K.i1.c(r2, r4, r8, r8)
                O0.i r1 = S.O0.e(r2, r1)
                float r2 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.access$getSHEET_MARGIN$p()
                r4 = 0
                O0.i r1 = S.O0.h(r1, r2, r4, r3)
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r9 = r0.$page
                oi.l<java.lang.Integer, kotlin.Unit> r10 = r0.$onSelectPlan
                S.e$l r0 = S.C2057e.f18733c
                O0.e$a r2 = O0.c.a.f14350m
                r11 = 0
                S.z r3 = S.C2099x.a(r0, r2, r5, r11)
                long r12 = r5.m()
                int r4 = java.lang.Long.hashCode(r12)
                z0.J0 r6 = r5.q()
                O0.i r1 = O0.h.c(r1, r5)
                o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
                r12.getClass()
                o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r13 = r5.k()
                r14 = 0
                if (r13 == 0) goto L172
                r5.G()
                boolean r13 = r5.g()
                if (r13 == 0) goto L8b
                r5.H(r12)
                goto L8e
            L8b:
                r5.r()
            L8e:
                o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r3, r13, r5)
                o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r6, r3, r5)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r5, r4, r6)
                o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r5, r4)
                o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r1, r15, r5)
                com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.access$HeaderView(r9, r5, r11)
                O0.i r1 = Bh.b.g(r7)
                S.z r0 = S.C2099x.a(r0, r2, r5, r11)
                long r16 = r5.m()
                int r2 = java.lang.Long.hashCode(r16)
                r21 = r8
                z0.J0 r8 = r5.q()
                O0.i r1 = O0.h.c(r1, r5)
                z0.c r16 = r5.k()
                if (r16 == 0) goto L16e
                r5.G()
                boolean r16 = r5.g()
                if (r16 == 0) goto Ldb
                r5.H(r12)
                goto Lde
            Ldb:
                r5.r()
            Lde:
                p506z0.H1.c(r0, r13, r5)
                p506z0.H1.c(r8, r3, r5)
                F9.k.e(r2, r5, r6, r5, r4)
                p506z0.H1.c(r1, r15, r5)
                r0 = -2093576306(0xffffffff83368f8e, float:-5.3649786E-37)
                r5.P(r0)
                java.util.List r0 = r9.getPlans()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.Iterator r8 = r0.iterator()
                r1 = r11
            Lfb:
                boolean r0 = r8.hasNext()
                if (r0 == 0) goto L164
                java.lang.Object r0 = r8.next()
                int r12 = r1 + 1
                if (r1 < 0) goto L160
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan) r0
                z0.r0 r2 = r9.getSelectedPlanIndex()
                int r2 = r2.p()
                if (r1 != r2) goto L118
                r2 = r21
                goto L119
            L118:
                r2 = r11
            L119:
                z0.t0 r3 = r9.isLoading()
                java.lang.Object r3 = r3.getValue()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                r3 = r3 ^ 1
                r4 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r5.P(r4)
                boolean r4 = r5.O(r10)
                boolean r6 = r5.e(r1)
                r4 = r4 | r6
                java.lang.Object r6 = r5.A()
                if (r4 != 0) goto L142
                z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
                if (r6 != r4) goto L14a
            L142:
                com.apple.mediaservices.amsuikit.pageview.sheets.v r6 = new com.apple.mediaservices.amsuikit.pageview.sheets.v
                r6.<init>(r10, r1)
                r5.t(r6)
            L14a:
                r4 = r6
                oi.a r4 = (p308oi.a) r4
                r5.J()
                r6 = 0
                com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.access$PlatterView(r0, r1, r2, r3, r4, r5, r6)
                r0 = 10
                float r0 = (float) r0
                O0.i r0 = S.C2062f1.f(r7, r0)
                E1.M.c(r0, r5)
                r1 = r12
                goto Lfb
            L160:
                p042bi.o.z()
                throw r14
            L164:
                r5.J()
                r5.u()
                r5.u()
                return
            L16e:
                Nj.K.g()
                throw r14
            L172:
                Nj.K.g()
                throw r14
        }
    }

    static {
            r0 = 24
            float r0 = (float) r0
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.SHEET_MARGIN = r0
            r0 = 12
            float r0 = (float) r0
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.PLATTER_CORNER_RADIUS = r0
            r0 = 2
            float r0 = (float) r0
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.PLATTER_BORDER_WIDTH = r0
            return
    }

    private static final void HeaderView(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r28, p506z0.InterfaceC6988n r29, int r30) {
            r0 = r28
            r1 = r30
            r2 = -641437065(0xffffffffd9c47277, float:-6.911869E15)
            r3 = r29
            z0.q r11 = r3.i(r2)
            r2 = r1 & 6
            r3 = 2
            if (r2 != 0) goto L1d
            boolean r2 = r11.C(r0)
            if (r2 == 0) goto L1a
            r2 = 4
            goto L1b
        L1a:
            r2 = r3
        L1b:
            r2 = r2 | r1
            goto L1e
        L1d:
            r2 = r1
        L1e:
            r14 = 3
            r2 = r2 & r14
            if (r2 != r3) goto L2e
            boolean r2 = r11.j()
            if (r2 != 0) goto L29
            goto L2e
        L29:
            r11.I()
            goto L135
        L2e:
            O0.e$a r2 = O0.c.a.f14351n
            O0.i$a r15 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r15, r3)
            S.e$l r5 = S.C2057e.f18733c
            r6 = 48
            S.z r2 = S.C2099x.a(r5, r2, r11, r6)
            long r7 = r11.f86140T
            int r5 = java.lang.Long.hashCode(r7)
            z0.J0 r7 = r11.T()
            O0.i r4 = O0.h.c(r4, r11)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r9 = r11.f86139S
            if (r9 == 0) goto L60
            r11.H(r8)
            goto L63
        L60:
            r11.r()
        L63:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r8, r11)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r2, r11)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r2, r5)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r2, r11)
            float r2 = (float) r6
            O0.i r2 = S.C2062f1.f(r15, r2)
            E1.M.c(r2, r11)
            java.lang.String r2 = r0.getTitle()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r4 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r5 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r6 = r4.getTypography(r11, r5)
            z1.X r6 = r6.getTitle1Emph()
            O0.i r7 = S.C2062f1.e(r15, r3)
            K1.h r8 = new K1.h
            r8.<init>(r14)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r9 = r4.getColorScheme(r11, r5)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r9 = r9.getAppleColorScheme()
            long r9 = r9.m498getLabelPrimary0d7_KjU()
            r12 = r5
            r5 = 1061494456(0x3f451eb8, float:0.77)
            r13 = r4
            r4 = r6
            r6 = 2
            r16 = r12
            r12 = 28032(0x6d80, float:3.9281E-41)
            r17 = r13
            r13 = 0
            r3 = r2
            r2 = r16
            r14 = r17
            com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt.m419AutoSizeTextXh_q3k0(r3, r4, r5, r6, r7, r8, r9, r11, r12, r13)
            java.lang.String r3 = r0.getSubtitle()
            r4 = 92942499(0x58a30a3, float:1.2995324E-35)
            r11.P(r4)
            if (r3 != 0) goto Ld0
            r2 = r15
            goto L123
        Ld0:
            r4 = 8
            float r4 = (float) r4
            O0.i r4 = S.C2062f1.f(r15, r4)
            E1.M.c(r4, r11)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r4 = r14.getTypography(r11, r2)
            z1.X r23 = r4.getSubhead()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r2 = r14.getColorScheme(r11, r2)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r2 = r2.getAppleColorScheme()
            long r5 = r2.m500getLabelSecondary0d7_KjU()
            java.lang.String r2 = "subtitle"
            O0.i r2 = p312p1.C5651c1.a(r15, r2)
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r2, r4)
            r2 = r15
            K1.h r15 = new K1.h
            r7 = 3
            r15.<init>(r7)
            r22 = 0
            r25 = 48
            r7 = 0
            r9 = 0
            r10 = 0
            r24 = r11
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r26 = 0
            r27 = 130040(0x1fbf8, float:1.82225E-40)
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r11 = r24
        L123:
            r3 = 0
            r11.Y(r3)
            r3 = 24
            float r3 = (float) r3
            O0.i r2 = S.C2062f1.f(r2, r3)
            E1.M.c(r2, r11)
            r2 = 1
            r11.Y(r2)
        L135:
            z0.S0 r2 = r11.a0()
            if (r2 == 0) goto L143
            Sb.D1 r3 = new Sb.D1
            r4 = 2
            r3.<init>(r1, r4, r0)
            r2.f85921d = r3
        L143:
            return
    }

    private static final kotlin.Unit HeaderView$lambda$13(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            HeaderView(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void PlatterView(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan r33, int r34, boolean r35, boolean r36, p308oi.a<kotlin.Unit> r37, p506z0.InterfaceC6988n r38, int r39) {
            r2 = r34
            r3 = r35
            r0 = r39
            r1 = -1121620000(0xffffffffbd256fe0, float:-0.040389895)
            r4 = r38
            z0.q r1 = r4.i(r1)
            r4 = r0 & 6
            r9 = 4
            r10 = r33
            if (r4 != 0) goto L21
            boolean r4 = r1.C(r10)
            if (r4 == 0) goto L1e
            r4 = r9
            goto L1f
        L1e:
            r4 = 2
        L1f:
            r4 = r4 | r0
            goto L22
        L21:
            r4 = r0
        L22:
            r5 = r0 & 48
            r11 = 16
            if (r5 != 0) goto L33
            boolean r5 = r1.e(r2)
            if (r5 == 0) goto L31
            r5 = 32
            goto L32
        L31:
            r5 = r11
        L32:
            r4 = r4 | r5
        L33:
            r5 = r0 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L43
            boolean r5 = r1.c(r3)
            if (r5 == 0) goto L40
            r5 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r5 = 128(0x80, float:1.8E-43)
        L42:
            r4 = r4 | r5
        L43:
            r5 = r0 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L56
            r5 = r36
            boolean r6 = r1.c(r5)
            if (r6 == 0) goto L52
            r6 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r6 = 1024(0x400, float:1.435E-42)
        L54:
            r4 = r4 | r6
            goto L58
        L56:
            r5 = r36
        L58:
            r6 = r0 & 24576(0x6000, float:3.4438E-41)
            r7 = r37
            if (r6 != 0) goto L6a
            boolean r6 = r1.C(r7)
            if (r6 == 0) goto L67
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r6 = 8192(0x2000, float:1.148E-41)
        L69:
            r4 = r4 | r6
        L6a:
            r4 = r4 & 9363(0x2493, float:1.312E-41)
            r6 = 9362(0x2492, float:1.3119E-41)
            if (r4 != r6) goto L7d
            boolean r4 = r1.j()
            if (r4 != 0) goto L77
            goto L7d
        L77:
            r1.I()
            r3 = r1
            goto L1d0
        L7d:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r12 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r13 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r4 = r12.getColorScheme(r1, r13)
            long r28 = r4.m458getTintColor0d7_KjU()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r4 = r12.getColorScheme(r1, r13)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r30 = r4.getAppleColorScheme()
            float r4 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.PLATTER_CORNER_RADIUS
            a0.g r4 = p003a0.h.a(r4)
            O0.i$a r6 = O0.i.a.f14365a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r14 = "platter-"
            r8.<init>(r14)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            O0.i r6 = p312p1.C5651c1.a(r6, r8)
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r6, r8)
            O0.i r6 = Kf.f.f(r6, r4)
            long r14 = r30.m497getFillTertiary0d7_KjU()
            V0.a0$a r8 = V0.a0.f23213a
            O0.i r6 = K.C1565w.b(r6, r14, r8)
            float r8 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.PLATTER_BORDER_WIDTH
            if (r3 == 0) goto Lc5
            r14 = r28
            goto Lc7
        Lc5:
            long r14 = V0.C2558y.f23310h
        Lc7:
            O0.i r4 = K.E.a(r8, r14, r6, r4)
            w1.l r6 = new w1.l
            r8 = 3
            r6.<init>(r8)
            r8 = 8
            r32 = r4
            r4 = r3
            r3 = r32
            O0.i r3 = Z.c.b(r3, r4, r5, r6, r7, r8)
            float r4 = (float) r11
            r5 = 14
            float r5 = (float) r5
            O0.i r3 = S.O0.g(r3, r4, r5)
            float r4 = (float) r9
            S.e$j r4 = S.C2057e.g(r4)
            O0.e$a r5 = O0.c.a.f14350m
            S.z r4 = S.C2099x.a(r4, r5, r1, r13)
            long r5 = r1.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r1.T()
            O0.i r3 = O0.h.c(r3, r1)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r1.G()
            boolean r8 = r1.f86139S
            if (r8 == 0) goto L10f
            r1.H(r7)
            goto L112
        L10f:
            r1.r()
        L112:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r7, r1)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r4, r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r1, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r1, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r1)
            java.lang.String r3 = r10.getTitle()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r4 = r12.getTypography(r1, r13)
            z1.X r23 = r4.getHeadlineEmph()
            if (r35 == 0) goto L140
            r5 = r28
            goto L145
        L140:
            long r4 = r30.m498getLabelPrimary0d7_KjU()
            r5 = r4
        L145:
            r22 = 0
            r25 = 0
            r4 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r14 = r12
            r15 = r13
            r12 = 0
            r16 = r14
            r14 = 0
            r17 = r15
            r15 = 0
            r18 = r16
            r19 = r17
            r16 = 0
            r20 = r18
            r18 = 0
            r21 = r19
            r19 = 0
            r24 = r20
            r20 = 0
            r26 = r21
            r21 = 0
            r27 = r26
            r26 = 0
            r31 = r27
            r27 = 131066(0x1fffa, float:1.83663E-40)
            r0 = r24
            r24 = r1
            r1 = r0
            r0 = r31
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r3 = r24
            java.lang.String r4 = r33.getSubtitle()
            r5 = 2083227107(0x7c2b85e3, float:3.5623932E36)
            r3.P(r5)
            if (r4 != 0) goto L191
            goto L1c8
        L191:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r0 = r1.getTypography(r3, r0)
            z1.X r23 = r0.getFootnote()
            if (r35 == 0) goto L19e
        L19b:
            r5 = r28
            goto L1a3
        L19e:
            long r28 = r30.m500getLabelSecondary0d7_KjU()
            goto L19b
        L1a3:
            r22 = 0
            r25 = 0
            r24 = r3
            r3 = r4
            r4 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r26 = 0
            r27 = 131066(0x1fffa, float:1.83663E-40)
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r3 = r24
        L1c8:
            r0 = 0
            r3.Y(r0)
            r0 = 1
            r3.Y(r0)
        L1d0:
            z0.S0 r7 = r3.a0()
            if (r7 == 0) goto L1e7
            com.apple.mediaservices.amsuikit.pageview.sheets.t r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.t
            r1 = r33
            r3 = r35
            r4 = r36
            r5 = r37
            r6 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L1e7:
            return
    }

    private static final kotlin.Unit PlatterView$lambda$16(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan r7, int r8, boolean r9, boolean r10, p308oi.a r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r12 = r12 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r12)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            PlatterView(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static final void ServiceMultiPlatterView(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r17, com.apple.mediaservices.amsuikit.pageview.PageViewState r18, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r19, p308oi.a<kotlin.Unit> r20, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r17
            r2 = r18
            r0 = r19
            r9 = r20
            r10 = r21
            r11 = r23
            r12 = 1
            java.lang.String r3 = "page"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "state"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "handlerFactory"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r9, r3)
            java.lang.String r3 = "onComplete"
            kotlin.jvm.internal.l.g(r10, r3)
            r3 = -954851612(0xffffffffc7161ee4, float:-38430.89)
            r4 = r22
            z0.q r4 = r4.i(r3)
            r3 = r11 & 6
            if (r3 != 0) goto L3e
            boolean r3 = r4.C(r1)
            if (r3 == 0) goto L3b
            r3 = 4
            goto L3c
        L3b:
            r3 = 2
        L3c:
            r3 = r3 | r11
            goto L3f
        L3e:
            r3 = r11
        L3f:
            r5 = r11 & 48
            if (r5 != 0) goto L4f
            boolean r5 = r4.C(r2)
            if (r5 == 0) goto L4c
            r5 = 32
            goto L4e
        L4c:
            r5 = 16
        L4e:
            r3 = r3 | r5
        L4f:
            r5 = r11 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L5f
            boolean r5 = r4.C(r0)
            if (r5 == 0) goto L5c
            r5 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r5 = 128(0x80, float:1.8E-43)
        L5e:
            r3 = r3 | r5
        L5f:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L6f
            boolean r5 = r4.C(r9)
            if (r5 == 0) goto L6c
            r5 = 2048(0x800, float:2.87E-42)
            goto L6e
        L6c:
            r5 = 1024(0x400, float:1.435E-42)
        L6e:
            r3 = r3 | r5
        L6f:
            r5 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L7f
            boolean r5 = r4.C(r10)
            if (r5 == 0) goto L7c
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L7e
        L7c:
            r5 = 8192(0x2000, float:1.148E-41)
        L7e:
            r3 = r3 | r5
        L7f:
            r14 = r3
            r3 = r14 & 9363(0x2493, float:1.312E-41)
            r5 = 9362(0x2492, float:1.3119E-41)
            if (r3 != r5) goto L93
            boolean r3 = r4.j()
            if (r3 != 0) goto L8d
            goto L93
        L8d:
            r4.I()
            r6 = r4
            goto L150
        L93:
            z0.t0 r3 = r1.getDidAppear()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = r1.getPageMetricsOverlay()
            r6 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r4.P(r6)
            java.lang.Object r6 = r4.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r15) goto Lb2
            Fj.q r6 = new Fj.q
            r7 = 5
            r6.<init>(r7)
            r4.t(r6)
        Lb2:
            oi.l r6 = (p308oi.l) r6
            r7 = 0
            r4.Y(r7)
            int r8 = r14 >> 3
            r8 = r8 & 14
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            r16 = r7
            r7 = r8
            r8 = 0
            r13 = r6
            r6 = r4
            r4 = r5
            r5 = r13
            r13 = r16
            com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt.PageEventMetricsHandler(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r3 = r6.A()
            if (r3 != r15) goto Ldb
            z0.S r3 = p506z0.V.f85954a
            ei.e r3 = r6.p()
            z0.e1 r3 = I.B0.f(r3, r6)
        Ldb:
            Nj.G r3 = (Nj.G) r3
            r4 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r6.P(r4)
            boolean r4 = r6.C(r1)
            boolean r5 = r6.C(r2)
            r4 = r4 | r5
            java.lang.Object r5 = r6.A()
            if (r4 != 0) goto Lf4
            if (r5 != r15) goto Lfc
        Lf4:
            a7.j r5 = new a7.j
            r5.<init>(r1, r12, r2)
            r6.t(r5)
        Lfc:
            r7 = r5
            oi.l r7 = (p308oi.l) r7
            r6.Y(r13)
            r4 = -1224400529(0xffffffffb705216f, float:-7.935202E-6)
            r6.P(r4)
            boolean r4 = r6.C(r1)
            boolean r5 = r6.C(r2)
            r4 = r4 | r5
            boolean r5 = r6.C(r3)
            r4 = r4 | r5
            boolean r5 = r6.C(r0)
            r4 = r4 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r14
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r5 != r8) goto L124
            goto L125
        L124:
            r12 = r13
        L125:
            r4 = r4 | r12
            java.lang.Object r5 = r6.A()
            if (r4 != 0) goto L12e
            if (r5 != r15) goto L13a
        L12e:
            com.apple.mediaservices.amsuikit.pageview.sheets.r r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.r
            r4 = r19
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r6.t(r0)
            r5 = r0
        L13a:
            r3 = r5
            oi.a r3 = (p308oi.a) r3
            r6.Y(r13)
            r0 = r14 & 14
            int r1 = r14 >> 6
            r1 = r1 & 112(0x70, float:1.57E-43)
            r5 = r0 | r1
            r0 = r17
            r4 = r6
            r2 = r7
            r1 = r9
            ServiceMultiPlatterView(r0, r1, r2, r3, r4, r5)
        L150:
            z0.S0 r7 = r6.a0()
            if (r7 == 0) goto L168
            com.apple.mediaservices.amsuikit.pageview.sheets.s r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.s
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L168:
            return
    }

    private static final void ServiceMultiPlatterView(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r25, p308oi.a<kotlin.Unit> r26, p308oi.l<? super java.lang.Integer, kotlin.Unit> r27, p308oi.a<kotlin.Unit> r28, p506z0.InterfaceC6988n r29, int r30) {
            r1 = r25
            r6 = r28
            r7 = r30
            r0 = -1257157791(0xffffffffb5114b61, float:-5.41264E-7)
            r2 = r29
            z0.q r11 = r2.i(r0)
            r0 = r7 & 6
            if (r0 != 0) goto L1e
            boolean r0 = r11.C(r1)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r0 = r0 | r7
            goto L1f
        L1e:
            r0 = r7
        L1f:
            r2 = r7 & 48
            r8 = r26
            if (r2 != 0) goto L31
            boolean r2 = r11.C(r8)
            if (r2 == 0) goto L2e
            r2 = 32
            goto L30
        L2e:
            r2 = 16
        L30:
            r0 = r0 | r2
        L31:
            r2 = r7 & 384(0x180, float:5.38E-43)
            r3 = r27
            if (r2 != 0) goto L43
            boolean r2 = r11.C(r3)
            if (r2 == 0) goto L40
            r2 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r2 = 128(0x80, float:1.8E-43)
        L42:
            r0 = r0 | r2
        L43:
            r2 = r7 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L53
            boolean r2 = r11.C(r6)
            if (r2 == 0) goto L50
            r2 = 2048(0x800, float:2.87E-42)
            goto L52
        L50:
            r2 = 1024(0x400, float:1.435E-42)
        L52:
            r0 = r0 | r2
        L53:
            r9 = r0
            r0 = r9 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r0 != r2) goto L66
            boolean r0 = r11.j()
            if (r0 != 0) goto L61
            goto L66
        L61:
            r11.I()
            goto L11f
        L66:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r10 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r12 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r10.getColorScheme(r11, r12)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r0 = r0.getAppleColorScheme()
            long r4 = r0.m504getSystemBackgroundSecondary0d7_KjU()
            K.p1 r3 = K.i1.b(r11)
            O0.i$a r13 = O0.i.a.f14365a
            java.lang.String r0 = "ServiceMultiPlatterView"
            O0.i r0 = p312p1.C5651c1.a(r13, r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r14 = S.C2062f1.d(r0, r2)
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5
            r0.<init>(r1, r4, r6)
            r2 = 1561932390(0x5d193266, float:6.8993736E17)
            r15 = 1
            H0.h r16 = H0.i.c(r2, r15, r0, r11)
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6
            r23 = r4
            r4 = r1
            r1 = r23
            r5 = r27
            r0.<init>(r1, r3, r4, r5)
            r1 = -1043178576(0xffffffffc1d25bb0, float:-26.29477)
            H0.h r19 = H0.i.c(r1, r15, r0, r11)
            r0 = r10
            r10 = r16
            r16 = 0
            r18 = 0
            r1 = r9
            r9 = 0
            r20 = r11
            r11 = 0
            r2 = r12
            r12 = 0
            r3 = r13
            r13 = 0
            r8 = r14
            r4 = r15
            r14 = 0
            r21 = 805306758(0x30000186, float:4.6568294E-10)
            r22 = 506(0x1fa, float:7.09E-43)
            p446w0.P3.a(r8, r9, r10, r11, r12, r13, r14, r16, r18, r19, r20, r21, r22)
            r11 = r20
            O0.e r5 = O0.c.a.f14339a
            r8 = 0
            m1.a0 r5 = S.C2076l.d(r5, r8)
            long r8 = r11.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r11.T()
            O0.i r3 = O0.h.c(r3, r11)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r12 = r11.f86139S
            if (r12 == 0) goto Lec
            r11.H(r10)
            goto Lef
        Lec:
            r11.r()
        Lef:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r10, r11)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r5, r11)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r5, r8)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r5, r11)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r0.getColorScheme(r11, r2)
            long r8 = r0.m459getWhite0d7_KjU()
            r12 = r1 & 112(0x70, float:1.57E-43)
            r13 = 0
            r10 = r26
            com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt.m426ModalTopBar3JVO9M(r8, r10, r11, r12, r13)
            r11.Y(r4)
        L11f:
            z0.S0 r8 = r11.a0()
            if (r8 == 0) goto L134
            com.apple.mediaservices.amsuikit.pageview.sheets.u r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.u
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r6
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r8.f85921d = r0
        L134:
            return
    }

    private static final kotlin.Unit ServiceMultiPlatterView$lambda$1$lambda$0(gk.z r2) {
            java.lang.String r0 = "$this$PageEventMetricsHandler"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r0 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r0 = r0.getPageType()
            java.lang.String r1 = "Upsell"
            E1.M.q(r2, r0, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit ServiceMultiPlatterView$lambda$10(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r6, p308oi.a r7, p308oi.l r8, p308oi.a r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r10 = r10 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            ServiceMultiPlatterView(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final kotlin.Unit ServiceMultiPlatterView$lambda$4$lambda$3(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r1, com.apple.mediaservices.amsuikit.pageview.PageViewState r2, int r3) {
            z0.r0 r0 = r1.getSelectedPlanIndex()
            int r0 = r0.p()
            if (r3 == r0) goto L29
            z0.r0 r0 = r1.getSelectedPlanIndex()
            r0.f(r3)
            java.util.List r1 = r1.getPlans()
            java.lang.Object r1 = r1.get(r3)
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan) r1
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.getClickMetricsOverlay()
            Fj.o r3 = new Fj.o
            r0 = 10
            r3.<init>(r0)
            r2.handleClickMetricsEvent$AMSUIKit_release(r1, r3)
        L29:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit ServiceMultiPlatterView$lambda$4$lambda$3$lambda$2(gk.z r3) {
            java.lang.String r0 = "$this$handleClickMetricsEvent"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r0 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r1 = r0.getActionType()
            java.lang.String r2 = "select"
            E1.M.q(r3, r1, r2)
            java.lang.String r1 = r0.getTargetType()
            java.lang.String r2 = "offer"
            E1.M.q(r3, r1, r2)
            java.lang.String r0 = r0.getPageType()
            java.lang.String r1 = "Upsell"
            E1.M.q(r3, r0, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit ServiceMultiPlatterView$lambda$7$lambda$6(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r7, com.apple.mediaservices.amsuikit.pageview.PageViewState r8, Nj.G r9, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r10, p308oi.l r11) {
            z0.t0 r0 = r7.isLoading()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L13
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L13:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r3 = r7.getSelectedPlan()
            if (r3 != 0) goto L1c
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L1c:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r3.getClickMetricsOverlay()
            K.y0 r1 = new K.y0
            r2 = 6
            r1.<init>(r2)
            r8.handleClickMetricsEvent$AMSUIKit_release(r0, r1)
            z0.t0 r0 = r7.isLoading()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2
            r6 = 0
            r5 = r7
            r1 = r8
            r2 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r9, r8, r8, r0, r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private static final kotlin.Unit ServiceMultiPlatterView$lambda$7$lambda$6$lambda$5(gk.z r3) {
            java.lang.String r0 = "$this$handleClickMetricsEvent"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r0 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r1 = r0.getActionType()
            java.lang.String r2 = "buy"
            E1.M.q(r3, r1, r2)
            java.lang.String r1 = r0.getTargetType()
            java.lang.String r2 = "button"
            E1.M.q(r3, r1, r2)
            java.lang.String r0 = r0.getPageType()
            java.lang.String r1 = "Upsell"
            E1.M.q(r3, r0, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit ServiceMultiPlatterView$lambda$8(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r7, com.apple.mediaservices.amsuikit.pageview.PageViewState r8, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r9, p308oi.a r10, p308oi.l r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r12 = r12 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r12)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            ServiceMultiPlatterView(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static /* synthetic */ kotlin.Unit a(gk.z r0) {
            kotlin.Unit r0 = ServiceMultiPlatterView$lambda$4$lambda$3$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ void access$HeaderView(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r0, p506z0.InterfaceC6988n r1, int r2) {
            HeaderView(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$PlatterView(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan r0, int r1, boolean r2, boolean r3, p308oi.a r4, p506z0.InterfaceC6988n r5, int r6) {
            PlatterView(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ float access$getSHEET_MARGIN$p() {
            float r0 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.SHEET_MARGIN
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan r0, int r1, boolean r2, boolean r3, p308oi.a r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = PlatterView$lambda$16(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1, int r2) {
            kotlin.Unit r0 = ServiceMultiPlatterView$lambda$4$lambda$3(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r0, p308oi.a r1, p308oi.l r2, p308oi.a r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = ServiceMultiPlatterView$lambda$10(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = HeaderView$lambda$13(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r2, p308oi.a r3, p308oi.l r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = ServiceMultiPlatterView$lambda$8(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ kotlin.Unit g(gk.z r0) {
            kotlin.Unit r0 = ServiceMultiPlatterView$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1, Nj.G r2, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r3, p308oi.l r4) {
            kotlin.Unit r0 = ServiceMultiPlatterView$lambda$7$lambda$6(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(gk.z r0) {
            kotlin.Unit r0 = ServiceMultiPlatterView$lambda$7$lambda$6$lambda$5(r0)
            return r0
    }
}
