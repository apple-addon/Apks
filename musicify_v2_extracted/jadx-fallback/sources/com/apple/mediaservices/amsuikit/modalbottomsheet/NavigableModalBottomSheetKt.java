package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a{\u0010\r\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2$\u0010\f\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aa\u0010\u0017\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a;\u0010\u0019\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0013\u001a\u00028\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0015H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!²\u0006\u000e\u0010\u001f\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"PageState", "R", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "state", "Lkotlin/Function0;", "onModalDismiss", "", "onClose", "LO0/i;", "modifier", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;", "pageView", "NavigableModalBottomSheet", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V", "", "LI/b0;", "", "sheetState", "currentPage", "onBackPressed", "Lkotlin/Function1;", "pageContent", "ModalBottomSheetNavigation", "(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;Lz0/n;II)V", "NavigationSheet", "(Ljava/lang/Comparable;Loi/q;Lz0/n;I)V", "makeSheetState", "(Lz0/n;I)LI/b0;", "NavigableModalBottomSheetPreview", "(Lz0/n;I)V", "initialState", "isDone", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NavigableModalBottomSheetKt {


    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C42692 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ O0.i $modifier;
        final /* synthetic */ p308oi.a<kotlin.Unit> $onClose;
        final /* synthetic */ p308oi.a<R> $onModalDismiss;
        final /* synthetic */ p308oi.r<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<PageState, R>, PageState, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> $pageView;
        final /* synthetic */ I.C1230b0<java.lang.Boolean> $rootSheetState;
        final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> $state;

        public C42692(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> r1, I.C1230b0<java.lang.Boolean> r2, p308oi.a<kotlin.Unit> r3, O0.i r4, p308oi.a<? extends R> r5, p308oi.r<? super com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<PageState, R>, ? super PageState, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r6) {
                r0 = this;
                r0.$state = r1
                r0.$rootSheetState = r2
                r0.$onClose = r3
                r0.$modifier = r4
                r0.$onModalDismiss = r5
                r0.$pageView = r6
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal r0, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r1, p308oi.a r2) {
                kotlin.Unit r0 = invoke$lambda$4$lambda$3$lambda$2(r0, r1, r2)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$4$lambda$3$lambda$2(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal r1, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r2, p308oi.a r3) {
                boolean r0 = r1.getEnableBackButton()
                if (r0 == 0) goto L19
                boolean r1 = r1.getAllowDismiss()
                if (r1 != 0) goto L12
                boolean r1 = r2.isLastPage()
                if (r1 != 0) goto L19
            L12:
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r2.currentModal()
                r1.popPage(r3)
            L19:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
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

        public final void invoke(p506z0.InterfaceC6988n r21, int r22) {
                r20 = this;
                r0 = r20
                r5 = r21
                r1 = r22 & 3
                r2 = 2
                if (r1 != r2) goto L14
                boolean r1 = r5.j()
                if (r1 != 0) goto L10
                goto L14
            L10:
                r5.I()
                return
            L14:
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> r1 = r0.$state
                java.util.List r1 = r1.getModals()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                I.b0<java.lang.Boolean> r8 = r0.$rootSheetState
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> r12 = r0.$state
                oi.a<kotlin.Unit> r13 = r0.$onClose
                O0.i r2 = r0.$modifier
                oi.a<R> r15 = r0.$onModalDismiss
                oi.r<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<PageState, R>, PageState, z0.n, java.lang.Integer, kotlin.Unit> r0 = r0.$pageView
                java.util.Iterator r16 = r1.iterator()
                r1 = 0
                r3 = r1
            L2e:
                boolean r4 = r16.hasNext()
                if (r4 == 0) goto L12d
                java.lang.Object r4 = r16.next()
                int r17 = r3 + 1
                if (r3 < 0) goto L128
                r10 = r4
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r10 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal) r10
                z0.D1 r4 = r10.getCurrentPage$AMSUIKit_release()
                java.lang.Object r4 = r4.getValue()
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r4 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState) r4
                r7 = -476968989(0xffffffffe39207e3, float:-5.387586E21)
                r5.P(r7)
                if (r3 != 0) goto L53
                r11 = r8
                goto L58
            L53:
                I.b0 r3 = com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.makeSheetState(r5, r1)
                r11 = r3
            L58:
                r5.J()
                z0.D1 r3 = r10.isClosing$AMSUIKit_release()
                java.lang.Object r3 = r3.getValue()
                z0.C0 r7 = r11.f6713c
                java.lang.Object r7 = r7.getValue()
                z0.C0 r9 = r11.f6712b
                java.lang.Object r9 = r9.getValue()
                r14 = -1224400529(0xffffffffb705216f, float:-7.935202E-6)
                r5.P(r14)
                boolean r14 = r5.C(r10)
                boolean r18 = r5.C(r11)
                r14 = r14 | r18
                boolean r18 = r5.O(r12)
                r14 = r14 | r18
                boolean r18 = r5.O(r13)
                r14 = r14 | r18
                java.lang.Object r1 = r5.A()
                z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
                if (r14 != 0) goto L95
                if (r1 != r6) goto L97
            L95:
                r1 = r9
                goto L9d
            L97:
                r19 = r9
                r9 = r1
                r1 = r19
                goto La6
            L9d:
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 r9 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1
                r14 = 0
                r9.<init>(r10, r11, r12, r13, r14)
                r5.t(r9)
            La6:
                oi.p r9 = (p308oi.p) r9
                r5.J()
                p506z0.V.e(r3, r7, r1, r9, r5)
                z0.D1 r1 = r10.isClosing$AMSUIKit_release()
                java.lang.Object r1 = r1.getValue()
                r3 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r5.P(r3)
                boolean r3 = r5.C(r10)
                boolean r7 = r5.C(r11)
                r3 = r3 | r7
                java.lang.Object r7 = r5.A()
                if (r3 != 0) goto Lcd
                if (r7 != r6) goto Ld6
            Lcd:
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1 r7 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1
                r3 = 0
                r7.<init>(r10, r11, r3)
                r5.t(r7)
            Ld6:
                oi.p r7 = (p308oi.p) r7
                r5.J()
                p506z0.V.g(r1, r7, r5)
                r1 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
                r5.P(r1)
                boolean r1 = r5.C(r10)
                boolean r3 = r5.O(r12)
                r1 = r1 | r3
                boolean r3 = r5.O(r15)
                r1 = r1 | r3
                java.lang.Object r3 = r5.A()
                if (r1 != 0) goto Lfa
                if (r3 != r6) goto L102
            Lfa:
                com.apple.mediaservices.amsuikit.modalbottomsheet.m r3 = new com.apple.mediaservices.amsuikit.modalbottomsheet.m
                r3.<init>(r10, r12, r15)
                r5.t(r3)
            L102:
                oi.a r3 = (p308oi.a) r3
                r5.J()
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4 r1 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4
                r1.<init>(r12, r10, r0)
                r6 = -1997755541(0xffffffff88ecab6b, float:-1.42440335E-33)
                r7 = 1
                H0.h r1 = H0.i.c(r6, r7, r1, r5)
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 0
                r9 = r4
                r4 = r1
                r1 = r9
                r9 = r0
                r0 = r11
                r10 = 0
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.ModalBottomSheetNavigation(r0, r1, r2, r3, r4, r5, r6, r7)
                r5 = r21
                r0 = r9
                r1 = r10
                r3 = r17
                goto L2e
            L128:
                p042bi.o.z()
                r3 = 0
                throw r3
            L12d:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        public static final com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.AnonymousClass1 INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1 r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1
                r0.<init>()
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.AnonymousClass1.INSTANCE = r0
                return
        }

        public AnonymousClass1() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a() {
                kotlin.Unit r0 = invoke$lambda$8$lambda$5$lambda$4()
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(p506z0.InterfaceC7000t0 r0) {
                kotlin.Unit r0 = invoke$lambda$8$lambda$7$lambda$6(r0)
                return r0
        }

        private static final boolean invoke$lambda$8$lambda$2(p506z0.InterfaceC7000t0<java.lang.Boolean> r0) {
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        private static final void invoke$lambda$8$lambda$3(p506z0.InterfaceC7000t0<java.lang.Boolean> r0, boolean r1) {
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.setValue(r1)
                return
        }

        private static final kotlin.Unit invoke$lambda$8$lambda$5$lambda$4() {
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        private static final kotlin.Unit invoke$lambda$8$lambda$7$lambda$6(p506z0.InterfaceC7000t0 r1) {
                r0 = 1
                invoke$lambda$8$lambda$3(r1, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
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

        public final void invoke(p506z0.InterfaceC6988n r28, int r29) {
                r27 = this;
                r5 = r28
                int r0 = r5.b()
                r1 = r29 & 3
                r2 = 2
                if (r1 != r2) goto L16
                boolean r1 = r5.j()
                if (r1 != 0) goto L12
                goto L16
            L12:
                r5.I()
                return
            L16:
                O0.i$a r1 = O0.i.a.f14365a
                O0.e r2 = O0.c.a.f14339a
                r3 = 0
                m1.a0 r2 = S.C2076l.d(r2, r3)
                long r3 = r5.m()
                int r3 = java.lang.Long.hashCode(r3)
                z0.J0 r4 = r5.q()
                O0.i r6 = O0.h.c(r1, r5)
                o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
                r7.getClass()
                o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r8 = r5.k()
                if (r8 == 0) goto L14a
                r5.G()
                boolean r8 = r5.g()
                if (r8 == 0) goto L49
                r5.H(r7)
                goto L4c
            L49:
                r5.r()
            L4c:
                o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r2, r7, r5)
                o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r4, r2, r5)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
                o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r5, r2, r3)
                o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r5, r2)
                o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r6, r2, r5)
                r2 = 1455915040(0x56c78020, float:1.0967655E14)
                r5.P(r2)
                r2 = 1849434622(0x6e3c21fe, float:1.4556069E28)
                r5.P(r2)
                java.lang.Object r3 = r5.A()
                z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
                r6 = 1
                if (r3 != r4) goto L92
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r7 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State r8 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State
                r8.<init>(r6, r6)
                r10 = 0
                r11 = 0
                r9 = 0
                r12 = 14
                r13 = 0
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r5.t(r7)
                r3 = r7
            L92:
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r3 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState) r3
                java.lang.Object r7 = A.b.c(r5, r2)
                if (r7 != r4) goto La3
                java.lang.Boolean r7 = java.lang.Boolean.FALSE
                z0.C0 r7 = C4.f.h(r7)
                r5.t(r7)
            La3:
                z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
                r5.J()
                r8 = 1986630132(0x766991f4, float:1.18434126E33)
                r5.P(r8)
                boolean r8 = invoke$lambda$8$lambda$2(r7)
                if (r8 == 0) goto Lfa
                r20 = 0
                r22 = 6
                r1 = r0
                java.lang.String r0 = "Done"
                r2 = r1
                r1 = 0
                r4 = r2
                r2 = 0
                r6 = r4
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
                r21 = r28
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                r5 = r21
                r1 = r25
                r5.n(r1)
                return
            Lfa:
                r5.J()
                r0 = 1065353216(0x3f800000, float:1.0)
                O0.i r0 = S.C2062f1.d(r1, r0)
                r5.P(r2)
                java.lang.Object r1 = r5.A()
                if (r1 != r4) goto L114
                com.apple.mediaservices.amsuikit.modalbottomsheet.n r1 = new com.apple.mediaservices.amsuikit.modalbottomsheet.n
                r1.<init>()
                r5.t(r1)
            L114:
                oi.a r1 = (p308oi.a) r1
                r2 = 5004770(0x4c5de2, float:7.013177E-39)
                java.lang.Object r2 = A.b.c(r5, r2)
                if (r2 != r4) goto L127
                com.apple.mediaservices.amsuikit.modalbottomsheet.o r2 = new com.apple.mediaservices.amsuikit.modalbottomsheet.o
                r2.<init>(r7)
                r5.t(r2)
            L127:
                oi.a r2 = (p308oi.a) r2
                r5.J()
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3 r4 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3
                r4.<init>(r3)
                r7 = -1287692348(0xffffffffb33f5fc4, float:-4.455775E-8)
                H0.h r4 = H0.i.c(r7, r6, r4, r5)
                r6 = 28086(0x6db6, float:3.9357E-41)
                r7 = 0
                r26 = r3
                r3 = r0
                r0 = r26
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheet(r0, r1, r2, r3, r4, r5, r6, r7)
                r28.J()
                r28.u()
                return
            L14a:
                Nj.K.g()
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\"\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"com/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State", "", "modalNumber", "", "pageNumber", "<init>", "(II)V", "getModalNumber", "()I", "getPageNumber", "component1", "component2", "copy", "(II)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State;", "equals", "", "other", "hashCode", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class State {
        private final int modalNumber;
        private final int pageNumber;

        public State(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.modalNumber = r1
                r0.pageNumber = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State copy$default(com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State r0, int r1, int r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                int r1 = r0.modalNumber
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                int r2 = r0.pageNumber
            Lc:
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State r0 = r0.copy(r1, r2)
                return r0
        }

        public final int component1() {
                r0 = this;
                int r0 = r0.modalNumber
                return r0
        }

        public final int component2() {
                r0 = this;
                int r0 = r0.pageNumber
                return r0
        }

        public final com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State copy(int r1, int r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State r5 = (com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State) r5
                int r1 = r4.modalNumber
                int r3 = r5.modalNumber
                if (r1 == r3) goto L13
                return r2
            L13:
                int r4 = r4.pageNumber
                int r5 = r5.pageNumber
                if (r4 == r5) goto L1a
                return r2
            L1a:
                return r0
        }

        public final int getModalNumber() {
                r0 = this;
                int r0 = r0.modalNumber
                return r0
        }

        public final int getPageNumber() {
                r0 = this;
                int r0 = r0.pageNumber
                return r0
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.modalNumber
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 * 31
                int r1 = r1.pageNumber
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "State(modalNumber="
                r0.<init>(r1)
                int r1 = r2.modalNumber
                r0.append(r1)
                java.lang.String r1 = ", pageNumber="
                r0.append(r1)
                int r2 = r2.pageNumber
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }


    public static final <PageState extends java.lang.Comparable<? super PageState>> void ModalBottomSheetNavigation(I.C1230b0<java.lang.Boolean> r8, PageState r9, O0.i r10, p308oi.a<kotlin.Unit> r11, p308oi.q<? super PageState, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            java.lang.String r0 = "sheetState"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "currentPage"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onBackPressed"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "pageContent"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = 1661175869(0x6303883d, float:2.4263405E21)
            z0.q r5 = r13.i(r0)
            r13 = r15 & 1
            if (r13 == 0) goto L22
            r13 = r14 | 6
            goto L3b
        L22:
            r13 = r14 & 6
            if (r13 != 0) goto L3a
            r13 = r14 & 8
            if (r13 != 0) goto L2f
            boolean r13 = r5.O(r8)
            goto L33
        L2f:
            boolean r13 = r5.C(r8)
        L33:
            if (r13 == 0) goto L37
            r13 = 4
            goto L38
        L37:
            r13 = 2
        L38:
            r13 = r13 | r14
            goto L3b
        L3a:
            r13 = r14
        L3b:
            r0 = r15 & 2
            if (r0 == 0) goto L42
            r13 = r13 | 48
            goto L5b
        L42:
            r0 = r14 & 48
            if (r0 != 0) goto L5b
            r0 = r14 & 64
            if (r0 != 0) goto L4f
            boolean r0 = r5.O(r9)
            goto L53
        L4f:
            boolean r0 = r5.C(r9)
        L53:
            if (r0 == 0) goto L58
            r0 = 32
            goto L5a
        L58:
            r0 = 16
        L5a:
            r13 = r13 | r0
        L5b:
            r0 = r15 & 4
            if (r0 == 0) goto L62
            r13 = r13 | 384(0x180, float:5.38E-43)
            goto L72
        L62:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L72
            boolean r1 = r5.O(r10)
            if (r1 == 0) goto L6f
            r1 = 256(0x100, float:3.59E-43)
            goto L71
        L6f:
            r1 = 128(0x80, float:1.8E-43)
        L71:
            r13 = r13 | r1
        L72:
            r1 = r15 & 8
            r2 = 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L7b
            r13 = r13 | 3072(0xc00, float:4.305E-42)
            goto L8a
        L7b:
            r1 = r14 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L8a
            boolean r1 = r5.C(r11)
            if (r1 == 0) goto L87
            r1 = r2
            goto L89
        L87:
            r1 = 1024(0x400, float:1.435E-42)
        L89:
            r13 = r13 | r1
        L8a:
            r1 = r15 & 16
            if (r1 == 0) goto L91
            r13 = r13 | 24576(0x6000, float:3.4438E-41)
            goto La1
        L91:
            r1 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto La1
            boolean r1 = r5.C(r12)
            if (r1 == 0) goto L9e
            r1 = 16384(0x4000, float:2.2959E-41)
            goto La0
        L9e:
            r1 = 8192(0x2000, float:1.148E-41)
        La0:
            r13 = r13 | r1
        La1:
            r1 = r13 & 9363(0x2493, float:1.312E-41)
            r3 = 9362(0x2492, float:1.3119E-41)
            if (r1 != r3) goto Lb3
            boolean r1 = r5.j()
            if (r1 != 0) goto Lae
            goto Lb3
        Lae:
            r5.I()
            r1 = r8
            goto Lfa
        Lb3:
            if (r0 == 0) goto Lb7
            O0.i$a r10 = O0.i.a.f14365a
        Lb7:
            r3 = r10
            r10 = 5004770(0x4c5de2, float:7.013177E-39)
            r5.P(r10)
            r10 = r13 & 7168(0x1c00, float:1.0045E-41)
            r0 = 0
            r1 = 1
            if (r10 != r2) goto Lc6
            r10 = r1
            goto Lc7
        Lc6:
            r10 = r0
        Lc7:
            java.lang.Object r2 = r5.A()
            if (r10 != 0) goto Ld1
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r10) goto Lda
        Ld1:
            cb.t0 r2 = new cb.t0
            r10 = 1
            r2.<init>(r10, r11)
            r5.t(r2)
        Lda:
            oi.a r2 = (p308oi.a) r2
            r5.Y(r0)
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2 r10 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2
            r10.<init>(r9, r13, r12)
            r0 = 1880972387(0x701d5c63, float:1.9480334E29)
            H0.h r4 = H0.i.c(r0, r1, r10, r5)
            r10 = r13 & 14
            r0 = 3072(0xc00, float:4.305E-42)
            r10 = r10 | r0
            r13 = r13 & 896(0x380, float:1.256E-42)
            r6 = r10 | r13
            r7 = 0
            r1 = r8
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.BottomSheet(r1, r2, r3, r4, r5, r6, r7)
            r10 = r3
        Lfa:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L10c
            com.apple.mediaservices.amsuikit.modalbottomsheet.k r8 = new com.apple.mediaservices.amsuikit.modalbottomsheet.k
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r1
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r0.f85921d = r8
        L10c:
            return
    }

    private static final kotlin.Unit ModalBottomSheetNavigation$lambda$3$lambda$2(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit ModalBottomSheetNavigation$lambda$4(I.C1230b0 r8, java.lang.Comparable r9, O0.i r10, p308oi.a r11, p308oi.q r12, int r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r13 = r13 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r13)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r14
            r5 = r15
            ModalBottomSheetNavigation(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public static final <PageState, R> void NavigableModalBottomSheet(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> r8, p308oi.a<? extends R> r9, p308oi.a<kotlin.Unit> r10, O0.i r11, p308oi.r<? super com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<PageState, R>, ? super PageState, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onModalDismiss"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onClose"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "pageView"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = 894591851(0x3552636b, float:7.837577E-7)
            z0.q r13 = r13.i(r0)
            r0 = r15 & 1
            if (r0 == 0) goto L22
            r0 = r14 | 6
            goto L32
        L22:
            r0 = r14 & 6
            if (r0 != 0) goto L31
            boolean r0 = r13.O(r8)
            if (r0 == 0) goto L2e
            r0 = 4
            goto L2f
        L2e:
            r0 = 2
        L2f:
            r0 = r0 | r14
            goto L32
        L31:
            r0 = r14
        L32:
            r1 = r15 & 2
            if (r1 == 0) goto L39
            r0 = r0 | 48
            goto L49
        L39:
            r1 = r14 & 48
            if (r1 != 0) goto L49
            boolean r1 = r13.C(r9)
            if (r1 == 0) goto L46
            r1 = 32
            goto L48
        L46:
            r1 = 16
        L48:
            r0 = r0 | r1
        L49:
            r1 = r15 & 4
            if (r1 == 0) goto L50
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L60
        L50:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L60
            boolean r1 = r13.C(r10)
            if (r1 == 0) goto L5d
            r1 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r1 = 128(0x80, float:1.8E-43)
        L5f:
            r0 = r0 | r1
        L60:
            r1 = r15 & 8
            if (r1 == 0) goto L67
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L77
        L67:
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L77
            boolean r2 = r13.O(r11)
            if (r2 == 0) goto L74
            r2 = 2048(0x800, float:2.87E-42)
            goto L76
        L74:
            r2 = 1024(0x400, float:1.435E-42)
        L76:
            r0 = r0 | r2
        L77:
            r2 = r15 & 16
            if (r2 == 0) goto L7e
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            goto L8e
        L7e:
            r2 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L8e
            boolean r2 = r13.C(r12)
            if (r2 == 0) goto L8b
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L8d
        L8b:
            r2 = 8192(0x2000, float:1.148E-41)
        L8d:
            r0 = r0 | r2
        L8e:
            r0 = r0 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r2) goto La0
            boolean r0 = r13.j()
            if (r0 != 0) goto L9b
            goto La0
        L9b:
            r13.I()
            r4 = r11
            goto Lde
        La0:
            if (r1 == 0) goto La4
            O0.i$a r11 = O0.i.a.f14365a
        La4:
            r4 = r11
            java.util.List r11 = r8.getModals()
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto Lc3
            z0.S0 r11 = r13.a0()
            if (r11 == 0) goto Lf1
            com.apple.mediaservices.amsuikit.modalbottomsheet.h r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.h
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.f85921d = r0
            return
        Lc3:
            r11 = 0
            I.b0 r2 = makeSheetState(r13, r11)
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2 r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2
            r1 = r8
            r5 = r9
            r3 = r10
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11 = 222967103(0xd4a353f, float:6.231015E-31)
            r1 = 1
            H0.h r11 = H0.i.c(r11, r1, r0, r13)
            r0 = 48
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(r2, r11, r13, r0)
        Lde:
            z0.S0 r11 = r13.a0()
            if (r11 == 0) goto Lf1
            com.apple.mediaservices.amsuikit.modalbottomsheet.i r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.i
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.f85921d = r0
        Lf1:
            return
    }

    private static final kotlin.Unit NavigableModalBottomSheet$lambda$0(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r8, p308oi.a r9, p308oi.a r10, O0.i r11, p308oi.r r12, int r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r13 = r13 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r13)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r14
            r5 = r15
            NavigableModalBottomSheet(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private static final kotlin.Unit NavigableModalBottomSheet$lambda$1(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r8, p308oi.a r9, p308oi.a r10, O0.i r11, p308oi.r r12, int r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r13 = r13 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r13)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r14
            r5 = r15
            NavigableModalBottomSheet(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private static final void NavigableModalBottomSheetPreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = 1859277901(0x6ed2544d, float:3.2546883E28)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L2b
        L14:
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1 r12 = com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.AnonymousClass1.INSTANCE
            r0 = 315149329(0x12c8cc11, float:1.2672081E-27)
            r1 = 0
            H0.h r8 = H0.i.c(r0, r1, r12, r9)
            r6 = 0
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L2b:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto L38
            com.apple.mediaservices.amsuikit.modalbottomsheet.j r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.j
            r0.<init>(r13)
            r12.f85921d = r0
        L38:
            return
    }

    private static final kotlin.Unit NavigableModalBottomSheetPreview$lambda$15(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            NavigableModalBottomSheetPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final <PageState extends java.lang.Comparable<? super PageState>> void NavigationSheet(PageState r9, p308oi.q<? super PageState, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "currentPage"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "pageContent"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -535615286(0xffffffffe01328ca, float:-4.241579E19)
            z0.q r6 = r11.i(r0)
            r11 = r12 & 6
            if (r11 != 0) goto L29
            r11 = r12 & 8
            if (r11 != 0) goto L1e
            boolean r11 = r6.O(r9)
            goto L22
        L1e:
            boolean r11 = r6.C(r9)
        L22:
            if (r11 == 0) goto L26
            r11 = 4
            goto L27
        L26:
            r11 = 2
        L27:
            r11 = r11 | r12
            goto L2a
        L29:
            r11 = r12
        L2a:
            r0 = r12 & 48
            if (r0 != 0) goto L3a
            boolean r0 = r6.C(r10)
            if (r0 == 0) goto L37
            r0 = 32
            goto L39
        L37:
            r0 = 16
        L39:
            r11 = r11 | r0
        L3a:
            r0 = r11 & 19
            r1 = 18
            if (r0 != r1) goto L4c
            boolean r0 = r6.j()
            if (r0 != 0) goto L47
            goto L4c
        L47:
            r6.I()
            r1 = r9
            goto L8e
        L4c:
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.d(r0, r1)
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r6.P(r0)
            java.lang.Object r0 = r6.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L6b
            Q7.c r0 = new Q7.c
            r1 = 1
            r0.<init>(r1)
            r6.t(r0)
        L6b:
            r3 = r0
            oi.p r3 = (p308oi.p) r3
            r0 = 0
            r6.Y(r0)
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigationSheet$2 r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigationSheet$2
            r0.<init>(r10, r11)
            r1 = 367391078(0x15e5f166, float:9.287322E-26)
            r4 = 1
            H0.h r5 = H0.i.c(r1, r4, r0, r6)
            r0 = r11 & 8
            r0 = r0 | 25008(0x61b0, float:3.5044E-41)
            r11 = r11 & 14
            r7 = r0 | r11
            r8 = 8
            r4 = 0
            r1 = r9
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt.AnimatedPageContent(r1, r2, r3, r4, r5, r6, r7, r8)
        L8e:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L9c
            com.apple.mediaservices.amsuikit.modalbottomsheet.l r11 = new com.apple.mediaservices.amsuikit.modalbottomsheet.l
            r0 = 0
            r11.<init>(r12, r0, r1, r10)
            r9.f85921d = r11
        L9c:
            return
    }

    private static final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec NavigationSheet$lambda$6$lambda$5(java.lang.Comparable r1, java.lang.Comparable r2) {
            java.lang.String r0 = "initialState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "targetState"
            kotlin.jvm.internal.l.g(r2, r0)
            int r1 = r1.compareTo(r2)
            if (r1 >= 0) goto L13
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Forward r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Forward.INSTANCE
            return r1
        L13:
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Back r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Back.INSTANCE
            return r1
    }

    private static final kotlin.Unit NavigationSheet$lambda$7(java.lang.Comparable r0, p308oi.q r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            NavigationSheet(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ p506z0.InterfaceC7000t0 a() {
            z0.t0 r0 = makeSheetState$lambda$9$lambda$8()
            return r0
    }

    public static final /* synthetic */ void access$makeSheetState$lambda$11(p506z0.InterfaceC7000t0 r0, boolean r1) {
            makeSheetState$lambda$11(r0, r1)
            return
    }

    public static /* synthetic */ kotlin.Unit b(I.C1230b0 r0, java.lang.Comparable r1, O0.i r2, p308oi.a r3, p308oi.q r4, int r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = ModalBottomSheetNavigation$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(java.lang.Comparable r0, p308oi.q r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = NavigationSheet$lambda$7(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r0, p308oi.a r1, p308oi.a r2, O0.i r3, p308oi.r r4, int r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = NavigableModalBottomSheet$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r0, p308oi.a r1, p308oi.a r2, O0.i r3, p308oi.r r4, int r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = NavigableModalBottomSheet$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = NavigableModalBottomSheetPreview$lambda$15(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec g(java.lang.Comparable r0, java.lang.Comparable r1) {
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r0 = NavigationSheet$lambda$6$lambda$5(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(p308oi.a r0) {
            kotlin.Unit r0 = ModalBottomSheetNavigation$lambda$3$lambda$2(r0)
            return r0
    }

    public static final I.C1230b0<java.lang.Boolean> makeSheetState(p506z0.InterfaceC6988n r5, int r6) {
            r6 = -1613607879(0xffffffff9fd24c39, float:-8.906456E-20)
            r5.P(r6)
            r6 = 0
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r5.P(r0)
            java.lang.Object r1 = r5.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L20
            V.b0 r1 = new V.b0
            r3 = 4
            r1.<init>(r3)
            r5.t(r1)
        L20:
            oi.a r1 = (p308oi.a) r1
            r5.J()
            r3 = 48
            java.lang.Object r6 = L0.d.d(r6, r1, r5, r3)
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            r5.P(r0)
            java.lang.Object r0 = r5.A()
            if (r0 != r2) goto L4b
            I.b0 r0 = new I.b0
            boolean r1 = makeSheetState$lambda$10(r6)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.<init>(r1)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.I(r1)
            r5.t(r0)
        L4b:
            I.b0 r0 = (I.C1230b0) r0
            r5.J()
            z0.C0 r1 = r0.f6713c
            java.lang.Object r1 = r1.getValue()
            r3 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r5.P(r3)
            boolean r3 = r5.C(r0)
            boolean r4 = r5.O(r6)
            r3 = r3 | r4
            java.lang.Object r4 = r5.A()
            if (r3 != 0) goto L6d
            if (r4 != r2) goto L76
        L6d:
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1 r4 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1
            r2 = 0
            r4.<init>(r0, r6, r2)
            r5.t(r4)
        L76:
            oi.p r4 = (p308oi.p) r4
            r5.J()
            p506z0.V.g(r1, r4, r5)
            r5.J()
            return r0
    }

    private static final boolean makeSheetState$lambda$10(p506z0.InterfaceC7000t0<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void makeSheetState$lambda$11(p506z0.InterfaceC7000t0<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final p506z0.InterfaceC7000t0 makeSheetState$lambda$9$lambda$8() {
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            return r0
    }
}
