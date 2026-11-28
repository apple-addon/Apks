package com.apple.mediaservices.amsuikit.pageview.sheets;

import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p057cb.B0;
import p252m1.InterfaceC5434a0;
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a5\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "message", "Lkotlin/Function0;", "", "onDismiss", "onRetry", "ErrorView", "(Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V", "buttonLabel", "LO0/i;", "modifier", "onClick", "ErrorViewContents", "(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;Lz0/n;II)V", "Preview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ErrorViewKt {
    public static final void ErrorView(String message, p308oi.a<Unit> onDismiss, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        String strS;
        O0.i iVarA;
        p308oi.a<Unit> aVar2;
        C6994q c6994q;
        kotlin.jvm.internal.l.g(message, "message");
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(1121820777);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(message) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(onDismiss) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            if (aVar == null) {
                c6994qI.P(1022440204);
                strS = O1.q.s(c6994qI, R.string.dialog_ok);
                iVarA = C5651c1.a(aVar3, "ok-button");
                c6994qI.Y(false);
                aVar2 = onDismiss;
            } else {
                c6994qI.P(1022586307);
                strS = O1.q.s(c6994qI, R.string.retry_button_text);
                iVarA = C5651c1.a(aVar3, "retry-button");
                c6994qI.Y(false);
                aVar2 = aVar;
            }
            ErrorViewContents(message, strS, iVarA, aVar2, c6994qI, i11 & 14, 0);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(5004770);
            boolean z10 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new B0(1, onDismiss);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4288h(message, onDismiss, aVar, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorView$lambda$2$lambda$1$lambda$0(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorView$lambda$3(String str, p308oi.a aVar, p308oi.a aVar2, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ErrorView(str, aVar, aVar2, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x0163  */
    /* JADX WARN: Code duplicated, block: B:63:0x018c  */
    /* JADX WARN: Code duplicated, block: B:64:0x018e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0195  */
    /* JADX WARN: Code duplicated, block: B:71:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void ErrorViewContents(String message, String buttonLabel, O0.i iVar, p308oi.a<Unit> onClick, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        O0.i.a aVar;
        o1.E.a aVar2;
        int i14;
        boolean z10;
        Object objA;
        p308oi.a<Unit> aVar3;
        O0.i iVar3;
        S0 s0A0;
        kotlin.jvm.internal.l.g(message, "message");
        kotlin.jvm.internal.l.g(buttonLabel, "buttonLabel");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1292028745);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(message) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(buttonLabel) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c6994qI.C(onClick)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                aVar = O0.i.a.f14365a;
                if (i15 != 0) {
                    iVar2 = aVar;
                }
                float f10 = 16;
                O0.i iVarI = O0.i(C2062f1.d(aVar, 1.0f), f10, 85, f10, 25);
                C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, c6994qI, 54);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVarI, c6994qI);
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
                O0.i iVarA = C5651c1.a(aVar, "error-view-message");
                AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                i14 = i12;
                O0.i iVar4 = iVar2;
                S5.b(message, iVarA, aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c6994qI, 6).getTitle1Emph(), c6994qI, (i12 & 14) | 48, 0, 130040);
                c6994qI = c6994qI;
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                E1.M.c(new C2100x0(1.0f, true), c6994qI);
                O0.i iVarD1 = C2062f1.e(aVar, 1.0f).d1(iVar4);
                c6994qI.P(5004770);
                if ((i14 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objA = c6994qI.A();
                if (!z10 || objA == InterfaceC6988n.a.f86081a) {
                    aVar3 = onClick;
                    objA = new N5.B(aVar3, 9);
                    c6994qI.t(objA);
                } else {
                    aVar3 = onClick;
                }
                c6994qI.Y(false);
                LargeButtonKt.LargeButton(buttonLabel, iVarD1, null, false, null, null, (p308oi.a) objA, c6994qI, (i14 >> 3) & 14, 60);
                c6994qI.Y(true);
                iVar3 = iVar4;
            } else {
                c6994qI.I();
                aVar3 = onClick;
                iVar3 = iVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C4287g(message, buttonLabel, iVar3, aVar3, i10, i11);
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c6994qI.C(onClick)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            aVar = O0.i.a.f14365a;
            if (i15 != 0) {
                iVar2 = aVar;
            }
            float f11 = 16;
            O0.i iVarI2 = O0.i(C2062f1.d(aVar, 1.0f), f11, 85, f11, 25);
            C2103z c2103zA2 = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, c6994qI, 54);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarI2, c6994qI);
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
            O0.i iVarA2 = C5651c1.a(aVar, "error-view-message");
            AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
            i14 = i12;
            O0.i iVar5 = iVar2;
            S5.b(message, iVarA2, aMSUIKitTheme2.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(c6994qI, 6).getTitle1Emph(), c6994qI, (i12 & 14) | 48, 0, 130040);
            c6994qI = c6994qI;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            E1.M.c(new C2100x0(1.0f, true), c6994qI);
            O0.i iVarD2 = C2062f1.e(aVar, 1.0f).d1(iVar5);
            c6994qI.P(5004770);
            if ((i14 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA = c6994qI.A();
            if (z10) {
                aVar3 = onClick;
                objA = new N5.B(aVar3, 9);
                c6994qI.t(objA);
            } else {
                aVar3 = onClick;
                objA = new N5.B(aVar3, 9);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            LargeButtonKt.LargeButton(buttonLabel, iVarD2, null, false, null, null, (p308oi.a) objA, c6994qI, (i14 >> 3) & 14, 60);
            c6994qI.Y(true);
            iVar3 = iVar5;
        } else {
            aVar = O0.i.a.f14365a;
            if (i15 != 0) {
                iVar2 = aVar;
            }
            float f12 = 16;
            O0.i iVarI3 = O0.i(C2062f1.d(aVar, 1.0f), f12, 85, f12, 25);
            C2103z c2103zA3 = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, c6994qI, 54);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarI3, c6994qI);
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
            O0.i iVarA3 = C5651c1.a(aVar, "error-view-message");
            AMSUIKitTheme aMSUIKitTheme3 = AMSUIKitTheme.INSTANCE;
            i14 = i12;
            O0.i iVar6 = iVar2;
            S5.b(message, iVarA3, aMSUIKitTheme3.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme3.getTypography(c6994qI, 6).getTitle1Emph(), c6994qI, (i12 & 14) | 48, 0, 130040);
            c6994qI = c6994qI;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            E1.M.c(new C2100x0(1.0f, true), c6994qI);
            O0.i iVarD3 = C2062f1.e(aVar, 1.0f).d1(iVar6);
            c6994qI.P(5004770);
            if ((i14 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA = c6994qI.A();
            if (z10) {
                aVar3 = onClick;
                objA = new N5.B(aVar3, 9);
                c6994qI.t(objA);
            } else {
                aVar3 = onClick;
                objA = new N5.B(aVar3, 9);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            LargeButtonKt.LargeButton(buttonLabel, iVarD3, null, false, null, null, (p308oi.a) objA, c6994qI, (i14 >> 3) & 14, 60);
            c6994qI.Y(true);
            iVar3 = iVar6;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4287g(message, buttonLabel, iVar3, aVar3, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorViewContents$lambda$6$lambda$5$lambda$4(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorViewContents$lambda$7(String str, String str2, O0.i iVar, p308oi.a aVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        ErrorViewContents(str, str2, iVar, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final void Preview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1458513979);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$ErrorViewKt.INSTANCE.m376getLambda$1585085303$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ErrorViewKt.Preview$lambda$8(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$8(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        Preview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
