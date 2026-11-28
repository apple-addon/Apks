package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0003%&'B;\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015JK\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0017\u0010\u0018J]\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u0017\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u0017\u0010\u001dR&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "PageState", "R", "", "initialPage", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "", "onClose", "<init>", "(Ljava/lang/Object;ZZLoi/l;)V", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "modal", "remove$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Z", "remove", "isLastPage", "()Z", "currentModal", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "page", "addModal", "(Ljava/lang/Object;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "beforeModalClose", "createModal", "(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V", "LM0/q;", "_modals", "LM0/q;", "", "getModals", "()Ljava/util/List;", "modals", "PageWithState", "BeforeModalClose", "Modal", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModalBottomSheetState<PageState, R> {
    public static final int $stable = 0;
    private final M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R>> _modals;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR3\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "R", "", "LNj/G;", "scope", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "action", "<init>", "(LNj/G;Loi/p;)V", "LNj/G;", "getScope", "()LNj/G;", "Loi/p;", "getAction", "()Loi/p;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BeforeModalClose<R> {
        public static final int $stable = 8;
        private final p308oi.p<R, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> action;
        private final Nj.G scope;

        public BeforeModalClose(Nj.G r2, p308oi.p<? super R, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3) {
                r1 = this;
                java.lang.String r0 = "scope"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "action"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.scope = r2
                r1.action = r3
                return
        }

        public final p308oi.p<R, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> getAction() {
                r0 = this;
                oi.p<R, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r0.action
                return r0
        }

        public final Nj.G getScope() {
                r0 = this;
                Nj.G r0 = r0.scope
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003BG\b\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u001b\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00030\u0015¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R+\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001dR\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001dR \u00100\u001a\b\u0012\u0004\u0012\u00020\u00050/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001dR \u00105\u001a\b\u0012\u0004\u0012\u00020\u00050/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020)0/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00103R\u0011\u0010<\u001a\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "PageState", "R", "", "page", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "beforeModalClose", "<init>", "(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)V", "result", "startClosing", "(Ljava/lang/Object;)V", "requestClose$AMSUIKit_release", "requestClose", "addPage", "Lkotlin/Function0;", "onModalDismiss", "popPage", "(Loi/a;)V", "Loi/l;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "<set-?>", "allowDismiss$delegate", "Lz0/t0;", "getAllowDismiss", "()Z", "setAllowDismiss", "(Z)V", "enableBackButton$delegate", "getEnableBackButton", "setEnableBackButton", "Lbi/l;", "backStack", "Lbi/l;", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "_currentPage", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closeRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isCloseRequested", "Lz0/D1;", "isCloseRequested", "Lz0/D1;", "isCloseRequested$AMSUIKit_release", "()Lz0/D1;", "_isClosing", "isClosing", "isClosing$AMSUIKit_release", "getCurrentPage$AMSUIKit_release", "currentPage", "", "getNumberOfPages", "()I", "numberOfPages", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Modal<PageState, R> {
        public static final int $stable = 8;
        private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState<PageState>> _currentPage;
        private final p506z0.InterfaceC7000t0<java.lang.Boolean> _isCloseRequested;
        private final p506z0.InterfaceC7000t0<java.lang.Boolean> _isClosing;
        private final p506z0.InterfaceC7000t0 allowDismiss$delegate;
        private final p042bi.C3148l<PageState> backStack;
        private final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.BeforeModalClose<R> beforeModalClose;
        private final java.util.concurrent.atomic.AtomicBoolean closeRequested;
        private final p506z0.InterfaceC7000t0 enableBackButton$delegate;
        private final p506z0.D1<java.lang.Boolean> isCloseRequested;
        private final p506z0.D1<java.lang.Boolean> isClosing;
        private final p308oi.l<R, kotlin.Unit> onClose;

        public Modal(PageState r2, boolean r3, boolean r4, p308oi.l<? super R, kotlin.Unit> r5, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.BeforeModalClose<R> r6) {
                r1 = this;
                java.lang.String r0 = "onClose"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.onClose = r5
                r1.beforeModalClose = r6
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                z0.C0 r3 = C4.f.h(r3)
                r1.allowDismiss$delegate = r3
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
                z0.C0 r3 = C4.f.h(r3)
                r1.enableBackButton$delegate = r3
                bi.l r3 = new bi.l
                r3.<init>()
                r3.addLast(r2)
                r1.backStack = r3
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r3 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState
                r4 = 0
                r3.<init>(r2, r4)
                z0.C0 r2 = C4.f.h(r3)
                r1._currentPage = r2
                java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
                r2.<init>(r4)
                r1.closeRequested = r2
                java.lang.Boolean r2 = java.lang.Boolean.FALSE
                z0.C0 r3 = C4.f.h(r2)
                r1._isCloseRequested = r3
                r1.isCloseRequested = r3
                z0.C0 r2 = C4.f.h(r2)
                r1._isClosing = r2
                r1.isClosing = r2
                return
        }

        public /* synthetic */ Modal(java.lang.Object r7, boolean r8, boolean r9, p308oi.l r10, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.BeforeModalClose r11, int r12, kotlin.jvm.internal.C5263g r13) {
                r6 = this;
                r12 = r12 & 16
                if (r12 == 0) goto L5
                r11 = 0
            L5:
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal r0, java.lang.Throwable r1) {
                kotlin.Unit r0 = startClosing$lambda$1(r0, r1)
                return r0
        }

        private final void startClosing(R r5) {
                r4 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$BeforeModalClose<R> r0 = r4.beforeModalClose
                if (r0 != 0) goto Lc
                z0.t0<java.lang.Boolean> r4 = r4._isClosing
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                r4.setValue(r5)
                return
            Lc:
                Nj.G r1 = r0.getScope()
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal$startClosing$1 r2 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal$startClosing$1
                r3 = 0
                r2.<init>(r0, r5, r3)
                r5 = 3
                Nj.J0 r5 = Nj.C1699g.c(r1, r3, r3, r2, r5)
                R4.i r0 = new R4.i
                r1 = 10
                r0.<init>(r4, r1)
                r5.G(r0)
                return
        }

        private static final kotlin.Unit startClosing$lambda$1(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal r0, java.lang.Throwable r1) {
                z0.t0<java.lang.Boolean> r0 = r0._isClosing
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                r0.setValue(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void addPage(PageState r3) {
                r2 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState
                bi.l<PageState> r1 = r2.backStack
                int r1 = r1.d()
                r0.<init>(r3, r1)
                bi.l<PageState> r1 = r2.backStack
                r1.addLast(r3)
                z0.t0<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState<PageState>> r2 = r2._currentPage
                r2.setValue(r0)
                return
        }

        public final boolean getAllowDismiss() {
                r0 = this;
                z0.t0 r0 = r0.allowDismiss$delegate
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        public final p506z0.D1<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState<PageState>> getCurrentPage$AMSUIKit_release() {
                r0 = this;
                z0.t0<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState<PageState>> r0 = r0._currentPage
                return r0
        }

        public final boolean getEnableBackButton() {
                r0 = this;
                z0.t0 r0 = r0.enableBackButton$delegate
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        public final int getNumberOfPages() {
                r0 = this;
                bi.l<PageState> r0 = r0.backStack
                int r0 = r0.d()
                return r0
        }

        public final p506z0.D1<java.lang.Boolean> isCloseRequested$AMSUIKit_release() {
                r0 = this;
                z0.D1<java.lang.Boolean> r0 = r0.isCloseRequested
                return r0
        }

        public final p506z0.D1<java.lang.Boolean> isClosing$AMSUIKit_release() {
                r0 = this;
                z0.D1<java.lang.Boolean> r0 = r0.isClosing
                return r0
        }

        public final void popPage(p308oi.a<? extends R> r4) {
                r3 = this;
                java.lang.String r0 = "onModalDismiss"
                kotlin.jvm.internal.l.g(r4, r0)
                bi.l<PageState> r0 = r3.backStack
                int r0 = r0.d()
                r1 = 1
                if (r0 > r1) goto L16
                java.lang.Object r4 = r4.invoke()
                r3.requestClose$AMSUIKit_release(r4)
                return
            L16:
                bi.l<PageState> r4 = r3.backStack
                r4.removeLast()
                z0.t0<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState<PageState>> r4 = r3._currentPage
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState
                bi.l<PageState> r2 = r3.backStack
                java.lang.Object r2 = r2.last()
                bi.l<PageState> r3 = r3.backStack
                int r3 = r3.d()
                int r3 = r3 - r1
                r0.<init>(r2, r3)
                r4.setValue(r0)
                return
        }

        public final void requestClose$AMSUIKit_release(R r3) {
                r2 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r2.closeRequested
                r1 = 1
                boolean r0 = r0.getAndSet(r1)
                if (r0 == 0) goto Ld
                java.util.Objects.toString(r3)
                return
            Ld:
                z0.t0<java.lang.Boolean> r0 = r2._isCloseRequested
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                r0.setValue(r1)
                java.util.Objects.toString(r3)
                oi.l<R, kotlin.Unit> r0 = r2.onClose     // Catch: java.lang.Throwable -> L20
                r0.invoke(r3)     // Catch: java.lang.Throwable -> L20
                r2.startClosing(r3)
                return
            L20:
                r0 = move-exception
                r2.startClosing(r3)
                throw r0
        }

        public final void setAllowDismiss(boolean r1) {
                r0 = this;
                z0.t0 r0 = r0.allowDismiss$delegate
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.setValue(r1)
                return
        }

        public final void setEnableBackButton(boolean r1) {
                r0 = this;
                z0.t0 r0 = r0.enableBackButton$delegate
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.setValue(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00000\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0000H\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÂ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "PageState", "", "state", "pageNumber", "", "<init>", "(Ljava/lang/Object;I)V", "getState", "()Ljava/lang/Object;", "Ljava/lang/Object;", "compareTo", "other", "component1", "component2", "copy", "(Ljava/lang/Object;I)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "equals", "", "", "hashCode", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PageWithState<PageState> implements java.lang.Comparable<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState<PageState>> {
        public static final int $stable = 0;
        private final int pageNumber;
        private final PageState state;

        public PageWithState(PageState r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.state = r1
                r0.pageNumber = r2
                return
        }

        private final int component2() {
                r0 = this;
                int r0 = r0.pageNumber
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState copy$default(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState r0, java.lang.Object r1, int r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                PageState r1 = r0.state
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                int r2 = r0.pageNumber
            Lc:
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r0 = r0.copy(r1, r2)
                return r0
        }

        public int compareTo(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState<PageState> r2) {
                r1 = this;
                java.lang.String r0 = "other"
                kotlin.jvm.internal.l.g(r2, r0)
                int r1 = r1.pageNumber
                int r2 = r2.pageNumber
                int r1 = r1 - r2
                return r1
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object r1) {
                r0 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r1 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState) r1
                int r0 = r0.compareTo(r1)
                return r0
        }

        public final PageState component1() {
                r0 = this;
                PageState r0 = r0.state
                return r0
        }

        public final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState<PageState> copy(PageState r1, int r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r5 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState) r5
                PageState r1 = r4.state
                PageState r3 = r5.state
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r4 = r4.pageNumber
                int r5 = r5.pageNumber
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final PageState getState() {
                r0 = this;
                PageState r0 = r0.state
                return r0
        }

        public int hashCode() {
                r1 = this;
                PageState r0 = r1.state
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                int r0 = r0 * 31
                int r1 = r1.pageNumber
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PageWithState(state="
                r0.<init>(r1)
                PageState r1 = r2.state
                r0.append(r1)
                java.lang.String r1 = ", pageNumber="
                r0.append(r1)
                int r2 = r2.pageNumber
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    public ModalBottomSheetState(PageState r9, boolean r10, boolean r11, p308oi.l<? super R, kotlin.Unit> r12) {
            r8 = this;
            java.lang.String r0 = "onClose"
            kotlin.jvm.internal.l.g(r12, r0)
            r8.<init>()
            if (r9 != 0) goto L10
            M0.q r9 = new M0.q
            r9.<init>()
            goto L30
        L10:
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal
            r7 = 0
            r5 = 0
            r6 = 16
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal[] r9 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal[]{r0}
            M0.q r10 = new M0.q
            r10.<init>()
            java.util.List r9 = p042bi.n.m0(r9)
            java.util.Collection r9 = (java.util.Collection) r9
            r10.addAll(r9)
            r9 = r10
        L30:
            r8._modals = r9
            return
    }

    public /* synthetic */ ModalBottomSheetState(java.lang.Object r2, boolean r3, boolean r4, p308oi.l r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 2
            r0 = 1
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r7 = r6 & 4
            if (r7 == 0) goto Lb
            r4 = r0
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            Ck.o r5 = new Ck.o
            r6 = 5
            r5.<init>(r6)
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    private static final kotlin.Unit _init_$lambda$0(java.lang.Object r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.Object r0) {
            kotlin.Unit r0 = addModal$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal addModal$default(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r1, java.lang.Object r2, boolean r3, boolean r4, p308oi.l r5, int r6, java.lang.Object r7) {
            r7 = r6 & 2
            r0 = 1
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r7 = r6 & 4
            if (r7 == 0) goto Lb
            r4 = r0
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            Aa.g r5 = new Aa.g
            r6 = 6
            r5.<init>(r6)
        L15:
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.addModal(r2, r3, r4, r5)
            return r1
    }

    private static final kotlin.Unit addModal$lambda$2(java.lang.Object r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(java.lang.Object r0) {
            kotlin.Unit r0 = createModal$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(java.lang.Object r0) {
            kotlin.Unit r0 = _init_$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal createModal$default(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r1, java.lang.Object r2, boolean r3, boolean r4, p308oi.l r5, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.BeforeModalClose r6, int r7, java.lang.Object r8) {
            r8 = r7 & 2
            r0 = 1
            if (r8 == 0) goto L6
            r3 = r0
        L6:
            r8 = r7 & 4
            if (r8 == 0) goto Lb
            r4 = r0
        Lb:
            r8 = r7 & 8
            if (r8 == 0) goto L15
            I.a1 r5 = new I.a1
            r8 = 7
            r5.<init>(r8)
        L15:
            r7 = r7 & 16
            if (r7 == 0) goto L1a
            r6 = 0
        L1a:
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.createModal(r2, r3, r4, r5, r6)
            return r1
    }

    private static final kotlin.Unit createModal$lambda$3(java.lang.Object r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R> addModal(PageState r10, boolean r11, boolean r12, p308oi.l<? super R, kotlin.Unit> r13) {
            r9 = this;
            java.lang.String r0 = "onClose"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal
            r7 = 16
            r8 = 0
            r6 = 0
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r9 = r9._modals
            r9.add(r1)
            return r1
    }

    public final void addModal(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R> r2) {
            r1 = this;
            java.lang.String r0 = "modal"
            kotlin.jvm.internal.l.g(r2, r0)
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r1 = r1._modals
            r1.add(r2)
            return
    }

    public final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R> createModal(PageState r7, boolean r8, boolean r9, p308oi.l<? super R, kotlin.Unit> r10, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.BeforeModalClose<R> r11) {
            r6 = this;
            java.lang.String r6 = "onClose"
            kotlin.jvm.internal.l.g(r10, r6)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R> currentModal() {
            r0 = this;
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r0 = r0._modals
            java.lang.Object r0 = p042bi.v.l0(r0)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r0 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal) r0
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R>> getModals() {
            r0 = this;
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r0 = r0._modals
            return r0
    }

    public final boolean isLastPage() {
            r3 = this;
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r0 = r3._modals
            int r0 = r0.size()
            r1 = 1
            if (r0 > 0) goto La
            return r1
        La:
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r0 = r3._modals
            int r0 = r0.size()
            r2 = 0
            if (r0 <= r1) goto L14
            return r2
        L14:
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r3 = r3._modals
            java.lang.Object r3 = r3.get(r2)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r3 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal) r3
            int r3 = r3.getNumberOfPages()
            if (r3 <= r1) goto L23
            return r2
        L23:
            return r1
    }

    public final boolean remove$AMSUIKit_release(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R> r4) {
            r3 = this;
            java.lang.String r0 = "modal"
            kotlin.jvm.internal.l.g(r4, r0)
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r0 = r3._modals
            int r0 = r0.size()
            r1 = 1
            r2 = 0
            if (r0 <= r1) goto L15
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r3 = r3._modals
            r3.remove(r4)
            return r2
        L15:
            M0.q<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R>> r3 = r3._modals
            java.lang.Object r3 = r3.get(r2)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            return r3
    }
}
