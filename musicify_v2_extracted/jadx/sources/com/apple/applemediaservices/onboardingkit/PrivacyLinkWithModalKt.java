package com.apple.applemediaservices.onboardingkit;

import Ua.U;
import com.apple.android.music.collection.mediaapi.fragment.W0;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0007¢\u0006\u0004\b\n\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LO0/i;", "modifier", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "", "showSplash", "Lkotlin/Function0;", "", "onClick", "onDismiss", "PrivacyLinkWithDialog", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;Lz0/n;II)V", "Lz0/t0;", "showDialog", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;Lz0/n;II)V", "PrivacyLinkPreview", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyLinkWithModalKt {
    private static final void PrivacyLinkPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1469508163);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            OnBoardingKitThemeKt.PreviewOnboardingKitTheme(null, null, ComposableSingletons$PrivacyLinkWithModalKt.INSTANCE.getLambda$983024410$onboardingkit_ui_tvRelease(), c6994qI, BR.showDescription, 3);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.h
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PrivacyLinkWithModalKt.PrivacyLinkPreview$lambda$8(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkPreview$lambda$8(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        PrivacyLinkPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void PrivacyLinkWithDialog(O0.i iVar, final PrivacyBundle privacyBundle, final boolean z10, final p308oi.a<Unit> onClick, final p308oi.a<Unit> onDismiss, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final O0.i iVar2;
        kotlin.jvm.internal.l.g(privacyBundle, "privacyBundle");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(-1110209944);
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
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(onClick) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(onDismiss) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        int i14 = i12;
        if ((i14 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            O0.i iVar3 = i13 != 0 ? O0.i.a.f14365a : iVar;
            int i15 = i14 >> 3;
            int i16 = i15 & 14;
            PrivacyLinkKt.PrivacyLink(privacyBundle, iVar3, onClick, c6994qI, (i15 & 896) | ((i14 << 3) & 112) | i16, 0);
            O0.i iVar4 = iVar3;
            if (z10) {
                PrivacySplashKt.PrivacySplashDialog(privacyBundle, null, onDismiss, c6994qI, i16 | ((i14 >> 6) & 896), 2);
            }
            iVar2 = iVar4;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    p308oi.a aVar = onClick;
                    p308oi.a aVar2 = onDismiss;
                    int i17 = i10;
                    int i18 = i11;
                    return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$0(iVar2, privacyBundle2, z10, aVar, aVar2, i17, i18, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkWithDialog$lambda$0(O0.i iVar, PrivacyBundle privacyBundle, boolean z10, p308oi.a aVar, p308oi.a aVar2, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PrivacyLinkWithDialog(iVar, privacyBundle, z10, aVar, aVar2, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC7000t0 PrivacyLinkWithDialog$lambda$2$lambda$1() {
        return C4.f.h(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkWithDialog$lambda$4$lambda$3(InterfaceC7000t0 interfaceC7000t0) {
        interfaceC7000t0.setValue(Boolean.TRUE);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkWithDialog$lambda$6$lambda$5(InterfaceC7000t0 interfaceC7000t0) {
        interfaceC7000t0.setValue(Boolean.FALSE);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkWithDialog$lambda$7(O0.i iVar, PrivacyBundle privacyBundle, InterfaceC7000t0 interfaceC7000t0, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PrivacyLinkWithDialog(iVar, privacyBundle, interfaceC7000t0, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x0113  */
    public static final void PrivacyLinkWithDialog(O0.i iVar, final PrivacyBundle privacyBundle, InterfaceC7000t0<Boolean> interfaceC7000t0, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final InterfaceC7000t0<Boolean> interfaceC7000t1;
        O0.i iVar2;
        InterfaceC7000t0<Boolean> interfaceC7000t2;
        int i13;
        boolean z10;
        boolean z11;
        Object objA;
        Object objA2;
        final O0.i iVar3;
        kotlin.jvm.internal.l.g(privacyBundle, "privacyBundle");
        C6994q c6994qI = interfaceC6988n.i(68574395);
        int i14 = i11 & 1;
        if (i14 != 0) {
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
        if ((i10 & BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                interfaceC7000t1 = interfaceC7000t0;
                int i15 = c6994qI.O(interfaceC7000t1) ? 256 : 128;
                i12 |= i15;
            } else {
                interfaceC7000t1 = interfaceC7000t0;
            }
            i12 |= i15;
        } else {
            interfaceC7000t1 = interfaceC7000t0;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            iVar3 = iVar;
        } else {
            c6994qI.z0();
            int i16 = i10 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i16 != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else {
                if (i14 != 0) {
                    iVar = O0.i.a.f14365a;
                }
                if ((i11 & 4) != 0) {
                    Object[] objArr = new Object[0];
                    c6994qI.P(1849434622);
                    Object objA3 = c6994qI.A();
                    if (objA3 == c0912a) {
                        objA3 = new J0.b(2);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    InterfaceC7000t0<Boolean> interfaceC7000t3 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA3, c6994qI, 48);
                    i12 &= -897;
                    iVar2 = iVar;
                    interfaceC7000t2 = interfaceC7000t3;
                }
                c6994qI.Z();
                boolean zBooleanValue = interfaceC7000t2.getValue().booleanValue();
                c6994qI.P(5004770);
                i13 = (i12 & 896) ^ BR.showDescription;
                z10 = true;
                z11 = (i13 <= 256 && c6994qI.O(interfaceC7000t2)) || (i12 & BR.showDescription) == 256;
                objA = c6994qI.A();
                if (!z11 || objA == c0912a) {
                    objA = new U(interfaceC7000t2, 1);
                    c6994qI.t(objA);
                }
                p308oi.a aVar = (p308oi.a) objA;
                c6994qI.Y(false);
                c6994qI.P(5004770);
                if ((i13 > 256 || !c6994qI.O(interfaceC7000t2)) && (i12 & BR.showDescription) != 256) {
                }
                objA2 = c6994qI.A();
                if (!z10 || objA2 == c0912a) {
                    objA2 = new W0(interfaceC7000t2, 1);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                PrivacyLinkWithDialog(iVar2, privacyBundle, zBooleanValue, aVar, (p308oi.a) objA2, c6994qI, i12 & 126, 0);
                interfaceC7000t1 = interfaceC7000t2;
                iVar3 = iVar2;
            }
            iVar2 = iVar;
            interfaceC7000t2 = interfaceC7000t1;
            c6994qI.Z();
            boolean zBooleanValue2 = interfaceC7000t2.getValue().booleanValue();
            c6994qI.P(5004770);
            i13 = (i12 & 896) ^ BR.showDescription;
            z10 = true;
            if (i13 <= 256) {
            }
            objA = c6994qI.A();
            if (!z11) {
                objA = new U(interfaceC7000t2, 1);
                c6994qI.t(objA);
            } else {
                objA = new U(interfaceC7000t2, 1);
                c6994qI.t(objA);
            }
            p308oi.a aVar2 = (p308oi.a) objA;
            c6994qI.Y(false);
            c6994qI.P(5004770);
            z10 = i13 > 256 ? false : false;
            objA2 = c6994qI.A();
            if (!z10) {
                objA2 = new W0(interfaceC7000t2, 1);
                c6994qI.t(objA2);
            } else {
                objA2 = new W0(interfaceC7000t2, 1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            PrivacyLinkWithDialog(iVar2, privacyBundle, zBooleanValue2, aVar2, (p308oi.a) objA2, c6994qI, i12 & 126, 0);
            interfaceC7000t1 = interfaceC7000t2;
            iVar3 = iVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    int i17 = i10;
                    int i18 = i11;
                    return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$7(iVar3, privacyBundle2, interfaceC7000t1, i17, i18, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
