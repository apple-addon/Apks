package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u001d\u001eJ\b\u0010\u001b\u001a\u00020\u001cH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u0012\u0010\u000f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\u0002\u001c\u001f¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;", "", "title", "", "getTitle", "()Ljava/lang/String;", "isVisualEffectViewHidden", "", "()Z", "style", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "prefersLargeTitles", "getPrefersLargeTitles", "isHidden", "leftItems", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "getLeftItems", "()Ljava/util/List;", "rightItems", "getRightItems", "backgroundColor", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "freeze", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;", "Frozen", "Live", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
interface UIKitNavigationBarInternalState {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001f\u001a\u00020\u0000H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;", "bar", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V", "title", "", "getTitle", "()Ljava/lang/String;", "isVisualEffectViewHidden", "", "()Z", "style", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "prefersLargeTitles", "getPrefersLargeTitles", "isHidden", "leftItems", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "getLeftItems", "()Ljava/util/List;", "rightItems", "getRightItems", "backgroundColor", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "freeze", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Frozen implements com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor backgroundColor;
        private final boolean isHidden;
        private final boolean isVisualEffectViewHidden;
        private final java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> leftItems;
        private final boolean prefersLargeTitles;
        private final java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> rightItems;
        private final com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style style;
        private final java.lang.String title;

        public Frozen(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r2) {
                r1 = this;
                java.lang.String r0 = "bar"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                java.lang.String r0 = r2.getTitle()
                r1.title = r0
                boolean r0 = r2.isVisualEffectViewHidden()
                r1.isVisualEffectViewHidden = r0
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = r2.getStyle()
                r1.style = r0
                boolean r0 = r2.getPrefersLargeTitles()
                r1.prefersLargeTitles = r0
                boolean r0 = r2.isHidden()
                r1.isHidden = r0
                z0.t0 r0 = r2.getLeftItems()
                java.lang.Object r0 = r0.getValue()
                java.util.List r0 = (java.util.List) r0
                r1.leftItems = r0
                z0.t0 r0 = r2.getRightItems()
                java.lang.Object r0 = r0.getValue()
                java.util.List r0 = (java.util.List) r0
                r1.rightItems = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor r2 = r2.getBackgroundColor()
                java.lang.String r0 = "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor"
                kotlin.jvm.internal.l.e(r2, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor) r2
                r1.backgroundColor = r2
                return
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState.Frozen freeze() {
                r0 = this;
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor getBackgroundColor() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r0 = r0.backgroundColor
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> getLeftItems() {
                r0 = this;
                java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> r0 = r0.leftItems
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public boolean getPrefersLargeTitles() {
                r0 = this;
                boolean r0 = r0.prefersLargeTitles
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> getRightItems() {
                r0 = this;
                java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> r0 = r0.rightItems
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style getStyle() {
                r0 = this;
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = r0.style
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.title
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public boolean isHidden() {
                r0 = this;
                boolean r0 = r0.isHidden
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public boolean isVisualEffectViewHidden() {
                r0 = this;
                boolean r0 = r0.isVisualEffectViewHidden
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010!\u001a\u00020\"H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;", "bar", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V", "getBar", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "title", "", "getTitle", "()Ljava/lang/String;", "isVisualEffectViewHidden", "", "()Z", "style", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "prefersLargeTitles", "getPrefersLargeTitles", "isHidden", "leftItems", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "getLeftItems", "()Ljava/util/List;", "rightItems", "getRightItems", "backgroundColor", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "freeze", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Live implements com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar bar;

        public Live(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r2) {
                r1 = this;
                java.lang.String r0 = "bar"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.bar = r2
                return
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState.Frozen freeze() {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState$Frozen r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState$Frozen
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r1 = r1.bar
                r0.<init>(r1)
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor getBackgroundColor() {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r1 = r1.bar
                com.apple.mediaservices.amskit.webcontainers.IViewColor r1 = r1.getBackgroundColor()
                java.lang.String r0 = "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor"
                kotlin.jvm.internal.l.e(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor) r1
                return r1
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar getBar() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = r0.bar
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> getLeftItems() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = r0.bar
                z0.t0 r0 = r0.getLeftItems()
                java.lang.Object r0 = r0.getValue()
                java.util.List r0 = (java.util.List) r0
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public boolean getPrefersLargeTitles() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = r0.bar
                z0.t0 r0 = r0.getPrefersLargeTitlesState()
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> getRightItems() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = r0.bar
                z0.t0 r0 = r0.getRightItems()
                java.lang.Object r0 = r0.getValue()
                java.util.List r0 = (java.util.List) r0
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style getStyle() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = r0.bar
                z0.t0 r0 = r0.getStyleState()
                java.lang.Object r0 = r0.getValue()
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = (com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style) r0
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public java.lang.String getTitle() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = r0.bar
                z0.t0 r0 = r0.getTitleState()
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public boolean isHidden() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = r0.bar
                z0.t0 r0 = r0.isHiddenState()
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public boolean isVisualEffectViewHidden() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = r0.bar
                z0.t0 r0 = r0.isVisualEffectViewHiddenState()
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }
    }

    com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState.Frozen freeze();

    com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor getBackgroundColor();

    java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> getLeftItems();

    boolean getPrefersLargeTitles();

    java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem> getRightItems();

    com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style getStyle();

    java.lang.String getTitle();

    boolean isHidden();

    boolean isVisualEffectViewHidden();
}
