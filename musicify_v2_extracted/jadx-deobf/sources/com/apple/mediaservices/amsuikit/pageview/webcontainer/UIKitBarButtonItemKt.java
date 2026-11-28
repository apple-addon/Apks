package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.webcontainers.WebButtonModel;
import com.apple.mediaservices.amsuikit.p588ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.p588ui.components.ModalTopButtonStyle;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.C16086k;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19987r;
import p134G4.C1513I;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21436c1;
import p920w0.C23995S5;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;
import vi.InterfaceC23823l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aO\u0010\r\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u000f\u0010\u0013\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u000f\u0010\u0014\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0014\u0010\u0010\"\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\" \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\" \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#\"/\u0010.\u001a\u00020\u001f*\u00020&2\u0006\u0010'\u001a\u00020\u001f8@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+*\u0004\b,\u0010-\"/\u00104\u001a\u00020\u0002*\u00020&2\u0006\u0010'\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b/\u00100\"\u0004\b1\u00102*\u0004\b3\u0010-¨\u00065"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "icon", "", "accessibilityLabel", "", "isBold", "isEnabled", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", TtmlNode.TAG_STYLE, "title", "Lkotlin/Function0;", "", "onClick", "BarButtonItemContent", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;ZZLcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;Ljava/lang/String;Loi/a;Lz0/n;I)V", "BarButtonItemTitlePreview", "(Lz0/n;I)V", "BarButtonItemDestructivePreview", "BarButtonItemSFSymbolPreview", "BarButtonItemSFSymbolWithTextPreview", "BarButtonItemDisabledPreview", "LO1/f;", "IconSize", "F", "IconTitleSpacing", "TitleSpacing", "", "DISABLED_ALPHA", "TAG", "Ljava/lang/String;", "Lw1/K;", "", "IconResourceKey", "Lw1/K;", "getIconResourceKey", "()Lw1/K;", "IconImageResourceKey", "getIconImageResourceKey", "Lw1/L;", "<set-?>", "getIconResource", "(Lw1/L;)I", "setIconResource", "(Lw1/L;I)V", "getIconResource$delegate", "(Lw1/L;)Ljava/lang/Object;", "iconResource", "getIconImageResource", "(Lw1/L;)Ljava/lang/String;", "setIconImageResource", "(Lw1/L;Ljava/lang/String;)V", "getIconImageResource$delegate", "iconImageResource", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitBarButtonItemKt {
    static final /* synthetic */ InterfaceC23823l<Object>[] $$delegatedProperties;
    private static final float DISABLED_ALPHA = 0.38f;
    private static final C24252K<String> IconImageResourceKey;
    private static final C24252K<Integer> IconResourceKey;
    private static final float IconSize;
    private static final float IconTitleSpacing;
    private static final String TAG = "UIKitBarButtonItem";
    private static final float TitleSpacing;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WebButtonModel.Style.values().length];
            try {
                iArr[WebButtonModel.Style.Destructive.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        C19987r c19987r = new C19987r(UIKitBarButtonItemKt.class, "iconResource", "getIconResource(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1);
        C19966H c19966h = C19965G.f64588a;
        $$delegatedProperties = new InterfaceC23823l[]{c19966h.mo26497e(c19987r), C1513I.m2609c(UIKitBarButtonItemKt.class, "iconImageResource", "getIconImageResource(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1, c19966h)};
        IconSize = 24;
        IconTitleSpacing = 4;
        TitleSpacing = 8;
        IconResourceKey = new C24252K<>("IconResource");
        IconImageResourceKey = new C24252K<>("IconImageResource");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BarButtonItemContent(final BarImage barImage, final String str, final boolean z10, final boolean z11, final WebButtonModel.Style style, final String str2, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        long jM32803getLabelPrimary0d7_KjU;
        final long jM32763getTintColor0d7_KjU;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1084903125);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(barImage) : c25613qMo31819i.mo31797C(barImage) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31815e(style.ordinal()) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 1048576 : 524288;
        }
        if ((i11 & 599187) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            String str3 = str.length() == 0 ? null : str;
            InterfaceC4280i interfaceC4280iM7328d = C5033b.m7328d(C2980U.m4801c(InterfaceC4280i.a.f14547a, z11, null, null, interfaceC21222a, 14), z11 ? 1.0f : DISABLED_ALPHA);
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            if (iArr[style.ordinal()] == 1) {
                c25613qMo31819i.mo31810P(1085167924);
                jM32803getLabelPrimary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32826getSystemRed0d7_KjU();
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1085170263);
                jM32803getLabelPrimary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU();
                c25613qMo31819i.m31917Y(false);
            }
            if (iArr[style.ordinal()] == 1) {
                c25613qMo31819i.mo31810P(1085175316);
                jM32763getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32826getSystemRed0d7_KjU();
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1085177108);
                jM32763getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).m32763getTintColor0d7_KjU();
                c25613qMo31819i.m31917Y(false);
            }
            final C1852h c1852hM3073c = C1853i.m3073c(-504054593, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt$BarButtonItemContent$makeText$1
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC4280i, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i12) {
                    int i13;
                    C25665X body;
                    C19981l.m26525g(modifier, "modifier");
                    if ((i12 & 6) == 0) {
                        i13 = i12 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                    } else {
                        i13 = i12;
                    }
                    if ((i13 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    if (z10) {
                        interfaceC25604n2.mo31810P(-1084631622);
                        body = AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getBodyEmph();
                        interfaceC25604n2.mo31804J();
                    } else {
                        interfaceC25604n2.mo31810P(-1084553378);
                        body = AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getBody();
                        interfaceC25604n2.mo31804J();
                    }
                    C23995S5.m30325b(str2, modifier, jM32763getTintColor0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, body, interfaceC25604n2, (i13 << 3) & 112, 0, 131064);
                }
            }, c25613qMo31819i);
            final long j10 = jM32803getLabelPrimary0d7_KjU;
            final String str4 = str3;
            c25613q = c25613qMo31819i;
            ModalTopBarKt.m32732ModalTopBarButtonSurfaceBazWgJc(C21436c1.m28181a(interfaceC4280iM7328d, TAG), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getMaterialFallbackColorScheme().m32839getThin0d7_KjU(), 0, C1853i.m3073c(-1133249141, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt.BarButtonItemContent.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i12) {
                    InterfaceC25604n interfaceC25604n3;
                    if ((i12 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(aVar, ModalTopButtonStyle.INSTANCE.m32735getPlatterSizeD9Ej5fM());
                    C4276e.b bVar = InterfaceC4274c.a.f14530k;
                    BarImage barImage2 = barImage;
                    String str5 = str2;
                    long j11 = jM32763getTintColor0d7_KjU;
                    String str6 = str4;
                    InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> interfaceC21238q = c1852hM3073c;
                    long j12 = j10;
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, bVar, interfaceC25604n2, 48);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8195f, interfaceC25604n2);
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
                    C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    boolean z12 = barImage2 != null;
                    boolean z13 = str5.length() > 0;
                    if (!z12 && !z13) {
                        interfaceC25604n2.mo31810P(-1367157113);
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n3 = interfaceC25604n2;
                    } else if (z12 && z13) {
                        interfaceC25604n2.mo31810P(567908851);
                        barImage2.mo32690RenderIv8Zu3U(j11, str6, interfaceC25604n2, 0);
                        interfaceC25604n3 = interfaceC25604n2;
                        interfaceC21238q.invoke(C5550O0.m8152j(aVar, UIKitBarButtonItemKt.IconTitleSpacing, 0.0f, UIKitBarButtonItemKt.TitleSpacing, 0.0f, 10), interfaceC25604n3, 54);
                        interfaceC25604n3.mo31804J();
                    } else {
                        interfaceC25604n3 = interfaceC25604n2;
                        boolean z14 = z13;
                        if (z12) {
                            interfaceC25604n3.mo31810P(-1367147387);
                            barImage2.mo32690RenderIv8Zu3U(j12, str6, interfaceC25604n3, 0);
                            interfaceC25604n3 = interfaceC25604n3;
                            interfaceC25604n3.mo31804J();
                        } else if (z14) {
                            interfaceC25604n3.mo31810P(568164446);
                            interfaceC21238q.invoke(C5550O0.m8150h(aVar, UIKitBarButtonItemKt.TitleSpacing, 0.0f, 2), interfaceC25604n3, 54);
                            interfaceC25604n3.mo31804J();
                        } else {
                            interfaceC25604n3.mo31810P(568267707);
                            interfaceC25604n3.mo31804J();
                        }
                    }
                    interfaceC25604n3.mo31831u();
                }
            }, c25613qMo31819i), c25613q, 3456, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    int i12 = i10;
                    return UIKitBarButtonItemKt.BarButtonItemContent$lambda$1(barImage, str, z10, z11, style, str2, interfaceC21222a2, i12, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemContent$lambda$1(BarImage barImage, String str, boolean z10, boolean z11, WebButtonModel.Style style, String str2, InterfaceC21222a interfaceC21222a, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        BarButtonItemContent(barImage, str, z10, z11, style, str2, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void BarButtonItemDestructivePreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(837389923);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.getLambda$800574751$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.o
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitBarButtonItemKt.BarButtonItemDestructivePreview$lambda$3(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemDestructivePreview$lambda$3(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        BarButtonItemDestructivePreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void BarButtonItemDisabledPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-802700715);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.getLambda$1832148249$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.l
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitBarButtonItemKt.BarButtonItemDisabledPreview$lambda$6(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemDisabledPreview$lambda$6(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        BarButtonItemDisabledPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void BarButtonItemSFSymbolPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1578938566);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.m32694getLambda$81179766$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitBarButtonItemKt.BarButtonItemSFSymbolPreview$lambda$4(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemSFSymbolPreview$lambda$4(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        BarButtonItemSFSymbolPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void BarButtonItemSFSymbolWithTextPreview(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2132947533);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.getLambda$18179191$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16086k(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemSFSymbolWithTextPreview$lambda$5(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        BarButtonItemSFSymbolWithTextPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void BarButtonItemTitlePreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2049499469);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.m32693getLambda$2075402999$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.p
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitBarButtonItemKt.BarButtonItemTitlePreview$lambda$2(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemTitlePreview$lambda$2(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        BarButtonItemTitlePreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final /* synthetic */ void access$BarButtonItemContent(BarImage barImage, String str, boolean z10, boolean z11, WebButtonModel.Style style, String str2, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        BarButtonItemContent(barImage, str, z10, z11, style, str2, interfaceC21222a, interfaceC25604n, i10);
    }

    public static final String getIconImageResource(InterfaceC24253L interfaceC24253L) {
        C19981l.m26525g(interfaceC24253L, "<this>");
        C24252K<String> c24252k = IconImageResourceKey;
        InterfaceC23823l<Object> interfaceC23823l = $$delegatedProperties[1];
        c24252k.getClass();
        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final C24252K<String> getIconImageResourceKey() {
        return IconImageResourceKey;
    }

    public static final int getIconResource(InterfaceC24253L interfaceC24253L) {
        C19981l.m26525g(interfaceC24253L, "<this>");
        C24252K<Integer> c24252k = IconResourceKey;
        InterfaceC23823l<Object> interfaceC23823l = $$delegatedProperties[0];
        c24252k.getClass();
        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final C24252K<Integer> getIconResourceKey() {
        return IconResourceKey;
    }

    public static final void setIconImageResource(InterfaceC24253L interfaceC24253L, String str) {
        C19981l.m26525g(interfaceC24253L, "<this>");
        C19981l.m26525g(str, "<set-?>");
        C24252K<String> c24252k = IconImageResourceKey;
        InterfaceC23823l<Object> interfaceC23823l = $$delegatedProperties[1];
        c24252k.getClass();
        interfaceC24253L.mo11527d(c24252k, str);
    }

    public static final void setIconResource(InterfaceC24253L interfaceC24253L, int i10) {
        C19981l.m26525g(interfaceC24253L, "<this>");
        C24252K<Integer> c24252k = IconResourceKey;
        InterfaceC23823l<Object> interfaceC23823l = $$delegatedProperties[0];
        Integer numValueOf = Integer.valueOf(i10);
        c24252k.getClass();
        interfaceC24253L.mo11527d(c24252k, numValueOf);
    }
}
