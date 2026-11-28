package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ai\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u0012\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0004H\u0083@¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0016\u001a1\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010#\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u000f\u0010$\u001a\u00020\tH\u0007¢\u0006\u0004\b$\u0010%\u001aA\u0010,\u001a\u00020\t2\u0006\u0010&\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0)2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b,\u0010-\"\u0014\u0010.\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00100\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010/\"\u0014\u00101\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010/\"\u0014\u00103\u001a\u0002028\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00105\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106¨\u0006=²\u0006\u000e\u00108\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u00020'8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010<\u001a\u0002078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "serviceProduct", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "makeHandlerFactory", "", "", "onNavigate", "Lkotlin/Function0;", "onDismissRequest", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "onComplete", "ServiceProductView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/l;Loi/l;Loi/a;Loi/l;Lz0/n;I)V", "action", "perform", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "onAction", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/a;Loi/l;Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "artwork", "LO1/h;", "artworkSize", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Pair;", "Ljava/net/URL;", "getArtworkToDisplay-NXuqAC8", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;JLz0/n;I)Lcom/apple/mediaservices/amskit/bindings/Expected;", "getArtworkToDisplay", "ArtworkView-UBP6k7g", "(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Lz0/n;I)V", "ArtworkView", "ImageSizeTester", "(Lz0/n;I)V", "label", "", "value", "Lui/b;", "valueRange", "onChange", "TestSlider", "(Ljava/lang/String;FLui/b;Loi/l;Lz0/n;I)V", "ARTWORK_HEIGHT_FRACTION", "F", "USE_PHONE_ARTWORK_ASPECT_RATIO_THRESHOLD", "MIN_TABLET_ARTWORK_ASPECT_RATIO", "", "ARTWORK_QUALITY_VALUE", "B", "TAG", "Ljava/lang/String;", "LO1/f;", "width", "height", "boxAspectRatio", "sliderWidth", "sliderHeight", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ServiceProductViewKt {
    private static final float ARTWORK_HEIGHT_FRACTION = 0.44f;
    private static final byte ARTWORK_QUALITY_VALUE = 100;
    private static final float MIN_TABLET_ARTWORK_ASPECT_RATIO = 1.7777778f;
    private static final java.lang.String TAG = "ServiceProductView";
    private static final float USE_PHONE_ARTWORK_ASPECT_RATIO_THRESHOLD = 1.3333334f;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ImageSizeTester$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork $artwork;
        final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Float> $boxAspectRatio$delegate;
        final /* synthetic */ float $fullWidth;
        final /* synthetic */ p506z0.InterfaceC7000t0<O1.f> $height$delegate;
        final /* synthetic */ float $scaledHeight;
        final /* synthetic */ p506z0.InterfaceC7000t0<O1.f> $width$delegate;


        public AnonymousClass2(p506z0.InterfaceC7000t0<O1.f> r1, p506z0.InterfaceC7000t0<O1.f> r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r3, p506z0.InterfaceC7000t0<java.lang.Float> r4, float r5, float r6) {
                r0 = this;
                r0.$width$delegate = r1
                r0.$height$delegate = r2
                r0.$artwork = r3
                r0.$boxAspectRatio$delegate = r4
                r0.$fullWidth = r5
                r0.$scaledHeight = r6
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p506z0.InterfaceC7000t0 r0, float r1) {
                kotlin.Unit r0 = invoke$lambda$14$lambda$7$lambda$6(r0, r1)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(p506z0.InterfaceC7000t0 r0, p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3) {
                kotlin.Unit r0 = invoke$lambda$14$lambda$13$lambda$11$lambda$10(r0, r1, r2, r3)
                return r0
        }

        public static /* synthetic */ kotlin.Unit c(p506z0.InterfaceC7000t0 r0, float r1) {
                kotlin.Unit r0 = invoke$lambda$14$lambda$9$lambda$8(r0, r1)
                return r0
        }

        private static final float invoke$lambda$14$lambda$1(p506z0.InterfaceC7000t0<O1.f> r0) {
                java.lang.Object r0 = r0.getValue()
                O1.f r0 = (O1.f) r0
                float r0 = r0.f14397a
                return r0
        }

        private static final kotlin.Unit invoke$lambda$14$lambda$13$lambda$11$lambda$10(p506z0.InterfaceC7000t0 r0, p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3) {
                float r0 = invoke$lambda$14$lambda$1(r0)
                com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$ImageSizeTester$lambda$24(r1, r0)
                float r0 = invoke$lambda$14$lambda$4(r2)
                com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$ImageSizeTester$lambda$27(r3, r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        private static final void invoke$lambda$14$lambda$2(p506z0.InterfaceC7000t0<O1.f> r1, float r2) {
                O1.f r0 = new O1.f
                r0.<init>(r2)
                r1.setValue(r0)
                return
        }

        private static final float invoke$lambda$14$lambda$4(p506z0.InterfaceC7000t0<O1.f> r0) {
                java.lang.Object r0 = r0.getValue()
                O1.f r0 = (O1.f) r0
                float r0 = r0.f14397a
                return r0
        }

        private static final void invoke$lambda$14$lambda$5(p506z0.InterfaceC7000t0<O1.f> r1, float r2) {
                O1.f r0 = new O1.f
                r0.<init>(r2)
                r1.setValue(r0)
                return
        }

        private static final kotlin.Unit invoke$lambda$14$lambda$7$lambda$6(p506z0.InterfaceC7000t0 r0, float r1) {
                invoke$lambda$14$lambda$2(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        private static final kotlin.Unit invoke$lambda$14$lambda$9$lambda$8(p506z0.InterfaceC7000t0 r0, float r1) {
                invoke$lambda$14$lambda$5(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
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

        public final void invoke(p506z0.InterfaceC6988n r30, int r31) {
                r29 = this;
                r0 = r29
                r4 = r30
                r1 = r31 & 3
                r2 = 2
                if (r1 != r2) goto L14
                boolean r1 = r4.j()
                if (r1 != 0) goto L10
                goto L14
            L10:
                r4.I()
                return
            L14:
                z0.t0<O1.f> r1 = r0.$width$delegate
                float r1 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$ImageSizeTester$lambda$23(r1)
                z0.t0<O1.f> r2 = r0.$height$delegate
                float r2 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$ImageSizeTester$lambda$26(r2)
                long r1 = Ei.k0.b(r1, r2)
                O0.i$a r13 = O0.i.a.f14365a
                O0.i r3 = S.C2062f1.o(r1, r13)
                r5 = 1
                float r6 = (float) r5
                long r7 = V0.C2558y.f23308f
                V0.a0$a r9 = V0.a0.f23213a
                O0.i r3 = K.E.a(r6, r7, r3, r9)
                com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ImageSizeTester$2$1 r6 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ImageSizeTester$2$1
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r7 = r0.$artwork
                z0.t0<java.lang.Float> r8 = r0.$boxAspectRatio$delegate
                r6.<init>(r1, r7, r8)
                r1 = 338175926(0x142827b6, float:8.489664E-27)
                H0.h r1 = H0.i.c(r1, r5, r6, r4)
                r6 = 6
                r2 = 0
                r5 = 3072(0xc00, float:4.305E-42)
                r28 = r3
                r3 = r1
                r1 = r28
                S.C2093u.a(r1, r2, r3, r4, r5, r6)
                r1 = 1065353216(0x3f800000, float:1.0)
                O0.i r1 = S.C2062f1.d(r13, r1)
                S.e$b r2 = S.C2057e.f18734d
                float r3 = r0.$fullWidth
                float r6 = r0.$scaledHeight
                z0.t0<O1.f> r7 = r0.$width$delegate
                z0.t0<O1.f> r8 = r0.$height$delegate
                z0.t0<java.lang.Float> r14 = r0.$boxAspectRatio$delegate
                O0.e$a r15 = O0.c.a.f14350m
                r0 = 6
                S.z r0 = S.C2099x.a(r2, r15, r4, r0)
                long r9 = r4.m()
                int r2 = java.lang.Long.hashCode(r9)
                z0.J0 r5 = r4.q()
                O0.i r1 = O0.h.c(r1, r4)
                o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
                r9.getClass()
                o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r10 = r4.k()
                r16 = 0
                if (r10 == 0) goto L2cb
                r4.G()
                boolean r10 = r4.g()
                if (r10 == 0) goto L95
                r4.H(r9)
                goto L98
            L95:
                r4.r()
            L98:
                o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r10, r4)
                o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r5, r11, r4)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r4, r0, r12)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r4, r0)
                o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r1, r2, r4)
                r1 = 1849434622(0x6e3c21fe, float:1.4556069E28)
                r4.P(r1)
                java.lang.Object r5 = r4.A()
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r5 != r1) goto Ld6
                float r5 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$ImageSizeTester$lambda$23(r7)
                r31 = r0
                O1.f r0 = new O1.f
                r0.<init>(r5)
                z0.C0 r5 = C4.f.h(r0)
                r4.t(r5)
                goto Ld8
            Ld6:
                r31 = r0
            Ld8:
                r0 = r5
                z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
                r5 = 1849434622(0x6e3c21fe, float:1.4556069E28)
                java.lang.Object r5 = A.b.c(r4, r5)
                if (r5 != r1) goto Lf7
                float r5 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$ImageSizeTester$lambda$26(r8)
                r29 = r2
                O1.f r2 = new O1.f
                r2.<init>(r5)
                z0.C0 r5 = C4.f.h(r2)
                r4.t(r5)
                goto Lf9
            Lf7:
                r29 = r2
            Lf9:
                z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
                r4.J()
                float r2 = invoke$lambda$14$lambda$1(r0)
                r17 = r2
                ui.a r2 = new ui.a
                r18 = r5
                r5 = 0
                r2.<init>(r5, r3)
                r3 = 5004770(0x4c5de2, float:7.013177E-39)
                r4.P(r3)
                java.lang.Object r3 = r4.A()
                if (r3 != r1) goto L120
                com.apple.mediaservices.amsuikit.pageview.sheets.D r3 = new com.apple.mediaservices.amsuikit.pageview.sheets.D
                r3.<init>(r0)
                r4.t(r3)
            L120:
                oi.l r3 = (p308oi.l) r3
                r4.J()
                r20 = r5
                r5 = 3078(0xc06, float:4.313E-42)
                r21 = r0
                java.lang.String r0 = "width"
                r19 = r15
                r15 = r29
                r29 = r19
                r19 = r7
                r7 = r1
                r1 = r17
                r17 = r19
                r19 = r8
                r22 = r14
                r8 = r20
                r25 = r21
                r14 = r31
                com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$TestSlider(r0, r1, r2, r3, r4, r5)
                float r1 = invoke$lambda$14$lambda$4(r18)
                ui.a r2 = new ui.a
                r2.<init>(r8, r6)
                r0 = 5004770(0x4c5de2, float:7.013177E-39)
                r4.P(r0)
                java.lang.Object r0 = r4.A()
                if (r0 != r7) goto L167
                com.apple.mediaservices.amsuikit.pageview.sheets.E r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.E
                r6 = r18
                r0.<init>(r6)
                r4.t(r0)
                goto L169
            L167:
                r6 = r18
            L169:
                r3 = r0
                oi.l r3 = (p308oi.l) r3
                r4.J()
                r5 = 3078(0xc06, float:4.313E-42)
                java.lang.String r0 = "height"
                com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$TestSlider(r0, r1, r2, r3, r4, r5)
                S.e$k r0 = S.C2057e.f18731a
                O0.e$b r1 = O0.c.a.f14348j
                r2 = 0
                S.a1 r0 = S.Y0.a(r0, r1, r4, r2)
                long r20 = r4.m()
                int r1 = java.lang.Long.hashCode(r20)
                z0.J0 r3 = r4.q()
                O0.i r5 = O0.h.c(r13, r4)
                z0.c r8 = r4.k()
                if (r8 == 0) goto L2c7
                r4.G()
                boolean r8 = r4.g()
                if (r8 == 0) goto L1a2
                r4.H(r9)
                goto L1a5
            L1a2:
                r4.r()
            L1a5:
                p506z0.H1.c(r0, r10, r4)
                p506z0.H1.c(r3, r11, r4)
                F9.k.e(r1, r4, r12, r4, r14)
                p506z0.H1.c(r5, r15, r4)
                r0 = -1224400529(0xffffffffb705216f, float:-7.935202E-6)
                r4.P(r0)
                java.lang.Object r0 = r4.A()
                if (r0 != r7) goto L1cc
                com.apple.mediaservices.amsuikit.pageview.sheets.F r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.F
                r1 = r17
                r3 = r19
                r5 = r25
                r0.<init>(r5, r1, r6, r3)
                r4.t(r0)
                goto L1ce
            L1cc:
                r5 = r25
            L1ce:
                oi.a r0 = (p308oi.a) r0
                r4.J()
                com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ServiceProductViewKt r1 = com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ServiceProductViewKt.INSTANCE
                oi.q r1 = r1.getLambda$2085340354$AMSUIKit_release()
                r7 = 0
                r8 = 0
                r3 = r9
                r9 = r1
                r1 = 0
                r17 = r2
                r2 = 0
                r18 = r3
                r3 = 0
                r4 = 0
                r21 = r5
                r5 = 0
                r19 = r6
                r6 = 0
                r20 = r11
                r11 = 805306374(0x30000006, float:4.656616E-10)
                r23 = r12
                r12 = 510(0x1fe, float:7.15E-43)
                r31 = r14
                r24 = r15
                r14 = r17
                r15 = r18
                r18 = r19
                r26 = r20
                r27 = r23
                r17 = r10
                r10 = r30
                p446w0.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                r4 = r10
                S.e$l r0 = S.C2057e.f18733c
                r1 = r29
                S.z r0 = S.C2099x.a(r0, r1, r4, r14)
                long r1 = r4.m()
                int r1 = java.lang.Long.hashCode(r1)
                z0.J0 r2 = r4.q()
                O0.i r3 = O0.h.c(r13, r4)
                z0.c r5 = r4.k()
                if (r5 == 0) goto L2c3
                r4.G()
                boolean r5 = r4.g()
                if (r5 == 0) goto L237
                r4.H(r15)
            L234:
                r5 = r17
                goto L23b
            L237:
                r4.r()
                goto L234
            L23b:
                p506z0.H1.c(r0, r5, r4)
                r0 = r26
                p506z0.H1.c(r2, r0, r4)
                r14 = r31
                r0 = r27
                F9.k.e(r1, r4, r0, r4, r14)
                r15 = r24
                p506z0.H1.c(r3, r15, r4)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "aspect ratio: "
                r0.<init>(r1)
                float r1 = invoke$lambda$14$lambda$1(r21)
                float r2 = invoke$lambda$14$lambda$4(r18)
                float r1 = r1 / r2
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r20 = 0
                r1 = r22
                r22 = 0
                r2 = r1
                r1 = 0
                r5 = r2
                r2 = 0
                r6 = r5
                r4 = 0
                r7 = r6
                r6 = 0
                r8 = r7
                r7 = 0
                r9 = r8
                r8 = 0
                r11 = r9
                r9 = 0
                r12 = r11
                r11 = 0
                r13 = r12
                r12 = 0
                r15 = r13
                r13 = 0
                r16 = r15
                r15 = 0
                r17 = r16
                r16 = 0
                r18 = r17
                r17 = 0
                r19 = r18
                r18 = 0
                r21 = r19
                r19 = 0
                r23 = 0
                r24 = 262142(0x3fffe, float:3.67339E-40)
                r25 = r21
                r21 = r30
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "box aspect ratio: "
                r0.<init>(r1)
                float r1 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$ImageSizeTester$lambda$29(r25)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r1 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                r30.u()
                r30.u()
                r30.u()
                return
            L2c3:
                Nj.K.g()
                throw r16
            L2c7:
                Nj.K.g()
                throw r16
            L2cb:
                Nj.K.g()
                throw r16
        }
    }


    /* JADX INFO: renamed from: ArtworkView-UBP6k7g, reason: not valid java name */
    private static final void m382ArtworkViewUBP6k7g(long r17, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r19, p506z0.InterfaceC6988n r20, int r21) {
            r0 = r17
            r2 = r19
            r3 = r21
            r4 = -45093031(0xfffffffffd4fef59, float:-1.727456E37)
            r5 = r20
            z0.q r13 = r5.i(r4)
            r4 = r3 & 6
            if (r4 != 0) goto L1e
            boolean r4 = r13.f(r0)
            if (r4 == 0) goto L1b
            r4 = 4
            goto L1c
        L1b:
            r4 = 2
        L1c:
            r4 = r4 | r3
            goto L1f
        L1e:
            r4 = r3
        L1f:
            r5 = r3 & 48
            if (r5 != 0) goto L2f
            boolean r5 = r13.C(r2)
            if (r5 == 0) goto L2c
            r5 = 32
            goto L2e
        L2c:
            r5 = 16
        L2e:
            r4 = r4 | r5
        L2f:
            r5 = r4 & 19
            r6 = 18
            if (r5 != r6) goto L41
            boolean r5 = r13.j()
            if (r5 != 0) goto L3c
            goto L41
        L3c:
            r13.I()
            goto Lfa
        L41:
            int r5 = r4 >> 3
            r5 = r5 & 14
            int r4 = r4 << 3
            r4 = r4 & 112(0x70, float:1.57E-43)
            r4 = r4 | r5
            com.apple.mediaservices.amskit.bindings.Expected r4 = m384getArtworkToDisplayNXuqAC8(r2, r0, r13, r4)
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L108
            com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
            java.lang.Object r4 = r4.getValue()
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r5 = r4.component1()
            java.net.URL r5 = (java.net.URL) r5
            java.lang.Object r4 = r4.component2()
            O1.h r4 = (O1.h) r4
            long r6 = r4.f14399a
            O0.i$a r4 = O0.i.a.f14365a
            O0.i r6 = S.C2062f1.o(r6, r4)
            O0.e r7 = O0.c.a.f14339a
            r8 = 0
            m1.a0 r7 = S.C2076l.d(r7, r8)
            long r8 = r13.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r13.T()
            O0.i r6 = O0.h.c(r6, r13)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r11 = r13.f86139S
            if (r11 == 0) goto L95
            r13.H(r10)
            goto L98
        L95:
            r13.r()
        L98:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r10, r13)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r7, r13)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r7, r13)
            z0.E1 r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r6 = r13.y(r6)
            android.content.Context r6 = (android.content.Context) r6
            X5.g$a r7 = new X5.g$a
            r7.<init>(r6)
            D1.v r8 = new D1.v
            r9 = 8
            r8.<init>(r9)
            r7.f25808f = r8
            X5.n r7 = r7.a()
            i6.g$a r8 = new i6.g$a
            r8.<init>(r6)
            java.lang.String r5 = r5.toString()
            r8.f59616c = r5
            r5 = 1
            r8.b(r5)
            i6.g r6 = r8.a()
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.d(r4, r8)
            r12 = 0
            r14 = 3120(0xc30, float:4.372E-42)
            r4 = r5
            r5 = r6
            r6 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = 0
            r16 = 8176(0x1ff0, float:1.1457E-41)
            Y5.a.b(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r13.Y(r4)
        Lfa:
            z0.S0 r4 = r13.a0()
            if (r4 == 0) goto L11e
            com.apple.mediaservices.amsuikit.pageview.sheets.z r5 = new com.apple.mediaservices.amsuikit.pageview.sheets.z
            r5.<init>(r0, r2, r3)
            r4.f85921d = r5
            return
        L108:
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r5 == 0) goto L11f
            com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
            r4.getException()
            z0.S0 r4 = r13.a0()
            if (r4 == 0) goto L11e
            com.apple.mediaservices.amsuikit.pageview.sheets.y r5 = new com.apple.mediaservices.amsuikit.pageview.sheets.y
            r5.<init>(r0, r2, r3)
            r4.f85921d = r5
        L11e:
            return
        L11f:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    private static final kotlin.Unit ArtworkView_UBP6k7g$lambda$14$lambda$13(long r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            m382ArtworkViewUBP6k7g(r0, r2, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit ArtworkView_UBP6k7g$lambda$16(long r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            m382ArtworkViewUBP6k7g(r0, r2, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final void ImageSizeTester(p506z0.InterfaceC6988n r12, int r13) {
            r0 = 1582241296(0x5e4f1610, float:3.730533E18)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L15
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L15
        L10:
            r9.I()
            goto L171
        L15:
            com.apple.mediaservices.amskit.AMSKit$Companion r12 = com.apple.mediaservices.amskit.AMSKit.Companion
            r12.init()
            gk.z r12 = new gk.z
            r12.<init>()
            r0 = 3240(0xca8, float:4.54E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            gk.B r0 = gk.m.b(r0)
            java.lang.String r1 = "height"
            r12.b(r0, r1)
            java.lang.String r0 = "url"
            java.lang.String r2 = "https://isq11.mzstatic.com/image/thumb/9e-d0ML6exn89iw2qBKkfQ/{w}x{h}{c}.{f}"
            E1.M.q(r12, r0, r2)
            r2 = 1296(0x510, float:1.816E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            gk.B r2 = gk.m.b(r2)
            java.lang.String r3 = "width"
            r12.b(r2, r3)
            gk.y r12 = r12.a()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap$Companion r2 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion
            java.lang.String r12 = r12.toString()
            com.apple.mediaservices.amskit.bindings.Expected r12 = r2.fromJson(r12)
            java.lang.Object r12 = r12.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r12 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r12
            gk.z r4 = new gk.z
            r4.<init>()
            r5 = 3636(0xe34, float:5.095E-42)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            gk.B r5 = gk.m.b(r5)
            r4.b(r5, r1)
            java.lang.String r1 = "https://isq11.mzstatic.com/image/thumb/-0NguZBjaMNv0SbkI-GocQ/{w}x{h}{c}.{f}"
            E1.M.q(r4, r0, r1)
            r0 = 168(0xa8, float:2.35E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            gk.B r0 = gk.m.b(r0)
            r4.b(r0, r3)
            gk.y r0 = r4.a()
            java.lang.String r0 = r0.toString()
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.fromJson(r0)
            java.lang.Object r0 = r0.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r0
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r4 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork
            com.apple.mediaservices.amskit.marketing.MediaArtwork$Companion r1 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Companion
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.make(r0)
            java.lang.Object r0 = r0.getOrThrow()
            com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = (com.apple.mediaservices.amskit.marketing.MediaArtwork) r0
            com.apple.mediaservices.amskit.bindings.Expected r12 = r1.make(r12)
            java.lang.Object r12 = r12.getOrThrow()
            com.apple.mediaservices.amskit.marketing.MediaArtwork r12 = (com.apple.mediaservices.amskit.marketing.MediaArtwork) r12
            r4.<init>(r0, r12)
            r12 = 115499275(0x6e2610b, float:8.5154343E-35)
            r9.P(r12)
            z0.E1 r12 = p312p1.C5675o0.f67966h
            java.lang.Object r12 = r9.y(r12)
            O1.c r12 = (O1.c) r12
            z0.E1 r0 = p312p1.C5675o0.f67977t
            java.lang.Object r0 = r9.y(r0)
            p1.r1 r0 = (p312p1.r1) r0
            kotlin.Pair r1 = new kotlin.Pair
            long r2 = r0.a()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r5
            int r2 = (int) r2
            float r2 = r12.q1(r2)
            O1.f r3 = new O1.f
            r3.<init>(r2)
            long r5 = r0.a()
            r0 = 32
            long r5 = r5 >> r0
            int r0 = (int) r5
            float r12 = r12.q1(r0)
            O1.f r0 = new O1.f
            r0.<init>(r12)
            r1.<init>(r3, r0)
            r12 = 0
            r9.Y(r12)
            java.lang.Object r0 = r1.component1()
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
            java.lang.Object r1 = r1.component2()
            O1.f r1 = (O1.f) r1
            float r6 = r1.f14397a
            r1 = 1054951342(0x3ee147ae, float:0.44)
            float r7 = r0 * r1
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r9.P(r0)
            java.lang.Object r1 = r9.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L11f
            r1 = 500(0x1f4, float:7.0E-43)
            float r1 = (float) r1
            O1.f r3 = new O1.f
            r3.<init>(r1)
            z0.C0 r1 = C4.f.h(r3)
            r9.t(r1)
        L11f:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r3 = J3.C.d(r0, r9, r12)
            if (r3 != r2) goto L133
            O1.f r3 = new O1.f
            r3.<init>(r7)
            z0.C0 r3 = C4.f.h(r3)
            r9.t(r3)
        L133:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r0 = J3.C.d(r0, r9, r12)
            if (r0 != r2) goto L14f
            float r0 = ImageSizeTester$lambda$23(r1)
            float r2 = ImageSizeTester$lambda$26(r3)
            float r0 = r0 / r2
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            z0.C0 r0 = C4.f.h(r0)
            r9.t(r0)
        L14f:
            r5 = r0
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r9.Y(r12)
            r2 = r1
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ImageSizeTester$2 r1 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ImageSizeTester$2
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r12 = 1610156492(0x5ff909cc, float:3.5890197E19)
            r0 = 1
            H0.h r8 = H0.i.c(r12, r0, r1, r9)
            r6 = 0
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L171:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto L17e
            com.apple.mediaservices.amsuikit.pageview.sheets.w r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.w
            r0.<init>(r13)
            r12.f85921d = r0
        L17e:
            return
    }

    private static final float ImageSizeTester$lambda$23(p506z0.InterfaceC7000t0<O1.f> r0) {
            java.lang.Object r0 = r0.getValue()
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
            return r0
    }

    private static final void ImageSizeTester$lambda$24(p506z0.InterfaceC7000t0<O1.f> r1, float r2) {
            O1.f r0 = new O1.f
            r0.<init>(r2)
            r1.setValue(r0)
            return
    }

    private static final float ImageSizeTester$lambda$26(p506z0.InterfaceC7000t0<O1.f> r0) {
            java.lang.Object r0 = r0.getValue()
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
            return r0
    }

    private static final void ImageSizeTester$lambda$27(p506z0.InterfaceC7000t0<O1.f> r1, float r2) {
            O1.f r0 = new O1.f
            r0.<init>(r2)
            r1.setValue(r0)
            return
    }

    private static final float ImageSizeTester$lambda$29(p506z0.InterfaceC7000t0<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    private static final void ImageSizeTester$lambda$30(p506z0.InterfaceC7000t0<java.lang.Float> r0, float r1) {
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final kotlin.Unit ImageSizeTester$lambda$31(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            ImageSizeTester(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final void ServiceProductView(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r17, com.apple.mediaservices.amsuikit.pageview.PageViewState r18, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory> r19, p308oi.l<? super java.lang.String, kotlin.Unit> r20, p308oi.a<kotlin.Unit> r21, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r22, p506z0.InterfaceC6988n r23, int r24) {
            r1 = r17
            r2 = r18
            r0 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r12 = r24
            java.lang.String r3 = "serviceProduct"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "state"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "makeHandlerFactory"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "onNavigate"
            kotlin.jvm.internal.l.g(r9, r3)
            java.lang.String r3 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r10, r3)
            java.lang.String r3 = "onComplete"
            kotlin.jvm.internal.l.g(r11, r3)
            r3 = -50000910(0xfffffffffd050bf2, float:-1.1053084E37)
            r4 = r23
            z0.q r6 = r4.i(r3)
            r3 = r12 & 6
            if (r3 != 0) goto L44
            boolean r3 = r6.C(r1)
            if (r3 == 0) goto L41
            r3 = 4
            goto L42
        L41:
            r3 = 2
        L42:
            r3 = r3 | r12
            goto L45
        L44:
            r3 = r12
        L45:
            r4 = r12 & 48
            if (r4 != 0) goto L55
            boolean r4 = r6.C(r2)
            if (r4 == 0) goto L52
            r4 = 32
            goto L54
        L52:
            r4 = 16
        L54:
            r3 = r3 | r4
        L55:
            r4 = r12 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L65
            boolean r4 = r6.C(r0)
            if (r4 == 0) goto L62
            r4 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r4 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r4
        L65:
            r4 = r12 & 3072(0xc00, float:4.305E-42)
            r14 = 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L76
            boolean r4 = r6.C(r9)
            if (r4 == 0) goto L73
            r4 = r14
            goto L75
        L73:
            r4 = 1024(0x400, float:1.435E-42)
        L75:
            r3 = r3 | r4
        L76:
            r4 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L86
            boolean r4 = r6.C(r10)
            if (r4 == 0) goto L83
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L85
        L83:
            r4 = 8192(0x2000, float:1.148E-41)
        L85:
            r3 = r3 | r4
        L86:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r12
            if (r4 != 0) goto L97
            boolean r4 = r6.C(r11)
            if (r4 == 0) goto L94
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L96
        L94:
            r4 = 65536(0x10000, float:9.1835E-41)
        L96:
            r3 = r3 | r4
        L97:
            r4 = 74899(0x12493, float:1.04956E-40)
            r4 = r4 & r3
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r4 != r5) goto La6
            boolean r4 = r6.j()
            if (r4 != 0) goto La8
        La6:
            r4 = r3
            goto Lae
        La8:
            r6.I()
            r7 = r6
            goto L151
        Lae:
            z0.t0 r3 = r1.getDidAppear()
            r5 = r4
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r1.getPageMetricsOverlay()
            r7 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r6.P(r7)
            java.lang.Object r7 = r6.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r8) goto Lcf
            I.J0 r7 = new I.J0
            r15 = 8
            r7.<init>(r15)
            r6.t(r7)
        Lcf:
            oi.l r7 = (p308oi.l) r7
            r15 = 0
            r6.Y(r15)
            int r16 = r5 >> 3
            r15 = r16 & 14
            r15 = r15 | 3072(0xc00, float:4.305E-42)
            r16 = r8
            r8 = 0
            r13 = r15
            r15 = r5
            r5 = r7
            r7 = r13
            r13 = r16
            com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt.PageEventMetricsHandler(r2, r3, r4, r5, r6, r7, r8)
            r7 = r6
            java.lang.Object r3 = r7.A()
            if (r3 != r13) goto Lf8
            z0.S r3 = p506z0.V.f85954a
            ei.e r3 = r7.p()
            z0.e1 r3 = I.B0.f(r3, r7)
        Lf8:
            r4 = r3
            Nj.G r4 = (Nj.G) r4
            r3 = -1224400529(0xffffffffb705216f, float:-7.935202E-6)
            r7.P(r3)
            boolean r3 = r7.C(r1)
            boolean r5 = r7.C(r2)
            r3 = r3 | r5
            r5 = r15 & 7168(0x1c00, float:1.0045E-41)
            r6 = 1
            if (r5 != r14) goto L111
            r5 = r6
            goto L112
        L111:
            r5 = 0
        L112:
            r3 = r3 | r5
            boolean r5 = r7.C(r4)
            r3 = r3 | r5
            r5 = r15 & 896(0x380, float:1.256E-42)
            r8 = 256(0x100, float:3.59E-43)
            if (r5 != r8) goto L120
            r5 = r6
            goto L121
        L120:
            r5 = 0
        L121:
            r3 = r3 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r15
            r8 = 131072(0x20000, float:1.83671E-40)
            if (r5 != r8) goto L12a
            goto L12b
        L12a:
            r6 = 0
        L12b:
            r3 = r3 | r6
            java.lang.Object r5 = r7.A()
            if (r3 != 0) goto L134
            if (r5 != r13) goto L141
        L134:
            com.apple.mediaservices.amsuikit.pageview.sheets.A r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.A
            r5 = r19
            r3 = r9
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.t(r0)
            r5 = r0
        L141:
            oi.l r5 = (p308oi.l) r5
            r0 = 0
            r7.Y(r0)
            r0 = r15 & 14
            int r2 = r15 >> 9
            r2 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            ServiceProductView(r1, r10, r5, r7, r0)
        L151:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L168
            com.apple.mediaservices.amsuikit.pageview.sheets.B r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.B
            r2 = r18
            r3 = r19
            r4 = r20
            r6 = r22
            r5 = r10
            r7 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L168:
            return
    }

    private static final void ServiceProductView(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r10, p308oi.a<kotlin.Unit> r11, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action, kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -1549942019(0xffffffffa39dc2fd, float:-1.7104555E-17)
            z0.q r4 = r13.i(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L16
            boolean r13 = r4.C(r10)
            if (r13 == 0) goto L13
            r13 = 4
            goto L14
        L13:
            r13 = 2
        L14:
            r13 = r13 | r14
            goto L17
        L16:
            r13 = r14
        L17:
            r0 = r14 & 48
            r7 = 32
            if (r0 != 0) goto L28
            boolean r0 = r4.C(r11)
            if (r0 == 0) goto L25
            r0 = r7
            goto L27
        L25:
            r0 = 16
        L27:
            r13 = r13 | r0
        L28:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L38
            boolean r0 = r4.C(r12)
            if (r0 == 0) goto L35
            r0 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r0 = 128(0x80, float:1.8E-43)
        L37:
            r13 = r13 | r0
        L38:
            r0 = r13 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L4a
            boolean r0 = r4.j()
            if (r0 != 0) goto L45
            goto L4a
        L45:
            r4.I()
            goto Lec
        L4a:
            O0.i$a r0 = O0.i.a.f14365a
            java.lang.String r1 = "ServiceProductView"
            O0.i r1 = p312p1.C5651c1.a(r0, r1)
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$4 r2 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$4
            r2.<init>(r10, r12)
            r3 = 466836839(0x1bd35d67, float:3.4967382E-22)
            r8 = 1
            H0.h r3 = H0.i.c(r3, r8, r2, r4)
            r6 = 6
            r2 = 0
            r5 = 3078(0xc06, float:4.313E-42)
            S.C2093u.a(r1, r2, r3, r4, r5, r6)
            O0.e r1 = O0.c.a.f14339a
            r2 = 0
            m1.a0 r1 = S.C2076l.d(r1, r2)
            long r5 = r4.f86140T
            int r3 = java.lang.Long.hashCode(r5)
            z0.J0 r5 = r4.T()
            O0.i r0 = O0.h.c(r0, r4)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            boolean r9 = r4.f86139S
            if (r9 == 0) goto L93
            r4.H(r6)
            goto L96
        L93:
            r4.r()
        L96:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r6, r4)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r1, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r1, r3)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r4)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r1 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r0.getColorScheme(r4, r1)
            long r0 = r0.m459getWhite0d7_KjU()
            r3 = 5004770(0x4c5de2, float:7.013177E-39)
            r4.P(r3)
            r13 = r13 & 112(0x70, float:1.57E-43)
            if (r13 != r7) goto Lca
            r13 = r8
            goto Lcb
        Lca:
            r13 = r2
        Lcb:
            java.lang.Object r3 = r4.A()
            if (r13 != 0) goto Ld5
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r13) goto Lde
        Ld5:
            Sb.z r3 = new Sb.z
            r13 = 1
            r3.<init>(r13, r11)
            r4.t(r3)
        Lde:
            oi.a r3 = (p308oi.a) r3
            r4.Y(r2)
            r5 = 0
            r6 = 0
            r1 = r0
            com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt.m426ModalTopBar3JVO9M(r1, r3, r4, r5, r6)
            r4.Y(r8)
        Lec:
            z0.S0 r13 = r4.a0()
            if (r13 == 0) goto Lf9
            com.apple.mediaservices.amsuikit.pageview.sheets.x r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.x
            r0.<init>(r10, r11, r12, r14)
            r13.f85921d = r0
        Lf9:
            return
    }

    private static final kotlin.Unit ServiceProductView$lambda$1$lambda$0(gk.z r2) {
            java.lang.String r0 = "$this$PageEventMetricsHandler"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r0 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r0 = r0.getPageType()
            java.lang.String r1 = "Upsell"
            E1.M.q(r2, r0, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit ServiceProductView$lambda$4$lambda$3(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r7, com.apple.mediaservices.amsuikit.pageview.PageViewState r8, p308oi.l r9, Nj.G r10, p308oi.l r11, p308oi.l r12, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r13) {
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r13, r0)
            z0.t0 r0 = r7.getLoadingAction()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L12
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L12:
            r13.getMetricsActionType()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r13.getClickMetricsOverlay()
            S.g0 r1 = new S.g0
            r2 = 5
            r1.<init>(r13, r2)
            r8.handleClickMetricsEvent$AMSUIKit_release(r0, r1)
            boolean r0 = r13 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Link
            if (r0 == 0) goto L30
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Link r13 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Link) r13
            java.lang.String r7 = r13.getUrl()
            r9.invoke(r7)
            goto L4b
        L30:
            boolean r9 = r13 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting
            if (r9 == 0) goto L4e
            z0.t0 r9 = r7.getLoadingAction()
            r9.setValue(r13)
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2
            r6 = 0
            r5 = r7
            r1 = r8
            r3 = r11
            r4 = r12
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r10, r8, r8, r0, r7)
        L4b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L4e:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
    }

    private static final kotlin.Unit ServiceProductView$lambda$4$lambda$3$lambda$2(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r2, gk.z r3) {
            java.lang.String r0 = "$this$handleClickMetricsEvent"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r0 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r1 = r0.getActionType()
            java.lang.String r2 = r2.getMetricsActionType()
            E1.M.q(r3, r1, r2)
            java.lang.String r2 = r0.getTargetType()
            java.lang.String r1 = "button"
            E1.M.q(r3, r2, r1)
            java.lang.String r2 = r0.getPageType()
            java.lang.String r0 = "Upsell"
            E1.M.q(r3, r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit ServiceProductView$lambda$5(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r8, com.apple.mediaservices.amsuikit.pageview.PageViewState r9, p308oi.l r10, p308oi.l r11, p308oi.a r12, p308oi.l r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r14 = r14 | 1
            int r7 = com.apple.android.music.library3.librarypin.o.m(r14)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r15
            ServiceProductView(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private static final kotlin.Unit ServiceProductView$lambda$8$lambda$7$lambda$6(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit ServiceProductView$lambda$9(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r0, p308oi.a r1, p308oi.l r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            ServiceProductView(r0, r1, r2, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void TestSlider(java.lang.String r31, float r32, p425ui.b<java.lang.Float> r33, p308oi.l<? super java.lang.Float, kotlin.Unit> r34, p506z0.InterfaceC6988n r35, int r36) {
            r1 = r31
            r2 = r32
            r0 = r36
            r3 = 841173563(0x32234a3b, float:9.504727E-9)
            r4 = r35
            z0.q r9 = r4.i(r3)
            r3 = r0 & 6
            if (r3 != 0) goto L1e
            boolean r3 = r9.O(r1)
            if (r3 == 0) goto L1b
            r3 = 4
            goto L1c
        L1b:
            r3 = 2
        L1c:
            r3 = r3 | r0
            goto L1f
        L1e:
            r3 = r0
        L1f:
            r4 = r0 & 48
            r5 = 32
            if (r4 != 0) goto L30
            boolean r4 = r9.d(r2)
            if (r4 == 0) goto L2d
            r4 = r5
            goto L2f
        L2d:
            r4 = 16
        L2f:
            r3 = r3 | r4
        L30:
            r4 = r0 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L43
            r4 = r33
            boolean r6 = r9.O(r4)
            if (r6 == 0) goto L3f
            r6 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r6 = 128(0x80, float:1.8E-43)
        L41:
            r3 = r3 | r6
            goto L45
        L43:
            r4 = r33
        L45:
            r6 = r0 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L58
            r6 = r34
            boolean r7 = r9.C(r6)
            if (r7 == 0) goto L54
            r7 = 2048(0x800, float:2.87E-42)
            goto L56
        L54:
            r7 = 1024(0x400, float:1.435E-42)
        L56:
            r3 = r3 | r7
            goto L5a
        L58:
            r6 = r34
        L5a:
            r7 = r3 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r7 != r8) goto L6c
            boolean r7 = r9.j()
            if (r7 != 0) goto L67
            goto L6c
        L67:
            r9.I()
            goto L140
        L6c:
            O0.i$a r7 = O0.i.a.f14365a
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r7, r8)
            S.e$k r11 = S.C2057e.f18731a
            O0.e$b r12 = O0.c.a.f14348j
            r13 = 0
            S.a1 r11 = S.Y0.a(r11, r12, r9, r13)
            long r12 = r9.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r9.T()
            O0.i r10 = O0.h.c(r10, r9)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r15 = r9.f86139S
            if (r15 == 0) goto L9d
            r9.H(r14)
            goto La0
        L9d:
            r9.r()
        La0:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r11, r14, r9)
            o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r11, r9)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r11)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r11, r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r1)
            r10.append(r5)
            r10.append(r2)
            java.lang.String r5 = r10.toString()
            r10 = r7
            long r6 = V0.C2558y.f23308f
            r24 = 0
            r26 = 384(0x180, float:5.38E-43)
            r4 = r5
            r5 = 0
            r11 = r8
            r25 = r9
            r8 = 0
            r12 = r10
            r10 = 0
            r13 = r11
            r11 = 0
            r14 = r12
            r12 = 0
            r16 = r13
            r15 = r14
            r13 = 0
            r17 = r15
            r15 = 0
            r18 = r16
            r16 = 0
            r19 = r17
            r20 = r18
            r17 = 0
            r21 = r19
            r19 = 0
            r22 = r20
            r20 = 0
            r23 = r21
            r21 = 0
            r27 = r22
            r22 = 0
            r28 = r23
            r23 = 0
            r29 = r27
            r27 = 0
            r30 = r28
            r28 = 262138(0x3fffa, float:3.67334E-40)
            r1 = r29
            r0 = r30
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            O0.i r4 = S.C2062f1.e(r0, r1)
            int r0 = r3 >> 3
            r0 = r0 & 14
            r0 = r0 | 384(0x180, float:5.38E-43)
            int r1 = r3 >> 6
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            int r3 = r3 << 6
            r1 = r1 & r3
            r10 = r0 | r1
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = r33
            r3 = r34
            r9 = r25
            p446w0.D4.b(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = 1
            r9.Y(r0)
        L140:
            z0.S0 r6 = r9.a0()
            if (r6 == 0) goto L157
            com.apple.mediaservices.amsuikit.pageview.sheets.C r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.C
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r36
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L157:
            return
    }

    private static final kotlin.Unit TestSlider$lambda$33(java.lang.String r6, float r7, p425ui.b r8, p308oi.l r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r10 = r10 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            TestSlider(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r0, gk.z r1) {
            kotlin.Unit r0 = ServiceProductView$lambda$4$lambda$3$lambda$2(r0, r1)
            return r0
    }

    /* JADX INFO: renamed from: access$ArtworkView-UBP6k7g, reason: not valid java name */
    public static final /* synthetic */ void m383access$ArtworkViewUBP6k7g(long r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r2, p506z0.InterfaceC6988n r3, int r4) {
            m382ArtworkViewUBP6k7g(r0, r2, r3, r4)
            return
    }

    public static final /* synthetic */ float access$ImageSizeTester$lambda$23(p506z0.InterfaceC7000t0 r0) {
            float r0 = ImageSizeTester$lambda$23(r0)
            return r0
    }

    public static final /* synthetic */ void access$ImageSizeTester$lambda$24(p506z0.InterfaceC7000t0 r0, float r1) {
            ImageSizeTester$lambda$24(r0, r1)
            return
    }

    public static final /* synthetic */ float access$ImageSizeTester$lambda$26(p506z0.InterfaceC7000t0 r0) {
            float r0 = ImageSizeTester$lambda$26(r0)
            return r0
    }

    public static final /* synthetic */ void access$ImageSizeTester$lambda$27(p506z0.InterfaceC7000t0 r0, float r1) {
            ImageSizeTester$lambda$27(r0, r1)
            return
    }

    public static final /* synthetic */ float access$ImageSizeTester$lambda$29(p506z0.InterfaceC7000t0 r0) {
            float r0 = ImageSizeTester$lambda$29(r0)
            return r0
    }

    public static final /* synthetic */ void access$ImageSizeTester$lambda$30(p506z0.InterfaceC7000t0 r0, float r1) {
            ImageSizeTester$lambda$30(r0, r1)
            return
    }

    public static final /* synthetic */ void access$TestSlider(java.lang.String r0, float r1, p425ui.b r2, p308oi.l r3, p506z0.InterfaceC6988n r4, int r5) {
            TestSlider(r0, r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ java.lang.Object access$perform(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting r1, p308oi.l r2, p308oi.l r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = perform(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(gk.z r0) {
            kotlin.Unit r0 = ServiceProductView$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r0, p308oi.a r1, p308oi.l r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            kotlin.Unit r0 = ServiceProductView$lambda$9(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(p308oi.a r0) {
            kotlin.Unit r0 = ServiceProductView$lambda$8$lambda$7$lambda$6(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1, p308oi.l r2, Nj.G r3, p308oi.l r4, p308oi.l r5, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r6) {
            kotlin.Unit r0 = ServiceProductView$lambda$4$lambda$3(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = ImageSizeTester$lambda$31(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit g(long r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            kotlin.Unit r0 = ArtworkView_UBP6k7g$lambda$16(r0, r2, r3, r4, r5)
            return r0
    }

    /* JADX INFO: renamed from: getArtworkToDisplay-NXuqAC8, reason: not valid java name */
    public static final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Pair<java.net.URL, O1.h>> m384getArtworkToDisplayNXuqAC8(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r8, long r9, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "artwork"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 1023726701(0x3d04d46d, float:0.032429148)
            r11.P(r0)
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r11.y(r0)
            O1.c r0 = (O1.c) r0
            r1 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r11.P(r1)
            boolean r1 = r11.O(r8)
            r2 = r12 & 112(0x70, float:1.57E-43)
            r2 = r2 ^ 48
            r3 = 1
            r4 = 32
            if (r2 <= r4) goto L2c
            boolean r2 = r11.f(r9)
            if (r2 != 0) goto L30
        L2c:
            r12 = r12 & 48
            if (r12 != r4) goto L32
        L30:
            r12 = r3
            goto L33
        L32:
            r12 = 0
        L33:
            r12 = r12 | r1
            boolean r1 = r11.O(r0)
            r12 = r12 | r1
            java.lang.Object r1 = r11.A()
            if (r12 != 0) goto L43
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r12) goto Lfc
        L43:
            float r12 = O1.h.c(r9)
            float r1 = O1.h.b(r9)
            float r12 = r12 / r1
            com.apple.mediaservices.amskit.marketing.MediaArtwork r1 = r8.getTabletArtwork()
            if (r1 == 0) goto L7d
            r1 = 1068149419(0x3faaaaab, float:1.3333334)
            int r1 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r1 > 0) goto L5a
            goto L7d
        L5a:
            r1 = 1071877689(0x3fe38e39, float:1.7777778)
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 >= 0) goto L6b
            float r12 = O1.h.c(r9)
            float r12 = r12 / r1
            r1 = 0
            long r9 = O1.h.a(r1, r12, r3, r9)
        L6b:
            r4 = r9
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay r1 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay
            com.apple.mediaservices.amskit.marketing.MediaArtwork r2 = r8.getTabletArtwork()
            com.apple.mediaservices.amskit.marketing.MediaArtwork$CropStyle$Companion r8 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.Companion
            java.lang.String r3 = r8.m243getSpecificRectanglePE_aFsU()
            r6 = 0
            r1.<init>(r2, r3, r4, r6)
            goto L8f
        L7d:
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay r2 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay
            com.apple.mediaservices.amskit.marketing.MediaArtwork r3 = r8.getPhoneArtwork()
            com.apple.mediaservices.amskit.marketing.MediaArtwork$CropStyle$Companion r8 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.Companion
            java.lang.String r4 = r8.m245getTahomaPhoneProductPagePE_aFsU()
            r7 = 0
            r5 = r9
            r2.<init>(r3, r4, r5, r7)
            r1 = r2
        L8f:
            com.apple.mediaservices.amskit.marketing.MediaArtwork$Size r8 = new com.apple.mediaservices.amskit.marketing.MediaArtwork$Size
            long r9 = r1.getSize()
            float r9 = O1.h.b(r9)
            float r9 = r0.A1(r9)
            double r9 = (double) r9
            long r2 = r1.getSize()
            float r12 = O1.h.c(r2)
            float r12 = r0.A1(r12)
            double r2 = (double) r12
            r8.<init>(r9, r2)
            com.apple.mediaservices.amskit.marketing.MediaArtwork r9 = r1.getArtwork()
            java.lang.String r10 = r1.getCropCode()
            com.apple.mediaservices.amskit.marketing.MediaArtwork$Format$Companion r12 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Format.Companion
            java.lang.String r12 = r12.m255getPngIVk_4H0()
            r0 = 100
            byte r0 = com.apple.mediaservices.amskit.marketing.MediaArtwork.Quality.m257constructorimpl(r0)
            com.apple.mediaservices.amskit.bindings.Expected r8 = r9.m228getUrlCeUrY8(r8, r10, r12, r0)
            boolean r9 = r8 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r9 == 0) goto Le8
            com.apple.mediaservices.amskit.bindings.Expected$Success r8 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r8
            java.lang.Object r8 = r8.getValue()
            java.net.URL r8 = (java.net.URL) r8
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Pair r10 = new kotlin.Pair
            long r0 = r1.getSize()
            O1.h r12 = new O1.h
            r12.<init>(r0)
            r10.<init>(r8, r12)
            com.apple.mediaservices.amskit.bindings.Expected r8 = r9.success(r10)
        Le6:
            r1 = r8
            goto Lf9
        Le8:
            boolean r9 = r8 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r9 == 0) goto L105
            com.apple.mediaservices.amskit.bindings.Expected$Failure r8 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r8
            com.apple.mediaservices.amskit.AMSException r8 = r8.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r8 = r9.failure(r8)
            goto Le6
        Lf9:
            r11.t(r1)
        Lfc:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
            r11.J()
            r11.J()
            return r1
        L105:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
    }

    public static /* synthetic */ kotlin.Unit h(long r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            kotlin.Unit r0 = ArtworkView_UBP6k7g$lambda$14$lambda$13(r0, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(java.lang.String r0, float r1, p425ui.b r2, p308oi.l r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = TestSlider$lambda$33(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1, p308oi.l r2, p308oi.l r3, p308oi.a r4, p308oi.l r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = ServiceProductView$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    private static final java.lang.Object perform(com.apple.mediaservices.amsuikit.pageview.PageViewState r6, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting r7, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory> r8, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            boolean r0 = r7 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Buy
            if (r0 == 0) goto L24
            java.lang.Object r8 = r8.invoke(r7)
            r1 = r8
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory) r1
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Buy r7 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Buy) r7
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r7.getBuyParams()
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r3 = r7.getExternalStoreDetail()
            r0 = r6
            r4 = r9
            r5 = r10
            java.lang.Object r6 = com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt.buy(r0, r1, r2, r3, r4, r5)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L21
            return r6
        L21:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L24:
            r0 = r6
            r4 = r9
            r5 = r10
            boolean r6 = r7 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink
            if (r6 == 0) goto L48
            java.lang.Object r6 = r8.invoke(r7)
            r1 = r6
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory) r1
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink r7 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink) r7
            java.lang.String r2 = r7.getLinkParams()
            java.lang.String r3 = r7.getProductCode()
            java.lang.Object r6 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.channelLink(r0, r1, r2, r3, r4, r5)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L45
            return r6
        L45:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L48:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
    }
}
