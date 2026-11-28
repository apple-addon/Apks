package com.apple.mediaservices.amsuikit.modalbottomsheet;

import H.C1182p0;
import H.K0;
import H.N0;
import H.P0;
import H.Q0;
import H.U;
import H.V0;
import H.X;
import H.c1;
import I.C1230b0;
import I.C1239g;
import I.C1251m;
import I.R0;
import I.e1;
import I.f1;
import K.C1565w;
import Nj.K;
import S.C2062f1;
import S.C2076l;
import S.H;
import S.t1;
import S.w1;
import S.x1;
import S.y1;
import S1.C2115j;
import S1.I;
import Sa.C2135i;
import V0.C2558y;
import V0.a0;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.google.android.exoplayer2.C;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.O0;
import p506z0.S;
import p506z0.S0;
import p506z0.T;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\u000b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\t*\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"LI/b0;", "", "sheetState", "Lkotlin/Function0;", "", "contents", "ModalDialogForBottomSheet", "(LI/b0;Loi/p;Lz0/n;I)V", "onBackPressed", "LO0/i;", "modifier", "BottomSheet", "(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V", "Landroid/view/Window;", "getDialogWindow", "(Lz0/n;I)Landroid/view/Window;", "amsModalBottomSheetModifier", "(LO0/i;Lz0/n;I)LO0/i;", "LO1/f;", "sheetVerticalPadding", "(Lz0/n;I)F", "LS/t1;", "sheetImeOverlapInsets", "(Lz0/n;I)LS/t1;", "Lz0/O0;", "LocalHasScrim", "Lz0/O0;", "", "animatedAlpha", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModalDialogForBottomSheetKt {
    private static final O0<Boolean> LocalHasScrim = new T(new c(0));

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$BottomSheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass3 implements p308oi.q<U, InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ p308oi.p<InterfaceC6988n, Integer, Unit> $contents;
        final /* synthetic */ O0.i $modifier;
        final /* synthetic */ p308oi.a<Unit> $onBackPressed;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(p308oi.a<Unit> aVar, O0.i iVar, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
            this.$onBackPressed = aVar;
            this.$modifier = iVar;
            this.$contents = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(p308oi.a aVar) {
            aVar.invoke();
            return Unit.f62964a;
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(u9, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(U AnimatedVisibility, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            interfaceC6988n.P(5004770);
            boolean zO = interfaceC6988n.O(this.$onBackPressed);
            final p308oi.a<Unit> aVar = this.$onBackPressed;
            Object objA = interfaceC6988n.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.f
                    @Override // p308oi.a
                    public final Object invoke() {
                        return ModalDialogForBottomSheetKt.AnonymousClass3.invoke$lambda$1$lambda$0(aVar);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            p110f.d.a(false, (p308oi.a) objA, interfaceC6988n, 0, 1);
            O0.i iVarAmsModalBottomSheetModifier = ModalDialogForBottomSheetKt.amsModalBottomSheetModifier(O0.i.a.f14365a, interfaceC6988n, 6);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            O0.i iVarD1 = C1565w.b(Kf.f.f(iVarAmsModalBottomSheetModifier, aMSUIKitTheme.getModalBottomSheetTheme(interfaceC6988n, 6).getDialogShape()), aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(this.$modifier);
            p308oi.p<InterfaceC6988n, Integer, Unit> pVar = this.$contents;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(iVarD1, interfaceC6988n);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar2);
            } else {
                interfaceC6988n.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
            H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
            pVar.invoke(interfaceC6988n, 0);
            interfaceC6988n.u();
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ p308oi.p<InterfaceC6988n, Integer, Unit> $contents;
        final /* synthetic */ C1230b0<Boolean> $sheetState;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(C1230b0<Boolean> c1230b0, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
            this.$sheetState = c1230b0;
            this.$contents = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Window window) {
            if (window != null) {
                window.setWindowAnimations(0);
                p468x2.T.a(window, false);
                window.setDimAmount(0.0f);
                window.addFlags(512);
            }
            return Unit.f62964a;
        }

        private static final float invoke$lambda$4$lambda$3(D1<Float> d10) {
            return d10.getValue().floatValue();
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            float backgroundDimAmount;
            InterfaceC6988n interfaceC6988n2;
            long jB;
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            final Window dialogWindow = ModalDialogForBottomSheetKt.getDialogWindow(interfaceC6988n, 0);
            interfaceC6988n.P(5004770);
            boolean zC = interfaceC6988n.C(dialogWindow);
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.g
                    @Override // p308oi.a
                    public final Object invoke() {
                        return ModalDialogForBottomSheetKt.AnonymousClass2.invoke$lambda$2$lambda$1(dialogWindow);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            S s10 = V.f85954a;
            interfaceC6988n.D((p308oi.a) objA);
            interfaceC6988n.P(1416729761);
            C1230b0<Boolean> c1230b0 = this.$sheetState;
            if (((Boolean) interfaceC6988n.y(ModalDialogForBottomSheetKt.LocalHasScrim)).booleanValue()) {
                jB = C2558y.f23310h;
                interfaceC6988n2 = interfaceC6988n;
            } else {
                boolean zBooleanValue = ((Boolean) c1230b0.f6713c.getValue()).booleanValue();
                interfaceC6988n.P(1416739104);
                if (zBooleanValue) {
                    backgroundDimAmount = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC6988n, 6).getBackgroundDimAmount();
                } else {
                    if (zBooleanValue) {
                        throw new p020ai.n();
                    }
                    backgroundDimAmount = 0.0f;
                }
                float f10 = backgroundDimAmount;
                interfaceC6988n.J();
                interfaceC6988n2 = interfaceC6988n;
                jB = C2558y.b(C2558y.f23304b, invoke$lambda$4$lambda$3(C1239g.b(f10, null, null, interfaceC6988n2, 0, 30)));
            }
            interfaceC6988n2.J();
            O0.i iVarD = C2062f1.d(C1565w.b(O0.i.a.f14365a, jB, a0.f23213a), 1.0f);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            w1 w1VarC = w1.a.c(interfaceC6988n2);
            O0.i iVarC = y1.c(iVarD, new H(w1VarC.l, w1.a.c(interfaceC6988n2).f18869c));
            O0.e eVar = O0.c.a.f14343e;
            final p308oi.p<InterfaceC6988n, Integer, Unit> pVar = this.$contents;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            F.a(ModalDialogForBottomSheetKt.LocalHasScrim.b(Boolean.TRUE), H0.i.c(-711305547, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2$2$1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n3, Integer num) {
                    invoke(interfaceC6988n3, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n3, int i11) {
                    if ((i11 & 3) == 2 && interfaceC6988n3.j()) {
                        interfaceC6988n3.I();
                    } else {
                        pVar.invoke(interfaceC6988n3, 0);
                    }
                }
            }, interfaceC6988n2), interfaceC6988n2, 56);
            interfaceC6988n2.u();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00be  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:70:0x0100  */
    /* JADX WARN: Code duplicated, block: B:75:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x0161  */
    /* JADX WARN: Code duplicated, block: B:79:0x0167  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void BottomSheet(final C1230b0<Boolean> sheetState, final p308oi.a<Unit> onBackPressed, O0.i iVar, final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> contents, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final O0.i iVar2;
        int i13;
        O0.i iVar3;
        boolean zIsTablet;
        InterfaceC6988n.a.C0912a c0912a;
        Object objA;
        N0 n0K;
        Object objA2;
        P0 p8;
        S0 s0A0;
        kotlin.jvm.internal.l.g(sheetState, "sheetState");
        kotlin.jvm.internal.l.g(onBackPressed, "onBackPressed");
        kotlin.jvm.internal.l.g(contents, "contents");
        C6994q c6994qI = interfaceC6988n.i(-631733531);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c6994qI.O(sheetState) : c6994qI.C(sheetState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onBackPressed) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c6994qI.C(contents)) {
                    i13 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i13 = 1024;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                if (i14 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                zIsTablet = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(c6994qI, 6).isTablet(c6994qI, 0);
                c6994qI.P(-1505523319);
                c0912a = InterfaceC6988n.a.f86081a;
                if (zIsTablet) {
                    n0K = C1182p0.e(null, 3);
                } else {
                    if (zIsTablet) {
                        throw new p020ai.n();
                    }
                    c6994qI.P(1849434622);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = new e1(5);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    n0K = C1182p0.k((p308oi.l) objA, 1);
                }
                c6994qI.Y(false);
                c6994qI.P(-1505518174);
                if (zIsTablet) {
                    p8 = C1182p0.f(null, 3);
                } else {
                    if (zIsTablet) {
                        throw new p020ai.n();
                    }
                    R0 r0F = C1251m.f(0, 0, null, 7);
                    c6994qI.P(1849434622);
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = new f1(4);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    p8 = new P0(new H.f1((Q0) null, new c1(new K0((p308oi.l) objA2), r0F), (X) null, (V0) null, (LinkedHashMap) null, 125));
                }
                c6994qI.Y(false);
                H.S.b(sheetState, null, n0K, p8, null, H0.i.c(-145182451, true, new AnonymousClass3(onBackPressed, iVar3, contents), c6994qI), c6994qI, 196608 | (i12 & 14));
                iVar2 = iVar3;
            } else {
                c6994qI.I();
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.e
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        C1230b0 c1230b0 = sheetState;
                        p308oi.a aVar = onBackPressed;
                        p308oi.p pVar = contents;
                        int i15 = i10;
                        int i16 = i11;
                        return ModalDialogForBottomSheetKt.BottomSheet$lambda$8(c1230b0, aVar, iVar2, pVar, i15, i16, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c6994qI.C(contents)) {
                i13 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i13 = 1024;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            if (i14 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            zIsTablet = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(c6994qI, 6).isTablet(c6994qI, 0);
            c6994qI.P(-1505523319);
            c0912a = InterfaceC6988n.a.f86081a;
            if (zIsTablet) {
                n0K = C1182p0.e(null, 3);
            } else {
                if (zIsTablet) {
                    throw new p020ai.n();
                }
                c6994qI.P(1849434622);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new e1(5);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                n0K = C1182p0.k((p308oi.l) objA, 1);
            }
            c6994qI.Y(false);
            c6994qI.P(-1505518174);
            if (zIsTablet) {
                p8 = C1182p0.f(null, 3);
            } else {
                if (zIsTablet) {
                    throw new p020ai.n();
                }
                R0 r0F2 = C1251m.f(0, 0, null, 7);
                c6994qI.P(1849434622);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new f1(4);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                p8 = new P0(new H.f1((Q0) null, new c1(new K0((p308oi.l) objA2), r0F2), (X) null, (V0) null, (LinkedHashMap) null, 125));
            }
            c6994qI.Y(false);
            H.S.b(sheetState, null, n0K, p8, null, H0.i.c(-145182451, true, new AnonymousClass3(onBackPressed, iVar3, contents), c6994qI), c6994qI, 196608 | (i12 & 14));
            iVar2 = iVar3;
        } else {
            if (i14 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            zIsTablet = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(c6994qI, 6).isTablet(c6994qI, 0);
            c6994qI.P(-1505523319);
            c0912a = InterfaceC6988n.a.f86081a;
            if (zIsTablet) {
                n0K = C1182p0.e(null, 3);
            } else {
                if (zIsTablet) {
                    throw new p020ai.n();
                }
                c6994qI.P(1849434622);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new e1(5);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                n0K = C1182p0.k((p308oi.l) objA, 1);
            }
            c6994qI.Y(false);
            c6994qI.P(-1505518174);
            if (zIsTablet) {
                p8 = C1182p0.f(null, 3);
            } else {
                if (zIsTablet) {
                    throw new p020ai.n();
                }
                R0 r0F3 = C1251m.f(0, 0, null, 7);
                c6994qI.P(1849434622);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new f1(4);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                p8 = new P0(new H.f1((Q0) null, new c1(new K0((p308oi.l) objA2), r0F3), (X) null, (V0) null, (LinkedHashMap) null, 125));
            }
            c6994qI.Y(false);
            H.S.b(sheetState, null, n0K, p8, null, H0.i.c(-145182451, true, new AnonymousClass3(onBackPressed, iVar3, contents), c6994qI), c6994qI, 196608 | (i12 & 14));
            iVar2 = iVar3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    C1230b0 c1230b0 = sheetState;
                    p308oi.a aVar = onBackPressed;
                    p308oi.p pVar = contents;
                    int i15 = i10;
                    int i16 = i11;
                    return ModalDialogForBottomSheetKt.BottomSheet$lambda$8(c1230b0, aVar, iVar2, pVar, i15, i16, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheet$lambda$8(C1230b0 c1230b0, p308oi.a aVar, O0.i iVar, p308oi.p pVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        BottomSheet(c1230b0, aVar, iVar, pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalHasScrim$lambda$0() {
        return false;
    }

    @SuppressLint({"ResourceType"})
    public static final void ModalDialogForBottomSheet(C1230b0<Boolean> sheetState, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> contents, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        kotlin.jvm.internal.l.g(sheetState, "sheetState");
        kotlin.jvm.internal.l.g(contents, "contents");
        C6994q c6994qI = interfaceC6988n.i(-1911969704);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(sheetState) : c6994qI.C(sheetState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(contents) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C2135i(4);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2115j.a((p308oi.a) objA, new S1.H(false, false, null, false, false, 36), H0.i.c(-1138189329, true, new AnonymousClass2(sheetState, contents), c6994qI), c6994qI, BR.tileUrl);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new d(sheetState, contents, i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalDialogForBottomSheet$lambda$3(C1230b0 c1230b0, p308oi.p pVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ModalDialogForBottomSheet(c1230b0, pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ConfigurationScreenWidthHeight"})
    public static final O0.i amsModalBottomSheetModifier(O0.i iVar, InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1900132906);
        AMSUIKitModalBottomSheetTheme.TabletMode tabletMode = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC6988n, 6).getTabletMode();
        if (kotlin.jvm.internal.l.c(tabletMode, AMSUIKitModalBottomSheetTheme.TabletMode.NotTablet.INSTANCE)) {
            O0.i iVarC = C2062f1.c(iVar, 1.0f);
            interfaceC6988n.J();
            return iVarC;
        }
        if (!(tabletMode instanceof AMSUIKitModalBottomSheetTheme.TabletMode.Tablet)) {
            throw new p020ai.n();
        }
        O0.i iVarH = S.O0.h(iVar, 0.0f, sheetVerticalPadding(interfaceC6988n, 0), 1);
        AMSUIKitModalBottomSheetTheme.TabletMode.Tablet tablet = (AMSUIKitModalBottomSheetTheme.TabletMode.Tablet) tabletMode;
        float fM447getMaxHeightD9Ej5fM = tablet.getDialogSize().m447getMaxHeightD9Ej5fM();
        O0.i iVarQ = C2062f1.q(iVarH, tablet.getDialogSize().m451getMinWidthD9Ej5fM(), tablet.getDialogSize().m449getMinHeightD9Ej5fM(), tablet.getDialogSize().m448getMaxWidthD9Ej5fM(), fM447getMaxHeightD9Ej5fM);
        interfaceC6988n.J();
        return iVarQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Window getDialogWindow(InterfaceC6988n interfaceC6988n, int i10) {
        ViewParent parent = ((View) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29976f)).getParent();
        I i11 = parent instanceof I ? (I) parent : null;
        if (i11 != null) {
            return i11.getWindow();
        }
        return null;
    }

    public static final t1 sheetImeOverlapInsets(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-263572310);
        WeakHashMap<View, w1> weakHashMap = w1.f18866x;
        w1 w1VarC = w1.a.c(interfaceC6988n);
        H h3 = new H(w1VarC.f18869c, x1.a(0.0f, sheetVerticalPadding(interfaceC6988n, 0), 7));
        interfaceC6988n.J();
        return h3;
    }

    @SuppressLint({"ConfigurationScreenWidthHeight"})
    private static final float sheetVerticalPadding(InterfaceC6988n interfaceC6988n, int i10) {
        float fMax;
        interfaceC6988n.P(501468813);
        AMSUIKitModalBottomSheetTheme.TabletMode tabletMode = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC6988n, 6).getTabletMode();
        if (kotlin.jvm.internal.l.c(tabletMode, AMSUIKitModalBottomSheetTheme.TabletMode.NotTablet.INSTANCE)) {
            fMax = 0;
        } else {
            if (!(tabletMode instanceof AMSUIKitModalBottomSheetTheme.TabletMode.Tablet)) {
                throw new p020ai.n();
            }
            AMSUIKitModalBottomSheetTheme.TabletMode.Tablet tablet = (AMSUIKitModalBottomSheetTheme.TabletMode.Tablet) tabletMode;
            fMax = Math.max((((Configuration) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp - tablet.getDialogSize().m447getMaxHeightD9Ej5fM()) / 2, tablet.getDialogSize().m450getMinVerticalPaddingD9Ej5fM());
        }
        interfaceC6988n.J();
        return fMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BottomSheet$lambda$5$lambda$4(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BottomSheet$lambda$7$lambda$6(int i10) {
        return i10;
    }
}
