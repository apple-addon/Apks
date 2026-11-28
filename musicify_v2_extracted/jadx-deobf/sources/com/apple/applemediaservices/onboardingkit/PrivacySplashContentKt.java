package com.apple.applemediaservices.onboardingkit;

import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import com.apple.applemediaservices.onboardingkit.util.LinkParserKt;
import com.google.android.exoplayer2.audio.WavUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p089E1.C0953M;
import p131G1.C1483c;
import p149Gj.C1732w;
import p149Gj.InterfaceC1719j;
import p195J3.C2533x;
import p214K1.C3069a;
import p214K1.C3073e;
import p214K1.C3076h;
import p214K1.C3077i;
import p214K1.C3080l;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.C6989e0;
import p438V0.C7017y;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p920w0.C24215w0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.AbstractC25684o;
import p985z1.C25654L;
import p985z1.C25660S;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"LO0/i;", "modifier", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "", "PrivacySplashContent", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;II)V", "InnerContent", "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V", "PreviewSplash", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PrivacySplashContentKt {
    private static final void InnerContent(final PrivacyBundle privacyBundle, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1536996801);
        if ((((i10 & 6) == 0 ? i10 | (c25613qMo31819i.mo31797C(privacyBundle) ? 4 : 2) : i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C4276e.b bVar = InterfaceC4274c.a.f14530k;
            C5584e.c cVar = C5584e.f18976e;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(cVar, bVar, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar2);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            OnBoardingKitTheme onBoardingKitTheme = OnBoardingKitTheme.INSTANCE;
            PrivacyIconKt.m32477PrivacyIconeuL9pac(onBoardingKitTheme.getColorScheme(c25613qMo31819i, 6).getAccentColor(), C5589f1.m8195f(aVar, 56), null, InterfaceC20527k.a.f66632c, c25613qMo31819i, 3120, 4);
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(C5550O0.m8148f(aVar, 20), c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, privacyBundle.getSplash_title());
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            C25665X headerStyle = onBoardingKitTheme.getTypography(c25613qMo31819i, 6).getHeaderStyle();
            int i11 = C3073e.f9974c;
            InterfaceC4280i.a aVar3 = aVar;
            C23995S5.m30325b(strM6520s, interfaceC4280iM8194e, onBoardingKitTheme.getColorScheme(c25613qMo31819i, 6).getTextColor(), 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, C25665X.m31994a(headerStyle, 0L, 0L, null, null, 0L, null, 0, 0L, null, null, i11, 14680063), c25613qMo31819i, 48, 0, 130040);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, privacyBundle.getSplash_summary()), C5589f1.m8194e(aVar3, 1.0f), onBoardingKitTheme.getColorScheme(c25613qMo31819i, 6).getTextColor(), 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, C25665X.m31994a(onBoardingKitTheme.getTypography(c25613qMo31819i, 6).getBodyStyle(), 0L, 0L, null, null, 0L, null, 0, 0L, null, null, i11, 14680063), c25613qMo31819i, 48, 0, 130040);
            C25613q c25613q = c25613qMo31819i;
            float f10 = 12;
            C0953M.m1662c(C5550O0.m8148f(aVar3, f10), c25613q);
            c25613q.mo31810P(414860812);
            C25665X footnotePrimary = onBoardingKitTheme.getTypography(c25613q, 6).getFootnotePrimary();
            c25613q.mo31810P(414861360);
            if (footnotePrimary.m31996b() == 16) {
                footnotePrimary = C25665X.m31994a(footnotePrimary, ((C7017y) c25613q.mo31835y(C24215w0.f81714a)).f23614a, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            }
            C25665X c25665x = footnotePrimary;
            c25613q.m31917Y(false);
            c25613q.m31917Y(false);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.m8186g(18), InterfaceC4274c.a.f14532m, c25613q, 6);
            int iHashCode2 = Long.hashCode(c25613q.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar3, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar2);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar2, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q);
            C2533x.m4044f(iHashCode2, c25613q, bVar2, c25613q, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q);
            c25613q.mo31810P(1881129453);
            String[] stringArray = ((Resources) c25613q.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getStringArray(privacyBundle.getBullet());
            int i12 = 0;
            for (int length = stringArray.length; i12 < length; length = length) {
                String str = stringArray[i12];
                C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613q, 0);
                int iHashCode3 = Long.hashCode(c25613q.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(aVar3, c25613q);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar4);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a2, InterfaceC21000g.a.f68445f, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613q);
                C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613q);
                InterfaceC4280i.a aVar5 = aVar3;
                C25613q c25613q2 = c25613q;
                aVar3 = aVar5;
                C23995S5.m30325b("•", C5550O0.m8152j(aVar5, 4, 0.0f, 8, 0.0f, 10), OnBoardingKitColorSchemeKt.getSystemGray(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x, c25613q2, C13449BR.textColorOverride, 0, 131064);
                C23995S5.m30325b(str, null, OnBoardingKitTheme.INSTANCE.getColorScheme(c25613q2, 6).getTextColor(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x, c25613q2, 0, 0, 131066);
                c25613q = c25613q2;
                c25613q.m31917Y(true);
                i12++;
                stringArray = stringArray;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
            C0953M.m1662c(C5550O0.m8150h(aVar3, 0.0f, f10, 1), c25613q);
            c25613q.mo31810P(414899820);
            C25665X bodyStyle = OnBoardingKitTheme.INSTANCE.getTypography(c25613q, 6).getBodyStyle();
            c25613q.mo31810P(414900368);
            if (bodyStyle.m31996b() == 16) {
                bodyStyle = C25665X.m31994a(bodyStyle, ((C7017y) c25613q.mo31835y(C24215w0.f81714a)).f23614a, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            }
            C25665X c25665x2 = bodyStyle;
            c25613q.m31917Y(false);
            c25613q.m31917Y(false);
            c25613q.mo31810P(414911511);
            C25672c.b bVar3 = new C25672c.b();
            for (String str2 : ((Resources) c25613q.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getStringArray(privacyBundle.getFooter_text())) {
                bVar3.m32018c(str2);
            }
            C25672c c25672cM32024i = bVar3.m32024i();
            c25613q.mo31810P(414917209);
            for (InterfaceC1719j interfaceC1719j : LinkParserKt.findLinkLocationsInText(c25672cM32024i.f88265b)) {
                bVar3.m32016a(new C25654L(OnBoardingKitTheme.INSTANCE.getColorScheme(c25613q, 6).getAccentColor(), 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE), interfaceC1719j.mo2931a().f78732a, interfaceC1719j.mo2931a().f78733b + 1);
                bVar3.f88270c.add(new C25672c.b.a(new AbstractC25684o.b((C1732w.m2973E(interfaceC1719j.getValue(), "https://", false) || C1732w.m2973E(interfaceC1719j.getValue(), "http://", false)) ? interfaceC1719j.getValue() : "https://".concat(interfaceC1719j.getValue()), (C25660S) null, 6), interfaceC1719j.mo2931a().f78732a, interfaceC1719j.mo2931a().f78733b + 1, 8));
            }
            c25613q.m31917Y(false);
            C25672c c25672cM32024i2 = bVar3.m32024i();
            c25613q.m31917Y(false);
            OnBoardingKitTheme onBoardingKitTheme2 = OnBoardingKitTheme.INSTANCE;
            C25613q c25613q3 = c25613q;
            C23995S5.m30326c(c25672cM32024i2, null, onBoardingKitTheme2.getColorScheme(c25613q, 6).getTextColor(), 0L, 0L, null, 0L, 0, false, 0, 0, null, null, c25665x2, c25613q3, 0, 0, 262138);
            c25613qMo31819i = c25613q3;
            C0953M.m1662c(C5589f1.m8195f(aVar3, onBoardingKitTheme2.getConstants(c25613qMo31819i, 6).m32488getInlineBottomPaddingD9Ej5fM()), c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PrivacySplashContentKt.InnerContent$lambda$8(privacyBundle, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InnerContent$lambda$8(PrivacyBundle privacyBundle, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        InnerContent(privacyBundle, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void PreviewSplash(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2092088555);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            OnBoardingKitThemeKt.PreviewOnboardingKitTheme(null, null, ComposableSingletons$PrivacySplashContentKt.INSTANCE.m32476getLambda$486180428$onboardingkit_ui_tvRelease(), c25613qMo31819i, C13449BR.showDescription, 3);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.k
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PrivacySplashContentKt.PreviewSplash$lambda$9(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewSplash$lambda$9(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        PreviewSplash(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void PrivacySplashContent(final InterfaceC4280i interfaceC4280i, final PrivacyBundle privacyBundle, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C19981l.m26525g(privacyBundle, "privacyBundle");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(602349165);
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
            i12 |= c25613qMo31819i.mo31797C(privacyBundle) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InnerContent(privacyBundle, c25613qMo31819i, (i12 >> 3) & 14);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.l
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    int i14 = i10;
                    int i15 = i11;
                    return PrivacySplashContentKt.PrivacySplashContent$lambda$1(interfaceC4280i, privacyBundle2, i14, i15, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacySplashContent$lambda$1(InterfaceC4280i interfaceC4280i, PrivacyBundle privacyBundle, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PrivacySplashContent(interfaceC4280i, privacyBundle, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }
}
