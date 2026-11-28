package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001SB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00062\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u0019H\u0007¢\u0006\u0004\b\u0015\u0010\u001cR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R(\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010!\"\u0004\b*\u0010#R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010 \u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R(\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010 \u001a\u0004\b/\u0010!\"\u0004\b0\u0010#R+\u00103\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010 \u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010:\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010 \u001a\u0004\b8\u00104\"\u0004\b9\u00106R+\u0010@\u001a\u00020'2\u0006\u00101\u001a\u00020'8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010 \u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R+\u0010B\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010 \u001a\u0004\bB\u00104\"\u0004\bC\u00106R+\u0010I\u001a\u00020-2\u0006\u00101\u001a\u00020-8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010 \u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u000b0\u001d8\u0006¢\u0006\f\n\u0004\bK\u0010 \u001a\u0004\bL\u0010!R#\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u000b0\u001d8\u0006¢\u0006\f\n\u0004\bM\u0010 \u001a\u0004\bN\u0010!R+\u0010O\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00070\u001d8\u0006¢\u0006\f\n\u0004\bO\u0010 \u001a\u0004\bP\u0010!R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010 ¨\u0006T"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "<init>", "()V", "Lkotlin/Function0;", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "action", "setBackAction", "(Loi/a;)V", "", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "items", "updateLeftBarButtonItems", "(Ljava/util/List;)V", "updateRightBarButtonItems", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "animation", "swapTo", "(Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V", "Render", "(Lz0/n;I)V", "Lz0/W;", "scrolly", "Lkotlin/Function1;", "", "onHeightChange", "(Lz0/W;Loi/l;Lz0/n;I)V", "Lz0/t0;", "", "isHiddenState", "Lz0/t0;", "()Lz0/t0;", "setHiddenState", "(Lz0/t0;)V", "prefersLargeTitlesState", "getPrefersLargeTitlesState", "setPrefersLargeTitlesState", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "styleState", "getStyleState", "setStyleState", "isVisualEffectViewHiddenState", "setVisualEffectViewHiddenState", "", "titleState", "getTitleState", "setTitleState", "<set-?>", "isHidden$delegate", "isHidden", "()Z", "setHidden", "(Z)V", "prefersLargeTitles$delegate", "getPrefersLargeTitles", "setPrefersLargeTitles", "prefersLargeTitles", "style$delegate", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "setStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;)V", "style", "isVisualEffectViewHidden$delegate", "isVisualEffectViewHidden", "setVisualEffectViewHidden", "title$delegate", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "leftItems", "getLeftItems", "rightItems", "getRightItems", "backAction", "getBackAction", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;", "navigationItemState", "NavigationItemState", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitNavigationBar extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.INavigationBar {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<p308oi.a<kotlin.Unit>> backAction;
    private final p506z0.InterfaceC7000t0 isHidden$delegate;
    private p506z0.InterfaceC7000t0<java.lang.Boolean> isHiddenState;
    private final p506z0.InterfaceC7000t0 isVisualEffectViewHidden$delegate;
    private p506z0.InterfaceC7000t0<java.lang.Boolean> isVisualEffectViewHiddenState;
    private final p506z0.InterfaceC7000t0<java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem>> leftItems;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState> navigationItemState;
    private final p506z0.InterfaceC7000t0 prefersLargeTitles$delegate;
    private p506z0.InterfaceC7000t0<java.lang.Boolean> prefersLargeTitlesState;
    private final p506z0.InterfaceC7000t0<java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem>> rightItems;
    private final p506z0.InterfaceC7000t0 style$delegate;
    private p506z0.InterfaceC7000t0<com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style> styleState;
    private final p506z0.InterfaceC7000t0 title$delegate;
    private p506z0.InterfaceC7000t0<java.lang.String> titleState;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;", "", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;", "internalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "animationSpec", "<init>", "(Lz0/t0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)V", "component1", "()Lz0/t0;", "component2", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "copy", "(Lz0/t0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lz0/t0;", "getInternalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "getAnimationSpec", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NavigationItemState {
        private final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec animationSpec;
        private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> internalState;

        public NavigationItemState(p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r2, com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r3) {
                r1 = this;
                java.lang.String r0 = "internalState"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "animationSpec"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.internalState = r2
                r1.animationSpec = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState r0, p506z0.InterfaceC7000t0 r1, com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r1 = r0.internalState
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2 = r0.animationSpec
            Lc:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState r0 = r0.copy(r1, r2)
                return r0
        }

        public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> component1() {
                r0 = this;
                z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r0 = r0.internalState
                return r0
        }

        public final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec component2() {
                r0 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r0 = r0.animationSpec
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState copy(p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r1, com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2) {
                r0 = this;
                java.lang.String r0 = "internalState"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "animationSpec"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState) r5
                z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r1 = r4.internalState
                z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r3 = r5.internalState
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r4 = r4.animationSpec
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r5 = r5.animationSpec
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec getAnimationSpec() {
                r0 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r0 = r0.animationSpec
                return r0
        }

        public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> getInternalState() {
                r0 = this;
                z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r0 = r0.internalState
                return r0
        }

        public int hashCode() {
                r1 = this;
                z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r0 = r1.internalState
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r1 = r1.animationSpec
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "NavigationItemState(internalState="
                r0.<init>(r1)
                z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState> r1 = r2.internalState
                r0.append(r1)
                java.lang.String r1 = ", animationSpec="
                r0.append(r1)
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2 = r2.animationSpec
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }


    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.None     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Push     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Pop     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public UIKitNavigationBar() {
            r6 = this;
            r2 = 0
            r3 = 0
            r1 = 0
            r4 = 7
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r6)
            r0.isHiddenState = r1
            z0.C0 r1 = C4.f.h(r6)
            r0.prefersLargeTitlesState = r1
            com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r1 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.RoundedButtons
            z0.C0 r1 = C4.f.h(r1)
            r0.styleState = r1
            z0.C0 r6 = C4.f.h(r6)
            r0.isVisualEffectViewHiddenState = r6
            java.lang.String r6 = ""
            z0.C0 r6 = C4.f.h(r6)
            r0.titleState = r6
            z0.t0<java.lang.Boolean> r1 = r0.isHiddenState
            r0.isHidden$delegate = r1
            z0.t0<java.lang.Boolean> r1 = r0.prefersLargeTitlesState
            r0.prefersLargeTitles$delegate = r1
            z0.t0<com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style> r1 = r0.styleState
            r0.style$delegate = r1
            z0.t0<java.lang.Boolean> r1 = r0.isVisualEffectViewHiddenState
            r0.isVisualEffectViewHidden$delegate = r1
            r0.title$delegate = r6
            bi.x r6 = p042bi.x.f36258a
            z0.C0 r1 = C4.f.h(r6)
            r0.leftItems = r1
            z0.C0 r6 = C4.f.h(r6)
            r0.rightItems = r6
            r6 = 0
            z0.C0 r6 = C4.f.h(r6)
            r0.backAction = r6
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState r6 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState$Live r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState$Live
            r1.<init>(r0)
            z0.C0 r1 = C4.f.h(r1)
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$NoAnimation r2 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.NoAnimation.INSTANCE
            r6.<init>(r1, r2)
            z0.C0 r6 = C4.f.h(r6)
            r0.navigationItemState = r6
            return
    }

    private static final kotlin.Unit Render$lambda$4$lambda$3(int r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit Render$lambda$5(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit Render$lambda$6(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0, p506z0.W r1, p308oi.l r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            r0.Render(r1, r2, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit Render$lambda$7(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0, p506z0.W r1, p308oi.l r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            r0.Render(r1, r2, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0, p506z0.W r1, p308oi.l r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            kotlin.Unit r0 = Render$lambda$7(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ kotlin.Unit k(int r0) {
            kotlin.Unit r0 = Render$lambda$4$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit l(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$5(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit m(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0, p506z0.W r1, p308oi.l r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            kotlin.Unit r0 = Render$lambda$6(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public final void Render(p506z0.W r8, p308oi.l<? super java.lang.Integer, kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11) {
            r7 = this;
            java.lang.String r0 = "scrolly"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onHeightChange"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 157155425(0x95e0061, float:2.6722456E-33)
            z0.q r10 = r10.i(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L20
            boolean r0 = r10.O(r8)
            if (r0 == 0) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = 2
        L1e:
            r0 = r0 | r11
            goto L21
        L20:
            r0 = r11
        L21:
            r1 = r11 & 48
            if (r1 != 0) goto L31
            boolean r1 = r10.C(r9)
            if (r1 == 0) goto L2e
            r1 = 32
            goto L30
        L2e:
            r1 = 16
        L30:
            r0 = r0 | r1
        L31:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L41
            boolean r1 = r10.C(r7)
            if (r1 == 0) goto L3e
            r1 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r1 = 128(0x80, float:1.8E-43)
        L40:
            r0 = r0 | r1
        L41:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L56
            boolean r1 = r10.j()
            if (r1 != 0) goto L4e
            goto L56
        L4e:
            r10.I()
            r1 = r7
            r2 = r8
            r3 = r9
            r7 = r11
            goto Lae
        L56:
            int r0 = r0 >> 6
            r0 = r0 & 14
            r7.TrackLifecycle(r10, r0)
            boolean r0 = r7.isHidden()
            if (r0 == 0) goto L76
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto Lbb
            com.apple.mediaservices.amsuikit.pageview.webcontainer.y r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.y
            r5 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f85921d = r0
            return
        L76:
            r1 = r7
            r2 = r8
            r3 = r9
            r7 = r11
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState> r8 = r1.navigationItemState
            java.lang.Object r8 = r8.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState r8 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState) r8
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r4 = r8.getAnimationSpec()
            z0.t0 r8 = r8.getInternalState()
            java.lang.Object r8 = r8.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState r8 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState) r8
            com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r9 = r1.getUserInterfaceStyle()
            r6 = r1
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$Render$5 r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$Render$5
            r5 = r3
            r3 = r2
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r8 = r1
            r2 = r3
            r3 = r5
            r1 = r6
            r11 = 922884908(0x37021b2c, float:7.75493E-6)
            r0 = 1
            H0.h r8 = H0.i.c(r11, r0, r8, r10)
            r11 = 48
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt.WebContainerViewTheme(r9, r8, r10, r11)
        Lae:
            z0.S0 r8 = r10.a0()
            if (r8 == 0) goto Lbb
            W.J r9 = new W.J
            r9.<init>(r1, r2, r3, r7)
            r8.f85921d = r9
        Lbb:
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r6, int r7) {
            r5 = this;
            r0 = 1184441695(0x4699255f, float:19602.686)
            z0.q r6 = r6.i(r0)
            r0 = r7 & 6
            r1 = 2
            if (r0 != 0) goto L17
            boolean r0 = r6.C(r5)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = r1
        L15:
            r0 = r0 | r7
            goto L18
        L17:
            r0 = r7
        L18:
            r2 = r0 & 3
            if (r2 != r1) goto L27
            boolean r1 = r6.j()
            if (r1 != 0) goto L23
            goto L27
        L23:
            r6.I()
            goto L5e
        L27:
            r1 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r6.P(r1)
            java.lang.Object r2 = r6.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L3e
            z0.z0 r2 = new z0.z0
            r4 = 0
            r2.<init>(r4)
            r6.t(r2)
        L3e:
            z0.q0 r2 = (p506z0.InterfaceC6995q0) r2
            r4 = 0
            java.lang.Object r1 = J3.C.d(r1, r6, r4)
            if (r1 != r3) goto L50
            Sa.C r1 = new Sa.C
            r3 = 6
            r1.<init>(r3)
            r6.t(r1)
        L50:
            oi.l r1 = (p308oi.l) r1
            r6.Y(r4)
            int r0 = r0 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 54
            r5.Render(r2, r1, r6, r0)
        L5e:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L6b
            Sb.C1 r0 = new Sb.C1
            r0.<init>(r5, r7)
            r6.f85921d = r0
        L6b:
            return
    }

    public final p506z0.InterfaceC7000t0<p308oi.a<kotlin.Unit>> getBackAction() {
            r0 = this;
            z0.t0<oi.a<kotlin.Unit>> r0 = r0.backAction
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem>> getLeftItems() {
            r0 = this;
            z0.t0<java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem>> r0 = r0.leftItems
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public boolean getPrefersLargeTitles() {
            r0 = this;
            z0.t0 r0 = r0.prefersLargeTitles$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.lang.Boolean> getPrefersLargeTitlesState() {
            r0 = this;
            z0.t0<java.lang.Boolean> r0 = r0.prefersLargeTitlesState
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem>> getRightItems() {
            r0 = this;
            z0.t0<java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem>> r0 = r0.rightItems
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style getStyle() {
            r0 = this;
            z0.t0 r0 = r0.style$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = (com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style) r0
            return r0
    }

    public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style> getStyleState() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style> r0 = r0.styleState
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public java.lang.String getTitle() {
            r0 = this;
            z0.t0 r0 = r0.title$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.lang.String> getTitleState() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0.titleState
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public boolean isHidden() {
            r0 = this;
            z0.t0 r0 = r0.isHidden$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.lang.Boolean> isHiddenState() {
            r0 = this;
            z0.t0<java.lang.Boolean> r0 = r0.isHiddenState
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public boolean isVisualEffectViewHidden() {
            r0 = this;
            z0.t0 r0 = r0.isVisualEffectViewHidden$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.lang.Boolean> isVisualEffectViewHiddenState() {
            r0 = this;
            z0.t0<java.lang.Boolean> r0 = r0.isVisualEffectViewHiddenState
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setBackAction(p308oi.a<kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<oi.a<kotlin.Unit>> r1 = r1.backAction
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setHidden(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.isHidden$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setHiddenState(p506z0.InterfaceC7000t0<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.isHiddenState = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setPrefersLargeTitles(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.prefersLargeTitles$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setPrefersLargeTitlesState(p506z0.InterfaceC7000t0<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.prefersLargeTitlesState = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setStyle(com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.style$delegate
            r1.setValue(r2)
            return
    }

    public final void setStyleState(p506z0.InterfaceC7000t0<com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.styleState = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.title$delegate
            r1.setValue(r2)
            return
    }

    public final void setTitleState(p506z0.InterfaceC7000t0<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.titleState = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setVisualEffectViewHidden(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.isVisualEffectViewHidden$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setVisualEffectViewHiddenState(p506z0.InterfaceC7000t0<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.isVisualEffectViewHiddenState = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void swapTo(com.apple.mediaservices.amskit.webcontainers.ViewAnimation r4) {
            r3 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.toString()
            int[] r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L25
            r0 = 2
            if (r4 == r0) goto L22
            r0 = 3
            if (r4 != r0) goto L1c
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Back r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Back.INSTANCE
            goto L27
        L1c:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L22:
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Forward r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Forward.INSTANCE
            goto L27
        L25:
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$NoAnimation r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.NoAnimation.INSTANCE
        L27:
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState> r0 = r3.navigationItemState
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState) r0
            z0.t0 r0 = r0.getInternalState()
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState> r1 = r3.navigationItemState
            java.lang.Object r1 = r1.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.NavigationItemState) r1
            z0.t0 r1 = r1.getInternalState()
            java.lang.Object r1 = r1.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState) r1
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState$Frozen r1 = r1.freeze()
            r0.setValue(r1)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState> r0 = r3.navigationItemState
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar$NavigationItemState
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState$Live r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState$Live
            r2.<init>(r3)
            z0.C0 r3 = C4.f.h(r2)
            r1.<init>(r3, r4)
            r0.setValue(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void updateLeftBarButtonItems(java.util.List<? extends com.apple.mediaservices.amskit.webcontainers.IBarButtonItem> r4) {
            r3 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r4.next()
            com.apple.mediaservices.amskit.webcontainers.IBarButtonItem r1 = (com.apple.mediaservices.amskit.webcontainers.IBarButtonItem) r1
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem"
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem) r1
            r0.add(r1)
            goto L16
        L2d:
            r0.size()
            r0.toString()
            z0.t0<java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem>> r3 = r3.leftItems
            r3.setValue(r0)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void updateRightBarButtonItems(java.util.List<? extends com.apple.mediaservices.amskit.webcontainers.IBarButtonItem> r4) {
            r3 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r4.next()
            com.apple.mediaservices.amskit.webcontainers.IBarButtonItem r1 = (com.apple.mediaservices.amskit.webcontainers.IBarButtonItem) r1
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem"
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem) r1
            r0.add(r1)
            goto L16
        L2d:
            r0.size()
            r0.toString()
            z0.t0<java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem>> r3 = r3.rightItems
            r3.setValue(r0)
            return
    }
}
