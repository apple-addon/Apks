package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8537n;
import bi.C10077p;
import bi.C10085x;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.webcontainers.IBarButtonItem;
import com.apple.mediaservices.amskit.webcontainers.INavigationBar;
import com.apple.mediaservices.amskit.webcontainers.ViewAnimation;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1853i;
import p195J3.C2448C;
import p388Sa.C5766C;
import p389Sb.C5838C1;
import p457W.C7294J;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25557W;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001SB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00062\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u0019H\u0007¢\u0006\u0004\b\u0015\u0010\u001cR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R(\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010!\"\u0004\b*\u0010#R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010 \u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R(\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010 \u001a\u0004\b/\u0010!\"\u0004\b0\u0010#R+\u00103\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010 \u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010:\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010 \u001a\u0004\b8\u00104\"\u0004\b9\u00106R+\u0010@\u001a\u00020'2\u0006\u00101\u001a\u00020'8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010 \u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R+\u0010B\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010 \u001a\u0004\bB\u00104\"\u0004\bC\u00106R+\u0010I\u001a\u00020-2\u0006\u00101\u001a\u00020-8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010 \u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u000b0\u001d8\u0006¢\u0006\f\n\u0004\bK\u0010 \u001a\u0004\bL\u0010!R#\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u000b0\u001d8\u0006¢\u0006\f\n\u0004\bM\u0010 \u001a\u0004\bN\u0010!R+\u0010O\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00070\u001d8\u0006¢\u0006\f\n\u0004\bO\u0010 \u001a\u0004\bP\u0010!R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010 ¨\u0006T"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "<init>", "()V", "Lkotlin/Function0;", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "action", "setBackAction", "(Loi/a;)V", "", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "items", "updateLeftBarButtonItems", "(Ljava/util/List;)V", "updateRightBarButtonItems", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "animation", "swapTo", "(Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V", "Render", "(Lz0/n;I)V", "Lz0/W;", "scrolly", "Lkotlin/Function1;", "", "onHeightChange", "(Lz0/W;Loi/l;Lz0/n;I)V", "Lz0/t0;", "", "isHiddenState", "Lz0/t0;", "()Lz0/t0;", "setHiddenState", "(Lz0/t0;)V", "prefersLargeTitlesState", "getPrefersLargeTitlesState", "setPrefersLargeTitlesState", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "styleState", "getStyleState", "setStyleState", "isVisualEffectViewHiddenState", "setVisualEffectViewHiddenState", "", "titleState", "getTitleState", "setTitleState", "<set-?>", "isHidden$delegate", "isHidden", "()Z", "setHidden", "(Z)V", "prefersLargeTitles$delegate", "getPrefersLargeTitles", "setPrefersLargeTitles", "prefersLargeTitles", "style$delegate", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "setStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;)V", TtmlNode.TAG_STYLE, "isVisualEffectViewHidden$delegate", "isVisualEffectViewHidden", "setVisualEffectViewHidden", "title$delegate", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "leftItems", "getLeftItems", "rightItems", "getRightItems", "backAction", "getBackAction", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;", "navigationItemState", "NavigationItemState", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitNavigationBar extends UIKitView implements INavigationBar {
    public static final int $stable = 8;
    private final InterfaceC25623t0<InterfaceC21222a<Unit>> backAction;

    /* JADX INFO: renamed from: isHidden$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isHidden;
    private InterfaceC25623t0<Boolean> isHiddenState;

    /* JADX INFO: renamed from: isVisualEffectViewHidden$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isVisualEffectViewHidden;
    private InterfaceC25623t0<Boolean> isVisualEffectViewHiddenState;
    private final InterfaceC25623t0<List<UIKitBarButtonItem>> leftItems;
    private final InterfaceC25623t0<NavigationItemState> navigationItemState;

    /* JADX INFO: renamed from: prefersLargeTitles$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 prefersLargeTitles;
    private InterfaceC25623t0<Boolean> prefersLargeTitlesState;
    private final InterfaceC25623t0<List<UIKitBarButtonItem>> rightItems;

    /* JADX INFO: renamed from: style$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 style;
    private InterfaceC25623t0<INavigationBar.Style> styleState;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 title;
    private InterfaceC25623t0<String> titleState;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;", "", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;", "internalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "animationSpec", "<init>", "(Lz0/t0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)V", "component1", "()Lz0/t0;", "component2", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "copy", "(Lz0/t0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lz0/t0;", "getInternalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "getAnimationSpec", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class NavigationItemState {
        private final AnimationSpec animationSpec;
        private final InterfaceC25623t0<UIKitNavigationBarInternalState> internalState;

        public NavigationItemState(InterfaceC25623t0<UIKitNavigationBarInternalState> internalState, AnimationSpec animationSpec) {
            C19981l.m26525g(internalState, "internalState");
            C19981l.m26525g(animationSpec, "animationSpec");
            this.internalState = internalState;
            this.animationSpec = animationSpec;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NavigationItemState copy$default(NavigationItemState navigationItemState, InterfaceC25623t0 interfaceC25623t0, AnimationSpec animationSpec, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                interfaceC25623t0 = navigationItemState.internalState;
            }
            if ((i10 & 2) != 0) {
                animationSpec = navigationItemState.animationSpec;
            }
            return navigationItemState.copy(interfaceC25623t0, animationSpec);
        }

        public final InterfaceC25623t0<UIKitNavigationBarInternalState> component1() {
            return this.internalState;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AnimationSpec getAnimationSpec() {
            return this.animationSpec;
        }

        public final NavigationItemState copy(InterfaceC25623t0<UIKitNavigationBarInternalState> internalState, AnimationSpec animationSpec) {
            C19981l.m26525g(internalState, "internalState");
            C19981l.m26525g(animationSpec, "animationSpec");
            return new NavigationItemState(internalState, animationSpec);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationItemState)) {
                return false;
            }
            NavigationItemState navigationItemState = (NavigationItemState) other;
            return C19981l.m26521c(this.internalState, navigationItemState.internalState) && C19981l.m26521c(this.animationSpec, navigationItemState.animationSpec);
        }

        public final AnimationSpec getAnimationSpec() {
            return this.animationSpec;
        }

        public final InterfaceC25623t0<UIKitNavigationBarInternalState> getInternalState() {
            return this.internalState;
        }

        public int hashCode() {
            return this.animationSpec.hashCode() + (this.internalState.hashCode() * 31);
        }

        public String toString() {
            return "NavigationItemState(internalState=" + this.internalState + ", animationSpec=" + this.animationSpec + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewAnimation.values().length];
            try {
                iArr[ViewAnimation.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewAnimation.Push.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewAnimation.Pop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UIKitNavigationBar() {
        super(null, null, null, 7, null);
        Boolean bool = Boolean.FALSE;
        this.isHiddenState = C0558f.m1093h(bool);
        this.prefersLargeTitlesState = C0558f.m1093h(bool);
        this.styleState = C0558f.m1093h(INavigationBar.Style.RoundedButtons);
        this.isVisualEffectViewHiddenState = C0558f.m1093h(bool);
        C25512C0 c25512c0M1093h = C0558f.m1093h("");
        this.titleState = c25512c0M1093h;
        this.isHidden = this.isHiddenState;
        this.prefersLargeTitles = this.prefersLargeTitlesState;
        this.style = this.styleState;
        this.isVisualEffectViewHidden = this.isVisualEffectViewHiddenState;
        this.title = c25512c0M1093h;
        C10085x c10085x = C10085x.f36819a;
        this.leftItems = C0558f.m1093h(c10085x);
        this.rightItems = C0558f.m1093h(c10085x);
        this.backAction = C0558f.m1093h(null);
        this.navigationItemState = C0558f.m1093h(new NavigationItemState(C0558f.m1093h(new UIKitNavigationBarInternalState.Live(this)), AnimationSpec.NoAnimation.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$4$lambda$3(int i10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$5(UIKitNavigationBar uIKitNavigationBar, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitNavigationBar.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$6(UIKitNavigationBar uIKitNavigationBar, InterfaceC25557W interfaceC25557W, InterfaceC21233l interfaceC21233l, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitNavigationBar.Render(interfaceC25557W, interfaceC21233l, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$7(UIKitNavigationBar uIKitNavigationBar, InterfaceC25557W interfaceC25557W, InterfaceC21233l interfaceC21233l, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitNavigationBar.Render(interfaceC25557W, interfaceC21233l, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1184441695);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25614q0 interfaceC25614q0 = (InterfaceC25614q0) objMo31795A;
            Object objM3855d = C2448C.m3855d(1849434622, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C5766C(6);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c25613qMo31819i.m31917Y(false);
            Render(interfaceC25614q0, (InterfaceC21233l) objM3855d, c25613qMo31819i, ((i11 << 6) & 896) | 54);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5838C1(this, i10);
        }
    }

    public final InterfaceC25623t0<InterfaceC21222a<Unit>> getBackAction() {
        return this.backAction;
    }

    public final InterfaceC25623t0<List<UIKitBarButtonItem>> getLeftItems() {
        return this.leftItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public boolean getPrefersLargeTitles() {
        return ((Boolean) this.prefersLargeTitles.getValue()).booleanValue();
    }

    public final InterfaceC25623t0<Boolean> getPrefersLargeTitlesState() {
        return this.prefersLargeTitlesState;
    }

    public final InterfaceC25623t0<List<UIKitBarButtonItem>> getRightItems() {
        return this.rightItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public INavigationBar.Style getStyle() {
        return (INavigationBar.Style) this.style.getValue();
    }

    public final InterfaceC25623t0<INavigationBar.Style> getStyleState() {
        return this.styleState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public String getTitle() {
        return (String) this.title.getValue();
    }

    public final InterfaceC25623t0<String> getTitleState() {
        return this.titleState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public boolean isHidden() {
        return ((Boolean) this.isHidden.getValue()).booleanValue();
    }

    public final InterfaceC25623t0<Boolean> isHiddenState() {
        return this.isHiddenState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public boolean isVisualEffectViewHidden() {
        return ((Boolean) this.isVisualEffectViewHidden.getValue()).booleanValue();
    }

    public final InterfaceC25623t0<Boolean> isVisualEffectViewHiddenState() {
        return this.isVisualEffectViewHiddenState;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setBackAction(InterfaceC21222a<Unit> action) {
        C19981l.m26525g(action, "action");
        this.backAction.setValue(action);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setHidden(boolean z10) {
        this.isHidden.setValue(Boolean.valueOf(z10));
    }

    public final void setHiddenState(InterfaceC25623t0<Boolean> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.isHiddenState = interfaceC25623t0;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setPrefersLargeTitles(boolean z10) {
        this.prefersLargeTitles.setValue(Boolean.valueOf(z10));
    }

    public final void setPrefersLargeTitlesState(InterfaceC25623t0<Boolean> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.prefersLargeTitlesState = interfaceC25623t0;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setStyle(INavigationBar.Style style) {
        C19981l.m26525g(style, "<set-?>");
        this.style.setValue(style);
    }

    public final void setStyleState(InterfaceC25623t0<INavigationBar.Style> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.styleState = interfaceC25623t0;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setTitle(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.title.setValue(str);
    }

    public final void setTitleState(InterfaceC25623t0<String> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.titleState = interfaceC25623t0;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void setVisualEffectViewHidden(boolean z10) {
        this.isVisualEffectViewHidden.setValue(Boolean.valueOf(z10));
    }

    public final void setVisualEffectViewHiddenState(InterfaceC25623t0<Boolean> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.isVisualEffectViewHiddenState = interfaceC25623t0;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void swapTo(ViewAnimation animation) {
        AnimationSpec animationSpec;
        C19981l.m26525g(animation, "animation");
        animation.toString();
        int i10 = WhenMappings.$EnumSwitchMapping$0[animation.ordinal()];
        if (i10 == 1) {
            animationSpec = AnimationSpec.NoAnimation.INSTANCE;
        } else if (i10 == 2) {
            animationSpec = AnimationSpec.Forward.INSTANCE;
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            animationSpec = AnimationSpec.Back.INSTANCE;
        }
        this.navigationItemState.getValue().getInternalState().setValue(this.navigationItemState.getValue().getInternalState().getValue().freeze());
        this.navigationItemState.setValue(new NavigationItemState(C0558f.m1093h(new UIKitNavigationBarInternalState.Live(this)), animationSpec));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void updateLeftBarButtonItems(List<? extends IBarButtonItem> items) {
        C19981l.m26525g(items, "items");
        List<? extends IBarButtonItem> list = items;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        for (IBarButtonItem iBarButtonItem : list) {
            C19981l.m26523e(iBarButtonItem, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem");
            arrayList.add((UIKitBarButtonItem) iBarButtonItem);
        }
        arrayList.size();
        arrayList.toString();
        this.leftItems.setValue(arrayList);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationBar
    public void updateRightBarButtonItems(List<? extends IBarButtonItem> items) {
        C19981l.m26525g(items, "items");
        List<? extends IBarButtonItem> list = items;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        for (IBarButtonItem iBarButtonItem : list) {
            C19981l.m26523e(iBarButtonItem, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem");
            arrayList.add((UIKitBarButtonItem) iBarButtonItem);
        }
        arrayList.size();
        arrayList.toString();
        this.rightItems.setValue(arrayList);
    }

    public final void Render(final InterfaceC25557W scrolly, final InterfaceC21233l<? super Integer, Unit> onHeightChange, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        InterfaceC25557W interfaceC25557W;
        InterfaceC21233l<? super Integer, Unit> interfaceC21233l;
        UIKitNavigationBar uIKitNavigationBar;
        C19981l.m26525g(scrolly, "scrolly");
        C19981l.m26525g(onHeightChange, "onHeightChange");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(157155425);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(scrolly) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onHeightChange) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            uIKitNavigationBar = this;
            interfaceC25557W = scrolly;
            interfaceC21233l = onHeightChange;
        } else {
            TrackLifecycle(c25613qMo31819i, (i11 >> 6) & 14);
            if (isHidden()) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C16213y(this, scrolly, onHeightChange, i10, 0);
                    return;
                }
                return;
            }
            NavigationItemState value = this.navigationItemState.getValue();
            final AnimationSpec animationSpec = value.getAnimationSpec();
            final UIKitNavigationBarInternalState value2 = value.getInternalState().getValue();
            interfaceC25557W = scrolly;
            interfaceC21233l = onHeightChange;
            uIKitNavigationBar = this;
            WebContainerViewThemeKt.WebContainerViewTheme(getUserInterfaceStyle(), C1853i.m3073c(922884908, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.Render.5
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i12) {
                    if ((i12 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    UIKitNavigationBarKt.m32717NavigationBarContentikp_DcA(value2.getTitle(), value2.getPrefersLargeTitles(), value2.getLeftItems(), value2.getRightItems(), scrolly, animationSpec, onHeightChange, value2.getBackgroundColor().mo32709toAndroidColorWaAFU9c(interfaceC25604n2, 0), interfaceC25604n2, 0);
                    this.RenderSubViews(interfaceC25604n2, 0);
                }
            }, c25613qMo31819i), c25613qMo31819i, 48);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C7294J(uIKitNavigationBar, interfaceC25557W, interfaceC21233l, i10);
        }
    }
}
