package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\u0007\bB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006H\u0087 ¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;", "Lorg/bytedeco/javacpp/Pointer;", "p", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "getJVMView", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "Wrapper", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public final class AndroidViewUtils extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0007H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\bH\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\tH\u0083 J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fJ\u000e\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fJ\u000e\u0010\n\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0011J\u000e\u0010\n\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0016J\u000e\u0010\n\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;", "", "<init>", "()V", "getView", "view", "Lcom/apple/mediaservices/amskit/bindings/IView;", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "Lcom/apple/mediaservices/amskit/bindings/IWindowScene;", "getInternalView", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "Lcom/apple/mediaservices/amskit/bindings/IWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/bindings/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        private final java.lang.Object getView(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IView r1) {
                r0 = this;
                java.lang.Object r0 = com.apple.mediaservices.amskit.bindings.AndroidViewUtils.access$getView(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        private final java.lang.Object getView(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IViewColor r1) {
                r0 = this;
                java.lang.Object r0 = com.apple.mediaservices.amskit.bindings.AndroidViewUtils.access$getView(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        private final java.lang.Object getView(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IWindow r1) {
                r0 = this;
                java.lang.Object r0 = com.apple.mediaservices.amskit.bindings.AndroidViewUtils.access$getView(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        private final java.lang.Object getView(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IWindowScene r1) {
                r0 = this;
                java.lang.Object r0 = com.apple.mediaservices.amskit.bindings.AndroidViewUtils.access$getView(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IBarButtonItem getInternalView(com.apple.mediaservices.amskit.bindings.IBarButtonItem r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.IBarButtonItem
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.IBarButtonItem r9 = (com.apple.mediaservices.amskit.webcontainers.IBarButtonItem) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.INavigationBar getInternalView(com.apple.mediaservices.amskit.bindings.INavigationBar r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.INavigationBar
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.INavigationBar r9 = (com.apple.mediaservices.amskit.webcontainers.INavigationBar) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.INavigationView getInternalView(com.apple.mediaservices.amskit.bindings.INavigationView r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.INavigationView
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.INavigationView r9 = (com.apple.mediaservices.amskit.webcontainers.INavigationView) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IView getInternalView(com.apple.mediaservices.amskit.bindings.IView r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.IView
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.IView r9 = (com.apple.mediaservices.amskit.webcontainers.IView) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IViewColor getInternalView(com.apple.mediaservices.amskit.bindings.IViewColor r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.IViewColor
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.IViewColor r9 = (com.apple.mediaservices.amskit.webcontainers.IViewColor) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IWebContainerView getInternalView(com.apple.mediaservices.amskit.bindings.IWebContainerView r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.IWebContainerView
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.IWebContainerView r9 = (com.apple.mediaservices.amskit.webcontainers.IWebContainerView) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IWebView getInternalView(com.apple.mediaservices.amskit.bindings.IWebView r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.IWebView
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.IWebView r9 = (com.apple.mediaservices.amskit.webcontainers.IWebView) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IWindow getInternalView(com.apple.mediaservices.amskit.bindings.IWindow r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.IWindow
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.IWindow r9 = (com.apple.mediaservices.amskit.webcontainers.IWindow) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.IWindowScene getInternalView(com.apple.mediaservices.amskit.bindings.IWindowScene r10) {
                r9 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r9 = r9.getView(r10)
                boolean r10 = r9 instanceof com.apple.mediaservices.amskit.webcontainers.IWindowScene
                if (r10 == 0) goto L10
                com.apple.mediaservices.amskit.webcontainers.IWindowScene r9 = (com.apple.mediaservices.amskit.webcontainers.IWindowScene) r9
                return r9
            L10:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 56
                r8 = 0
                java.lang.String r3 = "view is not instance of IView"
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u000eH\u0083 ¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "Lorg/bytedeco/javacpp/Pointer;", "obj", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "(Lcom/apple/mediaservices/amskit/webcontainers/IWindow;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V", "allocate", "", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Wrapper extends org.bytedeco.javacpp.Pointer {
        public Wrapper(com.apple.mediaservices.amskit.webcontainers.IView r2) {
                r1 = this;
                java.lang.String r0 = "obj"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        public Wrapper(com.apple.mediaservices.amskit.webcontainers.IViewColor r2) {
                r1 = this;
                java.lang.String r0 = "obj"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        public Wrapper(com.apple.mediaservices.amskit.webcontainers.IWindow r2) {
                r1 = this;
                java.lang.String r0 = "obj"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        public Wrapper(com.apple.mediaservices.amskit.webcontainers.IWindowScene r2) {
                r1 = this;
                java.lang.String r0 = "obj"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        private final native void allocate(java.lang.Object r1);
    }

    static {
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Companion r0 = new com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Companion = r0
            return
    }

    public AndroidViewUtils() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public AndroidViewUtils(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public /* synthetic */ AndroidViewUtils(org.bytedeco.javacpp.Pointer r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ java.lang.Object access$getView(com.apple.mediaservices.amskit.bindings.IView r0) {
            java.lang.Object r0 = getView(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getView(com.apple.mediaservices.amskit.bindings.IViewColor r0) {
            java.lang.Object r0 = getView(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getView(com.apple.mediaservices.amskit.bindings.IWindow r0) {
            java.lang.Object r0 = getView(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getView(com.apple.mediaservices.amskit.bindings.IWindowScene r0) {
            java.lang.Object r0 = getView(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
    private static final native java.lang.Object getView(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IView r0);

    @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
    private static final native java.lang.Object getView(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IViewColor r0);

    @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
    private static final native java.lang.Object getView(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IWindow r0);

    @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
    private static final native java.lang.Object getView(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IWindowScene r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::AndroidView")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::AndroidViewUtils::Wrapper")
    public final native com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper getJVMView();
}
