package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R?\u0010\u001d\u001a\f\u0012\u0004\u0012\u00020\u000b0\u000fj\u0002`\u00152\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u000b0\u000fj\u0002`\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a*\u0004\b\u001b\u0010\u001cR+\u0010#\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!*\u0004\b\"\u0010\u001cR+\u0010'\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!*\u0004\b&\u0010\u001cR+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!*\u0004\b*\u0010\u001c¨\u0006+"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "", "title", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "Lkotlin/Function0;", "_buttonAction", "Lz0/t0;", "_buttonTitle", "_message", "_title", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "<set-?>", "getButtonAction", "()Loi/a;", "setButtonAction", "(Loi/a;)V", "getButtonAction$delegate", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Ljava/lang/Object;", "buttonAction", "getButtonTitle", "()Ljava/lang/String;", "setButtonTitle", "(Ljava/lang/String;)V", "getButtonTitle$delegate", "buttonTitle", "getMessage", "setMessage", "getMessage$delegate", "message", "getTitle", "setTitle", "getTitle$delegate", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitErrorView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.IErrorView {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<p308oi.a<kotlin.Unit>> _buttonAction;
    private final p506z0.InterfaceC7000t0<java.lang.String> _buttonTitle;
    private final p506z0.InterfaceC7000t0<java.lang.String> _message;
    private final p506z0.InterfaceC7000t0<java.lang.String> _title;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView$Render$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
                z0.t0 r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView.access$get_buttonAction$p(r0)
                java.lang.Object r0 = r0.getValue()
                oi.a r0 = (p308oi.a) r0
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

        public final void invoke(p506z0.InterfaceC6988n r8, int r9) {
                r7 = this;
                r9 = r9 & 3
                r0 = 2
                if (r9 != r0) goto L10
                boolean r9 = r8.j()
                if (r9 != 0) goto Lc
                goto L10
            Lc:
                r8.I()
                return
            L10:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r9 = r7.this$0
                z0.t0 r9 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView.access$get_message$p(r9)
                java.lang.Object r9 = r9.getValue()
                r0 = r9
                java.lang.String r0 = (java.lang.String) r0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r9 = r7.this$0
                z0.t0 r9 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView.access$get_buttonTitle$p(r9)
                java.lang.Object r9 = r9.getValue()
                r1 = r9
                java.lang.String r1 = (java.lang.String) r1
                r9 = 5004770(0x4c5de2, float:7.013177E-39)
                r8.P(r9)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r9 = r7.this$0
                boolean r9 = r8.C(r9)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r7 = r7.this$0
                java.lang.Object r2 = r8.A()
                if (r9 != 0) goto L42
                z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r9) goto L4a
            L42:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.r r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.r
                r2.<init>(r7)
                r8.t(r2)
            L4a:
                r3 = r2
                oi.a r3 = (p308oi.a) r3
                r8.J()
                r6 = 4
                r2 = 0
                r5 = 0
                r4 = r8
                com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt.ErrorViewContents(r0, r1, r2, r3, r4, r5, r6)
                return
        }
    }

    public UIKitErrorView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r8, com.apple.mediaservices.amskit.webcontainers.ViewRect r9, java.lang.String r10) {
            r7 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "frame"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r10, r0)
            r6 = 0
            r2 = 0
            r5 = 1
            r1 = r7
            r4 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            Rb.k r7 = new Rb.k
            r8 = 6
            r7.<init>(r8)
            z0.C0 r7 = C4.f.h(r7)
            r1._buttonAction = r7
            java.lang.String r7 = ""
            z0.C0 r8 = C4.f.h(r7)
            r1._buttonTitle = r8
            z0.C0 r7 = C4.f.h(r7)
            r1._message = r7
            z0.C0 r7 = C4.f.h(r10)
            r1._title = r7
            return
    }

    private static final kotlin.Unit _buttonAction$lambda$0() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_buttonAction$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
            z0.t0<oi.a<kotlin.Unit>> r0 = r0._buttonAction
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_buttonTitle$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
            z0.t0<java.lang.String> r0 = r0._buttonTitle
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_message$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
            z0.t0<java.lang.String> r0 = r0._message
            return r0
    }

    private static java.lang.Object getButtonAction$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
            z0.t0<oi.a<kotlin.Unit>> r0 = r0._buttonAction
            return r0
    }

    private static java.lang.Object getButtonTitle$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
            z0.t0<java.lang.String> r0 = r0._buttonTitle
            return r0
    }

    private static java.lang.Object getMessage$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
            z0.t0<java.lang.String> r0 = r0._message
            return r0
    }

    private static java.lang.Object getTitle$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0) {
            z0.t0<java.lang.String> r0 = r0._title
            return r0
    }

    public static /* synthetic */ kotlin.Unit j() {
            kotlin.Unit r0 = _buttonAction$lambda$0()
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r0 = -406477025(0xffffffffe7c5a71f, float:-1.8667781E24)
            r10.P(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView$Render$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView$Render$1
            r0.<init>(r9)
            r1 = 2044970122(0x79e3c48a, float:1.4782971E35)
            r2 = 1
            H0.h r5 = H0.i.c(r1, r2, r0, r10)
            int r11 = r11 << 6
            r11 = r11 & 896(0x380, float:1.256E-42)
            r7 = r11 | 48
            r8 = 1
            r4 = 0
            r3 = r9
            r6 = r10
            r3.RenderFrame(r4, r5, r6, r7, r8)
            r6.J()
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public p308oi.a<kotlin.Unit> getButtonAction() {
            r0 = this;
            z0.t0<oi.a<kotlin.Unit>> r0 = r0._buttonAction
            java.lang.Object r0 = r0.getValue()
            oi.a r0 = (p308oi.a) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public java.lang.String getButtonTitle() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0._buttonTitle
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public java.lang.String getMessage() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0._message
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public java.lang.String getTitle() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0._title
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setButtonAction(p308oi.a<kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<oi.a<kotlin.Unit>> r1 = r1._buttonAction
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setButtonTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<java.lang.String> r1 = r1._buttonTitle
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setMessage(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<java.lang.String> r1 = r1._message
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<java.lang.String> r1 = r1._title
            r1.setValue(r2)
            return
    }
}
