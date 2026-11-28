package com.apple.applemediaservices.onboardingkit;

import J3.C1344j;
import K.A0;
import K.U;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import V.C2525p;
import V0.r;
import com.apple.android.music.collection.mediaapi.fragment.V0;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import com.apple.applemediaservices.onboardingkit.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.C3;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "PrivacyBottomSheetTopBar", "(Loi/a;Lz0/n;I)V", "xButton", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyBottomSheetTopBarKt {
    public static final void PrivacyBottomSheetTopBar(p308oi.a<Unit> onDismissRequest, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        C6994q c6994qI = interfaceC6988n.i(-647502518);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.e.a aVar = O0.c.a.f14352o;
            O0.i iVarE = C2062f1.e(O0.g(O0.i.a.f14365a, 13, 6), 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            xButton(onDismissRequest, c6994qI, i11 & 14);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new V0(i10, 1, onDismissRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyBottomSheetTopBar$lambda$1(p308oi.a aVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        PrivacyBottomSheetTopBar(aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void xButton(p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(808233190);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.e eVar = O0.c.a.f14343e;
            O0.i.a aVar2 = O0.i.a.f14365a;
            float f10 = 7;
            O0.i iVarJ = O0.j(aVar2, 0.0f, f10, 0.0f, f10, 5);
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            c6994qI.Y(false);
            O0.i iVarB = U.b(iVarJ, (Q.k) objA, C3.a(20, 4, 0L, false), false, null, aVar, 28);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            OnBoardingKitTheme onBoardingKitTheme = OnBoardingKitTheme.INSTANCE;
            final long tertiarySystemBackground = onBoardingKitTheme.getColorScheme(c6994qI, 6).getTertiarySystemBackground();
            float f11 = 30;
            O0.i iVarN = C2062f1.n(aVar2, f11);
            c6994qI.P(5004770);
            boolean zF = c6994qI.f(tertiarySystemBackground);
            Object objA2 = c6994qI.A();
            if (zF || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: com.apple.applemediaservices.onboardingkit.b
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return PrivacyBottomSheetTopBarKt.xButton$lambda$5$lambda$4$lambda$3(tertiarySystemBackground, (X0.e) obj);
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            H1.n.c(iVarN, (p308oi.l) objA2, c6994qI, 6);
            A0.a(p411u1.c.a(R.drawable.ic_player_exit, c6994qI, 0), "Exit", C2062f1.f(aVar2, f11), null, null, 0.0f, new r(onBoardingKitTheme.getColorScheme(c6994qI, 6).getAccentColor(), 5), c6994qI, BR.timeCaption, 56);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2525p(i10, 1, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xButton$lambda$5$lambda$4$lambda$3(long j10, X0.e Canvas) {
        kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
        X0.e.k1(Canvas, j10, 0.0f, 0L, null, null, 0, 126);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xButton$lambda$6(p308oi.a aVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        xButton(aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
