package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Gj.C1149a;
import I.C1230b0;
import J3.C1330c;
import K.n1;
import O.g1;
import S.k1;
import S.w1;
import V0.C2558y;
import android.view.View;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewColor;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.IWindow;
import com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.apple.mediaservices.amskit.webcontainers.ViewRectEdges;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt;
import com.apple.mediaservices.amsuikit.utils.StringUtilsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p042bi.C3148l;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0011\u0018\u0000 v2\u00020\u0001:\u0003wxvB'\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0000H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u001aJ'\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0001¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0001¢\u0006\u0004\b-\u0010%J\u001f\u00104\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\b\u0012\u0004\u0012\u00020\u000005H\u0016¢\u0006\u0004\b6\u00107J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020\u000005¢\u0006\u0004\b8\u00107R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\n0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010>R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020B0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010>R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020H0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010>R\"\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010>\u001a\u0004\bK\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00000M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010>R\u001a\u0010S\u001a\u00020R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00000W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0[8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R$\u0010c\u001a\u00020\n2\u0006\u0010_\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010\f\"\u0004\ba\u0010bR$\u0010\u0003\u001a\u00020d2\u0006\u0010_\u001a\u00020d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bi\u0010jR0\u0010p\u001a\b\u0012\u0004\u0012\u00020E0k2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020E0k8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010u\u001a\u00020H2\u0006\u0010_\u001a\u00020H8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u0010r\"\u0004\bs\u0010t¨\u0006y"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "debugDescription", "()Ljava/lang/String;", "toString", "", "fromRoot", "getViewHierarchyString", "(Z)Ljava/lang/String;", "getRoot", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "depth", "buildTreeString", "(I)Ljava/lang/String;", "", "Render", "(Lz0/n;I)V", "RenderSubViews", "TrackLifecycle", "LO0/i;", "modifier", "Lkotlin/Function0;", "block", "RenderFrame", "(LO0/i;Loi/p;Lz0/n;II)V", "subview", "addSubview", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "removeFromSuperview", "()V", "animated", "present", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V", "dismiss", "(Z)V", "bringSubviewToFront", "", "alpha", "LHj/a;", "animationDuration", "setAlpha-HG0u8IE", "(DJ)V", "setAlpha", "LFj/i;", "children", "()LFj/i;", "iterateChildren", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "getEvents$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "Lz0/t0;", "_accessibilityIdentifier", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "_alphaAnimation", "_backgroundColor", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;", "_frame", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "_edgesPropagatingSafeAreaInsetsToSubviews", "Ljava/util/Set;", "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "_userInterfaceStyle", "parent", "getParent$AMSUIKit_release", "()Lz0/t0;", "LM0/q;", "_subviews", "LM0/q;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "_presentedView", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "window", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "", "getSubviews", "()Ljava/util/List;", "subviews", "Lz0/D1;", "getPresentedView$AMSUIKit_release", "()Lz0/D1;", "presentedView", "value", "getAccessibilityIdentifier", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "accessibilityIdentifier", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "getFrame", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "Ljava/util/EnumSet;", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()Ljava/util/EnumSet;", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(Ljava/util/EnumSet;)V", "edgesPropagatingSafeAreaInsetsToSubviews", "getUserInterfaceStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "setUserInterfaceStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;)V", "userInterfaceStyle", "Companion", "AlphaAnimation", "PresentedView", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitView implements IView {
    private final InterfaceC7000t0<String> _accessibilityIdentifier;
    private final InterfaceC7000t0<AlphaAnimation> _alphaAnimation;
    private final InterfaceC7000t0<UIKitColor> _backgroundColor;
    private final Set<ViewRectEdges> _edgesPropagatingSafeAreaInsetsToSubviews;
    private final InterfaceC7000t0<Frame> _frame;
    private final InterfaceC7000t0<PresentedView> _presentedView;
    private final M0.q<UIKitView> _subviews;
    private final InterfaceC7000t0<UserInterfaceStyle> _userInterfaceStyle;
    private final IViewEvents events;
    private final InterfaceC7000t0<UIKitView> parent;
    private final IWindow window;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "", "", "alpha", "LHj/a;", "time", "<init>", "(DJLkotlin/jvm/internal/g;)V", "component1", "()D", "component2-UwyO8pc", "()J", "component2", "copy-HG0u8IE", "(DJ)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getAlpha", "J", "getTime-UwyO8pc", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AlphaAnimation {
        private final double alpha;
        private final long time;

        public /* synthetic */ AlphaAnimation(double d10, long j10, C5263g c5263g) {
            this(d10, j10);
        }

        /* JADX INFO: renamed from: copy-HG0u8IE$default, reason: not valid java name */
        public static /* synthetic */ AlphaAnimation m414copyHG0u8IE$default(AlphaAnimation alphaAnimation, double d10, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                d10 = alphaAnimation.alpha;
            }
            if ((i10 & 2) != 0) {
                j10 = alphaAnimation.time;
            }
            return alphaAnimation.m416copyHG0u8IE(d10, j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getAlpha() {
            return this.alpha;
        }

        /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name and from getter */
        public final long getTime() {
            return this.time;
        }

        /* JADX INFO: renamed from: copy-HG0u8IE, reason: not valid java name */
        public final AlphaAnimation m416copyHG0u8IE(double alpha, long time) {
            return new AlphaAnimation(alpha, time, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof AlphaAnimation) {
                AlphaAnimation alphaAnimation = (AlphaAnimation) other;
                if (Double.compare(this.alpha, alphaAnimation.alpha) == 0) {
                    long j10 = this.time;
                    long j11 = alphaAnimation.time;
                    int i10 = Hj.a.f6551d;
                    return j10 == j11;
                }
            }
            return false;
        }

        public final double getAlpha() {
            return this.alpha;
        }

        /* JADX INFO: renamed from: getTime-UwyO8pc, reason: not valid java name */
        public final long m417getTimeUwyO8pc() {
            return this.time;
        }

        public int hashCode() {
            int iHashCode = Double.hashCode(this.alpha) * 31;
            long j10 = this.time;
            int i10 = Hj.a.f6551d;
            return Long.hashCode(j10) + iHashCode;
        }

        public String toString() {
            return "AlphaAnimation(alpha=" + this.alpha + ", time=" + ((Object) Hj.a.u(this.time)) + ')';
        }

        private AlphaAnimation(double d10, long j10) {
            this.alpha = d10;
            this.time = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "view", "LO0/i;", "modifier", "Lkotlin/Function0;", "", "block", "RenderFrame", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;Lz0/n;I)V", "", "alpha", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit RenderFrame$lambda$0(Companion companion, UIKitView uIKitView, O0.i iVar, p308oi.p pVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
            companion.RenderFrame(uIKitView, iVar, pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
            return Unit.f62964a;
        }

        public final void RenderFrame(UIKitView view, O0.i modifier, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> block, InterfaceC6988n interfaceC6988n, int i10) {
            int i11;
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(modifier, "modifier");
            kotlin.jvm.internal.l.g(block, "block");
            C6994q c6994qI = interfaceC6988n.i(-128062747);
            if ((i10 & 6) == 0) {
                i11 = (c6994qI.C(view) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= c6994qI.O(modifier) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                i11 |= c6994qI.C(block) ? 256 : 128;
            }
            if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
                c6994qI.I();
            } else {
                view.TrackLifecycle(c6994qI, i11 & 14);
                WebContainerViewThemeKt.WebContainerViewTheme(view.getUserInterfaceStyle(), H0.i.c(-1170666246, true, new UIKitView$Companion$RenderFrame$1(view, modifier, block), c6994qI), c6994qI, 48);
            }
            S0 s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new M(this, view, modifier, block, i10);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "view", "LI/b0;", "", "state", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LI/b0;)V", "component1", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "component2", "()LI/b0;", "copy", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LI/b0;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "getView", "LI/b0;", "getState", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PresentedView {
        public static final int $stable = 8;
        private final C1230b0<Boolean> state;
        private final UIKitView view;

        public PresentedView(UIKitView view, C1230b0<Boolean> state) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(state, "state");
            this.view = view;
            this.state = state;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PresentedView copy$default(PresentedView presentedView, UIKitView uIKitView, C1230b0 c1230b0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uIKitView = presentedView.view;
            }
            if ((i10 & 2) != 0) {
                c1230b0 = presentedView.state;
            }
            return presentedView.copy(uIKitView, c1230b0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UIKitView getView() {
            return this.view;
        }

        public final C1230b0<Boolean> component2() {
            return this.state;
        }

        public final PresentedView copy(UIKitView view, C1230b0<Boolean> state) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(state, "state");
            return new PresentedView(view, state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PresentedView)) {
                return false;
            }
            PresentedView presentedView = (PresentedView) other;
            return kotlin.jvm.internal.l.c(this.view, presentedView.view) && kotlin.jvm.internal.l.c(this.state, presentedView.state);
        }

        public final C1230b0<Boolean> getState() {
            return this.state;
        }

        public final UIKitView getView() {
            return this.view;
        }

        public int hashCode() {
            return this.state.hashCode() + (this.view.hashCode() * 31);
        }

        public String toString() {
            return "PresentedView(view=" + this.view + ", state=" + this.state + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserInterfaceStyle.values().length];
            try {
                iArr[UserInterfaceStyle.Unspecified.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserInterfaceStyle.Light.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UserInterfaceStyle.Dark.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1", f = "UIKitView.kt", l = {BR.numberSongs, BR.onClickListener}, m = "invokeSuspend")
    public static final class C42961 extends p150gi.h implements p308oi.p<Fj.k<? super UIKitView>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C42961(Continuation<? super C42961> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C42961 c42961 = UIKitView.this.new C42961(continuation);
            c42961.L$0 = obj;
            return c42961;
        }

        @Override // p308oi.p
        public final Object invoke(Fj.k<? super UIKitView> kVar, Continuation<? super Unit> continuation) {
            return ((C42961) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
        
            if (r4.a(r6, r5) == r0) goto L20;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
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
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.this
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
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.this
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.C42961.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1", f = "UIKitView.kt", l = {BR.pointerCenterX}, m = "invokeSuspend")
    public static final class C42971 extends p150gi.h implements p308oi.p<Fj.k<? super UIKitView>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public C42971(Continuation<? super C42971> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final UIKitView invokeSuspend$lambda$1(C3148l c3148l) {
            while (!c3148l.isEmpty()) {
                Iterator it = (Iterator) c3148l.first();
                if (it.hasNext()) {
                    return (UIKitView) it.next();
                }
                c3148l.removeFirst();
            }
            return null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C42971 c42971 = UIKitView.this.new C42971(continuation);
            c42971.L$0 = obj;
            return c42971;
        }

        @Override // p308oi.p
        public final Object invoke(Fj.k<? super UIKitView> kVar, Continuation<? super Unit> continuation) {
            return ((C42971) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x004d  */
        /* JADX WARN: Code duplicated, block: B:12:0x005d A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005b -> B:13:0x005e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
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
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.this
                Fj.i r3 = r3.children()
                java.util.Iterator r3 = r3.iterator()
                r1.addLast(r3)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.S r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.S
                r3.<init>()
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.C42971.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public UIKitView() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderFrame$lambda$13(UIKitView uIKitView, O0.i iVar, p308oi.p pVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        uIKitView.RenderFrame(iVar, pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderSubViews$lambda$7(UIKitView uIKitView, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitView.RenderSubViews(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p506z0.Q TrackLifecycle$lambda$10$lambda$9(final UIKitView uIKitView, final boolean z10, p506z0.S DisposableEffect) {
        kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
        uIKitView.events.viewWillAppear(z10);
        uIKitView.events.viewDidAppear(z10);
        return new p506z0.Q() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1
            @Override // p506z0.Q
            public void dispose() {
                this.this$0.getEvents().viewWillDisappear(z10);
                this.this$0.getEvents().viewDidDisappear(z10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrackLifecycle$lambda$12(UIKitView uIKitView, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitView.TrackLifecycle(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bringSubviewToFront$lambda$20(IView iView, UIKitView it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it == iView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bringSubviewToFront$lambda$21(p308oi.l lVar, Object obj) {
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildTreeString$lambda$4$lambda$2(int i10, UIKitView subview) {
        kotlin.jvm.internal.l.g(subview, "subview");
        return subview.buildTreeString(i10 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeFromSuperview$lambda$15(UIKitView uIKitView, UIKitView it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it == uIKitView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeFromSuperview$lambda$16(p308oi.l lVar, Object obj) {
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    public void Render(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1969620087);
        RenderFrame(null, H0.i.c(469425058, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.Render.1
            @Override // p308oi.p
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                invoke(interfaceC6988n2, num.intValue());
                return Unit.f62964a;
            }

            public final void invoke(InterfaceC6988n interfaceC6988n2, int i11) {
                if ((i11 & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    UIKitView.this.RenderSubViews(interfaceC6988n2, 0);
                }
            }
        }, interfaceC6988n), interfaceC6988n, ((i10 << 6) & 896) | 48, 1);
        interfaceC6988n.J();
    }

    public final void RenderFrame(O0.i iVar, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> block, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final UIKitView uIKitView;
        final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar;
        final O0.i iVar2;
        kotlin.jvm.internal.l.g(block, "block");
        C6994q c6994qI = interfaceC6988n.i(1129678472);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(block) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(this) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            pVar = block;
            iVar2 = iVar;
            uIKitView = this;
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.i iVar3 = iVar;
            int i14 = i12 << 3;
            INSTANCE.RenderFrame(this, iVar3, block, c6994qI, ((i12 >> 6) & 14) | 3072 | (i14 & 112) | (i14 & 896));
            uIKitView = this;
            pVar = block;
            iVar2 = iVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.G
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    UIKitView uIKitView2 = this.f52119a;
                    p308oi.p pVar2 = pVar;
                    int i15 = i10;
                    int i16 = i11;
                    return UIKitView.RenderFrame$lambda$13(uIKitView2, iVar2, pVar2, i15, i16, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    public final void RenderSubViews(InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-639016567);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(85404006);
            ListIterator<UIKitView> listIterator = this._subviews.listIterator();
            while (true) {
                M0.u uVar = (M0.u) listIterator;
                if (!uVar.hasNext()) {
                    break;
                } else {
                    ((UIKitView) uVar.next()).Render(c6994qI, 0);
                }
            }
            c6994qI.Y(false);
            PresentedView value = this._presentedView.getValue();
            if (value != null) {
                UIKitView view = value.getView();
                C1230b0<Boolean> c1230b0Component2 = value.component2();
                T value2 = c1230b0Component2.f6712b.getValue();
                c6994qI.P(-1746271574);
                boolean zC = c6994qI.C(c1230b0Component2) | c6994qI.C(view) | c6994qI.C(this);
                Object objA = c6994qI.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new UIKitView$RenderSubViews$1$1$1(c1230b0Component2, view, this, null);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                p506z0.V.g(value2, (p308oi.p) objA, c6994qI);
                ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(c1230b0Component2, H0.i.c(563716695, true, new UIKitView$RenderSubViews$1$2(c1230b0Component2, this, view), c6994qI), c6994qI, 48);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.K
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitView.RenderSubViews$lambda$7(this, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    public final void TrackLifecycle(InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(801096974);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-1633490746);
            boolean zC = c6994qI.C(this);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new Aa.a(this, 12);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p506z0.V.c(this, (p308oi.l) objA, c6994qI);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            w1 w1VarC = w1.a.c(c6994qI);
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            c6994qI.P(-1746271574);
            k1 k1Var = w1VarC.l;
            boolean zO = c6994qI.O(k1Var) | c6994qI.O(cVar) | c6994qI.C(this);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new UIKitView$TrackLifecycle$2$1(k1Var, cVar, this, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p506z0.V.e(this, k1Var, cVar, (p308oi.p) objA2, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.I
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitView.TrackLifecycle$lambda$12(this, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void addSubview(IView subview) {
        kotlin.jvm.internal.l.g(subview, "subview");
        if (!(subview instanceof UIKitView)) {
            StringBuilder sb2 = new StringBuilder("UIKitWebView only supports UIKitView subviews but found ");
            throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, subview.getClass(), sb2).toString());
        }
        toString();
        subview.toString();
        this._subviews.add(subview);
        ((UIKitView) subview).parent.setValue(this);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void bringSubviewToFront(IView subview) {
        kotlin.jvm.internal.l.g(subview, "subview");
        if (!(subview instanceof UIKitView)) {
            StringBuilder sb2 = new StringBuilder("UIKitWebView only supports UIKitView subviews but found ");
            throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, subview.getClass(), sb2).toString());
        }
        M0.q<UIKitView> qVar = this._subviews;
        final g1 g1Var = new g1(subview, 8);
        if (qVar.removeIf(new Predicate() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.H
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return UIKitView.bringSubviewToFront$lambda$21(g1Var, obj);
            }
        })) {
            this._subviews.add(subview);
        }
    }

    public String buildTreeString(final int depth) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtilsKt.indent(depth) + this);
        if (!this._subviews.isEmpty()) {
            sb2.append("\n" + StringUtilsKt.indent(depth + 1) + "[subviews]\n");
            sb2.append(p042bi.v.j0(this._subviews, "\n", null, null, new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.J
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    return UIKitView.buildTreeString$lambda$4$lambda$2(depth, (UIKitView) obj);
                }
            }, 30));
        }
        PresentedView value = getPresentedView$AMSUIKit_release().getValue();
        if (value != null) {
            StringBuilder sb3 = new StringBuilder("\n");
            int i10 = depth + 1;
            sb3.append(StringUtilsKt.indent(i10));
            sb3.append("[presented]\n");
            sb2.append(sb3.toString());
            sb2.append(value.getView().buildTreeString(i10));
        }
        return sb2.toString();
    }

    public Fj.i<UIKitView> children() {
        return new Fj.l(new C42961(null));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public String debugDescription() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(kotlin.jvm.internal.G.f62970a.b(getClass()).i() + '@' + hexString);
        int i10 = WhenMappings.$EnumSwitchMapping$0[getUserInterfaceStyle().ordinal()];
        if (i10 == 1) {
            Unit unit = Unit.f62964a;
        } else if (i10 == 2) {
            sb2.append("(light)");
        } else {
            if (i10 != 3) {
                throw new p020ai.n();
            }
            sb2.append("(dark)");
        }
        return sb2.toString();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public void dismiss(boolean animated) {
        toString();
        Objects.toString(this._presentedView.getValue());
        PresentedView value = this._presentedView.getValue();
        if (value == null) {
            return;
        }
        if (animated) {
            value.getState().I(Boolean.FALSE);
        } else {
            value.getView().parent.setValue(null);
            this._presentedView.setValue(null);
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final String getAccessibilityIdentifier() {
        return this._accessibilityIdentifier.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final IViewColor getBackgroundColor() {
        return this._backgroundColor.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final EnumSet<ViewRectEdges> getEdgesPropagatingSafeAreaInsetsToSubviews() {
        EnumSet<ViewRectEdges> enumSetNoneOf = EnumSet.noneOf(ViewRectEdges.class);
        enumSetNoneOf.addAll(this._edgesPropagatingSafeAreaInsetsToSubviews);
        return enumSetNoneOf;
    }

    /* JADX INFO: renamed from: getEvents$AMSUIKit_release, reason: from getter */
    public final IViewEvents getEvents() {
        return this.events;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final ViewRect getFrame() {
        return this._frame.getValue().toViewRect();
    }

    public final InterfaceC7000t0<UIKitView> getParent$AMSUIKit_release() {
        return this.parent;
    }

    public final D1<PresentedView> getPresentedView$AMSUIKit_release() {
        return this._presentedView;
    }

    public final UIKitView getRoot() {
        while (true) {
            UIKitView value = this.parent.getValue();
            if (value == null) {
                return this;
            }
            this = value;
        }
    }

    public final List<UIKitView> getSubviews() {
        M0.q<UIKitView> qVar = this._subviews;
        kotlin.jvm.internal.l.e(qVar, "null cannot be cast to non-null type kotlin.collections.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView>");
        return qVar;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final UserInterfaceStyle getUserInterfaceStyle() {
        return this._userInterfaceStyle.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public String getViewHierarchyString(boolean fromRoot) {
        CharSequence charSequenceSubSequence;
        if (fromRoot) {
            this = getRoot();
        }
        String strBuildTreeString = this.buildTreeString(0);
        kotlin.jvm.internal.l.g(strBuildTreeString, "<this>");
        int length = strBuildTreeString.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i10 = length - 1;
            if (!C1149a.q(strBuildTreeString.charAt(length))) {
                charSequenceSubSequence = strBuildTreeString.subSequence(0, length + 1);
                break;
            }
            if (i10 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i10;
        }
        return charSequenceSubSequence.toString();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public IWindow getWindow() {
        return this.window;
    }

    public final Fj.i<UIKitView> iterateChildren() {
        return new Fj.l(new C42971(null));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public void present(IView subview, boolean animated) {
        kotlin.jvm.internal.l.g(subview, "subview");
        toString();
        subview.toString();
        if (!(subview instanceof UIKitView)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C1230b0 c1230b0 = new C1230b0(Boolean.valueOf(!animated));
        c1230b0.I(Boolean.TRUE);
        UIKitView uIKitView = (UIKitView) subview;
        uIKitView.parent.setValue(this);
        this._presentedView.setValue(new PresentedView(uIKitView, c1230b0));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void removeFromSuperview() {
        UIKitView value = this.parent.getValue();
        if (value == null) {
            toString();
            return;
        }
        toString();
        M0.q<UIKitView> qVar = value._subviews;
        final n1 n1Var = new n1(this, 7);
        qVar.removeIf(new Predicate() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.L
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return UIKitView.removeFromSuperview$lambda$16(n1Var, obj);
            }
        });
        this.parent.setValue(null);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setAccessibilityIdentifier(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        this._accessibilityIdentifier.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    /* JADX INFO: renamed from: setAlpha-HG0u8IE */
    public void mo365setAlphaHG0u8IE(double alpha, long animationDuration) {
        toString();
        Hj.a.u(animationDuration);
        this._alphaAnimation.setValue(new AlphaAnimation(alpha, animationDuration, null));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setBackgroundColor(IViewColor value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (!(value instanceof UIKitColor)) {
            throw new IllegalArgumentException("UIKitColor expected");
        }
        this._backgroundColor.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setEdgesPropagatingSafeAreaInsetsToSubviews(EnumSet<ViewRectEdges> value) {
        kotlin.jvm.internal.l.g(value, "value");
        this._edgesPropagatingSafeAreaInsetsToSubviews.clear();
        this._edgesPropagatingSafeAreaInsetsToSubviews.addAll(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setUserInterfaceStyle(UserInterfaceStyle value) {
        kotlin.jvm.internal.l.g(value, "value");
        this._userInterfaceStyle.setValue(value);
    }

    public String toString() {
        return debugDescription();
    }

    public UIKitView(UIKitColor backgroundColor, ViewRect frame, IViewEvents events) {
        kotlin.jvm.internal.l.g(backgroundColor, "backgroundColor");
        kotlin.jvm.internal.l.g(frame, "frame");
        kotlin.jvm.internal.l.g(events, "events");
        this.events = events;
        this._accessibilityIdentifier = C4.f.h("");
        int i10 = Hj.a.f6551d;
        this._alphaAnimation = C4.f.h(new AlphaAnimation(1.0d, C1149a.u(0, Hj.c.MILLISECONDS), null));
        this._backgroundColor = C4.f.h(backgroundColor);
        this._frame = C4.f.h(new Frame(frame));
        this._edgesPropagatingSafeAreaInsetsToSubviews = p042bi.L.t(ViewRectEdges.Top, ViewRectEdges.Left, ViewRectEdges.Bottom, ViewRectEdges.Right);
        this._userInterfaceStyle = C4.f.h(UserInterfaceStyle.Unspecified);
        this.parent = C4.f.h(null);
        this._subviews = new M0.q<>();
        this._presentedView = C4.f.h(null);
        this.window = new UIKitWindow();
    }

    public UIKitView(UIKitColor uIKitColor, ViewRect viewRect, IViewEvents iViewEvents, int i10, C5263g c5263g) {
        if ((i10 & 1) != 0) {
            int i11 = C2558y.f23312j;
            uIKitColor = new UIKitColor.Color(C2558y.f23310h, null);
        }
        this(uIKitColor, (i10 & 2) != 0 ? ViewRect.INSTANCE.empty() : viewRect, (i10 & 4) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }
}
