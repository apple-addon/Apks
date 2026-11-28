package com.apple.applemediaservices.onboardingkit;

import I.C1239g;
import J3.C1344j;
import K.U;
import O1.q;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p057cb.i1;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "LO0/i;", "modifier", "Lkotlin/Function0;", "", "onClick", "PrivacyLink", "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;Lz0/n;II)V", "PrivacyLinkPreview", "(Lz0/n;I)V", "", "animatedAlpha", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyLinkKt {
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:72:0x025e  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void PrivacyLink(final PrivacyBundle privacyBundle, O0.i iVar, final p308oi.a<Unit> onClick, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        O0.i.a aVar;
        final O0.i iVar3;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        Q.k kVar;
        Object objA2;
        InterfaceC7000t0 interfaceC7000t0;
        Object objA3;
        float f10;
        boolean z10;
        Object objA4;
        E.a aVar2;
        S0 s0A0;
        kotlin.jvm.internal.l.g(privacyBundle, "privacyBundle");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1059942615);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(privacyBundle) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= BR.showDescription;
            } else if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.C(onClick)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i12 & BR.forceLyricsButtonEnabled) == 146 || !c6994qI.j()) {
                aVar = O0.i.a.f14365a;
                if (i14 != 0) {
                    iVar3 = aVar;
                } else {
                    iVar3 = iVar2;
                }
                c6994qI.P(1849434622);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = C1344j.c(c6994qI);
                }
                kVar = (Q.k) objA;
                c6994qI.Y(false);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objA2);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA2;
                objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new Q.n(kVar, interfaceC7000t0, null);
                    c6994qI.t(objA3);
                }
                V.g(kVar, (p308oi.p) objA3, c6994qI);
                if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                    f10 = 0.5f;
                } else {
                    f10 = 1.0f;
                }
                D1 d1B = C1239g.b(f10, null, "alpha", c6994qI, 3072, 22);
                O0.e.a aVar3 = O0.c.a.f14350m;
                O0.i iVarD = R6.b.d(aVar, PrivacyLink$lambda$1(d1B));
                c6994qI.P(5004770);
                if ((i12 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objA4 = c6994qI.A();
                if (z10 || objA4 == c0912a) {
                    objA4 = new i1(1, onClick);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                O0.i iVarD1 = U.b(iVarD, kVar, null, false, null, (p308oi.a) objA4, 28).d1(iVar3);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar3, c6994qI, 48);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVarD1, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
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
                OnBoardingKitTheme onBoardingKitTheme = OnBoardingKitTheme.INSTANCE;
                PrivacyIconKt.m172PrivacyIconeuL9pac(onBoardingKitTheme.getColorScheme(c6994qI, 6).getAccentColor(), C2062f1.f(aVar, 36), null, null, c6994qI, 48, 12);
                String strS = q.s(c6994qI, privacyBundle.getButton_caption());
                X linkTextStyle = onBoardingKitTheme.getTypography(c6994qI, 6).getLinkTextStyle();
                int i15 = K1.e.f9862c;
                S5.b(strS, null, onBoardingKitTheme.getColorScheme(c6994qI, 6).getSystemGray(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, X.a(linkTextStyle, 0L, 0L, null, null, 0L, null, 5, 0L, null, null, i15, 14647295), c6994qI, 0, 0, 131066);
                S5.b(q.s(c6994qI, privacyBundle.getButton_title()), null, onBoardingKitTheme.getColorScheme(c6994qI, 6).getAccentColor(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, X.a(onBoardingKitTheme.getTypography(c6994qI, 6).getLinkTextStyle(), 0L, 0L, null, null, 0L, null, 3, 0L, null, null, i15, 14647295), c6994qI, 0, 0, 131066);
                c6994qI = c6994qI;
                c6994qI.Y(true);
            } else {
                c6994qI.I();
                iVar3 = iVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.d
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        PrivacyBundle privacyBundle2 = privacyBundle;
                        p308oi.a aVar4 = onClick;
                        int i16 = i10;
                        int i17 = i11;
                        return PrivacyLinkKt.PrivacyLink$lambda$5(privacyBundle2, iVar3, aVar4, i16, i17, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.C(onClick)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
            aVar = O0.i.a.f14365a;
            if (i14 != 0) {
                iVar3 = aVar;
            } else {
                iVar3 = iVar2;
            }
            c6994qI.P(1849434622);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            kVar = (Q.k) objA;
            c6994qI.Y(false);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA2);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA2;
            objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new Q.n(kVar, interfaceC7000t0, null);
                c6994qI.t(objA3);
            }
            V.g(kVar, (p308oi.p) objA3, c6994qI);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                f10 = 0.5f;
            } else {
                f10 = 1.0f;
            }
            D1 d1B2 = C1239g.b(f10, null, "alpha", c6994qI, 3072, 22);
            O0.e.a aVar4 = O0.c.a.f14350m;
            O0.i iVarD2 = R6.b.d(aVar, PrivacyLink$lambda$1(d1B2));
            c6994qI.P(5004770);
            if ((i12 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA4 = c6994qI.A();
            if (z10) {
                objA4 = new i1(1, onClick);
                c6994qI.t(objA4);
            } else {
                objA4 = new i1(1, onClick);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            O0.i iVarD3 = U.b(iVarD2, kVar, null, false, null, (p308oi.a) objA4, 28).d1(iVar3);
            C2103z c2103zA2 = C2099x.a(C2057e.f18733c, aVar4, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarD3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            OnBoardingKitTheme onBoardingKitTheme2 = OnBoardingKitTheme.INSTANCE;
            PrivacyIconKt.m172PrivacyIconeuL9pac(onBoardingKitTheme2.getColorScheme(c6994qI, 6).getAccentColor(), C2062f1.f(aVar, 36), null, null, c6994qI, 48, 12);
            String strS2 = q.s(c6994qI, privacyBundle.getButton_caption());
            X linkTextStyle2 = onBoardingKitTheme2.getTypography(c6994qI, 6).getLinkTextStyle();
            int i16 = K1.e.f9862c;
            S5.b(strS2, null, onBoardingKitTheme2.getColorScheme(c6994qI, 6).getSystemGray(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, X.a(linkTextStyle2, 0L, 0L, null, null, 0L, null, 5, 0L, null, null, i16, 14647295), c6994qI, 0, 0, 131066);
            S5.b(q.s(c6994qI, privacyBundle.getButton_title()), null, onBoardingKitTheme2.getColorScheme(c6994qI, 6).getAccentColor(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, X.a(onBoardingKitTheme2.getTypography(c6994qI, 6).getLinkTextStyle(), 0L, 0L, null, null, 0L, null, 3, 0L, null, null, i16, 14647295), c6994qI, 0, 0, 131066);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        } else {
            aVar = O0.i.a.f14365a;
            if (i14 != 0) {
                iVar3 = aVar;
            } else {
                iVar3 = iVar2;
            }
            c6994qI.P(1849434622);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            kVar = (Q.k) objA;
            c6994qI.Y(false);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA2);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA2;
            objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new Q.n(kVar, interfaceC7000t0, null);
                c6994qI.t(objA3);
            }
            V.g(kVar, (p308oi.p) objA3, c6994qI);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                f10 = 0.5f;
            } else {
                f10 = 1.0f;
            }
            D1 d1B3 = C1239g.b(f10, null, "alpha", c6994qI, 3072, 22);
            O0.e.a aVar5 = O0.c.a.f14350m;
            O0.i iVarD4 = R6.b.d(aVar, PrivacyLink$lambda$1(d1B3));
            c6994qI.P(5004770);
            if ((i12 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA4 = c6994qI.A();
            if (z10) {
                objA4 = new i1(1, onClick);
                c6994qI.t(objA4);
            } else {
                objA4 = new i1(1, onClick);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            O0.i iVarD5 = U.b(iVarD4, kVar, null, false, null, (p308oi.a) objA4, 28).d1(iVar3);
            C2103z c2103zA3 = C2099x.a(C2057e.f18733c, aVar5, c6994qI, 48);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarD5, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA3, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
            OnBoardingKitTheme onBoardingKitTheme3 = OnBoardingKitTheme.INSTANCE;
            PrivacyIconKt.m172PrivacyIconeuL9pac(onBoardingKitTheme3.getColorScheme(c6994qI, 6).getAccentColor(), C2062f1.f(aVar, 36), null, null, c6994qI, 48, 12);
            String strS3 = q.s(c6994qI, privacyBundle.getButton_caption());
            X linkTextStyle3 = onBoardingKitTheme3.getTypography(c6994qI, 6).getLinkTextStyle();
            int i17 = K1.e.f9862c;
            S5.b(strS3, null, onBoardingKitTheme3.getColorScheme(c6994qI, 6).getSystemGray(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, X.a(linkTextStyle3, 0L, 0L, null, null, 0L, null, 5, 0L, null, null, i17, 14647295), c6994qI, 0, 0, 131066);
            S5.b(q.s(c6994qI, privacyBundle.getButton_title()), null, onBoardingKitTheme3.getColorScheme(c6994qI, 6).getAccentColor(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, X.a(onBoardingKitTheme3.getTypography(c6994qI, 6).getLinkTextStyle(), 0L, 0L, null, null, 0L, null, 3, 0L, null, null, i17, 14647295), c6994qI, 0, 0, 131066);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    p308oi.a aVar6 = onClick;
                    int i18 = i10;
                    int i19 = i11;
                    return PrivacyLinkKt.PrivacyLink$lambda$5(privacyBundle2, iVar3, aVar6, i18, i19, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    private static final float PrivacyLink$lambda$1(D1<Float> d10) {
        return d10.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLink$lambda$3$lambda$2(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLink$lambda$5(PrivacyBundle privacyBundle, O0.i iVar, p308oi.a aVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PrivacyLink(privacyBundle, iVar, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final void PrivacyLinkPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1449167300);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            OnBoardingKitThemeKt.PreviewOnboardingKitTheme(null, null, ComposableSingletons$PrivacyLinkKt.INSTANCE.getLambda$454759181$onboardingkit_ui_tvRelease(), c6994qI, BR.showDescription, 3);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new e(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkPreview$lambda$6(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        PrivacyLinkPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
