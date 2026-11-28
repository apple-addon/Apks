package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.webcontainers.WebButtonModel;
import com.apple.mediaservices.amsuikit.pageview.sheets.C4291k;
import com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.ui.components.ModalTopButtonStyle;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p312p1.C5651c1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aO\u0010\r\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u000f\u0010\u0013\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u000f\u0010\u0014\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0014\u0010\u0010\"\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\" \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\" \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#\"/\u0010.\u001a\u00020\u001f*\u00020&2\u0006\u0010'\u001a\u00020\u001f8@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+*\u0004\b,\u0010-\"/\u00104\u001a\u00020\u0002*\u00020&2\u0006\u0010'\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b/\u00100\"\u0004\b1\u00102*\u0004\b3\u0010-¨\u00065"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "icon", "", "accessibilityLabel", "", "isBold", "isEnabled", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", TtmlNode.TAG_STYLE, "title", "Lkotlin/Function0;", "", "onClick", "BarButtonItemContent", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;ZZLcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;Ljava/lang/String;Loi/a;Lz0/n;I)V", "BarButtonItemTitlePreview", "(Lz0/n;I)V", "BarButtonItemDestructivePreview", "BarButtonItemSFSymbolPreview", "BarButtonItemSFSymbolWithTextPreview", "BarButtonItemDisabledPreview", "LO1/f;", "IconSize", "F", "IconTitleSpacing", "TitleSpacing", "", "DISABLED_ALPHA", "TAG", "Ljava/lang/String;", "Lw1/K;", "", "IconResourceKey", "Lw1/K;", "getIconResourceKey", "()Lw1/K;", "IconImageResourceKey", "getIconImageResourceKey", "Lw1/L;", "<set-?>", "getIconResource", "(Lw1/L;)I", "setIconResource", "(Lw1/L;I)V", "getIconResource$delegate", "(Lw1/L;)Ljava/lang/Object;", "iconResource", "getIconImageResource", "(Lw1/L;)Ljava/lang/String;", "setIconImageResource", "(Lw1/L;Ljava/lang/String;)V", "getIconImageResource$delegate", "iconImageResource", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitBarButtonItemKt {
    static final /* synthetic */ p445vi.l<Object>[] $$delegatedProperties;
    private static final float DISABLED_ALPHA = 0.38f;
    private static final p447w1.K<String> IconImageResourceKey;
    private static final p447w1.K<Integer> IconResourceKey;
    private static final float IconSize;
    private static final float IconTitleSpacing;
    private static final String TAG = "UIKitBarButtonItem";
    private static final float TitleSpacing;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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
        kotlin.jvm.internal.r rVar = new kotlin.jvm.internal.r(UIKitBarButtonItemKt.class, "iconResource", "getIconResource(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1);
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        $$delegatedProperties = new p445vi.l[]{h3.e(rVar), G4.I.c(UIKitBarButtonItemKt.class, "iconImageResource", "getIconImageResource(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1, h3)};
        IconSize = 24;
        IconTitleSpacing = 4;
        TitleSpacing = 8;
        IconResourceKey = new p447w1.K<>("IconResource");
        IconImageResourceKey = new p447w1.K<>("IconImageResource");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BarButtonItemContent(final BarImage barImage, final String str, final boolean z10, final boolean z11, final WebButtonModel.Style style, final String str2, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        long jM498getLabelPrimary0d7_KjU;
        final long jM458getTintColor0d7_KjU;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1084903125);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(barImage) : c6994qI.C(barImage) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(z11) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.e(style.ordinal()) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(str2) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(aVar) ? 1048576 : 524288;
        }
        if ((i11 & 599187) == 599186 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            String str3 = str.length() == 0 ? null : str;
            O0.i iVarD = R6.b.d(K.U.c(O0.i.a.f14365a, z11, null, null, aVar, 14), z11 ? 1.0f : DISABLED_ALPHA);
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            if (iArr[style.ordinal()] == 1) {
                c6994qI.P(1085167924);
                jM498getLabelPrimary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m521getSystemRed0d7_KjU();
                c6994qI.Y(false);
            } else {
                c6994qI.P(1085170263);
                jM498getLabelPrimary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU();
                c6994qI.Y(false);
            }
            if (iArr[style.ordinal()] == 1) {
                c6994qI.P(1085175316);
                jM458getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m521getSystemRed0d7_KjU();
                c6994qI.Y(false);
            } else {
                c6994qI.P(1085177108);
                jM458getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).m458getTintColor0d7_KjU();
                c6994qI.Y(false);
            }
            final H0.h hVarC = H0.i.c(-504054593, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt$BarButtonItemContent$makeText$1
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(iVar, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i12) {
                    int i13;
                    p507z1.X body;
                    kotlin.jvm.internal.l.g(modifier, "modifier");
                    if ((i12 & 6) == 0) {
                        i13 = i12 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                    } else {
                        i13 = i12;
                    }
                    if ((i13 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    if (z10) {
                        interfaceC6988n2.P(-1084631622);
                        body = AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getBodyEmph();
                        interfaceC6988n2.J();
                    } else {
                        interfaceC6988n2.P(-1084553378);
                        body = AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getBody();
                        interfaceC6988n2.J();
                    }
                    S5.b(str2, modifier, jM458getTintColor0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, body, interfaceC6988n2, (i13 << 3) & 112, 0, 131064);
                }
            }, c6994qI);
            final long j10 = jM498getLabelPrimary0d7_KjU;
            final String str4 = str3;
            c6994q = c6994qI;
            ModalTopBarKt.m427ModalTopBarButtonSurfaceBazWgJc(C5651c1.a(iVarD, TAG), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getMaterialFallbackColorScheme().m534getThin0d7_KjU(), 0, H0.i.c(-1133249141, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt.BarButtonItemContent.1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i12) {
                    InterfaceC6988n interfaceC6988n3;
                    if ((i12 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    O0.i.a aVar2 = O0.i.a.f14365a;
                    O0.i iVarF = C2062f1.f(aVar2, ModalTopButtonStyle.INSTANCE.m430getPlatterSizeD9Ej5fM());
                    O0.e.b bVar = O0.c.a.f14349k;
                    BarImage barImage2 = barImage;
                    String str5 = str2;
                    long j11 = jM458getTintColor0d7_KjU;
                    String str6 = str4;
                    p308oi.q<O0.i, InterfaceC6988n, Integer, Unit> qVar = hVarC;
                    long j12 = j10;
                    C2047a1 c2047a1A = Y0.a(C2057e.f18731a, bVar, interfaceC6988n2, 48);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC = O0.h.c(iVarF, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        Nj.K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar3);
                    } else {
                        interfaceC6988n2.r();
                    }
                    H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                    H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                    boolean z12 = barImage2 != null;
                    boolean z13 = str5.length() > 0;
                    if (!z12 && !z13) {
                        interfaceC6988n2.P(-1367157113);
                        interfaceC6988n2.J();
                        interfaceC6988n3 = interfaceC6988n2;
                    } else if (z12 && z13) {
                        interfaceC6988n2.P(567908851);
                        barImage2.mo385RenderIv8Zu3U(j11, str6, interfaceC6988n2, 0);
                        interfaceC6988n3 = interfaceC6988n2;
                        qVar.invoke(O0.j(aVar2, UIKitBarButtonItemKt.IconTitleSpacing, 0.0f, UIKitBarButtonItemKt.TitleSpacing, 0.0f, 10), interfaceC6988n3, 54);
                        interfaceC6988n3.J();
                    } else {
                        interfaceC6988n3 = interfaceC6988n2;
                        boolean z14 = z13;
                        if (z12) {
                            interfaceC6988n3.P(-1367147387);
                            barImage2.mo385RenderIv8Zu3U(j12, str6, interfaceC6988n3, 0);
                            interfaceC6988n3 = interfaceC6988n3;
                            interfaceC6988n3.J();
                        } else if (z14) {
                            interfaceC6988n3.P(568164446);
                            qVar.invoke(O0.h(aVar2, UIKitBarButtonItemKt.TitleSpacing, 0.0f, 2), interfaceC6988n3, 54);
                            interfaceC6988n3.J();
                        } else {
                            interfaceC6988n3.P(568267707);
                            interfaceC6988n3.J();
                        }
                    }
                    interfaceC6988n3.u();
                }
            }, c6994qI), c6994q, 3456, 0);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.a aVar2 = aVar;
                    int i12 = i10;
                    return UIKitBarButtonItemKt.BarButtonItemContent$lambda$1(barImage, str, z10, z11, style, str2, aVar2, i12, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemContent$lambda$1(BarImage barImage, String str, boolean z10, boolean z11, WebButtonModel.Style style, String str2, p308oi.a aVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        BarButtonItemContent(barImage, str, z10, z11, style, str2, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void BarButtonItemDestructivePreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(837389923);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.getLambda$800574751$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.o
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitBarButtonItemKt.BarButtonItemDestructivePreview$lambda$3(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemDestructivePreview$lambda$3(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        BarButtonItemDestructivePreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void BarButtonItemDisabledPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-802700715);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.getLambda$1832148249$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.l
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitBarButtonItemKt.BarButtonItemDisabledPreview$lambda$6(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemDisabledPreview$lambda$6(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        BarButtonItemDisabledPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void BarButtonItemSFSymbolPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1578938566);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.m389getLambda$81179766$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitBarButtonItemKt.BarButtonItemSFSymbolPreview$lambda$4(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemSFSymbolPreview$lambda$4(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        BarButtonItemSFSymbolPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void BarButtonItemSFSymbolWithTextPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-2132947533);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.getLambda$18179191$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4291k(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemSFSymbolWithTextPreview$lambda$5(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        BarButtonItemSFSymbolWithTextPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void BarButtonItemTitlePreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(2049499469);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitBarButtonItemKt.INSTANCE.m388getLambda$2075402999$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.p
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitBarButtonItemKt.BarButtonItemTitlePreview$lambda$2(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarButtonItemTitlePreview$lambda$2(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        BarButtonItemTitlePreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final /* synthetic */ void access$BarButtonItemContent(BarImage barImage, String str, boolean z10, boolean z11, WebButtonModel.Style style, String str2, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        BarButtonItemContent(barImage, str, z10, z11, style, str2, aVar, interfaceC6988n, i10);
    }

    public static final String getIconImageResource(p447w1.L l) {
        kotlin.jvm.internal.l.g(l, "<this>");
        p447w1.K<String> k10 = IconImageResourceKey;
        p445vi.l<Object> lVar = $$delegatedProperties[1];
        k10.getClass();
        p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final p447w1.K<String> getIconImageResourceKey() {
        return IconImageResourceKey;
    }

    public static final int getIconResource(p447w1.L l) {
        kotlin.jvm.internal.l.g(l, "<this>");
        p447w1.K<Integer> k10 = IconResourceKey;
        p445vi.l<Object> lVar = $$delegatedProperties[0];
        k10.getClass();
        p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final p447w1.K<Integer> getIconResourceKey() {
        return IconResourceKey;
    }

    public static final void setIconImageResource(p447w1.L l, String str) {
        kotlin.jvm.internal.l.g(l, "<this>");
        kotlin.jvm.internal.l.g(str, "<set-?>");
        p447w1.K<String> k10 = IconImageResourceKey;
        p445vi.l<Object> lVar = $$delegatedProperties[1];
        k10.getClass();
        l.d(k10, str);
    }

    public static final void setIconResource(p447w1.L l, int i10) {
        kotlin.jvm.internal.l.g(l, "<this>");
        p447w1.K<Integer> k10 = IconResourceKey;
        p445vi.l<Object> lVar = $$delegatedProperties[0];
        Integer numValueOf = Integer.valueOf(i10);
        k10.getClass();
        l.d(k10, numValueOf);
    }
}
