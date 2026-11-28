package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import H.C1154b0;
import H.C1155c;
import H.C1182p0;
import H.InterfaceC1183q;
import H.N0;
import H.P0;
import I.B0;
import I.C1239g;
import I.C1251m;
import I.H0;
import J3.C1366x;
import K.C1565w;
import K.i1;
import Qj.z0;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.D0;
import S.O0;
import V0.AbstractC2555v;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3957o;
import com.apple.android.music.player2.A0;
import com.apple.android.music.ui.modal.C4087a0;
import com.apple.mediaservices.amskit.bag.BagStub;
import com.apple.mediaservices.amskit.webcontainers.INavigationBar;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p252m1.C5467r0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5651c1;
import p312p1.C5675o0;
import p446w0.C1;
import p446w0.C6455m5;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001ag\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u001a\u001a\u00020\u000e2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010 \u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0002H\u0003¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\"\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(\"\u0014\u0010*\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006-²\u0006\f\u0010,\u001a\u00020+8\nX\u008a\u0084\u0002"}, d2 = {"", "title", "", "prefersLargeTitles", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "leftItems", "rightItems", "Lz0/W;", "scrollPx", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "animationSpec", "Lkotlin/Function1;", "", "", "onHeightChange", "LV0/y;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "NavigationBarContent-ikp_DcA", "(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lz0/W;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Loi/l;JLz0/n;I)V", "NavigationBarContent", "buttons", "LO0/i;", "modifier", "LO0/c;", "contentAlignment", "NavButton", "(Ljava/util/List;LO0/i;LO0/c;Lz0/n;II)V", "isVisible", "SmallTitle", "(Ljava/lang/String;ZLO0/i;Lz0/n;II)V", "showLargeTitle", "LargeTitle", "(Ljava/lang/String;Lz0/W;ZLz0/n;I)V", "TestLargeTitleFunctionality", "(Lz0/n;I)V", "TAG", "Ljava/lang/String;", "LO1/f;", "NavBarHeight", "F", "NavBarHorizontalPadding", "LargeTitleHorizontalPadding", "", "transparency", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitNavigationBarKt {
    private static final String TAG = "UIKitNavigationBar";
    private static final float NavBarHeight = 44;
    private static final float NavBarHorizontalPadding = 8;
    private static final float LargeTitleHorizontalPadding = 16;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LargeTitle(final String str, final p506z0.W w, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(251233605);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(w) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            D1 d1B = C1239g.b(z10 ? 1.0f : 0.0f, C1251m.e(0.0f, 400.0f, null, 5), null, c6994qI, 48, 28);
            float fR1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).r1(w.a());
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarC = V0.L.c(O0.h(D0.c(C2062f1.e(aVar, 1.0f), 0.0f, -fR1, 1), LargeTitleHorizontalPadding, 0.0f, 2), 0.0f, 0.0f, LargeTitle$lambda$20(d1B), 0.0f, null, false, 524283);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14345g, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            S5.b(str, O0.j(C5651c1.a(aVar, "UIKitNavigationBar.LargeTitle"), 0.0f, 0.0f, 0.0f, 8, 7), aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c6994qI, 6).getTitle1(), c6994qI, (i11 & 14) | 48, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.B
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    boolean z11 = z10;
                    int i12 = i10;
                    return UIKitNavigationBarKt.LargeTitle$lambda$23(str, w, z11, i12, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    private static final float LargeTitle$lambda$20(D1<Float> d10) {
        return d10.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeTitle$lambda$23(String str, p506z0.W w, boolean z10, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        LargeTitle(str, w, z10, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    private static final void NavButton(final List<? extends UIKitBarButtonItem> list, final O0.i iVar, O0.c cVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        final O0.c cVar2;
        O0.c cVar3;
        Object objA;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(1750924345);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(list) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            if ((i10 & 48) == 0) {
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                cVar2 = cVar;
                i12 |= c6994qI.O(cVar2) ? 256 : 128;
            }
            if ((i12 & BR.forceLyricsButtonEnabled) == 146 || !c6994qI.j()) {
                if (i13 != 0) {
                    cVar3 = O0.c.a.f14342d;
                } else {
                    cVar3 = cVar2;
                }
                c6994qI.P(1849434622);
                objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new H0(6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                C1155c.b(list, iVar2, (p308oi.l) objA, cVar3, null, null, ComposableSingletons$UIKitNavigationBarKt.INSTANCE.m391getLambda$1059190494$AMSUIKit_release(), c6994qI, (i12 & 14) | 1573248 | (i12 & 112) | ((i12 << 3) & 7168), 48);
                cVar2 = cVar3;
            } else {
                c6994qI.I();
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.C
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i14 = i10;
                        int i15 = i11;
                        return UIKitNavigationBarKt.NavButton$lambda$14(list, iVar, cVar2, i14, i15, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        cVar2 = cVar;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
            if (i13 != 0) {
                cVar3 = O0.c.a.f14342d;
            } else {
                cVar3 = cVar2;
            }
            c6994qI.P(1849434622);
            objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new H0(6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C1155c.b(list, iVar2, (p308oi.l) objA, cVar3, null, null, ComposableSingletons$UIKitNavigationBarKt.INSTANCE.m391getLambda$1059190494$AMSUIKit_release(), c6994qI, (i12 & 14) | 1573248 | (i12 & 112) | ((i12 << 3) & 7168), 48);
            cVar2 = cVar3;
        } else {
            if (i13 != 0) {
                cVar3 = O0.c.a.f14342d;
            } else {
                cVar3 = cVar2;
            }
            c6994qI.P(1849434622);
            objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new H0(6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C1155c.b(list, iVar2, (p308oi.l) objA, cVar3, null, null, ComposableSingletons$UIKitNavigationBarKt.INSTANCE.m391getLambda$1059190494$AMSUIKit_release(), c6994qI, (i12 & 14) | 1573248 | (i12 & 112) | ((i12 << 3) & 7168), 48);
            cVar2 = cVar3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.C
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i14 = i10;
                    int i15 = i11;
                    return UIKitNavigationBarKt.NavButton$lambda$14(list, iVar, cVar2, i14, i15, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1154b0 NavButton$lambda$13$lambda$12(InterfaceC1183q AnimatedContent) {
        kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
        N0 n0E = C1182p0.e(null, 3);
        P0 p0F = C1182p0.f(null, 3);
        int i10 = C1155c.f5745b;
        return AnimatedContent.f(new C1154b0(n0E, p0F), C1155c.c(null, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavButton$lambda$14(List list, O0.i iVar, O0.c cVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        NavButton(list, iVar, cVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x0248  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b7  */
    /* JADX INFO: renamed from: NavigationBarContent-ikp_DcA, reason: not valid java name */
    public static final void m412NavigationBarContentikp_DcA(final String str, final boolean z10, final List<? extends UIKitBarButtonItem> list, final List<? extends UIKitBarButtonItem> list2, p506z0.W w, final AnimationSpec animationSpec, final p308oi.l<? super Integer, Unit> lVar, final long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        Object obj;
        boolean z11;
        Object objA;
        boolean z12;
        Object objA2;
        final p506z0.W w10 = w;
        C6994q c6994qI = interfaceC6988n.i(-1319651447);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(list) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(list2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(w10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= (i10 & 262144) == 0 ? c6994qI.O(animationSpec) : c6994qI.C(animationSpec) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(lVar) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.f(j10) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if ((i12 & 4793491) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            float fR1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).r1(w10.a());
            float f10 = NavBarHeight;
            boolean z13 = O1.f.a(fR1, f10) > 0;
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarA = C5651c1.a(aVar, TAG);
            O0.e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            final boolean z14 = z13;
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.i iVarA2 = C1565w.a(C2062f1.e(aVar, 1.0f), AbstractC2555v.a.g(p042bi.o.t(new C2558y(j10), new C2558y(C2558y.f23310h)), 0.0f, 0.0f, 14), null, 6);
            c6994qI.P(5004770);
            boolean z15 = (i12 & 3670016) == 1048576;
            Object objA3 = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z15 || objA3 == c0912a) {
                objA3 = new S.Q(lVar, 4);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarA3 = C5467r0.a(iVarA2, (p308oi.l) objA3);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarA3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            O0.i iVarH = O0.h(C2062f1.f(C2062f1.e(aVar, 1.0f), f10), NavBarHorizontalPadding, 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T3, eVar2, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            O0.e eVar3 = O0.c.a.f14342d;
            NavButton(list, C5651c1.a(c2086q.a(aVar, eVar3), "UIKitNavigationBar.LeftItems"), eVar3, c6994qI, ((i12 >> 6) & 14) | BR.showDescription, 0);
            O0.i iVarE = C2062f1.e(c2086q.a(aVar, O0.c.a.f14343e), 1.0f);
            c6994qI.P(5004770);
            int i13 = i12 & 458752;
            if (i13 != 131072) {
                obj = animationSpec;
                if ((i12 & 262144) == 0 || !c6994qI.C(obj)) {
                    z11 = false;
                }
                objA = c6994qI.A();
                if (z11 || objA == c0912a) {
                    objA = new C3957o(obj, 2);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                AnimatedPageContentKt.AnimatedPageContent(str, iVarE, (p308oi.p) objA, null, H0.i.c(1395945812, true, new p308oi.q<String, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$NavigationBarContent$1$2$1$2
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(str2, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(String state, InterfaceC6988n interfaceC6988n2, int i14) {
                        kotlin.jvm.internal.l.g(state, "state");
                        if ((i14 & 6) == 0) {
                            i14 |= interfaceC6988n2.O(state) ? 4 : 2;
                        }
                        if ((i14 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                        } else {
                            UIKitNavigationBarKt.SmallTitle(state, !z10 || z14, null, interfaceC6988n2, i14 & 14, 4);
                        }
                    }
                }, c6994qI), c6994qI, (i12 & 14) | 24576, 8);
                O0.e eVar4 = O0.c.a.f14344f;
                NavButton(list2, C5651c1.a(c2086q.a(aVar, eVar4), "UIKitNavigationBar.RightItems"), eVar4, c6994qI, ((i12 >> 9) & 14) | BR.showDescription, 0);
                c6994qI.Y(true);
                Pair pair = new Pair(str, Boolean.valueOf(z10));
                c6994qI.P(5004770);
                if (i13 != 131072 || ((i12 & 262144) != 0 && c6994qI.C(obj))) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA2 = c6994qI.A();
                if (z12 || objA2 == c0912a) {
                    objA2 = new C4087a0(obj, 1);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                w10 = w;
                AnimatedPageContentKt.AnimatedPageContent(pair, null, (p308oi.p) objA2, null, H0.i.c(1629588631, true, new p308oi.q<Pair<? extends String, ? extends Boolean>, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$NavigationBarContent$1$2$3
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Boolean> pair2, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke((Pair<String, Boolean>) pair2, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(Pair<String, Boolean> destruct$, InterfaceC6988n interfaceC6988n2, int i14) {
                        kotlin.jvm.internal.l.g(destruct$, "$destruct$");
                        if ((i14 & 6) == 0) {
                            i14 |= interfaceC6988n2.O(destruct$) ? 4 : 2;
                        }
                        if ((i14 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        String strComponent1 = destruct$.component1();
                        if (destruct$.component2().booleanValue()) {
                            UIKitNavigationBarKt.LargeTitle(strComponent1, w10, !z14, interfaceC6988n2, 0);
                        }
                    }
                }, c6994qI), c6994qI, 24576, 10);
                c6994qI.Y(true);
                c6994qI.Y(true);
            } else {
                obj = animationSpec;
            }
            z11 = true;
            objA = c6994qI.A();
            if (z11) {
                objA = new C3957o(obj, 2);
                c6994qI.t(objA);
            } else {
                objA = new C3957o(obj, 2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            AnimatedPageContentKt.AnimatedPageContent(str, iVarE, (p308oi.p) objA, null, H0.i.c(1395945812, true, new p308oi.q<String, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$NavigationBarContent$1$2$1$2
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(String str2, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(str2, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(String state, InterfaceC6988n interfaceC6988n2, int i14) {
                    kotlin.jvm.internal.l.g(state, "state");
                    if ((i14 & 6) == 0) {
                        i14 |= interfaceC6988n2.O(state) ? 4 : 2;
                    }
                    if ((i14 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        UIKitNavigationBarKt.SmallTitle(state, !z10 || z14, null, interfaceC6988n2, i14 & 14, 4);
                    }
                }
            }, c6994qI), c6994qI, (i12 & 14) | 24576, 8);
            O0.e eVar5 = O0.c.a.f14344f;
            NavButton(list2, C5651c1.a(c2086q.a(aVar, eVar5), "UIKitNavigationBar.RightItems"), eVar5, c6994qI, ((i12 >> 9) & 14) | BR.showDescription, 0);
            c6994qI.Y(true);
            Pair pair2 = new Pair(str, Boolean.valueOf(z10));
            c6994qI.P(5004770);
            if (i13 != 131072) {
                z12 = true;
            } else {
                z12 = true;
            }
            objA2 = c6994qI.A();
            if (z12) {
                objA2 = new C4087a0(obj, 1);
                c6994qI.t(objA2);
            } else {
                objA2 = new C4087a0(obj, 1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            w10 = w;
            AnimatedPageContentKt.AnimatedPageContent(pair2, null, (p308oi.p) objA2, null, H0.i.c(1629588631, true, new p308oi.q<Pair<? extends String, ? extends Boolean>, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$NavigationBarContent$1$2$3
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Boolean> pair3, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke((Pair<String, Boolean>) pair3, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(Pair<String, Boolean> destruct$, InterfaceC6988n interfaceC6988n2, int i14) {
                    kotlin.jvm.internal.l.g(destruct$, "$destruct$");
                    if ((i14 & 6) == 0) {
                        i14 |= interfaceC6988n2.O(destruct$) ? 4 : 2;
                    }
                    if ((i14 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    String strComponent1 = destruct$.component1();
                    if (destruct$.component2().booleanValue()) {
                        UIKitNavigationBarKt.LargeTitle(strComponent1, w10, !z14, interfaceC6988n2, 0);
                    }
                }
            }, c6994qI), c6994qI, 24576, 10);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final p506z0.W w11 = w10;
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.A
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    int iIntValue = ((Integer) obj3).intValue();
                    long j11 = j10;
                    int i14 = i10;
                    return UIKitNavigationBarKt.NavigationBarContent_ikp_DcA$lambda$11(str, z10, list, list2, w11, animationSpec, lVar, j11, i14, (InterfaceC6988n) obj2, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBarContent_ikp_DcA$lambda$10$lambda$3$lambda$2(p308oi.l lVar, O1.l lVar2) {
        lVar.invoke(Integer.valueOf((int) (lVar2.f14406a & 4294967295L)));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnimationSpec NavigationBarContent_ikp_DcA$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4(AnimationSpec animationSpec, String str, String str2) {
        kotlin.jvm.internal.l.g(str, "<unused var>");
        kotlin.jvm.internal.l.g(str2, "<unused var>");
        return animationSpec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnimationSpec NavigationBarContent_ikp_DcA$lambda$10$lambda$9$lambda$8$lambda$7(AnimationSpec animationSpec, Pair pair, Pair pair2) {
        kotlin.jvm.internal.l.g(pair, "<unused var>");
        kotlin.jvm.internal.l.g(pair2, "<unused var>");
        return animationSpec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBarContent_ikp_DcA$lambda$11(String str, boolean z10, List list, List list2, p506z0.W w, AnimationSpec animationSpec, p308oi.l lVar, long j10, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        m412NavigationBarContentikp_DcA(str, z10, list, list2, w, animationSpec, lVar, j10, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmallTitle(final String str, boolean z10, O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final boolean z11;
        final O0.i iVar2;
        C6994q c6994qI = interfaceC6988n.i(-1710044601);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.c(z10) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            z11 = z10;
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.i iVar3 = iVar;
            N0 n0E = C1182p0.e(null, 3);
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Cc.a(11);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            N0 n0B = n0E.b(C1182p0.k((p308oi.l) objA, 1));
            P0 p0F = C1182p0.f(null, 3);
            c6994qI.P(1849434622);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new A0(5);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            int i14 = i12 >> 3;
            H.S.d(z10, iVar3, n0B, p0F.b(C1182p0.l((p308oi.l) objA2, 1)), null, H0.i.c(1720708895, true, new p308oi.q<H.U, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.SmallTitle.3
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(u9, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(H.U AnimatedVisibility, InterfaceC6988n interfaceC6988n2, int i15) {
                    kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
                    O0.e eVar = O0.c.a.f14343e;
                    String str2 = str;
                    O0.i.a aVar = O0.i.a.f14365a;
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        Nj.K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar2);
                    } else {
                        interfaceC6988n2.r();
                    }
                    H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                    H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                    O0.i iVarA = C5651c1.a(aVar, "UIKitNavigationBar.Title");
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    S5.b(str2, iVarA, aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 48, 0, 131064);
                    interfaceC6988n2.u();
                }
            }, c6994qI), c6994qI, (i14 & 14) | 200064 | (i14 & 112), 16);
            z11 = z10;
            iVar2 = iVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.D
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i15 = i10;
                    int i16 = i11;
                    return UIKitNavigationBarKt.SmallTitle$lambda$19(str, z11, iVar2, i15, i16, (InterfaceC6988n) obj, iIntValue);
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
    public static final Unit SmallTitle$lambda$19(String str, boolean z10, O0.i iVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        SmallTitle(str, z10, iVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final void TestLargeTitleFunctionality(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(539605914);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA = B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g10 = (Nj.G) objA;
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            c6994qI.P(1849434622);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new UIKitViewFactory(context, g10, z0.a(null), z0.a(new WeakReference(context)), new BagStub());
                c6994qI.t(objA2);
            }
            UIKitViewFactory uIKitViewFactory = (UIKitViewFactory) objA2;
            Object objD = J3.C.d(1849434622, c6994qI, false);
            Object obj = objD;
            if (objD == c0912a) {
                final INavigationView iNavigationViewMakeNavigationView = uIKitViewFactory.makeNavigationView(IViewEvents.INSTANCE);
                if (!(iNavigationViewMakeNavigationView instanceof UIKitNavigationView)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                INavigationBar iNavigationBarMakeNavigationBar = uIKitViewFactory.makeNavigationBar();
                UIKitNavigationView uIKitNavigationView = (UIKitNavigationView) iNavigationViewMakeNavigationView;
                uIKitNavigationView.getParent$AMSUIKit_release().setValue(iNavigationViewMakeNavigationView);
                iNavigationBarMakeNavigationBar.setPrefersLargeTitles(true);
                iNavigationBarMakeNavigationBar.setTitle("Account");
                iNavigationBarMakeNavigationBar.updateRightBarButtonItems(Bd.c.l(new UIKitBarButtonItem(Integer.valueOf(SFSymbolDrawables.INSTANCE.getXmark()))));
                uIKitNavigationView.addSubview(new UIKitView(iNavigationViewMakeNavigationView) { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt$TestLargeTitleFunctionality$root$1$1$testView$1
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(null, null, null, 7, null);
                        InterfaceC7000t0<UIKitView> parent$AMSUIKit_release = getParent$AMSUIKit_release();
                        kotlin.jvm.internal.l.e(iNavigationViewMakeNavigationView, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView");
                        parent$AMSUIKit_release.setValue((UIKitView) iNavigationViewMakeNavigationView);
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
                    public void Render(InterfaceC6988n interfaceC6988n2, int i11) {
                        InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                        interfaceC6988n3.P(1724415819);
                        O0.i.a aVar = O0.i.a.f14365a;
                        O0.i iVarJ = O0.j(i1.c(aVar, i1.b(interfaceC6988n3), true, true), 0.0f, 100, 0.0f, 0.0f, 13);
                        int i12 = 0;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n3, 0);
                        int iHashCode = Long.hashCode(interfaceC6988n3.m());
                        J0 j0Q = interfaceC6988n3.q();
                        O0.i iVarC = O0.h.c(iVarJ, interfaceC6988n3);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n3.k() == null) {
                            Nj.K.g();
                            throw null;
                        }
                        interfaceC6988n3.G();
                        if (interfaceC6988n3.g()) {
                            interfaceC6988n3.H(aVar2);
                        } else {
                            interfaceC6988n3.r();
                        }
                        H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                        H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                        H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                        interfaceC6988n3.P(-1665553440);
                        while (i12 < 30) {
                            StringBuilder sb2 = new StringBuilder("Item ");
                            int i13 = i12 + 1;
                            sb2.append(i13);
                            S5.b(sb2.toString(), O0.g(C2062f1.e(aVar, 1.0f), 16, 12), AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC6988n3, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 48, 0, 262136);
                            interfaceC6988n3 = interfaceC6988n2;
                            C1.a(null, 0.0f, 0L, interfaceC6988n3, 0, 7);
                            aVar = aVar;
                            i12 = i13;
                        }
                        interfaceC6988n3.J();
                        RenderSubViews(interfaceC6988n3, i11 & 14);
                        interfaceC6988n3.u();
                        interfaceC6988n3.J();
                    }
                });
                uIKitNavigationView.addSubview(iNavigationBarMakeNavigationBar);
                c6994qI.t(iNavigationViewMakeNavigationView);
                obj = iNavigationViewMakeNavigationView;
            }
            final INavigationView iNavigationView = (INavigationView) obj;
            c6994qI.Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, H0.i.c(763148374, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.TestLargeTitleFunctionality.1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i11) {
                    if ((i11 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    long jM503getSystemBackgroundPrimary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m503getSystemBackgroundPrimary0d7_KjU();
                    final INavigationView iNavigationView2 = iNavigationView;
                    C6455m5.a(null, null, jM503getSystemBackgroundPrimary0d7_KjU, 0L, 0.0f, 0.0f, null, H0.i.c(-1806810981, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.TestLargeTitleFunctionality.1.1
                        @Override // p308oi.p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n3, Integer num) {
                            invoke(interfaceC6988n3, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC6988n interfaceC6988n3, int i12) {
                            if ((i12 & 3) == 2 && interfaceC6988n3.j()) {
                                interfaceC6988n3.I();
                                return;
                            }
                            IView iView = iNavigationView2;
                            kotlin.jvm.internal.l.e(iView, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView");
                            ((UIKitView) iView).Render(interfaceC6988n3, 0);
                        }
                    }, interfaceC6988n2), interfaceC6988n2, 12582912, BR.elapsedTimeFormatted);
                }
            }, c6994qI), c6994qI, 12582960, 125);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.z
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    int iIntValue = ((Integer) obj3).intValue();
                    return UIKitNavigationBarKt.TestLargeTitleFunctionality$lambda$28(i10, (InterfaceC6988n) obj2, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestLargeTitleFunctionality$lambda$28(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        TestLargeTitleFunctionality(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
