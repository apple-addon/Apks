package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B3\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0004\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "", "Lcom/apple/mediaservices/amskit/bindings/WebAppearance;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebAppearance;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "backgroundColor", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "", "clientHandlesDismissability", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Z)V", "", "name", "", "updateBackgroundColor", "(Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/bindings/WebAppearance;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebAppearance;", "value", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "getClientHandlesDismissability", "()Z", "setClientHandlesDismissability", "(Z)V", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebAppearance {
    public static final com.apple.mediaservices.amskit.webcontainers.WebAppearance.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.WebAppearance internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "makeDefault", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "makeTableView", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.webcontainers.WebAppearance makeDefault(com.apple.mediaservices.amskit.webcontainers.IViewFactory r1, com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3) {
                r0 = this;
                java.lang.String r0 = "viewFactory"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "scope"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.AndroidViewFactory r0 = com.apple.mediaservices.amskit.webcontainers.IViewFactoryKt.nativeWrapper(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.WebAppearance r0 = com.apple.mediaservices.amskit.bindings.WebAppearance.makeDefault(r0)
                java.lang.String r1 = "makeDefault(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                com.apple.mediaservices.amskit.webcontainers.WebAppearance r0 = com.apple.mediaservices.amskit.webcontainers.WebAppearanceKt.wrap(r0)
                return r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.WebAppearance makeTableView(com.apple.mediaservices.amskit.webcontainers.IViewFactory r1, com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3) {
                r0 = this;
                java.lang.String r0 = "viewFactory"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "scope"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.AndroidViewFactory r0 = com.apple.mediaservices.amskit.webcontainers.IViewFactoryKt.nativeWrapper(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.WebAppearance r0 = com.apple.mediaservices.amskit.bindings.WebAppearance.makeTableView(r0)
                java.lang.String r1 = "makeTableView(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                com.apple.mediaservices.amskit.webcontainers.WebAppearance r0 = com.apple.mediaservices.amskit.webcontainers.WebAppearanceKt.wrap(r0)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.WebAppearance$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.WebAppearance$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.WebAppearance.Companion = r0
            return
    }

    public WebAppearance(com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3, com.apple.mediaservices.amskit.webcontainers.IViewColor r4, com.apple.mediaservices.amskit.webcontainers.IViewFactory r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "backgroundColor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "viewFactory"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.WebAppearance r0 = new com.apple.mediaservices.amskit.bindings.WebAppearance
            com.apple.mediaservices.amskit.bindings.IViewColor r4 = com.apple.mediaservices.amskit.webcontainers.IViewColorKt.nativeWrapper(r4)
            com.apple.mediaservices.amskit.bindings.AndroidViewFactory r2 = com.apple.mediaservices.amskit.webcontainers.IViewFactoryKt.nativeWrapper(r5, r2, r3)
            r0.<init>(r4, r2, r6)
            r1.<init>(r0)
            return
    }

    public /* synthetic */ WebAppearance(com.apple.mediaservices.amskit.AMSKit r7, Nj.G r8, com.apple.mediaservices.amskit.webcontainers.IViewColor r9, com.apple.mediaservices.amskit.webcontainers.IViewFactory r10, boolean r11, int r12, kotlin.jvm.internal.C5263g r13) {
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

    public WebAppearance(com.apple.mediaservices.amskit.bindings.WebAppearance r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.webcontainers.IViewColor getBackgroundColor() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebAppearance r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.IViewColor r1 = r1.getBackgroundColor()
            java.lang.String r0 = "getBackgroundColor(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.IViewColor r1 = com.apple.mediaservices.amskit.webcontainers.IViewColorKt.unwrap(r1)
            return r1
    }

    public final boolean getClientHandlesDismissability() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebAppearance r0 = r0.internal
            boolean r0 = r0.getClientHandlesDismissability()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.WebAppearance getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebAppearance r0 = r0.internal
            return r0
    }

    public final void setBackgroundColor(com.apple.mediaservices.amskit.webcontainers.IViewColor r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.WebAppearance r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.IViewColor r2 = com.apple.mediaservices.amskit.webcontainers.IViewColorKt.nativeWrapper(r2)
            r1.setBackgroundColor(r2)
            return
    }

    public final void setClientHandlesDismissability(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebAppearance r0 = r0.internal
            r0.setClientHandlesDismissability(r1)
            return
    }

    public final void updateBackgroundColor(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.StringView$Companion r0 = com.apple.mediaservices.amskit.bindings.StringView.Companion
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            r0.<init>(r4)
            com.apple.mediaservices.amskit.bindings.StringView r1 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L2b
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L2b
            r2 = 0
            r1.<init>(r0, r4, r2)     // Catch: java.lang.Throwable -> L2b
            com.apple.mediaservices.amskit.bindings.WebAppearance r3 = r3.internal     // Catch: java.lang.Throwable -> L24
            r3.updateBackgroundColor(r1)     // Catch: java.lang.Throwable -> L24
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L24
            r1.close()     // Catch: java.lang.Throwable -> L2b
            r0.close()
            return
        L24:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L26
        L26:
            r4 = move-exception
            N5.b0.b(r1, r3)     // Catch: java.lang.Throwable -> L2b
            throw r4     // Catch: java.lang.Throwable -> L2b
        L2b:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L2d
        L2d:
            r4 = move-exception
            N5.b0.b(r0, r3)
            throw r4
    }
}
