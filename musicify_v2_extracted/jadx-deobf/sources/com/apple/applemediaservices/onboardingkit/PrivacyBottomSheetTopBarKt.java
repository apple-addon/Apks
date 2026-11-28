package com.apple.applemediaservices.onboardingkit;

import com.apple.android.music.collection.mediaapi.fragment.C10941V0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.onboardingkit.p587ui.C15708R;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p152H1.C1878n;
import p195J3.C2505j;
import p212K.C2942A0;
import p212K.C2980U;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p437V.C6944p;
import p438V0.C7010r;
import p478X0.InterfaceC7568e;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p888u1.C23398c;
import p920w0.C23882C3;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m26487d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "PrivacyBottomSheetTopBar", "(Loi/a;Lz0/n;I)V", "xButton", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PrivacyBottomSheetTopBarKt {
    public static final void PrivacyBottomSheetTopBar(InterfaceC21222a<Unit> onDismissRequest, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-647502518);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C4276e.a aVar = InterfaceC4274c.a.f14534o;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8149g(InterfaceC4280i.a.f14547a, 13, 6), 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            xButton(onDismissRequest, c25613qMo31819i, i11 & 14);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10941V0(i10, 1, onDismissRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyBottomSheetTopBar$lambda$1(InterfaceC21222a interfaceC21222a, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        PrivacyBottomSheetTopBar(interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void xButton(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(808233190);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C4276e c4276e = InterfaceC4274c.a.f14524e;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f10 = 7;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, f10, 0.0f, f10, 5);
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4800b = C2980U.m4800b(interfaceC4280iM8152j, (InterfaceC4709k) objMo31795A, C23882C3.m30275a(20, 4, 0L, false), false, null, interfaceC21222a, 28);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4800b, c25613qMo31819i);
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
            OnBoardingKitTheme onBoardingKitTheme = OnBoardingKitTheme.INSTANCE;
            final long tertiarySystemBackground = onBoardingKitTheme.getColorScheme(c25613qMo31819i, 6).getTertiarySystemBackground();
            float f11 = 30;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, f11);
            c25613qMo31819i.mo31810P(5004770);
            boolean zMo31816f = c25613qMo31819i.mo31816f(tertiarySystemBackground);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31816f || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.applemediaservices.onboardingkit.b
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return PrivacyBottomSheetTopBarKt.xButton$lambda$5$lambda$4$lambda$3(tertiarySystemBackground, (InterfaceC7568e) obj);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280iM8203n, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 6);
            C2942A0.m4779a(C23398c.m29691a(C15708R.drawable.ic_player_exit, c25613qMo31819i, 0), "Exit", C5589f1.m8195f(aVar, f11), null, null, 0.0f, new C7010r(onBoardingKitTheme.getColorScheme(c25613qMo31819i, 6).getAccentColor(), 5), c25613qMo31819i, C13449BR.timeCaption, 56);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6944p(i10, 1, interfaceC21222a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xButton$lambda$5$lambda$4$lambda$3(long j10, InterfaceC7568e Canvas) {
        C19981l.m26525g(Canvas, "$this$Canvas");
        InterfaceC7568e.m10045k1(Canvas, j10, 0.0f, 0L, null, null, 0, 126);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xButton$lambda$6(InterfaceC21222a interfaceC21222a, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        xButton(interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
