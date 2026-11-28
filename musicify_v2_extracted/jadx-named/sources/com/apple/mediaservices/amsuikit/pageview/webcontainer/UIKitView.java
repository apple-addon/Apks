package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8537n;
import ai.C8541r;
import android.view.View;
import bi.C10060L;
import bi.C10073l;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.C13449BR;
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
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0095a;
import p048C4.C0558f;
import p128Fj.AbstractC1462k;
import p128Fj.C1463l;
import p128Fj.InterfaceC1460i;
import p149Gj.C1710a;
import p151H0.C1853i;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p170I.C2096b0;
import p195J3.C2491c;
import p212K.C3033n1;
import p253M0.C3584q;
import p253M0.C3588u;
import p293O.C4214g1;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p377S.C5604k1;
import p377S.C5640w1;
import p438V0.C7017y;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0011\u0018\u0000 v2\u00020\u0001:\u0003wxvB'\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0000H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u001aJ'\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0001¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0001¢\u0006\u0004\b-\u0010%J\u001f\u00104\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\b\u0012\u0004\u0012\u00020\u000005H\u0016¢\u0006\u0004\b6\u00107J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020\u000005¢\u0006\u0004\b8\u00107R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\n0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010>R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020B0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010>R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020H0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010>R\"\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010>\u001a\u0004\bK\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00000M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010>R\u001a\u0010S\u001a\u00020R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00000W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0[8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R$\u0010c\u001a\u00020\n2\u0006\u0010_\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010\f\"\u0004\ba\u0010bR$\u0010\u0003\u001a\u00020d2\u0006\u0010_\u001a\u00020d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bi\u0010jR0\u0010p\u001a\b\u0012\u0004\u0012\u00020E0k2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020E0k8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010u\u001a\u00020H2\u0006\u0010_\u001a\u00020H8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u0010r\"\u0004\bs\u0010t¨\u0006y"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "debugDescription", "()Ljava/lang/String;", "toString", "", "fromRoot", "getViewHierarchyString", "(Z)Ljava/lang/String;", "getRoot", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "depth", "buildTreeString", "(I)Ljava/lang/String;", "", "Render", "(Lz0/n;I)V", "RenderSubViews", "TrackLifecycle", "LO0/i;", "modifier", "Lkotlin/Function0;", "block", "RenderFrame", "(LO0/i;Loi/p;Lz0/n;II)V", "subview", "addSubview", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "removeFromSuperview", "()V", "animated", "present", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V", "dismiss", "(Z)V", "bringSubviewToFront", "", "alpha", "LHj/a;", "animationDuration", "setAlpha-HG0u8IE", "(DJ)V", "setAlpha", "LFj/i;", "children", "()LFj/i;", "iterateChildren", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "getEvents$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "Lz0/t0;", "_accessibilityIdentifier", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "_alphaAnimation", "_backgroundColor", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;", "_frame", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "_edgesPropagatingSafeAreaInsetsToSubviews", "Ljava/util/Set;", "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "_userInterfaceStyle", "parent", "getParent$AMSUIKit_release", "()Lz0/t0;", "LM0/q;", "_subviews", "LM0/q;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "_presentedView", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "window", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "", "getSubviews", "()Ljava/util/List;", "subviews", "Lz0/D1;", "getPresentedView$AMSUIKit_release", "()Lz0/D1;", "presentedView", "value", "getAccessibilityIdentifier", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "accessibilityIdentifier", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "getFrame", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "Ljava/util/EnumSet;", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()Ljava/util/EnumSet;", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(Ljava/util/EnumSet;)V", "edgesPropagatingSafeAreaInsetsToSubviews", "getUserInterfaceStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "setUserInterfaceStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;)V", "userInterfaceStyle", "Companion", "AlphaAnimation", "PresentedView", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class UIKitView implements IView {
    private final InterfaceC25623t0<String> _accessibilityIdentifier;
    private final InterfaceC25623t0<AlphaAnimation> _alphaAnimation;
    private final InterfaceC25623t0<UIKitColor> _backgroundColor;
    private final Set<ViewRectEdges> _edgesPropagatingSafeAreaInsetsToSubviews;
    private final InterfaceC25623t0<Frame> _frame;
    private final InterfaceC25623t0<PresentedView> _presentedView;
    private final C3584q<UIKitView> _subviews;
    private final InterfaceC25623t0<UserInterfaceStyle> _userInterfaceStyle;
    private final IViewEvents events;
    private final InterfaceC25623t0<UIKitView> parent;
    private final IWindow window;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "", "", "alpha", "LHj/a;", "time", "<init>", "(DJLkotlin/jvm/internal/g;)V", "component1", "()D", "component2-UwyO8pc", "()J", "component2", "copy-HG0u8IE", "(DJ)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getAlpha", "J", "getTime-UwyO8pc", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class AlphaAnimation {
        private final double alpha;
        private final long time;

        public /* synthetic */ AlphaAnimation(double d10, long j10, C19976g c19976g) {
            this(d10, j10);
        }

        /* JADX INFO: renamed from: copy-HG0u8IE$default, reason: not valid java name */
        public static /* synthetic */ AlphaAnimation m32719copyHG0u8IE$default(AlphaAnimation alphaAnimation, double d10, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                d10 = alphaAnimation.alpha;
            }
            if ((i10 & 2) != 0) {
                j10 = alphaAnimation.time;
            }
            return alphaAnimation.m32721copyHG0u8IE(d10, j10);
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
        public final AlphaAnimation m32721copyHG0u8IE(double alpha, long time) {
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
                    int i10 = C2035a.f6615d;
                    return j10 == j11;
                }
            }
            return false;
        }

        public final double getAlpha() {
            return this.alpha;
        }

        /* JADX INFO: renamed from: getTime-UwyO8pc, reason: not valid java name */
        public final long m32722getTimeUwyO8pc() {
            return this.time;
        }

        public int hashCode() {
            int iHashCode = Double.hashCode(this.alpha) * 31;
            long j10 = this.time;
            int i10 = C2035a.f6615d;
            return Long.hashCode(j10) + iHashCode;
        }

        public String toString() {
            return "AlphaAnimation(alpha=" + this.alpha + ", time=" + ((Object) C2035a.m3380u(this.time)) + ')';
        }

        private AlphaAnimation(double d10, long j10) {
            this.alpha = d10;
            this.time = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "view", "LO0/i;", "modifier", "Lkotlin/Function0;", "", "block", "RenderFrame", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;Lz0/n;I)V", "", "alpha", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit RenderFrame$lambda$0(Companion companion, UIKitView uIKitView, InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, int i10, InterfaceC25604n interfaceC25604n, int i11) {
            companion.RenderFrame(uIKitView, interfaceC4280i, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1));
            return Unit.f64582a;
        }

        public final void RenderFrame(UIKitView view, InterfaceC4280i modifier, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> block, InterfaceC25604n interfaceC25604n, int i10) {
            int i11;
            C19981l.m26525g(view, "view");
            C19981l.m26525g(modifier, "modifier");
            C19981l.m26525g(block, "block");
            C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-128062747);
            if ((i10 & 6) == 0) {
                i11 = (c25613qMo31819i.mo31797C(view) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= c25613qMo31819i.mo31809O(modifier) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                i11 |= c25613qMo31819i.mo31797C(block) ? 256 : 128;
            }
            if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.mo31803I();
            } else {
                view.TrackLifecycle(c25613qMo31819i, i11 & 14);
                WebContainerViewThemeKt.WebContainerViewTheme(view.getUserInterfaceStyle(), C1853i.m3073c(-1170666246, true, new UIKitView$Companion$RenderFrame$1(view, modifier, block), c25613qMo31819i), c25613qMo31819i, 48);
            }
            C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C16116M(this, view, modifier, block, i10);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "view", "LI/b0;", "", "state", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LI/b0;)V", "component1", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "component2", "()LI/b0;", "copy", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LI/b0;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "getView", "LI/b0;", "getState", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class PresentedView {
        public static final int $stable = 8;
        private final C2096b0<Boolean> state;
        private final UIKitView view;

        public PresentedView(UIKitView view, C2096b0<Boolean> state) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(state, "state");
            this.view = view;
            this.state = state;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PresentedView copy$default(PresentedView presentedView, UIKitView uIKitView, C2096b0 c2096b0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uIKitView = presentedView.view;
            }
            if ((i10 & 2) != 0) {
                c2096b0 = presentedView.state;
            }
            return presentedView.copy(uIKitView, c2096b0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UIKitView getView() {
            return this.view;
        }

        public final C2096b0<Boolean> component2() {
            return this.state;
        }

        public final PresentedView copy(UIKitView view, C2096b0<Boolean> state) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(state, "state");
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
            return C19981l.m26521c(this.view, presentedView.view) && C19981l.m26521c(this.state, presentedView.state);
        }

        public final C2096b0<Boolean> getState() {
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
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1", m24904f = "UIKitView.kt", m24905l = {C13449BR.numberSongs, C13449BR.onClickListener}, m24906m = "invokeSuspend")
    public static final class C161421 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super UIKitView>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C161421(Continuation<? super C161421> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161421 c161421 = UIKitView.this.new C161421(continuation);
            c161421.L$0 = obj;
            return c161421;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC1462k<? super UIKitView> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((C161421) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
        
            if (r4.mo2501a(r6, r5) == r0) goto L20;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Iterator itListIterator;
            AbstractC1462k abstractC1462k;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    itListIterator = (Iterator) this.L$1;
                    abstractC1462k = (AbstractC1462k) this.L$0;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            AbstractC1462k abstractC1462k2 = (AbstractC1462k) this.L$0;
            itListIterator = UIKitView.this._subviews.listIterator();
            abstractC1462k = abstractC1462k2;
            while (itListIterator.hasNext()) {
                UIKitView uIKitView = (UIKitView) itListIterator.next();
                this.L$0 = abstractC1462k;
                this.L$1 = itListIterator;
                this.label = 1;
                if (abstractC1462k.mo2501a(uIKitView, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
            PresentedView presentedView = (PresentedView) UIKitView.this._presentedView.getValue();
            if (presentedView != null) {
                UIKitView view = presentedView.getView();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$iterateChildren$1", m24904f = "UIKitView.kt", m24905l = {C13449BR.pointerCenterX}, m24906m = "invokeSuspend")
    public static final class C161431 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super UIKitView>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public C161431(Continuation<? super C161431> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final UIKitView invokeSuspend$lambda$1(C10073l c10073l) {
            while (!c10073l.isEmpty()) {
                Iterator it = (Iterator) c10073l.first();
                if (it.hasNext()) {
                    return (UIKitView) it.next();
                }
                c10073l.removeFirst();
            }
            return null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161431 c161431 = UIKitView.this.new C161431(continuation);
            c161431.L$0 = obj;
            return c161431;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC1462k<? super UIKitView> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((C161431) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r6.L$3
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r1
                java.lang.Object r3 = r6.L$2
                oi.a r3 = (p803oi.InterfaceC21222a) r3
                java.lang.Object r4 = r6.L$1
                bi.l r4 = (bi.C10073l) r4
                java.lang.Object r5 = r6.L$0
                Fj.k r5 = (p128Fj.AbstractC1462k) r5
                ai.C8541r.m11034b(r7)
                goto L5e
            L1d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L25:
                ai.C8541r.m11034b(r7)
                java.lang.Object r7 = r6.L$0
                Fj.k r7 = (p128Fj.AbstractC1462k) r7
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
                fi.a r7 = r5.mo2501a(r1, r6)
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
                kotlin.Unit r6 = kotlin.Unit.f64582a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.C161431.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public UIKitView() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderFrame$lambda$13(UIKitView uIKitView, InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        uIKitView.RenderFrame(interfaceC4280i, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderSubViews$lambda$7(UIKitView uIKitView, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitView.RenderSubViews(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25546Q TrackLifecycle$lambda$10$lambda$9(final UIKitView uIKitView, final boolean z10, C25549S DisposableEffect) {
        C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
        uIKitView.events.viewWillAppear(z10);
        uIKitView.events.viewDidAppear(z10);
        return new InterfaceC25546Q() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1
            @Override // p984z0.InterfaceC25546Q
            public void dispose() {
                this.this$0.getEvents().viewWillDisappear(z10);
                this.this$0.getEvents().viewDidDisappear(z10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrackLifecycle$lambda$12(UIKitView uIKitView, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitView.TrackLifecycle(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bringSubviewToFront$lambda$20(IView iView, UIKitView it) {
        C19981l.m26525g(it, "it");
        return it == iView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bringSubviewToFront$lambda$21(InterfaceC21233l interfaceC21233l, Object obj) {
        return ((Boolean) interfaceC21233l.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildTreeString$lambda$4$lambda$2(int i10, UIKitView subview) {
        C19981l.m26525g(subview, "subview");
        return subview.buildTreeString(i10 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeFromSuperview$lambda$15(UIKitView uIKitView, UIKitView it) {
        C19981l.m26525g(it, "it");
        return it == uIKitView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeFromSuperview$lambda$16(InterfaceC21233l interfaceC21233l, Object obj) {
        return ((Boolean) interfaceC21233l.invoke(obj)).booleanValue();
    }

    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1969620087);
        RenderFrame(null, C1853i.m3073c(469425058, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.Render.1
            @Override // p803oi.InterfaceC21237p
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                invoke(interfaceC25604n2, num.intValue());
                return Unit.f64582a;
            }

            public final void invoke(InterfaceC25604n interfaceC25604n2, int i11) {
                if ((i11 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    UIKitView.this.RenderSubViews(interfaceC25604n2, 0);
                }
            }
        }, interfaceC25604n), interfaceC25604n, ((i10 << 6) & 896) | 48, 1);
        interfaceC25604n.mo31804J();
    }

    public final void RenderFrame(InterfaceC4280i interfaceC4280i, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> block, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final UIKitView uIKitView;
        final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p;
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(block, "block");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1129678472);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(block) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(this) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21237p = block;
            interfaceC4280i2 = interfaceC4280i;
            uIKitView = this;
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i3 = interfaceC4280i;
            int i14 = i12 << 3;
            INSTANCE.RenderFrame(this, interfaceC4280i3, block, c25613qMo31819i, ((i12 >> 6) & 14) | 3072 | (i14 & 112) | (i14 & 896));
            uIKitView = this;
            interfaceC21237p = block;
            interfaceC4280i2 = interfaceC4280i3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.G
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    UIKitView uIKitView2 = this.f53532a;
                    InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
                    int i15 = i10;
                    int i16 = i11;
                    return UIKitView.RenderFrame$lambda$13(uIKitView2, interfaceC4280i2, interfaceC21237p2, i15, i16, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    public final void RenderSubViews(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-639016567);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(85404006);
            ListIterator<UIKitView> listIterator = this._subviews.listIterator();
            while (true) {
                C3588u c3588u = (C3588u) listIterator;
                if (!c3588u.hasNext()) {
                    break;
                } else {
                    ((UIKitView) c3588u.next()).Render(c25613qMo31819i, 0);
                }
            }
            c25613qMo31819i.m31917Y(false);
            PresentedView value = this._presentedView.getValue();
            if (value != null) {
                UIKitView view = value.getView();
                C2096b0<Boolean> c2096b0Component2 = value.component2();
                T value2 = c2096b0Component2.f6777b.getValue();
                c25613qMo31819i.mo31810P(-1746271574);
                boolean zMo31797C = c25613qMo31819i.mo31797C(c2096b0Component2) | c25613qMo31819i.mo31797C(view) | c25613qMo31819i.mo31797C(this);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new UIKitView$RenderSubViews$1$1$1(c2096b0Component2, view, this, null);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(value2, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
                ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(c2096b0Component2, C1853i.m3073c(563716695, true, new UIKitView$RenderSubViews$1$2(c2096b0Component2, this, view), c25613qMo31819i), c25613qMo31819i, 48);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.K
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitView.RenderSubViews$lambda$7(this, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    public final void TrackLifecycle(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(801096974);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-1633490746);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C0095a(this, 12);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(this, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            C5640w1 c5640w1M8242c = C5640w1.a.m8242c(c25613qMo31819i);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            c25613qMo31819i.mo31810P(-1746271574);
            C5604k1 c5604k1 = c5640w1M8242c.f19119l;
            boolean zMo31809O = c25613qMo31819i.mo31809O(c5604k1) | c25613qMo31819i.mo31809O(interfaceC4289c) | c25613qMo31819i.mo31797C(this);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new UIKitView$TrackLifecycle$2$1(c5604k1, interfaceC4289c, this, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31752e(this, c5604k1, interfaceC4289c, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.I
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitView.TrackLifecycle$lambda$12(this, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void addSubview(IView subview) {
        C19981l.m26525g(subview, "subview");
        if (!(subview instanceof UIKitView)) {
            StringBuilder sb2 = new StringBuilder("UIKitWebView only supports UIKitView subviews but found ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, subview.getClass(), sb2).toString());
        }
        toString();
        subview.toString();
        this._subviews.add(subview);
        ((UIKitView) subview).parent.setValue(this);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void bringSubviewToFront(IView subview) {
        C19981l.m26525g(subview, "subview");
        if (!(subview instanceof UIKitView)) {
            StringBuilder sb2 = new StringBuilder("UIKitWebView only supports UIKitView subviews but found ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, subview.getClass(), sb2).toString());
        }
        C3584q<UIKitView> c3584q = this._subviews;
        final C4214g1 c4214g1 = new C4214g1(subview, 8);
        if (c3584q.removeIf(new Predicate() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.H
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return UIKitView.bringSubviewToFront$lambda$21(c4214g1, obj);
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
            sb2.append(C10083v.m14454j0(this._subviews, "\n", null, null, new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.J
                @Override // p803oi.InterfaceC21233l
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

    public InterfaceC1460i<UIKitView> children() {
        return new C1463l(new C161421(null));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public String debugDescription() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C19965G.f64588a.mo26494b(getClass()).mo26515i() + '@' + hexString);
        int i10 = WhenMappings.$EnumSwitchMapping$0[getUserInterfaceStyle().ordinal()];
        if (i10 == 1) {
            Unit unit = Unit.f64582a;
        } else if (i10 == 2) {
            sb2.append("(light)");
        } else {
            if (i10 != 3) {
                throw new C8537n();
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
            value.getState().m3477I(Boolean.FALSE);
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

    public final InterfaceC25623t0<UIKitView> getParent$AMSUIKit_release() {
        return this.parent;
    }

    public final InterfaceC25516D1<PresentedView> getPresentedView$AMSUIKit_release() {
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
        C3584q<UIKitView> c3584q = this._subviews;
        C19981l.m26523e(c3584q, "null cannot be cast to non-null type kotlin.collections.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView>");
        return c3584q;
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
        C19981l.m26525g(strBuildTreeString, "<this>");
        int length = strBuildTreeString.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i10 = length - 1;
            if (!C1710a.m2903q(strBuildTreeString.charAt(length))) {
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

    public final InterfaceC1460i<UIKitView> iterateChildren() {
        return new C1463l(new C161431(null));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public void present(IView subview, boolean animated) {
        C19981l.m26525g(subview, "subview");
        toString();
        subview.toString();
        if (!(subview instanceof UIKitView)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C2096b0 c2096b0 = new C2096b0(Boolean.valueOf(!animated));
        c2096b0.m3477I(Boolean.TRUE);
        UIKitView uIKitView = (UIKitView) subview;
        uIKitView.parent.setValue(this);
        this._presentedView.setValue(new PresentedView(uIKitView, c2096b0));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void removeFromSuperview() {
        UIKitView value = this.parent.getValue();
        if (value == null) {
            toString();
            return;
        }
        toString();
        C3584q<UIKitView> c3584q = value._subviews;
        final C3033n1 c3033n1 = new C3033n1(this, 7);
        c3584q.removeIf(new Predicate() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.L
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return UIKitView.removeFromSuperview$lambda$16(c3033n1, obj);
            }
        });
        this.parent.setValue(null);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setAccessibilityIdentifier(String value) {
        C19981l.m26525g(value, "value");
        this._accessibilityIdentifier.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    /* JADX INFO: renamed from: setAlpha-HG0u8IE */
    public void mo32670setAlphaHG0u8IE(double alpha, long animationDuration) {
        toString();
        C2035a.m3380u(animationDuration);
        this._alphaAnimation.setValue(new AlphaAnimation(alpha, animationDuration, null));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setBackgroundColor(IViewColor value) {
        C19981l.m26525g(value, "value");
        if (!(value instanceof UIKitColor)) {
            throw new IllegalArgumentException("UIKitColor expected");
        }
        this._backgroundColor.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setEdgesPropagatingSafeAreaInsetsToSubviews(EnumSet<ViewRectEdges> value) {
        C19981l.m26525g(value, "value");
        this._edgesPropagatingSafeAreaInsetsToSubviews.clear();
        this._edgesPropagatingSafeAreaInsetsToSubviews.addAll(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IView
    public final void setUserInterfaceStyle(UserInterfaceStyle value) {
        C19981l.m26525g(value, "value");
        this._userInterfaceStyle.setValue(value);
    }

    public String toString() {
        return debugDescription();
    }

    public UIKitView(UIKitColor backgroundColor, ViewRect frame, IViewEvents events) {
        C19981l.m26525g(backgroundColor, "backgroundColor");
        C19981l.m26525g(frame, "frame");
        C19981l.m26525g(events, "events");
        this.events = events;
        this._accessibilityIdentifier = C0558f.m1093h("");
        int i10 = C2035a.f6615d;
        this._alphaAnimation = C0558f.m1093h(new AlphaAnimation(1.0d, C1710a.m2907u(0, EnumC2037c.MILLISECONDS), null));
        this._backgroundColor = C0558f.m1093h(backgroundColor);
        this._frame = C0558f.m1093h(new Frame(frame));
        this._edgesPropagatingSafeAreaInsetsToSubviews = C10060L.m14337t(ViewRectEdges.Top, ViewRectEdges.Left, ViewRectEdges.Bottom, ViewRectEdges.Right);
        this._userInterfaceStyle = C0558f.m1093h(UserInterfaceStyle.Unspecified);
        this.parent = C0558f.m1093h(null);
        this._subviews = new C3584q<>();
        this._presentedView = C0558f.m1093h(null);
        this.window = new UIKitWindow();
    }

    public UIKitView(UIKitColor uIKitColor, ViewRect viewRect, IViewEvents iViewEvents, int i10, C19976g c19976g) {
        if ((i10 & 1) != 0) {
            int i11 = C7017y.f23613j;
            uIKitColor = new UIKitColor.Color(C7017y.f23611h, null);
        }
        this(uIKitColor, (i10 & 2) != 0 ? ViewRect.INSTANCE.empty() : viewRect, (i10 & 4) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }
}
