package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u000f\u001aC\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"", "text", "Lkotlin/Function0;", "", "onDismiss", "LO0/i;", "modifier", "AppleDialog", "(Ljava/lang/String;Loi/a;LO0/i;Lz0/n;II)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "dialogRequest", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "onComplete", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;Lz0/n;II)V", "LS1/H;", "properties", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "dialogAction", "onClick", "DialogActionButton", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V", "AppleDialogPreview", "(Lz0/n;I)V", "AppleDialogPreviewTextFields", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppleDialogKt {



    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p308oi.a<kotlin.Unit> $onDismiss;

        public AnonymousClass2(p308oi.a<kotlin.Unit> r1) {
                r0 = this;
                r0.$onDismiss = r1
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

        public final void invoke(p506z0.InterfaceC6988n r12, int r13) {
                r11 = this;
                r13 = r13 & 3
                r0 = 2
                if (r13 != r0) goto L10
                boolean r13 = r12.j()
                if (r13 != 0) goto Lc
                goto L10
            Lc:
                r12.I()
                return
            L10:
                r13 = 5004770(0x4c5de2, float:7.013177E-39)
                r12.P(r13)
                oi.a<kotlin.Unit> r13 = r11.$onDismiss
                boolean r13 = r12.O(r13)
                oi.a<kotlin.Unit> r11 = r11.$onDismiss
                java.lang.Object r0 = r12.A()
                if (r13 != 0) goto L28
                z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r13) goto L30
            L28:
                com.apple.mediaservices.amsuikit.ui.components.h r0 = new com.apple.mediaservices.amsuikit.ui.components.h
                r0.<init>(r11)
                r12.t(r0)
            L30:
                r1 = r0
                oi.a r1 = (p308oi.a) r1
                r12.J()
                com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt r11 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt.INSTANCE
                oi.q r7 = r11.m420getLambda$238106383$AMSUIKit_release()
                r5 = 0
                r6 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r9 = 805306368(0x30000000, float:4.656613E-10)
                r10 = 510(0x1fe, float:7.15E-43)
                r8 = r12
                p446w0.L.c(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return
        }
    }


    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$8, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass8 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p308oi.l<com.apple.mediaservices.amskit.dialoghandling.DialogAction, kotlin.Unit> $doComplete;
        final /* synthetic */ java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> $normalButtons;

        public AnonymousClass8(java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> r1, p308oi.l<? super com.apple.mediaservices.amskit.dialoghandling.DialogAction, kotlin.Unit> r2) {
                r0 = this;
                r0.$normalButtons = r1
                r0.$doComplete = r2
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p308oi.l r0, com.apple.mediaservices.amskit.dialoghandling.DialogAction r1) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0, r1)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(p308oi.l r0, com.apple.mediaservices.amskit.dialoghandling.DialogAction r1) {
                r0.invoke(r1)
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

        public final void invoke(p506z0.InterfaceC6988n r5, int r6) {
                r4 = this;
                r6 = r6 & 3
                r0 = 2
                if (r6 != r0) goto L10
                boolean r6 = r5.j()
                if (r6 != 0) goto Lc
                goto L10
            Lc:
                r5.I()
                return
            L10:
                java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> r6 = r4.$normalButtons
                java.util.Iterator r6 = r6.iterator()
            L16:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L51
                java.lang.Object r0 = r6.next()
                com.apple.mediaservices.amskit.dialoghandling.DialogAction r0 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction) r0
                r1 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r5.P(r1)
                oi.l<com.apple.mediaservices.amskit.dialoghandling.DialogAction, kotlin.Unit> r1 = r4.$doComplete
                boolean r1 = r5.O(r1)
                boolean r2 = r5.C(r0)
                r1 = r1 | r2
                oi.l<com.apple.mediaservices.amskit.dialoghandling.DialogAction, kotlin.Unit> r2 = r4.$doComplete
                java.lang.Object r3 = r5.A()
                if (r1 != 0) goto L3f
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r1) goto L47
            L3f:
                com.apple.mediaservices.amsuikit.ui.components.i r3 = new com.apple.mediaservices.amsuikit.ui.components.i
                r3.<init>(r2, r0)
                r5.t(r3)
            L47:
                oi.a r3 = (p308oi.a) r3
                r5.J()
                r1 = 0
                com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.access$DialogActionButton(r0, r3, r5, r1)
                goto L16
            L51:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$9, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass9 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> $cancelButtons;
        final /* synthetic */ p308oi.l<com.apple.mediaservices.amskit.dialoghandling.DialogAction, kotlin.Unit> $doComplete;

        public AnonymousClass9(java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> r1, p308oi.l<? super com.apple.mediaservices.amskit.dialoghandling.DialogAction, kotlin.Unit> r2) {
                r0 = this;
                r0.$cancelButtons = r1
                r0.$doComplete = r2
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p308oi.l r0, com.apple.mediaservices.amskit.dialoghandling.DialogAction r1) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0, r1)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(p308oi.l r0, com.apple.mediaservices.amskit.dialoghandling.DialogAction r1) {
                r0.invoke(r1)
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

        public final void invoke(p506z0.InterfaceC6988n r5, int r6) {
                r4 = this;
                r6 = r6 & 3
                r0 = 2
                if (r6 != r0) goto L10
                boolean r6 = r5.j()
                if (r6 != 0) goto Lc
                goto L10
            Lc:
                r5.I()
                return
            L10:
                java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> r6 = r4.$cancelButtons
                java.util.Iterator r6 = r6.iterator()
            L16:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L51
                java.lang.Object r0 = r6.next()
                com.apple.mediaservices.amskit.dialoghandling.DialogAction r0 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction) r0
                r1 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r5.P(r1)
                oi.l<com.apple.mediaservices.amskit.dialoghandling.DialogAction, kotlin.Unit> r1 = r4.$doComplete
                boolean r1 = r5.O(r1)
                boolean r2 = r5.C(r0)
                r1 = r1 | r2
                oi.l<com.apple.mediaservices.amskit.dialoghandling.DialogAction, kotlin.Unit> r2 = r4.$doComplete
                java.lang.Object r3 = r5.A()
                if (r1 != 0) goto L3f
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r1) goto L47
            L3f:
                com.apple.mediaservices.amsuikit.ui.components.j r3 = new com.apple.mediaservices.amsuikit.ui.components.j
                r3.<init>(r2, r0)
                r5.t(r3)
            L47:
                oi.a r3 = (p308oi.a) r3
                r5.J()
                r1 = 0
                com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.access$DialogActionButton(r0, r3, r5, r1)
                goto L16
            L51:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogRequest $dialogRequest;

        public AnonymousClass1(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1) {
                r0 = this;
                r0.$dialogRequest = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.bindings.Expected r0) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(com.apple.mediaservices.amskit.bindings.Expected r1) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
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

        public final void invoke(p506z0.InterfaceC6988n r7, int r8) {
                r6 = this;
                r8 = r8 & 3
                r0 = 2
                if (r8 != r0) goto L10
                boolean r8 = r7.j()
                if (r8 != 0) goto Lc
                goto L10
            Lc:
                r7.I()
                return
            L10:
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = r6.$dialogRequest
                r6 = 1849434622(0x6e3c21fe, float:1.4556069E28)
                r7.P(r6)
                java.lang.Object r6 = r7.A()
                z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
                if (r6 != r8) goto L28
                com.apple.mediaservices.amsuikit.ui.components.k r6 = new com.apple.mediaservices.amsuikit.ui.components.k
                r6.<init>()
                r7.t(r6)
            L28:
                r1 = r6
                oi.l r1 = (p308oi.l) r1
                r7.J()
                r5 = 4
                r2 = 0
                r4 = 48
                r3 = r7
                com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog(r0, r1, r2, r3, r4, r5)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreviewTextFields$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C43401 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogRequest $dialogRequest;
        final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> $resultDisplay;
        final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> $showDialog;

        public C43401(p506z0.InterfaceC7000t0<java.lang.Boolean> r1, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2, p506z0.InterfaceC7000t0<java.lang.String> r3) {
                r0 = this;
                r0.$showDialog = r1
                r0.$dialogRequest = r2
                r0.$resultDisplay = r3
                r0.<init>()
                return
        }

        public static /* synthetic */ java.lang.CharSequence a(java.lang.String r0) {
                java.lang.CharSequence r0 = invoke$lambda$5$lambda$2$lambda$1$lambda$0(r0)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(p506z0.InterfaceC7000t0 r0) {
                kotlin.Unit r0 = invoke$lambda$5$lambda$4$lambda$3(r0)
                return r0
        }

        public static /* synthetic */ kotlin.Unit c(p506z0.InterfaceC7000t0 r0, p506z0.InterfaceC7000t0 r1, com.apple.mediaservices.amskit.bindings.Expected r2) {
                kotlin.Unit r0 = invoke$lambda$5$lambda$2$lambda$1(r0, r1, r2)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$5$lambda$2$lambda$1(p506z0.InterfaceC7000t0 r8, p506z0.InterfaceC7000t0 r9, com.apple.mediaservices.amskit.bindings.Expected r10) {
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r10 = r10.getOrNull()
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r10 = (com.apple.mediaservices.amskit.dialoghandling.DialogResult) r10
                r0 = 0
                if (r10 == 0) goto L19
                com.apple.mediaservices.amskit.dialoghandling.DialogAction r1 = r10.getSelectedAction()
                if (r1 == 0) goto L19
                java.lang.String r1 = r1.getTitle()
                goto L1a
            L19:
                r1 = r0
            L1a:
                if (r10 == 0) goto L34
                java.util.List r10 = r10.getTextFields()
                if (r10 == 0) goto L34
                r2 = r10
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                com.apple.mediaservices.amsuikit.ui.components.l r6 = new com.apple.mediaservices.amsuikit.ui.components.l
                r6.<init>()
                r4 = 0
                r5 = 0
                java.lang.String r3 = "\n"
                r7 = 30
                java.lang.String r0 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            L34:
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                java.lang.String r2 = "button="
                r10.<init>(r2)
                r10.append(r1)
                java.lang.String r1 = "\nfields:\n"
                r10.append(r1)
                r10.append(r0)
                java.lang.String r10 = r10.toString()
                r8.setValue(r10)
                java.lang.Boolean r8 = java.lang.Boolean.FALSE
                r9.setValue(r8)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }

        private static final java.lang.CharSequence invoke$lambda$5$lambda$2$lambda$1$lambda$0(java.lang.String r2) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "\""
                r0.<init>(r1)
                r0.append(r2)
                r2 = 34
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        private static final kotlin.Unit invoke$lambda$5$lambda$4$lambda$3(p506z0.InterfaceC7000t0 r1) {
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                r1.setValue(r0)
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

        public final void invoke(p506z0.InterfaceC6988n r26, int r27) {
                r25 = this;
                r0 = r25
                r3 = r26
                r1 = r27 & 3
                r2 = 2
                if (r1 != r2) goto L14
                boolean r1 = r3.j()
                if (r1 != 0) goto L10
                goto L14
            L10:
                r3.I()
                return
            L14:
                z0.t0<java.lang.Boolean> r1 = r0.$showDialog
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2 = r0.$dialogRequest
                z0.t0<java.lang.String> r13 = r0.$resultDisplay
                O0.i$a r0 = O0.i.a.f14365a
                S.e$l r4 = S.C2057e.f18733c
                O0.e$a r5 = O0.c.a.f14350m
                r6 = 0
                S.z r4 = S.C2099x.a(r4, r5, r3, r6)
                long r5 = r3.m()
                int r5 = java.lang.Long.hashCode(r5)
                z0.J0 r6 = r3.q()
                O0.i r0 = O0.h.c(r0, r3)
                o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
                r7.getClass()
                o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r8 = r3.k()
                if (r8 == 0) goto L122
                r3.G()
                boolean r8 = r3.g()
                if (r8 == 0) goto L4f
                r3.H(r7)
                goto L52
            L4f:
                r3.r()
            L52:
                o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r4, r7, r3)
                o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r6, r4, r3)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
                o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r3, r4, r5)
                o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r3, r4)
                o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r0, r4, r3)
                java.lang.Object r0 = r1.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 == 0) goto Lb3
                r0 = -1656795802(0xffffffff9d3f4d66, float:-2.5318654E-21)
                r3.P(r0)
                r0 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r3.P(r0)
                boolean r0 = r3.O(r13)
                boolean r5 = r3.O(r1)
                r0 = r0 | r5
                java.lang.Object r5 = r3.A()
                if (r0 != 0) goto L9a
                if (r5 != r4) goto La2
            L9a:
                com.apple.mediaservices.amsuikit.ui.components.m r5 = new com.apple.mediaservices.amsuikit.ui.components.m
                r5.<init>(r13, r1)
                r3.t(r5)
            La2:
                r1 = r5
                oi.l r1 = (p308oi.l) r1
                r3.J()
                r5 = 4
                r0 = r2
                r2 = 0
                r4 = 0
                com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog(r0, r1, r2, r3, r4, r5)
                r3.J()
                goto Lf3
            Lb3:
                r0 = -1656291184(0xffffffff9d470090, float:-2.6337722E-21)
                r3.P(r0)
                r0 = 5004770(0x4c5de2, float:7.013177E-39)
                r3.P(r0)
                boolean r0 = r3.O(r1)
                java.lang.Object r2 = r3.A()
                if (r0 != 0) goto Lcb
                if (r2 != r4) goto Ld3
            Lcb:
                com.apple.mediaservices.amsuikit.ui.components.n r2 = new com.apple.mediaservices.amsuikit.ui.components.n
                r2.<init>(r1)
                r3.t(r2)
            Ld3:
                r0 = r2
                oi.a r0 = (p308oi.a) r0
                r3.J()
                com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt r1 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt.INSTANCE
                oi.q r9 = r1.getLambda$99587204$AMSUIKit_release()
                r7 = 0
                r8 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r11 = 805306368(0x30000000, float:4.656613E-10)
                r12 = 510(0x1fe, float:7.15E-43)
                r10 = r26
                p446w0.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                r26.J()
            Lf3:
                java.lang.Object r0 = r13.getValue()
                java.lang.String r0 = (java.lang.String) r0
                r20 = 0
                r22 = 0
                r1 = 0
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r23 = 0
                r24 = 262142(0x3fffe, float:3.67339E-40)
                r21 = r26
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                r26.u()
                return
            L122:
                Nj.K.g()
                r0 = 0
                throw r0
        }
    }


    public static final void AppleDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r8, p308oi.l<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r9, O0.i r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            java.lang.String r0 = "dialogRequest"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onComplete"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 599419271(0x23ba6987, float:2.0210853E-17)
            z0.q r5 = r11.i(r0)
            r11 = r13 & 1
            if (r11 == 0) goto L18
            r11 = r12 | 6
            goto L28
        L18:
            r11 = r12 & 6
            if (r11 != 0) goto L27
            boolean r11 = r5.C(r8)
            if (r11 == 0) goto L24
            r11 = 4
            goto L25
        L24:
            r11 = 2
        L25:
            r11 = r11 | r12
            goto L28
        L27:
            r11 = r12
        L28:
            r0 = r13 & 2
            if (r0 == 0) goto L2f
            r11 = r11 | 48
            goto L3f
        L2f:
            r0 = r12 & 48
            if (r0 != 0) goto L3f
            boolean r0 = r5.C(r9)
            if (r0 == 0) goto L3c
            r0 = 32
            goto L3e
        L3c:
            r0 = 16
        L3e:
            r11 = r11 | r0
        L3f:
            r0 = r13 & 4
            if (r0 == 0) goto L46
            r11 = r11 | 384(0x180, float:5.38E-43)
            goto L56
        L46:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L56
            boolean r1 = r5.O(r10)
            if (r1 == 0) goto L53
            r1 = 256(0x100, float:3.59E-43)
            goto L55
        L53:
            r1 = 128(0x80, float:1.8E-43)
        L55:
            r11 = r11 | r1
        L56:
            r1 = r11 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L6a
            boolean r1 = r5.j()
            if (r1 != 0) goto L63
            goto L6a
        L63:
            r5.I()
            r11 = r10
            r10 = r9
            r9 = r8
            goto L8c
        L6a:
            if (r0 == 0) goto L6e
            O0.i$a r10 = O0.i.a.f14365a
        L6e:
            r4 = r10
            S1.H r3 = new S1.H
            r10 = 7
            r0 = 0
            r3.<init>(r10, r0, r0)
            r10 = r11 & 14
            r10 = r10 | 384(0x180, float:5.38E-43)
            r0 = r11 & 112(0x70, float:1.57E-43)
            r10 = r10 | r0
            int r11 = r11 << 3
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r6 = r10 | r11
            r7 = 0
            r1 = r8
            r2 = r9
            AppleDialog(r1, r2, r3, r4, r5, r6, r7)
            r9 = r1
            r10 = r2
            r11 = r4
        L8c:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L99
            com.apple.mediaservices.amsuikit.ui.components.b r8 = new com.apple.mediaservices.amsuikit.ui.components.b
            r8.<init>(r9, r10, r11, r12, r13)
            r0.f85921d = r8
        L99:
            return
    }

    public static final void AppleDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r25, p308oi.l<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r26, S1.H r27, O0.i r28, p506z0.InterfaceC6988n r29, int r30, int r31) {
            r1 = r25
            r2 = r26
            r3 = r27
            r0 = r30
            java.lang.String r4 = "dialogRequest"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "onComplete"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "properties"
            kotlin.jvm.internal.l.g(r3, r4)
            r4 = 1389993984(0x52d9a000, float:4.6734613E11)
            r5 = r29
            z0.q r4 = r5.i(r4)
            r5 = r31 & 1
            if (r5 == 0) goto L27
            r5 = r0 | 6
            goto L37
        L27:
            r5 = r0 & 6
            if (r5 != 0) goto L36
            boolean r5 = r4.C(r1)
            if (r5 == 0) goto L33
            r5 = 4
            goto L34
        L33:
            r5 = 2
        L34:
            r5 = r5 | r0
            goto L37
        L36:
            r5 = r0
        L37:
            r6 = r31 & 2
            if (r6 == 0) goto L3e
            r5 = r5 | 48
            goto L4e
        L3e:
            r6 = r0 & 48
            if (r6 != 0) goto L4e
            boolean r6 = r4.C(r2)
            if (r6 == 0) goto L4b
            r6 = 32
            goto L4d
        L4b:
            r6 = 16
        L4d:
            r5 = r5 | r6
        L4e:
            r6 = r31 & 4
            if (r6 == 0) goto L55
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L65
        L55:
            r6 = r0 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L65
            boolean r6 = r4.O(r3)
            if (r6 == 0) goto L62
            r6 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r6 = 128(0x80, float:1.8E-43)
        L64:
            r5 = r5 | r6
        L65:
            r6 = r31 & 8
            if (r6 == 0) goto L6e
            r5 = r5 | 3072(0xc00, float:4.305E-42)
        L6b:
            r8 = r28
            goto L80
        L6e:
            r8 = r0 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L6b
            r8 = r28
            boolean r9 = r4.O(r8)
            if (r9 == 0) goto L7d
            r9 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r9 = 1024(0x400, float:1.435E-42)
        L7f:
            r5 = r5 | r9
        L80:
            r9 = r5 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r9 != r10) goto L95
            boolean r9 = r4.j()
            if (r9 != 0) goto L8d
            goto L95
        L8d:
            r4.I()
            r20 = r4
            r4 = r8
            goto L204
        L95:
            if (r6 == 0) goto L9a
            O0.i$a r6 = O0.i.a.f14365a
            goto L9b
        L9a:
            r6 = r8
        L9b:
            r8 = 5004770(0x4c5de2, float:7.013177E-39)
            r4.P(r8)
            boolean r9 = r4.O(r1)
            java.lang.Object r10 = r4.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != 0) goto Laf
            if (r10 != r11) goto Le9
        Laf:
            java.util.List r9 = r1.getActions()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r9 = r9.iterator()
        Lc3:
            boolean r13 = r9.hasNext()
            if (r13 == 0) goto Le0
            java.lang.Object r13 = r9.next()
            r14 = r13
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r14 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction) r14
            com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r14 = r14.getStyle()
            com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r15 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Normal
            if (r14 != r15) goto Ldc
            r10.add(r13)
            goto Lc3
        Ldc:
            r12.add(r13)
            goto Lc3
        Le0:
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r10, r12)
            r4.t(r9)
            r10 = r9
        Le9:
            kotlin.Pair r10 = (kotlin.Pair) r10
            r9 = 0
            r4.Y(r9)
            java.lang.Object r12 = r10.component1()
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r10 = r10.component2()
            java.util.List r10 = (java.util.List) r10
            r4.P(r8)
            boolean r13 = r4.O(r1)
            java.lang.Object r14 = r4.A()
            if (r13 != 0) goto L10a
            if (r14 != r11) goto L149
        L10a:
            java.util.List r13 = r1.getTextFields()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r14 = new java.util.ArrayList
            r15 = 10
            int r15 = p042bi.p.A(r13, r15)
            r14.<init>(r15)
            java.util.Iterator r13 = r13.iterator()
        L11f:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L146
            java.lang.Object r15 = r13.next()
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r15 = (com.apple.mediaservices.amskit.dialoghandling.DialogTextField) r15
            k0.e r8 = new k0.e
            java.lang.String r16 = r15.getInitialText()
            if (r16 != 0) goto L135
            java.lang.String r16 = ""
        L135:
            r7 = r16
            r8.<init>(r7)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r8, r15)
            r14.add(r7)
            r8 = 5004770(0x4c5de2, float:7.013177E-39)
            goto L11f
        L146:
            r4.t(r14)
        L149:
            java.util.List r14 = (java.util.List) r14
            r4.Y(r9)
            r7 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r4.P(r7)
            boolean r7 = r4.C(r14)
            r8 = r5 & 112(0x70, float:1.57E-43)
            r15 = 32
            if (r8 != r15) goto L160
            r15 = 1
            goto L161
        L160:
            r15 = r9
        L161:
            r7 = r7 | r15
            boolean r15 = r4.C(r1)
            r7 = r7 | r15
            java.lang.Object r15 = r4.A()
            if (r7 != 0) goto L16f
            if (r15 != r11) goto L178
        L16f:
            com.apple.mediaservices.amsuikit.ui.components.e r15 = new com.apple.mediaservices.amsuikit.ui.components.e
            r7 = 0
            r15.<init>(r14, r2, r1, r7)
            r4.t(r15)
        L178:
            oi.l r15 = (p308oi.l) r15
            r4.Y(r9)
            java.lang.String r7 = "apple-dialog"
            O0.i r7 = p312p1.C5651c1.a(r6, r7)
            r13 = 5004770(0x4c5de2, float:7.013177E-39)
            r4.P(r13)
            r13 = 32
            if (r8 != r13) goto L18f
            r8 = 1
            goto L190
        L18f:
            r8 = r9
        L190:
            java.lang.Object r13 = r4.A()
            if (r8 != 0) goto L198
            if (r13 != r11) goto L1a1
        L198:
            N5.Y r13 = new N5.Y
            r8 = 4
            r13.<init>(r2, r8)
            r4.t(r13)
        L1a1:
            oi.a r13 = (p308oi.a) r13
            r4.Y(r9)
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$8 r8 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$8
            r8.<init>(r12, r15)
            r9 = 2029332664(0x78f528b8, float:3.9779331E34)
            r11 = 1
            H0.h r8 = H0.i.c(r9, r11, r8, r4)
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$9 r9 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$9
            r9.<init>(r10, r15)
            r10 = 1243334774(0x4a1bc876, float:2552349.5)
            H0.h r9 = H0.i.c(r10, r11, r9, r4)
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$10 r10 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$10
            r10.<init>(r1)
            r12 = 457336884(0x1b426834, float:1.6080974E-22)
            H0.h r10 = H0.i.c(r12, r11, r10, r4)
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11 r12 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11
            r12.<init>(r1, r14)
            r14 = 64337939(0x3d5b813, float:1.2561276E-36)
            H0.h r11 = H0.i.c(r14, r11, r12, r4)
            int r5 = r5 << 3
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r18 = 0
            r21 = 1772592(0x1b0c30, float:2.48393E-39)
            r12 = r6
            r6 = r9
            r9 = 0
            r20 = r4
            r22 = r5
            r5 = r7
            r4 = r8
            r7 = r10
            r8 = r11
            r10 = 0
            r14 = r12
            r3 = r13
            r12 = 0
            r16 = r14
            r14 = 0
            r19 = r16
            r16 = 0
            r23 = 8080(0x1f90, float:1.1322E-41)
            r24 = r19
            r19 = r27
            p446w0.C6456n.a(r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18, r19, r20, r21, r22, r23)
            r4 = r24
        L204:
            z0.S0 r7 = r20.a0()
            if (r7 == 0) goto L217
            com.apple.mediaservices.amsuikit.ui.components.f r0 = new com.apple.mediaservices.amsuikit.ui.components.f
            r3 = r27
            r5 = r30
            r6 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L217:
            return
    }

    public static final void AppleDialog(java.lang.String r26, p308oi.a<kotlin.Unit> r27, O0.i r28, p506z0.InterfaceC6988n r29, int r30, int r31) {
            r1 = r26
            r2 = r27
            r4 = r30
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onDismiss"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -1932733866(0xffffffff8cccd256, float:-3.1557768E-31)
            r3 = r29
            z0.q r0 = r3.i(r0)
            r3 = r31 & 1
            if (r3 == 0) goto L20
            r3 = r4 | 6
            goto L30
        L20:
            r3 = r4 & 6
            if (r3 != 0) goto L2f
            boolean r3 = r0.O(r1)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r4
            goto L30
        L2f:
            r3 = r4
        L30:
            r5 = r31 & 2
            r6 = 32
            if (r5 == 0) goto L39
            r3 = r3 | 48
            goto L48
        L39:
            r5 = r4 & 48
            if (r5 != 0) goto L48
            boolean r5 = r0.C(r2)
            if (r5 == 0) goto L45
            r5 = r6
            goto L47
        L45:
            r5 = 16
        L47:
            r3 = r3 | r5
        L48:
            r5 = r31 & 4
            if (r5 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
        L4e:
            r7 = r28
            goto L63
        L51:
            r7 = r4 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L4e
            r7 = r28
            boolean r8 = r0.O(r7)
            if (r8 == 0) goto L60
            r8 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r8 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r8
        L63:
            r8 = r3 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L77
            boolean r8 = r0.j()
            if (r8 != 0) goto L70
            goto L77
        L70:
            r0.I()
            r22 = r0
        L75:
            r3 = r7
            goto Le2
        L77:
            if (r5 == 0) goto L7c
            O0.i$a r5 = O0.i.a.f14365a
            r7 = r5
        L7c:
            r5 = 5004770(0x4c5de2, float:7.013177E-39)
            r0.P(r5)
            r5 = r3 & 112(0x70, float:1.57E-43)
            r8 = 0
            r9 = 1
            if (r5 != r6) goto L8a
            r5 = r9
            goto L8b
        L8a:
            r5 = r8
        L8b:
            java.lang.Object r6 = r0.A()
            if (r5 != 0) goto L95
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r5) goto L9e
        L95:
            com.apple.mediaservices.amsuikit.ui.components.c r6 = new com.apple.mediaservices.amsuikit.ui.components.c
            r5 = 0
            r6.<init>(r5, r2)
            r0.t(r6)
        L9e:
            r5 = r6
            oi.a r5 = (p308oi.a) r5
            r0.Y(r8)
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$2 r6 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$2
            r6.<init>(r2)
            r8 = 1036059406(0x3dc1030e, float:0.09424411)
            H0.h r6 = H0.i.c(r8, r9, r6, r0)
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt r8 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt.INSTANCE
            oi.p r8 = r8.getLambda$1871836810$AMSUIKit_release()
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$3 r10 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$3
            r10.<init>(r1)
            r11 = -66702487(0xfffffffffc063369, float:-2.787242E36)
            H0.h r10 = H0.i.c(r11, r9, r10, r0)
            r3 = r3 & 896(0x380, float:1.256E-42)
            r9 = 1772592(0x1b0c30, float:2.48393E-39)
            r23 = r3 | r9
            r20 = 0
            r21 = 0
            r9 = r8
            r8 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r24 = 0
            r25 = 16272(0x3f90, float:2.2802E-41)
            r22 = r0
            p446w0.C6456n.a(r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r18, r20, r21, r22, r23, r24, r25)
            goto L75
        Le2:
            z0.S0 r7 = r22.a0()
            if (r7 == 0) goto Lf2
            com.apple.mediaservices.amsuikit.pageview.a r0 = new com.apple.mediaservices.amsuikit.pageview.a
            r6 = 1
            r5 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Lf2:
            return
    }

    private static final kotlin.Unit AppleDialog$lambda$1$lambda$0(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit AppleDialog$lambda$10$lambda$9(java.util.List r2, p308oi.l r3, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r4, com.apple.mediaservices.amskit.dialoghandling.DialogAction r5) {
            java.lang.String r0 = "button"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r2, r1)
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r2.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r1 = r1.getFirst()
            k0.e r1 = (p213k0.e) r1
            k0.b r1 = r1.b()
            java.lang.CharSequence r1 = r1.f61738c
            java.lang.String r1 = r1.toString()
            r0.add(r1)
            goto L16
        L36:
            com.apple.mediaservices.amskit.dialoghandling.DialogResult$Companion r2 = com.apple.mediaservices.amskit.dialoghandling.DialogResult.Companion
            java.lang.String r5 = r5.getIdentifier()
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.make(r4, r5, r0)
            r3.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit AppleDialog$lambda$12$lambda$11(p308oi.l r10) {
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.userCancelled
            com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r8 = 56
            r9 = 0
            java.lang.String r4 = "user cancelled dialog"
            r5 = 0
            r6 = 0
            r7 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r1)
            r10.invoke(r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    private static final kotlin.Unit AppleDialog$lambda$13(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r7, p308oi.l r8, S1.H r9, O0.i r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r4 = r13
            AppleDialog(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private static final kotlin.Unit AppleDialog$lambda$2(java.lang.String r6, p308oi.a r7, O0.i r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            AppleDialog(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final kotlin.Unit AppleDialog$lambda$3(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r6, p308oi.l r7, O0.i r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            AppleDialog(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final void AppleDialogPreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = 1179716792(0x46510cb8, float:13379.18)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L5e
        L14:
            com.apple.mediaservices.amskit.AMSKit$Companion r12 = com.apple.mediaservices.amskit.AMSKit.Companion
            r12.init()
            com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogRequest
            r3 = 0
            r4 = 0
            java.lang.String r1 = "title"
            java.lang.String r2 = "message"
            r5 = 8
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r12 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction
            java.lang.String r1 = "ok"
            java.lang.String r2 = ""
            r12.<init>(r1, r2)
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r1 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction
            java.lang.String r3 = "cancel"
            com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r4 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Cancel
            r1.<init>(r3, r4, r2)
            com.apple.mediaservices.amskit.dialoghandling.DialogAction[] r12 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction[]{r12, r1}
            java.util.List r12 = p042bi.o.t(r12)
            r0.setActions(r12)
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreview$1 r12 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreview$1
            r12.<init>(r0)
            r0 = 2088467828(0x7c7b7d74, float:5.223244E36)
            r1 = 1
            H0.h r8 = H0.i.c(r0, r1, r12, r9)
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L5e:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto L6b
            com.apple.mediaservices.amsuikit.ui.components.g r0 = new com.apple.mediaservices.amsuikit.ui.components.g
            r0.<init>(r13)
            r12.f85921d = r0
        L6b:
            return
    }

    private static final kotlin.Unit AppleDialogPreview$lambda$18(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            AppleDialogPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void AppleDialogPreviewTextFields(p506z0.InterfaceC6988n r20, int r21) {
            r0 = r21
            r1 = -1208969966(0xffffffffb7f09512, float:-2.8679646E-5)
            r2 = r20
            z0.q r10 = r2.i(r1)
            if (r0 != 0) goto L19
            boolean r1 = r10.j()
            if (r1 != 0) goto L14
            goto L19
        L14:
            r10.I()
            goto Lf0
        L19:
            com.apple.mediaservices.amskit.AMSKit$Companion r1 = com.apple.mediaservices.amskit.AMSKit.Companion
            r1.init()
            com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = new com.apple.mediaservices.amskit.dialoghandling.DialogRequest
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r2 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r3 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Email
            r4 = 0
            java.lang.String r5 = "email"
            r6 = 0
            r7 = 1
            r2.<init>(r3, r4, r5, r6, r7)
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r3 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r12 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Alphanumeric
            r5 = 0
            java.lang.String r6 = "alphanumeric"
            r7 = 0
            r8 = 2
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r13 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r14 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Numeric
            r15 = 0
            java.lang.String r16 = "numeric"
            r17 = 0
            r18 = 3
            r13.<init>(r14, r15, r16, r17, r18)
            r4 = r13
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r11 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField
            r13 = 0
            java.lang.String r14 = "prefilled value"
            java.lang.String r15 = "prefilled"
            r16 = 4
            r11.<init>(r12, r13, r14, r15, r16)
            r5 = r11
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r11 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField
            r13 = 1
            java.lang.String r14 = "secure"
            r15 = 0
            r16 = 5
            r11.<init>(r12, r13, r14, r15, r16)
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField[] r2 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField[]{r2, r3, r4, r5, r11}
            java.util.List r2 = p042bi.o.t(r2)
            java.lang.String r3 = "message"
            r4 = 0
            java.lang.String r5 = "title"
            r1.<init>(r5, r3, r4, r2)
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r2 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction
            java.lang.String r3 = "ok"
            java.lang.String r4 = ""
            r2.<init>(r3, r4)
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r3 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction
            java.lang.String r5 = "cancel"
            com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r6 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Cancel
            r3.<init>(r5, r6, r4)
            com.apple.mediaservices.amskit.dialoghandling.DialogAction[] r2 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction[]{r2, r3}
            java.util.List r2 = p042bi.o.t(r2)
            r1.setActions(r2)
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r4 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r10.P(r4)
            java.lang.Object r5 = r10.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r6) goto La9
            Qa.a r5 = new Qa.a
            r7 = 4
            r5.<init>(r7)
            r10.t(r5)
        La9:
            oi.a r5 = (p308oi.a) r5
            r10.Y(r2)
            r7 = 48
            java.lang.Object r3 = L0.d.d(r3, r5, r10, r7)
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object[] r5 = new java.lang.Object[r2]
            r10.P(r4)
            java.lang.Object r4 = r10.A()
            if (r4 != r6) goto Lca
            Qa.b r4 = new Qa.b
            r6 = 5
            r4.<init>(r6)
            r10.t(r4)
        Lca:
            oi.a r4 = (p308oi.a) r4
            r10.Y(r2)
            java.lang.Object r2 = L0.d.d(r5, r4, r10, r7)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreviewTextFields$1 r4 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreviewTextFields$1
            r4.<init>(r2, r1, r3)
            r1 = 667044558(0x27c24ace, float:5.392692E-15)
            r2 = 1
            H0.h r9 = H0.i.c(r1, r2, r4, r10)
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        Lf0:
            z0.S0 r1 = r10.a0()
            if (r1 == 0) goto Lfe
            com.apple.mediaservices.amsuikit.pageview.webcontainer.w r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.w
            r3 = 1
            r2.<init>(r0, r3)
            r1.f85921d = r2
        Lfe:
            return
    }

    private static final p506z0.InterfaceC7000t0 AppleDialogPreviewTextFields$lambda$20$lambda$19() {
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            return r0
    }

    private static final p506z0.InterfaceC7000t0 AppleDialogPreviewTextFields$lambda$22$lambda$21() {
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r0 = C4.f.h(r0)
            return r0
    }

    private static final kotlin.Unit AppleDialogPreviewTextFields$lambda$23(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            AppleDialogPreviewTextFields(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void DialogActionButton(com.apple.mediaservices.amskit.dialoghandling.DialogAction r11, p308oi.a<kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -1919934216(0xffffffff8d9020f8, float:-8.882622E-31)
            z0.q r8 = r13.i(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L16
            boolean r13 = r8.C(r11)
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
            r1 = 32
            if (r0 != 0) goto L28
            boolean r0 = r8.C(r12)
            if (r0 == 0) goto L25
            r0 = r1
            goto L27
        L25:
            r0 = 16
        L27:
            r13 = r13 | r0
        L28:
            r0 = r13 & 19
            r2 = 18
            if (r0 != r2) goto L39
            boolean r0 = r8.j()
            if (r0 != 0) goto L35
            goto L39
        L35:
            r8.I()
            goto L92
        L39:
            if (r11 != 0) goto L4a
            z0.S0 r13 = r8.a0()
            if (r13 == 0) goto L9f
            com.apple.mediaservices.amsuikit.ui.components.a r0 = new com.apple.mediaservices.amsuikit.ui.components.a
            r1 = 0
            r0.<init>(r14, r1, r11, r12)
            r13.f85921d = r0
            return
        L4a:
            r0 = 5004770(0x4c5de2, float:7.013177E-39)
            r8.P(r0)
            r13 = r13 & 112(0x70, float:1.57E-43)
            r0 = 0
            r2 = 1
            if (r13 != r1) goto L58
            r13 = r2
            goto L59
        L58:
            r13 = r0
        L59:
            java.lang.Object r1 = r8.A()
            if (r13 != 0) goto L63
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r13) goto L6c
        L63:
            Vb.A r1 = new Vb.A
            r13 = 1
            r1.<init>(r13, r12)
            r8.t(r1)
        L6c:
            oi.a r1 = (p308oi.a) r1
            r8.Y(r0)
            O0.i$a r13 = O0.i.a.f14365a
            java.lang.String r0 = "apple-dialog-button"
            O0.i r13 = p312p1.C5651c1.a(r13, r0)
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$DialogActionButton$3 r0 = new com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$DialogActionButton$3
            r0.<init>(r11)
            r3 = -1955933259(0xffffffff8b6ad3b5, float:-4.522603E-32)
            H0.h r7 = H0.i.c(r3, r2, r0, r8)
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r9 = 805306416(0x30000030, float:4.6566395E-10)
            r10 = 508(0x1fc, float:7.12E-43)
            r2 = r13
            p446w0.L.c(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L92:
            z0.S0 r13 = r8.a0()
            if (r13 == 0) goto L9f
            com.apple.mediaservices.amsuikit.ui.components.d r0 = new com.apple.mediaservices.amsuikit.ui.components.d
            r0.<init>(r11, r12, r14)
            r13.f85921d = r0
        L9f:
            return
    }

    private static final kotlin.Unit DialogActionButton$lambda$14(com.apple.mediaservices.amskit.dialoghandling.DialogAction r0, p308oi.a r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            DialogActionButton(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit DialogActionButton$lambda$16$lambda$15(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit DialogActionButton$lambda$17(com.apple.mediaservices.amskit.dialoghandling.DialogAction r0, p308oi.a r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            DialogActionButton(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0, p308oi.l r1, O0.i r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = AppleDialog$lambda$3(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static final /* synthetic */ void access$DialogActionButton(com.apple.mediaservices.amskit.dialoghandling.DialogAction r0, p308oi.a r1, p506z0.InterfaceC6988n r2, int r3) {
            DialogActionButton(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ kotlin.Unit b(java.util.List r0, p308oi.l r1, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2, com.apple.mediaservices.amskit.dialoghandling.DialogAction r3) {
            kotlin.Unit r0 = AppleDialog$lambda$10$lambda$9(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ p506z0.InterfaceC7000t0 c() {
            z0.t0 r0 = AppleDialogPreviewTextFields$lambda$22$lambda$21()
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amskit.dialoghandling.DialogAction r0, p308oi.a r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = DialogActionButton$lambda$17(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = AppleDialogPreview$lambda$18(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ p506z0.InterfaceC7000t0 f() {
            z0.t0 r0 = AppleDialogPreviewTextFields$lambda$20$lambda$19()
            return r0
    }

    public static /* synthetic */ kotlin.Unit g(com.apple.mediaservices.amskit.dialoghandling.DialogAction r0, p308oi.a r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = DialogActionButton$lambda$14(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(p308oi.l r0) {
            kotlin.Unit r0 = AppleDialog$lambda$12$lambda$11(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(java.lang.String r0, p308oi.a r1, O0.i r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = AppleDialog$lambda$2(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(p308oi.a r0) {
            kotlin.Unit r0 = AppleDialog$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit k(p308oi.a r0) {
            kotlin.Unit r0 = DialogActionButton$lambda$16$lambda$15(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit l(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = AppleDialogPreviewTextFields$lambda$23(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit m(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0, p308oi.l r1, S1.H r2, O0.i r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = AppleDialog$lambda$13(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }
}
