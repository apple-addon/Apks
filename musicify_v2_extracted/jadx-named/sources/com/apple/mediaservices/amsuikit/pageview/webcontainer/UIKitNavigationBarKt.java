package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15413a0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13873o;
import com.apple.android.music.player2.C13908A0;
import com.apple.mediaservices.amskit.bag.BagStub;
import com.apple.mediaservices.amskit.webcontainers.INavigationBar;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p056Cc.C0620a;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1771S;
import p150H.C1791b0;
import p150H.C1793c;
import p150H.C1824p0;
import p150H.InterfaceC1775U;
import p150H.InterfaceC1825q;
import p151H0.C1853i;
import p170I.C2044B0;
import p170I.C2056H0;
import p170I.C2110g;
import p170I.C2128m;
import p195J3.C2448C;
import p195J3.C2533x;
import p212K.C3018i1;
import p212K.C3058w;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4298l;
import p295O1.InterfaceC4289c;
import p355Qj.C4903z0;
import p377S.C5522D0;
import p377S.C5550O0;
import p377S.C5553Q;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C7017y;
import p757m1.C20542r0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21436c1;
import p808p1.C21471o0;
import p920w0.C23880C1;
import p920w0.C23995S5;
import p920w0.C24147m5;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25557W;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001ag\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u001a\u001a\u00020\u000e2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010 \u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0002H\u0003¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\"\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(\"\u0014\u0010*\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006-²\u0006\f\u0010,\u001a\u00020+8\nX\u008a\u0084\u0002"}, m26487d2 = {"", "title", "", "prefersLargeTitles", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "leftItems", "rightItems", "Lz0/W;", "scrollPx", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "animationSpec", "Lkotlin/Function1;", "", "", "onHeightChange", "LV0/y;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "NavigationBarContent-ikp_DcA", "(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lz0/W;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Loi/l;JLz0/n;I)V", "NavigationBarContent", "buttons", "LO0/i;", "modifier", "LO0/c;", "contentAlignment", "NavButton", "(Ljava/util/List;LO0/i;LO0/c;Lz0/n;II)V", "isVisible", "SmallTitle", "(Ljava/lang/String;ZLO0/i;Lz0/n;II)V", "showLargeTitle", "LargeTitle", "(Ljava/lang/String;Lz0/W;ZLz0/n;I)V", "TestLargeTitleFunctionality", "(Lz0/n;I)V", "TAG", "Ljava/lang/String;", "LO1/f;", "NavBarHeight", "F", "NavBarHorizontalPadding", "LargeTitleHorizontalPadding", "", "transparency", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitNavigationBarKt {
    private static final String TAG = "UIKitNavigationBar";
    private static final float NavBarHeight = 44;
    private static final float NavBarHorizontalPadding = 8;
    private static final float LargeTitleHorizontalPadding = 16;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LargeTitle(final String str, final InterfaceC25557W interfaceC25557W, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(251233605);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC25557W) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(z10 ? 1.0f : 0.0f, C2128m.m3508e(0.0f, 400.0f, null, 5), null, c25613qMo31819i, 48, 28);
            float fMo6323r1 = ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6323r1(interfaceC25557W.mo31756a());
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM9338c = C6966L.m9338c(C5550O0.m8150h(C5522D0.m8129c(C5589f1.m8194e(aVar, 1.0f), 0.0f, -fMo6323r1, 1), LargeTitleHorizontalPadding, 0.0f, 2), 0.0f, 0.0f, LargeTitle$lambda$20(interfaceC25516D1M3487b), 0.0f, null, false, 524283);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14526g, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9338c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            C23995S5.m30325b(str, C5550O0.m8152j(C21436c1.m28181a(aVar, "UIKitNavigationBar.LargeTitle"), 0.0f, 0.0f, 0.0f, 8, 7), aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getTitle1(), c25613qMo31819i, (i11 & 14) | 48, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.B
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    boolean z11 = z10;
                    int i12 = i10;
                    return UIKitNavigationBarKt.LargeTitle$lambda$23(str, interfaceC25557W, z11, i12, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    private static final float LargeTitle$lambda$20(InterfaceC25516D1<Float> interfaceC25516D1) {
        return interfaceC25516D1.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeTitle$lambda$23(String str, InterfaceC25557W interfaceC25557W, boolean z10, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        LargeTitle(str, interfaceC25557W, z10, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    private static final void NavButton(final List<? extends UIKitBarButtonItem> list, final InterfaceC4280i interfaceC4280i, InterfaceC4274c interfaceC4274c, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        final InterfaceC4274c interfaceC4274c2;
        InterfaceC4274c interfaceC4274c3;
        Object objMo31795A;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1750924345);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(list) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            if ((i10 & 48) == 0) {
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4274c2 = interfaceC4274c;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4274c2) ? 256 : 128;
            }
            if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 || !c25613qMo31819i.mo31820j()) {
                if (i13 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14523d;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                c25613qMo31819i.mo31810P(1849434622);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C2056H0(6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C1793c.m3028b(list, interfaceC4280i2, (InterfaceC21233l) objMo31795A, interfaceC4274c3, null, null, ComposableSingletons$UIKitNavigationBarKt.INSTANCE.m32696getLambda$1059190494$AMSUIKit_release(), c25613qMo31819i, (i12 & 14) | 1573248 | (i12 & 112) | ((i12 << 3) & 7168), 48);
                interfaceC4274c2 = interfaceC4274c3;
            } else {
                c25613qMo31819i.mo31803I();
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.C
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i14 = i10;
                        int i15 = i11;
                        return UIKitNavigationBarKt.NavButton$lambda$14(list, interfaceC4280i, interfaceC4274c2, i14, i15, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4274c2 = interfaceC4274c;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
            if (i13 != 0) {
                interfaceC4274c3 = InterfaceC4274c.a.f14523d;
            } else {
                interfaceC4274c3 = interfaceC4274c2;
            }
            c25613qMo31819i.mo31810P(1849434622);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2056H0(6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C1793c.m3028b(list, interfaceC4280i2, (InterfaceC21233l) objMo31795A, interfaceC4274c3, null, null, ComposableSingletons$UIKitNavigationBarKt.INSTANCE.m32696getLambda$1059190494$AMSUIKit_release(), c25613qMo31819i, (i12 & 14) | 1573248 | (i12 & 112) | ((i12 << 3) & 7168), 48);
            interfaceC4274c2 = interfaceC4274c3;
        } else {
            if (i13 != 0) {
                interfaceC4274c3 = InterfaceC4274c.a.f14523d;
            } else {
                interfaceC4274c3 = interfaceC4274c2;
            }
            c25613qMo31819i.mo31810P(1849434622);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2056H0(6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C1793c.m3028b(list, interfaceC4280i2, (InterfaceC21233l) objMo31795A, interfaceC4274c3, null, null, ComposableSingletons$UIKitNavigationBarKt.INSTANCE.m32696getLambda$1059190494$AMSUIKit_release(), c25613qMo31819i, (i12 & 14) | 1573248 | (i12 & 112) | ((i12 << 3) & 7168), 48);
            interfaceC4274c2 = interfaceC4274c3;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.C
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i14 = i10;
                    int i15 = i11;
                    return UIKitNavigationBarKt.NavButton$lambda$14(list, interfaceC4280i, interfaceC4274c2, i14, i15, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1791b0 NavButton$lambda$13$lambda$12(InterfaceC1825q AnimatedContent) {
        C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
        C1763N0 c1763n0M3042e = C1824p0.m3042e(null, 3);
        C1767P0 c1767p0M3043f = C1824p0.m3043f(null, 3);
        int i10 = C1793c.f5791b;
        return AnimatedContent.mo3052f(new C1791b0(c1763n0M3042e, c1767p0M3043f), C1793c.m3029c(null, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavButton$lambda$14(List list, InterfaceC4280i interfaceC4280i, InterfaceC4274c interfaceC4274c, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        NavButton(list, interfaceC4280i, interfaceC4274c, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x0248  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b7  */
    /* JADX INFO: renamed from: NavigationBarContent-ikp_DcA, reason: not valid java name */
    public static final void m32717NavigationBarContentikp_DcA(final String str, final boolean z10, final List<? extends UIKitBarButtonItem> list, final List<? extends UIKitBarButtonItem> list2, InterfaceC25557W interfaceC25557W, final AnimationSpec animationSpec, final InterfaceC21233l<? super Integer, Unit> interfaceC21233l, final long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        Object obj;
        boolean z11;
        Object objMo31795A;
        boolean z12;
        Object objMo31795A2;
        final InterfaceC25557W interfaceC25557W2 = interfaceC25557W;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1319651447);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC25557W2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= (i10 & 262144) == 0 ? c25613qMo31819i.mo31809O(animationSpec) : c25613qMo31819i.mo31797C(animationSpec) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if ((i12 & 4793491) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            float fMo6323r1 = ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6323r1(interfaceC25557W2.mo31756a());
            float f10 = NavBarHeight;
            boolean z13 = C4292f.m6471a(fMo6323r1, f10) > 0;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM28181a = C21436c1.m28181a(aVar, TAG);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM28181a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            final boolean z14 = z13;
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM4885a = C3058w.m4885a(C5589f1.m8194e(aVar, 1.0f), AbstractC7014v.a.m9464g(C10076o.m14390t(new C7017y(j10), new C7017y(C7017y.f23611h)), 0.0f, 0.0f, 14), null, 6);
            c25613qMo31819i.mo31810P(5004770);
            boolean z15 = (i12 & 3670016) == 1048576;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z15 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C5553Q(interfaceC21233l, 4);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27077a = C20542r0.m27077a(interfaceC4280iM4885a, (InterfaceC21233l) objMo31795A3);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM27077a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), f10), NavBarHorizontalPadding, 0.0f, 2);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            C4276e c4276e2 = InterfaceC4274c.a.f14523d;
            NavButton(list, C21436c1.m28181a(c5620q.mo8226a(aVar, c4276e2), "UIKitNavigationBar.LeftItems"), c4276e2, c25613qMo31819i, ((i12 >> 6) & 14) | C13449BR.showDescription, 0);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(c5620q.mo8226a(aVar, InterfaceC4274c.a.f14524e), 1.0f);
            c25613qMo31819i.mo31810P(5004770);
            int i13 = i12 & 458752;
            if (i13 != 131072) {
                obj = animationSpec;
                if ((i12 & 262144) == 0 || !c25613qMo31819i.mo31797C(obj)) {
                    z11 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z11 || objMo31795A == c26305a) {
                    objMo31795A = new C13873o(obj, 2);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                AnimatedPageContentKt.AnimatedPageContent(str, interfaceC4280iM8194e, (InterfaceC21237p) objMo31795A, null, C1853i.m3073c(1395945812, true, new InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$NavigationBarContent$1$2$1$2
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(str2, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(String state, InterfaceC25604n interfaceC25604n2, int i14) {
                        C19981l.m26525g(state, "state");
                        if ((i14 & 6) == 0) {
                            i14 |= interfaceC25604n2.mo31809O(state) ? 4 : 2;
                        }
                        if ((i14 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            UIKitNavigationBarKt.SmallTitle(state, !z10 || z14, null, interfaceC25604n2, i14 & 14, 4);
                        }
                    }
                }, c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 24576, 8);
                C4276e c4276e3 = InterfaceC4274c.a.f14525f;
                NavButton(list2, C21436c1.m28181a(c5620q.mo8226a(aVar, c4276e3), "UIKitNavigationBar.RightItems"), c4276e3, c25613qMo31819i, ((i12 >> 9) & 14) | C13449BR.showDescription, 0);
                c25613qMo31819i.m31917Y(true);
                Pair pair = new Pair(str, Boolean.valueOf(z10));
                c25613qMo31819i.mo31810P(5004770);
                if (i13 != 131072 || ((i12 & 262144) != 0 && c25613qMo31819i.mo31797C(obj))) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z12 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C15413a0(obj, 1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC25557W2 = interfaceC25557W;
                AnimatedPageContentKt.AnimatedPageContent(pair, null, (InterfaceC21237p) objMo31795A2, null, C1853i.m3073c(1629588631, true, new InterfaceC21238q<Pair<? extends String, ? extends Boolean>, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$NavigationBarContent$1$2$3
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Boolean> pair2, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke((Pair<String, Boolean>) pair2, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(Pair<String, Boolean> destruct$, InterfaceC25604n interfaceC25604n2, int i14) {
                        C19981l.m26525g(destruct$, "$destruct$");
                        if ((i14 & 6) == 0) {
                            i14 |= interfaceC25604n2.mo31809O(destruct$) ? 4 : 2;
                        }
                        if ((i14 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        String strComponent1 = destruct$.component1();
                        if (destruct$.component2().booleanValue()) {
                            UIKitNavigationBarKt.LargeTitle(strComponent1, interfaceC25557W2, !z14, interfaceC25604n2, 0);
                        }
                    }
                }, c25613qMo31819i), c25613qMo31819i, 24576, 10);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(true);
            } else {
                obj = animationSpec;
            }
            z11 = true;
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z11) {
                objMo31795A = new C13873o(obj, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C13873o(obj, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            AnimatedPageContentKt.AnimatedPageContent(str, interfaceC4280iM8194e, (InterfaceC21237p) objMo31795A, null, C1853i.m3073c(1395945812, true, new InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$NavigationBarContent$1$2$1$2
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(String str2, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(str2, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(String state, InterfaceC25604n interfaceC25604n2, int i14) {
                    C19981l.m26525g(state, "state");
                    if ((i14 & 6) == 0) {
                        i14 |= interfaceC25604n2.mo31809O(state) ? 4 : 2;
                    }
                    if ((i14 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        UIKitNavigationBarKt.SmallTitle(state, !z10 || z14, null, interfaceC25604n2, i14 & 14, 4);
                    }
                }
            }, c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 24576, 8);
            C4276e c4276e4 = InterfaceC4274c.a.f14525f;
            NavButton(list2, C21436c1.m28181a(c5620q.mo8226a(aVar, c4276e4), "UIKitNavigationBar.RightItems"), c4276e4, c25613qMo31819i, ((i12 >> 9) & 14) | C13449BR.showDescription, 0);
            c25613qMo31819i.m31917Y(true);
            Pair pair2 = new Pair(str, Boolean.valueOf(z10));
            c25613qMo31819i.mo31810P(5004770);
            if (i13 != 131072) {
                z12 = true;
            } else {
                z12 = true;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z12) {
                objMo31795A2 = new C15413a0(obj, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C15413a0(obj, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC25557W2 = interfaceC25557W;
            AnimatedPageContentKt.AnimatedPageContent(pair2, null, (InterfaceC21237p) objMo31795A2, null, C1853i.m3073c(1629588631, true, new InterfaceC21238q<Pair<? extends String, ? extends Boolean>, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$NavigationBarContent$1$2$3
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Boolean> pair3, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke((Pair<String, Boolean>) pair3, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(Pair<String, Boolean> destruct$, InterfaceC25604n interfaceC25604n2, int i14) {
                    C19981l.m26525g(destruct$, "$destruct$");
                    if ((i14 & 6) == 0) {
                        i14 |= interfaceC25604n2.mo31809O(destruct$) ? 4 : 2;
                    }
                    if ((i14 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    String strComponent1 = destruct$.component1();
                    if (destruct$.component2().booleanValue()) {
                        UIKitNavigationBarKt.LargeTitle(strComponent1, interfaceC25557W2, !z14, interfaceC25604n2, 0);
                    }
                }
            }, c25613qMo31819i), c25613qMo31819i, 24576, 10);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC25557W interfaceC25557W3 = interfaceC25557W2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.A
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    int iIntValue = ((Integer) obj3).intValue();
                    long j11 = j10;
                    int i14 = i10;
                    return UIKitNavigationBarKt.NavigationBarContent_ikp_DcA$lambda$11(str, z10, list, list2, interfaceC25557W3, animationSpec, interfaceC21233l, j11, i14, (InterfaceC25604n) obj2, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBarContent_ikp_DcA$lambda$10$lambda$3$lambda$2(InterfaceC21233l interfaceC21233l, C4298l c4298l) {
        interfaceC21233l.invoke(Integer.valueOf((int) (c4298l.f14589a & 4294967295L)));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NavigationBarContent_ikp_DcA$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4 */
    public static final AnimationSpec m19982x6532dc00(AnimationSpec animationSpec, String str, String str2) {
        C19981l.m26525g(str, "<unused var>");
        C19981l.m26525g(str2, "<unused var>");
        return animationSpec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NavigationBarContent_ikp_DcA$lambda$10$lambda$9$lambda$8$lambda$7 */
    public static final AnimationSpec m19983x5219335b(AnimationSpec animationSpec, Pair pair, Pair pair2) {
        C19981l.m26525g(pair, "<unused var>");
        C19981l.m26525g(pair2, "<unused var>");
        return animationSpec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBarContent_ikp_DcA$lambda$11(String str, boolean z10, List list, List list2, InterfaceC25557W interfaceC25557W, AnimationSpec animationSpec, InterfaceC21233l interfaceC21233l, long j10, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        m32717NavigationBarContentikp_DcA(str, z10, list, list2, interfaceC25557W, animationSpec, interfaceC21233l, j10, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmallTitle(final String str, boolean z10, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final boolean z11;
        final InterfaceC4280i interfaceC4280i2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1710044601);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            z11 = z10;
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i3 = interfaceC4280i;
            C1763N0 c1763n0M3042e = C1824p0.m3042e(null, 3);
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C0620a(11);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C1763N0 c1763n0M2991b = c1763n0M3042e.m2991b(C1824p0.m3048k((InterfaceC21233l) objMo31795A, 1));
            C1767P0 c1767p0M3043f = C1824p0.m3043f(null, 3);
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C13908A0(5);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            int i14 = i12 >> 3;
            C1771S.m2999d(z10, interfaceC4280i3, c1763n0M2991b, c1767p0M3043f.m2993b(C1824p0.m3049l((InterfaceC21233l) objMo31795A2, 1)), null, C1853i.m3073c(1720708895, true, new InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.SmallTitle.3
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC1775U, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC1775U AnimatedVisibility, InterfaceC25604n interfaceC25604n2, int i15) {
                    C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
                    C4276e c4276e = InterfaceC4274c.a.f14524e;
                    String str2 = str;
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar2);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    InterfaceC4280i interfaceC4280iM28181a = C21436c1.m28181a(aVar, "UIKitNavigationBar.Title");
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    C23995S5.m30325b(str2, interfaceC4280iM28181a, aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 48, 0, 131064);
                    interfaceC25604n2.mo31831u();
                }
            }, c25613qMo31819i), c25613qMo31819i, (i14 & 14) | 200064 | (i14 & 112), 16);
            z11 = z10;
            interfaceC4280i2 = interfaceC4280i3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.D
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i15 = i10;
                    int i16 = i11;
                    return UIKitNavigationBarKt.SmallTitle$lambda$19(str, z11, interfaceC4280i2, i15, i16, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SmallTitle$lambda$16$lambda$15(int i10) {
        return i10 / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SmallTitle$lambda$18$lambda$17(int i10) {
        return i10 / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmallTitle$lambda$19(String str, boolean z10, InterfaceC4280i interfaceC4280i, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        SmallTitle(str, z10, interfaceC4280i, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    private static final void TestLargeTitleFunctionality(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(539605914);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new UIKitViewFactory(context, interfaceC4052G, C4903z0.m7132a(null), C4903z0.m7132a(new WeakReference(context)), new BagStub());
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            UIKitViewFactory uIKitViewFactory = (UIKitViewFactory) objMo31795A2;
            Object objM3855d = C2448C.m3855d(1849434622, c25613qMo31819i, false);
            Object obj = objM3855d;
            if (objM3855d == c26305a) {
                final INavigationView iNavigationViewMakeNavigationView = uIKitViewFactory.makeNavigationView(IViewEvents.INSTANCE);
                if (!(iNavigationViewMakeNavigationView instanceof UIKitNavigationView)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                INavigationBar iNavigationBarMakeNavigationBar = uIKitViewFactory.makeNavigationBar();
                UIKitNavigationView uIKitNavigationView = (UIKitNavigationView) iNavigationViewMakeNavigationView;
                uIKitNavigationView.getParent$AMSUIKit_release().setValue(iNavigationViewMakeNavigationView);
                iNavigationBarMakeNavigationBar.setPrefersLargeTitles(true);
                iNavigationBarMakeNavigationBar.setTitle("Account");
                iNavigationBarMakeNavigationBar.updateRightBarButtonItems(C0354c.m568l(new UIKitBarButtonItem(Integer.valueOf(SFSymbolDrawables.INSTANCE.getXmark()))));
                uIKitNavigationView.addSubview(new UIKitView(iNavigationViewMakeNavigationView) { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$TestLargeTitleFunctionality$root$1$1$testView$1
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(null, null, null, 7, null);
                        InterfaceC25623t0<UIKitView> parent$AMSUIKit_release = getParent$AMSUIKit_release();
                        C19981l.m26523e(iNavigationViewMakeNavigationView, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView");
                        parent$AMSUIKit_release.setValue((UIKitView) iNavigationViewMakeNavigationView);
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
                    public void Render(InterfaceC25604n interfaceC25604n2, int i11) {
                        InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                        interfaceC25604n3.mo31810P(1724415819);
                        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                        InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C3018i1.m4850c(aVar, C3018i1.m4849b(interfaceC25604n3), true, true), 0.0f, 100, 0.0f, 0.0f, 13);
                        int i12 = 0;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n3, 0);
                        int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n3);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n3.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n3.mo31801G();
                        if (interfaceC25604n3.mo31817g()) {
                            interfaceC25604n3.mo31802H(aVar2);
                        } else {
                            interfaceC25604n3.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                        C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                        interfaceC25604n3.mo31810P(-1665553440);
                        while (i12 < 30) {
                            StringBuilder sb2 = new StringBuilder("Item ");
                            int i13 = i12 + 1;
                            sb2.append(i13);
                            C23995S5.m30325b(sb2.toString(), C5550O0.m8149g(C5589f1.m8194e(aVar, 1.0f), 16, 12), AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n3, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 48, 0, 262136);
                            interfaceC25604n3 = interfaceC25604n2;
                            C23880C1.m30274a(null, 0.0f, 0L, interfaceC25604n3, 0, 7);
                            aVar = aVar;
                            i12 = i13;
                        }
                        interfaceC25604n3.mo31804J();
                        RenderSubViews(interfaceC25604n3, i11 & 14);
                        interfaceC25604n3.mo31831u();
                        interfaceC25604n3.mo31804J();
                    }
                });
                uIKitNavigationView.addSubview(iNavigationBarMakeNavigationBar);
                c25613qMo31819i.mo31830t(iNavigationViewMakeNavigationView);
                obj = iNavigationViewMakeNavigationView;
            }
            final INavigationView iNavigationView = (INavigationView) obj;
            c25613qMo31819i.m31917Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, C1853i.m3073c(763148374, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.TestLargeTitleFunctionality.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i11) {
                    if ((i11 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    long jM32808getSystemBackgroundPrimary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32808getSystemBackgroundPrimary0d7_KjU();
                    final INavigationView iNavigationView2 = iNavigationView;
                    C24147m5.m30401a(null, null, jM32808getSystemBackgroundPrimary0d7_KjU, 0L, 0.0f, 0.0f, null, C1853i.m3073c(-1806810981, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.TestLargeTitleFunctionality.1.1
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n3, Integer num) {
                            invoke(interfaceC25604n3, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n3, int i12) {
                            if ((i12 & 3) == 2 && interfaceC25604n3.mo31820j()) {
                                interfaceC25604n3.mo31803I();
                                return;
                            }
                            IView iView = iNavigationView2;
                            C19981l.m26523e(iView, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView");
                            ((UIKitView) iView).Render(interfaceC25604n3, 0);
                        }
                    }, interfaceC25604n2), interfaceC25604n2, 12582912, C13449BR.elapsedTimeFormatted);
                }
            }, c25613qMo31819i), c25613qMo31819i, 12582960, 125);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.z
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    int iIntValue = ((Integer) obj3).intValue();
                    return UIKitNavigationBarKt.TestLargeTitleFunctionality$lambda$28(i10, (InterfaceC25604n) obj2, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestLargeTitleFunctionality$lambda$28(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        TestLargeTitleFunctionality(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
