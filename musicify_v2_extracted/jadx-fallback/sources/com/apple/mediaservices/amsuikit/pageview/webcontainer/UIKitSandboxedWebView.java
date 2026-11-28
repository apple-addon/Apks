package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0017\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R+\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR/\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"*\u0004\b#\u0010$R+\u0010*\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(*\u0004\b)\u0010$R+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(*\u0004\b-\u0010$¨\u0006."}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitSandboxedWebView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "appearance", "", "scheme", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "data", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "handler", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "_handler", "Lz0/t0;", "_logKey", "_scheme", "", "<set-?>", "topInset$delegate", "getTopInset", "()D", "setTopInset", "(D)V", "topInset", "getHandler", "()Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)V", "getHandler$delegate", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitSandboxedWebView;)Ljava/lang/Object;", "getLogKey", "()Ljava/lang/String;", "setLogKey", "(Ljava/lang/String;)V", "getLogKey$delegate", "logKey", "getScheme", "setScheme", "getScheme$delegate", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitSandboxedWebView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler> _handler;
    private final p506z0.InterfaceC7000t0<java.lang.String> _logKey;
    private final p506z0.InterfaceC7000t0<java.lang.String> _scheme;
    private final p506z0.InterfaceC7000t0 topInset$delegate;

    public UIKitSandboxedWebView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r7, com.apple.mediaservices.amskit.webcontainers.WebAppearance r8, java.lang.String r9, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10, com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler r11) {
            r6 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "appearance"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r8 = "scheme"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = "data"
            kotlin.jvm.internal.l.g(r10, r8)
            java.lang.String r8 = "handler"
            kotlin.jvm.internal.l.g(r11, r8)
            r1 = 0
            r2 = 0
            r4 = 3
            r5 = 0
            r0 = r6
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            z0.C0 r6 = C4.f.h(r11)
            r0._handler = r6
            java.lang.String r6 = ""
            z0.C0 r6 = C4.f.h(r6)
            r0._logKey = r6
            z0.C0 r6 = C4.f.h(r9)
            r0._scheme = r6
            r6 = 0
            java.lang.Double r6 = java.lang.Double.valueOf(r6)
            z0.C0 r6 = C4.f.h(r6)
            r0.topInset$delegate = r6
            return
    }

    private static java.lang.Object getHandler$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitSandboxedWebView r0) {
            z0.t0<com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler> r0 = r0._handler
            return r0
    }

    private static java.lang.Object getLogKey$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitSandboxedWebView r0) {
            z0.t0<java.lang.String> r0 = r0._logKey
            return r0
    }

    private static java.lang.Object getScheme$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitSandboxedWebView r0) {
            z0.t0<java.lang.String> r0 = r0._scheme
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            r0 = 797114011(0x2f82fe9b, float:2.382777E-10)
            r1.P(r0)
            ai.o r0 = new ai.o
            java.lang.String r1 = "An operation is not implemented: Implement UIKitSandboxedWebView"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler getHandler() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler> r0 = r0._handler
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler r0 = (com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public java.lang.String getLogKey() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0._logKey
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public java.lang.String getScheme() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0._scheme
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public double getTopInset() {
            r2 = this;
            z0.t0 r2 = r2.topInset$delegate
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            double r0 = r2.doubleValue()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public void setHandler(com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler r1) {
            r0 = this;
            z0.t0<com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler> r0 = r0._handler
            r0.setValue(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public void setLogKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<java.lang.String> r1 = r1._logKey
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public void setScheme(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<java.lang.String> r1 = r1._scheme
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public void setTopInset(double r1) {
            r0 = this;
            z0.t0 r0 = r0.topInset$delegate
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.setValue(r1)
            return
    }
}
