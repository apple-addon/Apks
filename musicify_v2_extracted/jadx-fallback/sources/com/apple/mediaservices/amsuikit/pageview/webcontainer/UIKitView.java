package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0011\u0018\u0000 v2\u00020\u0001:\u0003wxvB'\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0000H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u001aJ'\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0001¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0001¢\u0006\u0004\b-\u0010%J\u001f\u00104\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\b\u0012\u0004\u0012\u00020\u000005H\u0016¢\u0006\u0004\b6\u00107J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020\u000005¢\u0006\u0004\b8\u00107R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\n0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010>R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020B0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010>R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020H0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010>R\"\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010>\u001a\u0004\bK\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00000M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010>R\u001a\u0010S\u001a\u00020R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00000W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0[8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R$\u0010c\u001a\u00020\n2\u0006\u0010_\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010\f\"\u0004\ba\u0010bR$\u0010\u0003\u001a\u00020d2\u0006\u0010_\u001a\u00020d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bi\u0010jR0\u0010p\u001a\b\u0012\u0004\u0012\u00020E0k2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020E0k8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010u\u001a\u00020H2\u0006\u0010_\u001a\u00020H8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u0010r\"\u0004\bs\u0010t¨\u0006y"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "backgroundColor", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "debugDescription", "()Ljava/lang/String;", "toString", "", "fromRoot", "getViewHierarchyString", "(Z)Ljava/lang/String;", "getRoot", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "depth", "buildTreeString", "(I)Ljava/lang/String;", "", "Render", "(Lz0/n;I)V", "RenderSubViews", "TrackLifecycle", "LO0/i;", "modifier", "Lkotlin/Function0;", "block", "RenderFrame", "(LO0/i;Loi/p;Lz0/n;II)V", "subview", "addSubview", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "removeFromSuperview", "()V", "animated", "present", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V", "dismiss", "(Z)V", "bringSubviewToFront", "", "alpha", "LHj/a;", "animationDuration", "setAlpha-HG0u8IE", "(DJ)V", "setAlpha", "LFj/i;", "children", "()LFj/i;", "iterateChildren", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "getEvents$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "Lz0/t0;", "_accessibilityIdentifier", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "_alphaAnimation", "_backgroundColor", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;", "_frame", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "_edgesPropagatingSafeAreaInsetsToSubviews", "Ljava/util/Set;", "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "_userInterfaceStyle", "parent", "getParent$AMSUIKit_release", "()Lz0/t0;", "LM0/q;", "_subviews", "LM0/q;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "_presentedView", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "window", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "", "getSubviews", "()Ljava/util/List;", "subviews", "Lz0/D1;", "getPresentedView$AMSUIKit_release", "()Lz0/D1;", "presentedView", "value", "getAccessibilityIdentifier", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "accessibilityIdentifier", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "getFrame", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "Ljava/util/EnumSet;", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()Ljava/util/EnumSet;", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(Ljava/util/EnumSet;)V", "edgesPropagatingSafeAreaInsetsToSubviews", "getUserInterfaceStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "setUserInterfaceStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;)V", "userInterfaceStyle", "Companion", "AlphaAnimation", "PresentedView", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitView implements com.apple.mediaservices.amskit.webcontainers.IView {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.Companion Companion = null;
    private final p506z0.InterfaceC7000t0<java.lang.String> _accessibilityIdentifier;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.AlphaAnimation> _alphaAnimation;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor> _backgroundColor;
    private final java.util.Set<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> _edgesPropagatingSafeAreaInsetsToSubviews;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame> _frame;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView> _presentedView;
    private final M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> _subviews;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle> _userInterfaceStyle;
    private final com.apple.mediaservices.amskit.webcontainers.IViewEvents events;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> parent;
    private final com.apple.mediaservices.amskit.webcontainers.IWindow window;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "", "", "alpha", "LHj/a;", "time", "<init>", "(DJLkotlin/jvm/internal/g;)V", "component1", "()D", "component2-UwyO8pc", "()J", "component2", "copy-HG0u8IE", "(DJ)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getAlpha", "J", "getTime-UwyO8pc", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AlphaAnimation {
        private final double alpha;
        private final long time;

        private AlphaAnimation(double r1, long r3) {
                r0 = this;
                r0.<init>()
                r0.alpha = r1
                r0.time = r3
                return
        }

        public /* synthetic */ AlphaAnimation(double r1, long r3, kotlin.jvm.internal.C5263g r5) {
                r0 = this;
                r0.<init>(r1, r3)
                return
        }

        /* JADX INFO: renamed from: copy-HG0u8IE$default, reason: not valid java name */
        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.AlphaAnimation m414copyHG0u8IE$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.AlphaAnimation r0, double r1, long r3, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                double r1 = r0.alpha
            L6:
                r5 = r5 & 2
                if (r5 == 0) goto Lc
                long r3 = r0.time
            Lc:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation r0 = r0.m416copyHG0u8IE(r1, r3)
                return r0
        }

        public final double component1() {
                r2 = this;
                double r0 = r2.alpha
                return r0
        }

        /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name */
        public final long m415component2UwyO8pc() {
                r2 = this;
                long r0 = r2.time
                return r0
        }

        /* JADX INFO: renamed from: copy-HG0u8IE, reason: not valid java name */
        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.AlphaAnimation m416copyHG0u8IE(double r7, long r9) {
                r6 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation
                r5 = 0
                r1 = r7
                r3 = r9
                r0.<init>(r1, r3, r5)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.AlphaAnimation
                r2 = 0
                if (r1 != 0) goto La
                goto L16
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation r8 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.AlphaAnimation) r8
                double r3 = r7.alpha
                double r5 = r8.alpha
                int r1 = java.lang.Double.compare(r3, r5)
                if (r1 == 0) goto L17
            L16:
                return r2
            L17:
                long r3 = r7.time
                long r7 = r8.time
                int r1 = Hj.a.f6551d
                int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                if (r7 != 0) goto L22
                return r0
            L22:
                return r2
        }

        public final double getAlpha() {
                r2 = this;
                double r0 = r2.alpha
                return r0
        }

        /* JADX INFO: renamed from: getTime-UwyO8pc, reason: not valid java name */
        public final long m417getTimeUwyO8pc() {
                r2 = this;
                long r0 = r2.time
                return r0
        }

        public int hashCode() {
                r3 = this;
                double r0 = r3.alpha
                int r0 = java.lang.Double.hashCode(r0)
                int r0 = r0 * 31
                long r1 = r3.time
                int r3 = Hj.a.f6551d
                int r3 = java.lang.Long.hashCode(r1)
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AlphaAnimation(alpha="
                r0.<init>(r1)
                double r1 = r3.alpha
                r0.append(r1)
                java.lang.String r1 = ", time="
                r0.append(r1)
                long r1 = r3.time
                java.lang.String r3 = Hj.a.u(r1)
                r0.append(r3)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "view", "LO0/i;", "modifier", "Lkotlin/Function0;", "", "block", "RenderFrame", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;Lz0/n;I)V", "", "alpha", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        private static final kotlin.Unit RenderFrame$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.Companion r6, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r7, O0.i r8, p308oi.p r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
                r10 = r10 | 1
                int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r11
                r0.RenderFrame(r1, r2, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.Companion r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, O0.i r2, p308oi.p r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
                kotlin.Unit r0 = RenderFrame$lambda$0(r0, r1, r2, r3, r4, r5, r6)
                return r0
        }

        public final void RenderFrame(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r7, O0.i r8, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11) {
                r6 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "modifier"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "block"
                kotlin.jvm.internal.l.g(r9, r0)
                r0 = -128062747(0xfffffffff85deae5, float:-1.8004091E34)
                z0.q r10 = r10.i(r0)
                r0 = r11 & 6
                if (r0 != 0) goto L25
                boolean r0 = r10.C(r7)
                if (r0 == 0) goto L22
                r0 = 4
                goto L23
            L22:
                r0 = 2
            L23:
                r0 = r0 | r11
                goto L26
            L25:
                r0 = r11
            L26:
                r1 = r11 & 48
                if (r1 != 0) goto L36
                boolean r1 = r10.O(r8)
                if (r1 == 0) goto L33
                r1 = 32
                goto L35
            L33:
                r1 = 16
            L35:
                r0 = r0 | r1
            L36:
                r1 = r11 & 384(0x180, float:5.38E-43)
                if (r1 != 0) goto L46
                boolean r1 = r10.C(r9)
                if (r1 == 0) goto L43
                r1 = 256(0x100, float:3.59E-43)
                goto L45
            L43:
                r1 = 128(0x80, float:1.8E-43)
            L45:
                r0 = r0 | r1
            L46:
                r1 = r0 & 147(0x93, float:2.06E-43)
                r2 = 146(0x92, float:2.05E-43)
                if (r1 != r2) goto L57
                boolean r1 = r10.j()
                if (r1 != 0) goto L53
                goto L57
            L53:
                r10.I()
                goto L72
            L57:
                r0 = r0 & 14
                r7.TrackLifecycle(r10, r0)
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r0 = r7.getUserInterfaceStyle()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$Companion$RenderFrame$1 r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$Companion$RenderFrame$1
                r1.<init>(r7, r8, r9)
                r2 = -1170666246(0xffffffffba390cfa, float:-7.0591236E-4)
                r3 = 1
                H0.h r1 = H0.i.c(r2, r3, r1, r10)
                r2 = 48
                com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt.WebContainerViewTheme(r0, r1, r10, r2)
            L72:
                z0.S0 r10 = r10.a0()
                if (r10 == 0) goto L84
                com.apple.mediaservices.amsuikit.pageview.webcontainer.M r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.M
                r1 = r6
                r2 = r7
                r3 = r8
                r4 = r9
                r5 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                r10.f85921d = r0
            L84:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "view", "LI/b0;", "", "state", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LI/b0;)V", "component1", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "component2", "()LI/b0;", "copy", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LI/b0;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "getView", "LI/b0;", "getState", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PresentedView {
        public static final int $stable = 8;
        private final I.C1230b0<java.lang.Boolean> state;
        private final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView view;

        public PresentedView(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2, I.C1230b0<java.lang.Boolean> r3) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.view = r2
                r1.state = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, I.C1230b0 r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r0.view
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                I.b0<java.lang.Boolean> r2 = r0.state
            Lc:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r0 = r0.copy(r1, r2)
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView component1() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r0.view
                return r0
        }

        public final I.C1230b0<java.lang.Boolean> component2() {
                r0 = this;
                I.b0<java.lang.Boolean> r0 = r0.state
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView copy(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, I.C1230b0<java.lang.Boolean> r2) {
                r0 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView) r5
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r4.view
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = r5.view
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                I.b0<java.lang.Boolean> r4 = r4.state
                I.b0<java.lang.Boolean> r5 = r5.state
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final I.C1230b0<java.lang.Boolean> getState() {
                r0 = this;
                I.b0<java.lang.Boolean> r0 = r0.state
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView getView() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r0.view
                return r0
        }

        public int hashCode() {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r1.view
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                I.b0<java.lang.Boolean> r1 = r1.state
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PresentedView(view="
                r0.<init>(r1)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r2.view
                r0.append(r1)
                java.lang.String r1 = ", state="
                r0.append(r1)
                I.b0<java.lang.Boolean> r2 = r2.state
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
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle[] r0 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r1 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.Unspecified     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r1 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.Light     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r1 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.Dark     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1", f = "UIKitView.kt", l = {309, 311}, m = "invokeSuspend")
    public static final class C42961 extends p150gi.h implements p308oi.p<Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView this$0;

        public C42961(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.C42961> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.C42961) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L6f
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                java.lang.Object r1 = r5.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r4 = r5.L$0
                Fj.k r4 = (Fj.k) r4
                p020ai.r.b(r6)
                goto L36
            L24:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                Fj.k r6 = (Fj.k) r6
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r5.this$0
                M0.q r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.access$get_subviews$p(r1)
                java.util.ListIterator r1 = r1.listIterator()
                r4 = r6
            L36:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L4f
                java.lang.Object r6 = r1.next()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r6
                r5.L$0 = r4
                r5.L$1 = r1
                r5.label = r3
                fi.a r6 = r4.a(r6, r5)
                if (r6 != r0) goto L36
                goto L6e
            L4f:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r6 = r5.this$0
                z0.t0 r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.access$get_presentedView$p(r6)
                java.lang.Object r6 = r6.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView) r6
                if (r6 == 0) goto L6f
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r6 = r6.getView()
                r1 = 0
                r5.L$0 = r1
                r5.L$1 = r1
                r5.label = r2
                fi.a r5 = r4.a(r6, r5)
                if (r5 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1", f = "UIKitView.kt", l = {333}, m = "invokeSuspend")
    public static final class C42971 extends p150gi.h implements p308oi.p<Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView this$0;

        public C42971(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.C42971> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView c(p042bi.C3148l r0) {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = invokeSuspend$lambda$1(r0)
                return r0
        }

        private static final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView invokeSuspend$lambda$1(p042bi.C3148l r2) {
            L0:
                boolean r0 = r2.isEmpty()
                if (r0 != 0) goto L1d
                java.lang.Object r0 = r2.first()
                java.util.Iterator r0 = (java.util.Iterator) r0
                boolean r1 = r0.hasNext()
                if (r1 != 0) goto L16
                r2.removeFirst()
                goto L0
            L16:
                java.lang.Object r2 = r0.next()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r2
                return r2
            L1d:
                r2 = 0
                return r2
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.C42971) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r6.L$3
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r1
                java.lang.Object r3 = r6.L$2
                oi.a r3 = (p308oi.a) r3
                java.lang.Object r4 = r6.L$1
                bi.l r4 = (p042bi.C3148l) r4
                java.lang.Object r5 = r6.L$0
                Fj.k r5 = (Fj.k) r5
                p020ai.r.b(r7)
                goto L5e
            L1d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L25:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                Fj.k r7 = (Fj.k) r7
                bi.l r1 = new bi.l
                r1.<init>()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = r6.this$0
                Fj.i r3 = r3.children()
                java.util.Iterator r3 = r3.iterator()
                r1.addLast(r3)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.S r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.S
                r3.<init>(r1)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r4 = invokeSuspend$lambda$1(r1)
                r5 = r4
                r4 = r1
                r1 = r5
                r5 = r7
            L4b:
                if (r1 == 0) goto L71
                r6.L$0 = r5
                r6.L$1 = r4
                r6.L$2 = r3
                r6.L$3 = r1
                r6.label = r2
                fi.a r7 = r5.a(r1, r6)
                if (r7 != r0) goto L5e
                return r0
            L5e:
                Fj.i r7 = r1.children()
                java.util.Iterator r7 = r7.iterator()
                r4.addLast(r7)
                java.lang.Object r7 = r3.invoke()
                r1 = r7
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r1
                goto L4b
            L71:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.Companion = r0
            r0 = 8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.$stable = r0
            return
    }

    public UIKitView() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public UIKitView(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r7, com.apple.mediaservices.amskit.webcontainers.ViewRect r8, com.apple.mediaservices.amskit.webcontainers.IViewEvents r9) {
            r6 = this;
            java.lang.String r0 = "backgroundColor"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "frame"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r9, r0)
            r6.<init>()
            r6.events = r9
            java.lang.String r9 = ""
            z0.C0 r9 = C4.f.h(r9)
            r6._accessibilityIdentifier = r9
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation
            int r9 = Hj.a.f6551d
            r9 = 0
            Hj.c r1 = Hj.c.MILLISECONDS
            long r3 = Gj.C1149a.u(r9, r1)
            r5 = 0
            r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r0.<init>(r1, r3, r5)
            z0.C0 r9 = C4.f.h(r0)
            r6._alphaAnimation = r9
            z0.C0 r7 = C4.f.h(r7)
            r6._backgroundColor = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame
            r7.<init>(r8)
            z0.C0 r7 = C4.f.h(r7)
            r6._frame = r7
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r7 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Top
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r8 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Left
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r9 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Bottom
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r0 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Right
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[] r7 = new com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[]{r7, r8, r9, r0}
            java.util.Set r7 = p042bi.L.t(r7)
            r6._edgesPropagatingSafeAreaInsetsToSubviews = r7
            com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r7 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.Unspecified
            z0.C0 r7 = C4.f.h(r7)
            r6._userInterfaceStyle = r7
            r7 = 0
            z0.C0 r8 = C4.f.h(r7)
            r6.parent = r8
            M0.q r8 = new M0.q
            r8.<init>()
            r6._subviews = r8
            z0.C0 r7 = C4.f.h(r7)
            r6._presentedView = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWindow r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWindow
            r7.<init>()
            r6.window = r7
            return
    }

    public UIKitView(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r3, com.apple.mediaservices.amskit.webcontainers.ViewRect r4, com.apple.mediaservices.amskit.webcontainers.IViewEvents r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r2 = this;
            r7 = r6 & 1
            if (r7 == 0) goto Le
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color
            int r7 = V0.C2558y.f23312j
            long r0 = V0.C2558y.f23310h
            r7 = 0
            r3.<init>(r0, r7)
        Le:
            r7 = r6 & 2
            if (r7 == 0) goto L18
            com.apple.mediaservices.amskit.webcontainers.ViewRect$Companion r4 = com.apple.mediaservices.amskit.webcontainers.ViewRect.Companion
            com.apple.mediaservices.amskit.webcontainers.ViewRect r4 = r4.empty()
        L18:
            r6 = r6 & 4
            if (r6 == 0) goto L1e
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r5 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
        L1e:
            r2.<init>(r3, r4, r5)
            return
    }

    private static final kotlin.Unit RenderFrame$lambda$13(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r6, O0.i r7, p308oi.p r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            r0.RenderFrame(r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final kotlin.Unit RenderSubViews$lambda$7(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.RenderSubViews(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final p506z0.Q TrackLifecycle$lambda$10$lambda$9(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, boolean r2, p506z0.S r3) {
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r3 = r1.events
            r3.viewWillAppear(r2)
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r3 = r1.events
            r3.viewDidAppear(r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1
            r3.<init>(r1, r2)
            return r3
    }

    private static final kotlin.Unit TrackLifecycle$lambda$12(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.TrackLifecycle(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ boolean a(O.g1 r0, java.lang.Object r1) {
            boolean r0 = bringSubviewToFront$lambda$21(r0, r1)
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_alphaAnimation$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0) {
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation> r0 = r0._alphaAnimation
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_backgroundColor$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0) {
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor> r0 = r0._backgroundColor
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_frame$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0) {
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame> r0 = r0._frame
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_presentedView$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0) {
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView> r0 = r0._presentedView
            return r0
    }

    public static final /* synthetic */ M0.q access$get_subviews$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0) {
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r0._subviews
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0, O0.i r1, p308oi.p r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = RenderFrame$lambda$13(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    private static final boolean bringSubviewToFront$lambda$20(com.apple.mediaservices.amskit.webcontainers.IView r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r2 != r1) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    private static final boolean bringSubviewToFront$lambda$21(p308oi.l r0, java.lang.Object r1) {
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final java.lang.CharSequence buildTreeString$lambda$4$lambda$2(int r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2) {
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            int r1 = r1 + 1
            java.lang.String r1 = r2.buildTreeString(r1)
            return r1
    }

    public static /* synthetic */ boolean c(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1) {
            boolean r0 = removeFromSuperview$lambda$15(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = RenderSubViews$lambda$7(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ p506z0.Q e(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, p506z0.S r2) {
            r0 = 0
            z0.Q r1 = TrackLifecycle$lambda$10$lambda$9(r1, r0, r2)
            return r1
    }

    public static /* synthetic */ boolean f(K.n1 r0, java.lang.Object r1) {
            boolean r0 = removeFromSuperview$lambda$16(r0, r1)
            return r0
    }

    public static /* synthetic */ boolean g(com.apple.mediaservices.amskit.webcontainers.IView r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1) {
            boolean r0 = bringSubviewToFront$lambda$20(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = TrackLifecycle$lambda$12(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.lang.CharSequence i(int r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1) {
            java.lang.CharSequence r0 = buildTreeString$lambda$4$lambda$2(r0, r1)
            return r0
    }

    private static final boolean removeFromSuperview$lambda$15(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r2 != r1) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    private static final boolean removeFromSuperview$lambda$16(p308oi.l r0, java.lang.Object r1) {
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public void Render(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r0 = 1969620087(0x75660477, float:2.9158175E32)
            r10.P(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$Render$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$Render$1
            r0.<init>(r9)
            r1 = 469425058(0x1bfadba2, float:4.1500965E-22)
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

    public final void RenderFrame(O0.i r8, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11, int r12) {
            r7 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 1129678472(0x43558688, float:213.52551)
            z0.q r5 = r10.i(r0)
            r10 = r12 & 1
            if (r10 == 0) goto L13
            r0 = r11 | 6
            goto L23
        L13:
            r0 = r11 & 6
            if (r0 != 0) goto L22
            boolean r0 = r5.O(r8)
            if (r0 == 0) goto L1f
            r0 = 4
            goto L20
        L1f:
            r0 = 2
        L20:
            r0 = r0 | r11
            goto L23
        L22:
            r0 = r11
        L23:
            r1 = r12 & 2
            if (r1 == 0) goto L2a
            r0 = r0 | 48
            goto L3a
        L2a:
            r1 = r11 & 48
            if (r1 != 0) goto L3a
            boolean r1 = r5.C(r9)
            if (r1 == 0) goto L37
            r1 = 32
            goto L39
        L37:
            r1 = 16
        L39:
            r0 = r0 | r1
        L3a:
            r1 = r12 & 4
            if (r1 == 0) goto L41
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L51
            boolean r1 = r5.C(r7)
            if (r1 == 0) goto L4e
            r1 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r1 = 128(0x80, float:1.8E-43)
        L50:
            r0 = r0 | r1
        L51:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L65
            boolean r1 = r5.j()
            if (r1 != 0) goto L5e
            goto L65
        L5e:
            r5.I()
            r10 = r9
            r9 = r8
            r8 = r7
            goto L83
        L65:
            if (r10 == 0) goto L69
            O0.i$a r8 = O0.i.a.f14365a
        L69:
            r3 = r8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$Companion r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.Companion
            int r8 = r0 >> 6
            r8 = r8 & 14
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            int r10 = r0 << 3
            r0 = r10 & 112(0x70, float:1.57E-43)
            r8 = r8 | r0
            r10 = r10 & 896(0x380, float:1.256E-42)
            r6 = r8 | r10
            r2 = r7
            r4 = r9
            r1.RenderFrame(r2, r3, r4, r5, r6)
            r8 = r2
            r10 = r4
            r9 = r3
        L83:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L90
            com.apple.mediaservices.amsuikit.pageview.webcontainer.G r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.G
            r7.<init>(r8, r9, r10, r11, r12)
            r0.f85921d = r7
        L90:
            return
    }

    public final void RenderSubViews(p506z0.InterfaceC6988n r7, int r8) {
            r6 = this;
            r0 = -639016567(0xffffffffd9e96189, float:-8.211364E15)
            z0.q r7 = r7.i(r0)
            r0 = r8 & 6
            r1 = 2
            if (r0 != 0) goto L17
            boolean r0 = r7.C(r6)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = r1
        L15:
            r0 = r0 | r8
            goto L18
        L17:
            r0 = r8
        L18:
            r0 = r0 & 3
            if (r0 != r1) goto L28
            boolean r0 = r7.j()
            if (r0 != 0) goto L23
            goto L28
        L23:
            r7.I()
            goto La5
        L28:
            r0 = 85404006(0x5172966, float:7.1075896E-36)
            r7.P(r0)
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r6._subviews
            java.util.ListIterator r0 = r0.listIterator()
        L34:
            r1 = r0
            M0.u r1 = (M0.u) r1
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L48
            java.lang.Object r1 = r1.next()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r1
            r1.Render(r7, r3)
            goto L34
        L48:
            r7.Y(r3)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView> r0 = r6._presentedView
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView) r0
            if (r0 != 0) goto L56
            goto La5
        L56:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r0.component1()
            I.b0 r0 = r0.component2()
            z0.C0 r2 = r0.f6712b
            java.lang.Object r2 = r2.getValue()
            r4 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r7.P(r4)
            boolean r4 = r7.C(r0)
            boolean r5 = r7.C(r1)
            r4 = r4 | r5
            boolean r5 = r7.C(r6)
            r4 = r4 | r5
            java.lang.Object r5 = r7.A()
            if (r4 != 0) goto L82
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r4) goto L8b
        L82:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$1$1 r5 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$1$1
            r4 = 0
            r5.<init>(r0, r1, r6, r4)
            r7.t(r5)
        L8b:
            oi.p r5 = (p308oi.p) r5
            r7.Y(r3)
            p506z0.V.g(r2, r5, r7)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$2 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$2
            r2.<init>(r0, r6, r1)
            r1 = 563716695(0x2199a257, float:1.0410654E-18)
            r3 = 1
            H0.h r1 = H0.i.c(r1, r3, r2, r7)
            r2 = 48
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(r0, r1, r7, r2)
        La5:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto Lb2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.K r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.K
            r0.<init>(r8, r6)
            r7.f85921d = r0
        Lb2:
            return
    }

    public final void TrackLifecycle(p506z0.InterfaceC6988n r7, int r8) {
            r6 = this;
            r0 = 801096974(0x2fbfc50e, float:3.4882713E-10)
            z0.q r7 = r7.i(r0)
            r0 = r8 & 6
            r1 = 2
            if (r0 != 0) goto L17
            boolean r0 = r7.C(r6)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = r1
        L15:
            r0 = r0 | r8
            goto L18
        L17:
            r0 = r8
        L18:
            r0 = r0 & 3
            if (r0 != r1) goto L27
            boolean r0 = r7.j()
            if (r0 != 0) goto L23
            goto L27
        L23:
            r7.I()
            goto L8b
        L27:
            r0 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r7.P(r0)
            boolean r0 = r7.C(r6)
            java.lang.Object r1 = r7.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L3b
            if (r1 != r2) goto L45
        L3b:
            Aa.a r1 = new Aa.a
            r0 = 12
            r1.<init>(r6, r0)
            r7.t(r1)
        L45:
            oi.l r1 = (p308oi.l) r1
            r0 = 0
            r7.Y(r0)
            p506z0.V.c(r6, r1, r7)
            java.util.WeakHashMap<android.view.View, S.w1> r1 = S.w1.f18866x
            S.w1 r1 = S.w1.a.c(r7)
            z0.E1 r3 = p312p1.C5675o0.f67966h
            java.lang.Object r3 = r7.y(r3)
            O1.c r3 = (O1.c) r3
            r4 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r7.P(r4)
            S.k1 r1 = r1.l
            boolean r4 = r7.O(r1)
            boolean r5 = r7.O(r3)
            r4 = r4 | r5
            boolean r5 = r7.C(r6)
            r4 = r4 | r5
            java.lang.Object r5 = r7.A()
            if (r4 != 0) goto L7a
            if (r5 != r2) goto L83
        L7a:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1 r5 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1
            r2 = 0
            r5.<init>(r1, r3, r6, r2)
            r7.t(r5)
        L83:
            oi.p r5 = (p308oi.p) r5
            r7.Y(r0)
            p506z0.V.e(r6, r1, r3, r5, r7)
        L8b:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L98
            com.apple.mediaservices.amsuikit.pageview.webcontainer.I r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.I
            r0.<init>(r8, r6)
            r7.f85921d = r0
        L98:
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void addSubview(com.apple.mediaservices.amskit.webcontainers.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            if (r0 == 0) goto L1c
            r1.toString()
            r2.toString()
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r1._subviews
            r0.add(r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r2
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r2 = r2.parent
            r2.setValue(r1)
            return
        L1c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "UIKitWebView only supports UIKitView subviews but found "
            r1.<init>(r0)
            java.lang.Class r2 = r2.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r1 = J3.C1330c.c(r0, r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void bringSubviewToFront(com.apple.mediaservices.amskit.webcontainers.IView r4) {
            r3 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            if (r0 == 0) goto L23
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r3._subviews
            O.g1 r1 = new O.g1
            r2 = 8
            r1.<init>(r4, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.H r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.H
            r2.<init>(r1)
            boolean r0 = r0.removeIf(r2)
            if (r0 == 0) goto L22
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r3 = r3._subviews
            r3.add(r4)
        L22:
            return
        L23:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "UIKitWebView only supports UIKitView subviews but found "
            r3.<init>(r0)
            java.lang.Class r4 = r4.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r3 = J3.C1330c.c(r0, r4, r3)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public java.lang.String buildTreeString(int r10) {
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = com.apple.mediaservices.amsuikit.utils.StringUtilsKt.indent(r10)
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1 = r9._subviews
            boolean r1 = r1.isEmpty()
            java.lang.String r2 = "\n"
            if (r1 != 0) goto L53
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            int r3 = r10 + 1
            java.lang.String r3 = com.apple.mediaservices.amsuikit.utils.StringUtilsKt.indent(r3)
            r1.append(r3)
            java.lang.String r3 = "[subviews]\n"
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r3 = r9._subviews
            com.apple.mediaservices.amsuikit.pageview.webcontainer.J r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.J
            r7.<init>(r10)
            r5 = 0
            r6 = 0
            java.lang.String r4 = "\n"
            r8 = 30
            java.lang.String r1 = p042bi.v.j0(r3, r4, r5, r6, r7, r8)
            r0.append(r1)
        L53:
            z0.D1 r9 = r9.getPresentedView$AMSUIKit_release()
            java.lang.Object r9 = r9.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r9 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView) r9
            if (r9 == 0) goto L84
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            int r10 = r10 + 1
            java.lang.String r2 = com.apple.mediaservices.amsuikit.utils.StringUtilsKt.indent(r10)
            r1.append(r2)
            java.lang.String r2 = "[presented]\n"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r9 = r9.getView()
            java.lang.String r9 = r9.buildTreeString(r10)
            r0.append(r9)
        L84:
            java.lang.String r9 = r0.toString()
            return r9
    }

    public Fj.i<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> children() {
            r2 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public java.lang.String debugDescription() {
            r5 = this;
            int r0 = java.lang.System.identityHashCode(r5)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r5.getClass()
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            vi.d r3 = r4.b(r3)
            java.lang.String r3 = r3.i()
            r2.append(r3)
            r3 = 64
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.append(r0)
            com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r5 = r5.getUserInterfaceStyle()
            int[] r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r0[r5]
            r0 = 1
            if (r5 == r0) goto L59
            r0 = 2
            if (r5 == r0) goto L53
            r0 = 3
            if (r5 != r0) goto L4d
            java.lang.String r5 = "(dark)"
            r1.append(r5)
            goto L5b
        L4d:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L53:
            java.lang.String r5 = "(light)"
            r1.append(r5)
            goto L5b
        L59:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L5b:
            java.lang.String r5 = r1.toString()
            return r5
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public void dismiss(boolean r2) {
            r1 = this;
            r1.toString()
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView> r0 = r1._presentedView
            java.lang.Object r0 = r0.getValue()
            java.util.Objects.toString(r0)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView> r0 = r1._presentedView
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView) r0
            if (r0 != 0) goto L17
            return
        L17:
            if (r2 == 0) goto L23
            I.b0 r1 = r0.getState()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.I(r2)
            return
        L23:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = r0.getView()
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r2 = r2.parent
            r0 = 0
            r2.setValue(r0)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView> r1 = r1._presentedView
            r1.setValue(r0)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final java.lang.String getAccessibilityIdentifier() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0._accessibilityIdentifier
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final com.apple.mediaservices.amskit.webcontainers.IViewColor getBackgroundColor() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor> r0 = r0._backgroundColor
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.webcontainers.IViewColor r0 = (com.apple.mediaservices.amskit.webcontainers.IViewColor) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final java.util.EnumSet<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> getEdgesPropagatingSafeAreaInsetsToSubviews() {
            r1 = this;
            java.lang.Class<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r0 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.class
            java.util.EnumSet r0 = java.util.EnumSet.noneOf(r0)
            java.util.Set<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r1 = r1._edgesPropagatingSafeAreaInsetsToSubviews
            java.util.Collection r1 = (java.util.Collection) r1
            r0.addAll(r1)
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.IViewEvents getEvents$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r0 = r0.events
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final com.apple.mediaservices.amskit.webcontainers.ViewRect getFrame() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame> r0 = r0._frame
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame) r0
            com.apple.mediaservices.amskit.webcontainers.ViewRect r0 = r0.toViewRect()
            return r0
    }

    public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> getParent$AMSUIKit_release() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r0.parent
            return r0
    }

    public final p506z0.D1<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView> getPresentedView$AMSUIKit_release() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView> r0 = r0._presentedView
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView getRoot() {
            r1 = this;
        L0:
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r1.parent
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            r1 = r0
            goto L0
    }

    public final java.util.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> getSubviews() {
            r1 = this;
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1 = r1._subviews
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView>"
            kotlin.jvm.internal.l.e(r1, r0)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle getUserInterfaceStyle() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle> r0 = r0._userInterfaceStyle
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r0 = (com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public java.lang.String getViewHierarchyString(boolean r4) {
            r3 = this;
            if (r4 == 0) goto L6
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = r3.getRoot()
        L6:
            r4 = 0
            java.lang.String r3 = r3.buildTreeString(r4)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.length()
            int r0 = r0 + (-1)
            if (r0 < 0) goto L30
        L18:
            int r1 = r0 + (-1)
            char r2 = r3.charAt(r0)
            boolean r2 = Gj.C1149a.q(r2)
            if (r2 != 0) goto L2b
            int r0 = r0 + 1
            java.lang.CharSequence r3 = r3.subSequence(r4, r0)
            goto L32
        L2b:
            if (r1 >= 0) goto L2e
            goto L30
        L2e:
            r0 = r1
            goto L18
        L30:
            java.lang.String r3 = ""
        L32:
            java.lang.String r3 = r3.toString()
            return r3
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public com.apple.mediaservices.amskit.webcontainers.IWindow getWindow() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWindow r0 = r0.window
            return r0
    }

    public final Fj.i<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> iterateChildren() {
            r2 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public void present(com.apple.mediaservices.amskit.webcontainers.IView r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.toString()
            r2.toString()
            boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            if (r0 == 0) goto L31
            I.b0 r0 = new I.b0
            r3 = r3 ^ 1
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0.<init>(r3)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r0.I(r3)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r2
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r3 = r2.parent
            r3.setValue(r1)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView> r1 = r1._presentedView
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView
            r3.<init>(r2, r0)
            r1.setValue(r3)
            return
        L31:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed requirement."
            r1.<init>(r2)
            throw r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void removeFromSuperview() {
            r3 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r3.parent
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r0
            if (r0 != 0) goto Le
            r3.toString()
            return
        Le:
            r3.toString()
            M0.q<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r0._subviews
            K.n1 r1 = new K.n1
            r2 = 7
            r1.<init>(r3, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.L r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.L
            r2.<init>(r1)
            r0.removeIf(r2)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r3 = r3.parent
            r0 = 0
            r3.setValue(r0)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setAccessibilityIdentifier(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<java.lang.String> r1 = r1._accessibilityIdentifier
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    /* JADX INFO: renamed from: setAlpha-HG0u8IE */
    public void mo365setAlphaHG0u8IE(double r7, long r9) {
            r6 = this;
            r6.toString()
            Hj.a.u(r9)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation> r6 = r6._alphaAnimation
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation
            r5 = 0
            r1 = r7
            r3 = r9
            r0.<init>(r1, r3, r5)
            r6.setValue(r0)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setBackgroundColor(com.apple.mediaservices.amskit.webcontainers.IViewColor r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor
            if (r0 == 0) goto Lf
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor> r1 = r1._backgroundColor
            r1.setValue(r2)
            return
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "UIKitColor expected"
            r1.<init>(r2)
            throw r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setEdgesPropagatingSafeAreaInsetsToSubviews(java.util.EnumSet<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r0 = r1._edgesPropagatingSafeAreaInsetsToSubviews
            r0.clear()
            java.util.Set<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r1 = r1._edgesPropagatingSafeAreaInsetsToSubviews
            r1.addAll(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setUserInterfaceStyle(com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle> r1 = r1._userInterfaceStyle
            r1.setValue(r2)
            return
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.debugDescription()
            return r0
    }
}
