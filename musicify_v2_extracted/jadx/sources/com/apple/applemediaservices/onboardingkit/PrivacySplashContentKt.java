package com.apple.applemediaservices.onboardingkit;

import E1.M;
import Gj.w;
import J3.C1366x;
import O1.q;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.Y0;
import V0.C2558y;
import V0.e0;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import com.apple.applemediaservices.onboardingkit.util.LinkParserKt;
import com.google.android.exoplayer2.audio.WavUtil;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.C6519w0;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.L;
import p507z1.S;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LO0/i;", "modifier", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "", "PrivacySplashContent", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;II)V", "InnerContent", "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V", "PreviewSplash", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacySplashContentKt {
    private static final void InnerContent(final PrivacyBundle privacyBundle, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1536996801);
        if ((((i10 & 6) == 0 ? i10 | (c6994qI.C(privacyBundle) ? 4 : 2) : i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.e.b bVar = O0.c.a.f14349k;
            C2057e.c cVar = C2057e.f18735e;
            O0.i.a aVar = O0.i.a.f14365a;
            C2047a1 c2047a1A = Y0.a(cVar, bVar, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            OnBoardingKitTheme onBoardingKitTheme = OnBoardingKitTheme.INSTANCE;
            PrivacyIconKt.m172PrivacyIconeuL9pac(onBoardingKitTheme.getColorScheme(c6994qI, 6).getAccentColor(), C2062f1.f(aVar, 56), null, InterfaceC5453k.a.f64981c, c6994qI, 3120, 4);
            c6994qI.Y(true);
            M.c(O0.f(aVar, 20), c6994qI);
            String strS = q.s(c6994qI, privacyBundle.getSplash_title());
            O0.i iVarE = C2062f1.e(aVar, 1.0f);
            X headerStyle = onBoardingKitTheme.getTypography(c6994qI, 6).getHeaderStyle();
            int i11 = K1.e.f9862c;
            O0.i.a aVar3 = aVar;
            S5.b(strS, iVarE, onBoardingKitTheme.getColorScheme(c6994qI, 6).getTextColor(), 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, X.a(headerStyle, 0L, 0L, null, null, 0L, null, 0, 0L, null, null, i11, 14680063), c6994qI, 48, 0, 130040);
            S5.b(q.s(c6994qI, privacyBundle.getSplash_summary()), C2062f1.e(aVar3, 1.0f), onBoardingKitTheme.getColorScheme(c6994qI, 6).getTextColor(), 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, X.a(onBoardingKitTheme.getTypography(c6994qI, 6).getBodyStyle(), 0L, 0L, null, null, 0L, null, 0, 0L, null, null, i11, 14680063), c6994qI, 48, 0, 130040);
            C6994q c6994q = c6994qI;
            float f10 = 12;
            M.c(O0.f(aVar3, f10), c6994q);
            c6994q.P(414860812);
            X footnotePrimary = onBoardingKitTheme.getTypography(c6994q, 6).getFootnotePrimary();
            c6994q.P(414861360);
            if (footnotePrimary.b() == 16) {
                footnotePrimary = X.a(footnotePrimary, ((C2558y) c6994q.y(C6519w0.f79895a)).f23313a, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            }
            X x10 = footnotePrimary;
            c6994q.Y(false);
            c6994q.Y(false);
            C2103z c2103zA = C2099x.a(C2057e.g(18), O0.c.a.f14350m, c6994q, 6);
            int iHashCode2 = Long.hashCode(c6994q.f86140T);
            J0 j0T2 = c6994q.T();
            O0.i iVarC2 = O0.h.c(aVar3, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar2);
            } else {
                c6994q.r();
            }
            H1.c(c2103zA, cVar2, c6994q);
            H1.c(j0T2, eVar, c6994q);
            C1366x.f(iHashCode2, c6994q, bVar2, c6994q, c0784a);
            H1.c(iVarC2, dVar, c6994q);
            c6994q.P(1881129453);
            String[] stringArray = ((Resources) c6994q.y(AndroidCompositionLocals_androidKt.f29973c)).getStringArray(privacyBundle.getBullet());
            int i12 = 0;
            for (int length = stringArray.length; i12 < length; length = length) {
                String str = stringArray[i12];
                C2047a1 c2047a1A2 = Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994q, 0);
                int iHashCode3 = Long.hashCode(c6994q.f86140T);
                J0 j0T3 = c6994q.T();
                O0.i iVarC3 = O0.h.c(aVar3, c6994q);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar4 = InterfaceC5563g.a.f66767b;
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar4);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A2, InterfaceC5563g.a.f66771f, c6994q);
                H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994q);
                H1.a(c6994q, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                H1.b(c6994q, InterfaceC5563g.a.f66773h);
                H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994q);
                O0.i.a aVar5 = aVar3;
                C6994q c6994q2 = c6994q;
                aVar3 = aVar5;
                S5.b("•", O0.j(aVar5, 4, 0.0f, 8, 0.0f, 10), OnBoardingKitColorSchemeKt.getSystemGray(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x10, c6994q2, BR.textColorOverride, 0, 131064);
                S5.b(str, null, OnBoardingKitTheme.INSTANCE.getColorScheme(c6994q2, 6).getTextColor(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x10, c6994q2, 0, 0, 131066);
                c6994q = c6994q2;
                c6994q.Y(true);
                i12++;
                stringArray = stringArray;
            }
            c6994q.Y(false);
            c6994q.Y(true);
            M.c(O0.h(aVar3, 0.0f, f10, 1), c6994q);
            c6994q.P(414899820);
            X bodyStyle = OnBoardingKitTheme.INSTANCE.getTypography(c6994q, 6).getBodyStyle();
            c6994q.P(414900368);
            if (bodyStyle.b() == 16) {
                bodyStyle = X.a(bodyStyle, ((C2558y) c6994q.y(C6519w0.f79895a)).f23313a, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            }
            X x11 = bodyStyle;
            c6994q.Y(false);
            c6994q.Y(false);
            c6994q.P(414911511);
            C7015c.b bVar3 = new C7015c.b();
            for (String str2 : ((Resources) c6994q.y(AndroidCompositionLocals_androidKt.f29973c)).getStringArray(privacyBundle.getFooter_text())) {
                bVar3.c(str2);
            }
            C7015c c7015cI = bVar3.i();
            c6994q.P(414917209);
            for (Gj.j jVar : LinkParserKt.findLinkLocationsInText(c7015cI.f86347b)) {
                bVar3.a(new L(OnBoardingKitTheme.INSTANCE.getColorScheme(c6994q, 6).getAccentColor(), 0L, (D1.p) null, (D1.n) null, (D1.o) null, (D1.f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE), jVar.a().f76976a, jVar.a().f76977b + 1);
                bVar3.f86352c.add(new C7015c.b.a(new AbstractC7027o.b((w.E(jVar.getValue(), "https://", false) || w.E(jVar.getValue(), "http://", false)) ? jVar.getValue() : "https://".concat(jVar.getValue()), (S) null, 6), jVar.a().f76976a, jVar.a().f76977b + 1, 8));
            }
            c6994q.Y(false);
            C7015c c7015cI2 = bVar3.i();
            c6994q.Y(false);
            OnBoardingKitTheme onBoardingKitTheme2 = OnBoardingKitTheme.INSTANCE;
            C6994q c6994q3 = c6994q;
            S5.c(c7015cI2, null, onBoardingKitTheme2.getColorScheme(c6994q, 6).getTextColor(), 0L, 0L, null, 0L, 0, false, 0, 0, null, null, x11, c6994q3, 0, 0, 262138);
            c6994qI = c6994q3;
            M.c(C2062f1.f(aVar3, onBoardingKitTheme2.getConstants(c6994qI, 6).m183getInlineBottomPaddingD9Ej5fM()), c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PrivacySplashContentKt.InnerContent$lambda$8(privacyBundle, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InnerContent$lambda$8(PrivacyBundle privacyBundle, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        InnerContent(privacyBundle, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void PreviewSplash(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(2092088555);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            OnBoardingKitThemeKt.PreviewOnboardingKitTheme(null, null, ComposableSingletons$PrivacySplashContentKt.INSTANCE.m171getLambda$486180428$onboardingkit_ui_tvRelease(), c6994qI, BR.showDescription, 3);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.k
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PrivacySplashContentKt.PreviewSplash$lambda$9(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewSplash$lambda$9(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        PreviewSplash(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void PrivacySplashContent(final O0.i iVar, final PrivacyBundle privacyBundle, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        kotlin.jvm.internal.l.g(privacyBundle, "privacyBundle");
        C6994q c6994qI = interfaceC6988n.i(602349165);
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
            i12 |= c6994qI.C(privacyBundle) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            InnerContent(privacyBundle, c6994qI, (i12 >> 3) & 14);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.l
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    int i14 = i10;
                    int i15 = i11;
                    return PrivacySplashContentKt.PrivacySplashContent$lambda$1(iVar, privacyBundle2, i14, i15, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacySplashContent$lambda$1(O0.i iVar, PrivacyBundle privacyBundle, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PrivacySplashContent(iVar, privacyBundle, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }
}
