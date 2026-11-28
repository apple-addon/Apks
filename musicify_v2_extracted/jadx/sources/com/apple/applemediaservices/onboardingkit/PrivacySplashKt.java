package com.apple.applemediaservices.onboardingkit;

import I.B0;
import K.i1;
import Nj.C1699g;
import Nj.G;
import S.A;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.O0;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.q;
import p446w0.C6461n4;
import p446w0.N2;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0005*\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "Lw0/n4;", "sheetState", "Lkotlin/Function0;", "", "onDismissRequest", "PrivacySplashDialog", "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V", "LS/A;", "Content", "(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V", "PreviewDialogSplash", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacySplashKt {

    /* JADX INFO: renamed from: com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ p308oi.a<Unit> $onDismissRequest;
        final /* synthetic */ G $scope;
        final /* synthetic */ C6461n4 $sheetState;

        public AnonymousClass1(G g10, C6461n4 c6461n4, p308oi.a<Unit> aVar) {
            this.$scope = g10;
            this.$sheetState = c6461n4;
            this.$onDismissRequest = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(G g10, C6461n4 c6461n4, p308oi.a aVar) {
            C1699g.c(g10, null, null, new PrivacySplashKt$PrivacySplashDialog$1$1$1$1(c6461n4, aVar, null), 3);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            interfaceC6988n.P(-1746271574);
            boolean zC = interfaceC6988n.C(this.$scope) | interfaceC6988n.O(this.$sheetState) | interfaceC6988n.O(this.$onDismissRequest);
            final G g10 = this.$scope;
            final C6461n4 c6461n4 = this.$sheetState;
            final p308oi.a<Unit> aVar = this.$onDismissRequest;
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.applemediaservices.onboardingkit.p
                    @Override // p308oi.a
                    public final Object invoke() {
                        return PrivacySplashKt.AnonymousClass1.invoke$lambda$1$lambda$0(g10, c6461n4, aVar);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            PrivacyBottomSheetTopBarKt.PrivacyBottomSheetTopBar((p308oi.a) objA, interfaceC6988n, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Content(final A a10, final PrivacyBundle privacyBundle, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-1418632512);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(a10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(privacyBundle) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarC = i1.c(a10.a(1.0f, true), i1.b(c6994qI), true, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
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
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            PrivacySplashContentKt.PrivacySplashContent(O0.h(aVar, OnBoardingKitTheme.INSTANCE.getConstants(c6994qI, 6).m182getHorizontalMarginsD9Ej5fM(), 0.0f, 2), privacyBundle, c6994qI, i11 & 112, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    int i12 = i10;
                    return PrivacySplashKt.Content$lambda$2(a10, privacyBundle2, i12, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$2(A a10, PrivacyBundle privacyBundle, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        Content(a10, privacyBundle, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void PreviewDialogSplash(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-240817150);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            OnBoardingKitThemeKt.PreviewOnboardingKitTheme(null, null, ComposableSingletons$PrivacySplashKt.INSTANCE.getLambda$2031317529$onboardingkit_ui_tvRelease(), c6994qI, BR.showDescription, 3);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.o
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PrivacySplashKt.PreviewDialogSplash$lambda$3(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewDialogSplash$lambda$3(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        PreviewDialogSplash(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void PrivacySplashDialog(final PrivacyBundle privacyBundle, C6461n4 c6461n4, p308oi.a<Unit> onDismissRequest, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final p308oi.a<Unit> aVar;
        final C6461n4 c6461n5;
        kotlin.jvm.internal.l.g(privacyBundle, "privacyBundle");
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        C6994q c6994qI = interfaceC6988n.i(-475163966);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(privacyBundle) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && c6994qI.O(c6461n4)) ? 32 : 16;
        }
        if ((4 & i11) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(onDismissRequest) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar = onDismissRequest;
            c6461n5 = c6461n4;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            } else if ((i11 & 2) != 0) {
                c6461n4 = N2.f(true, c6994qI, 6, 2);
                i12 &= -113;
            }
            C6461n4 c6461n6 = c6461n4;
            c6994qI.Z();
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                S s10 = V.f85954a;
                objA = B0.f(c6994qI.p(), c6994qI);
            }
            PrivacyModalBottomSheetKt.PrivacyModalBottomSheet(onDismissRequest, H0.i.c(1407959935, true, new AnonymousClass1((G) objA, c6461n6, onDismissRequest), c6994qI), c6461n6, H0.i.c(-1789747567, true, new q<A, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.PrivacySplashKt.PrivacySplashDialog.2
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(A a10, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(a10, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(A PrivacyModalBottomSheet, InterfaceC6988n interfaceC6988n2, int i13) {
                    kotlin.jvm.internal.l.g(PrivacyModalBottomSheet, "$this$PrivacyModalBottomSheet");
                    if ((i13 & 6) == 0) {
                        i13 |= interfaceC6988n2.O(PrivacyModalBottomSheet) ? 4 : 2;
                    }
                    if ((i13 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        PrivacySplashKt.Content(PrivacyModalBottomSheet, privacyBundle, interfaceC6988n2, i13 & 14);
                    }
                }
            }, c6994qI), c6994qI, ((i12 >> 6) & 14) | 3120 | ((i12 << 3) & 896), 0);
            aVar = onDismissRequest;
            c6461n5 = c6461n6;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    p308oi.a aVar2 = aVar;
                    int i13 = i10;
                    int i14 = i11;
                    return PrivacySplashKt.PrivacySplashDialog$lambda$0(privacyBundle2, c6461n5, aVar2, i13, i14, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacySplashDialog$lambda$0(PrivacyBundle privacyBundle, C6461n4 c6461n4, p308oi.a aVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PrivacySplashDialog(privacyBundle, c6461n4, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }
}
