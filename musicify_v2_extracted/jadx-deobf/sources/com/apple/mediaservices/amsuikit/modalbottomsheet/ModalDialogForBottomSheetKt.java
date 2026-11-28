package com.apple.mediaservices.amsuikit.modalbottomsheet;

import ai.C8537n;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitModalBottomSheetTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.google.android.exoplayer2.C16311C;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.C1757K0;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1769Q0;
import p150H.C1771S;
import p150H.C1778V0;
import p150H.C1781X;
import p150H.C1795c1;
import p150H.C1804f1;
import p150H.C1824p0;
import p150H.InterfaceC1775U;
import p151H0.C1853i;
import p170I.C2075R0;
import p170I.C2096b0;
import p170I.C2106e1;
import p170I.C2109f1;
import p170I.C2110g;
import p170I.C2128m;
import p212K.C3058w;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5533H;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5640w1;
import p377S.C5643x1;
import p377S.C5646y1;
import p377S.InterfaceC5631t1;
import p379S1.C5684H;
import p379S1.C5707j;
import p379S1.InterfaceC5685I;
import p388Sa.C5804i;
import p438V0.C6981a0;
import p438V0.C7017y;
import p628f.C18345d;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p943x2.C24875T;
import p984z0.AbstractC25543O0;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\u000b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\t*\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, m26487d2 = {"LI/b0;", "", "sheetState", "Lkotlin/Function0;", "", "contents", "ModalDialogForBottomSheet", "(LI/b0;Loi/p;Lz0/n;I)V", "onBackPressed", "LO0/i;", "modifier", "BottomSheet", "(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V", "Landroid/view/Window;", "getDialogWindow", "(Lz0/n;I)Landroid/view/Window;", "amsModalBottomSheetModifier", "(LO0/i;Lz0/n;I)LO0/i;", "LO1/f;", "sheetVerticalPadding", "(Lz0/n;I)F", "LS/t1;", "sheetImeOverlapInsets", "(Lz0/n;I)LS/t1;", "Lz0/O0;", "LocalHasScrim", "Lz0/O0;", "", "animatedAlpha", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ModalDialogForBottomSheetKt {
    private static final AbstractC25543O0<Boolean> LocalHasScrim = new C25551T(new C15967c(0));

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$BottomSheet$3 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C159583 implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> $contents;
        final /* synthetic */ InterfaceC4280i $modifier;
        final /* synthetic */ InterfaceC21222a<Unit> $onBackPressed;

        /* JADX WARN: Multi-variable type inference failed */
        public C159583(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC4280i interfaceC4280i, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
            this.$onBackPressed = interfaceC21222a;
            this.$modifier = interfaceC4280i;
            this.$contents = interfaceC21237p;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC21222a interfaceC21222a) {
            interfaceC21222a.invoke();
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC1775U, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC1775U AnimatedVisibility, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            interfaceC25604n.mo31810P(5004770);
            boolean zMo31809O = interfaceC25604n.mo31809O(this.$onBackPressed);
            final InterfaceC21222a<Unit> interfaceC21222a = this.$onBackPressed;
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.f
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return ModalDialogForBottomSheetKt.C159583.invoke$lambda$1$lambda$0(interfaceC21222a);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C18345d.m24458a(false, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0, 1);
            InterfaceC4280i interfaceC4280iAmsModalBottomSheetModifier = ModalDialogForBottomSheetKt.amsModalBottomSheetModifier(InterfaceC4280i.a.f14547a, interfaceC25604n, 6);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            InterfaceC4280i interfaceC4280iMo6436d1 = C3058w.m4886b(C3300f.m5179f(interfaceC4280iAmsModalBottomSheetModifier, aMSUIKitTheme.getModalBottomSheetTheme(interfaceC25604n, 6).getDialogShape()), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(this.$modifier);
            InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = this.$contents;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, interfaceC25604n);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar);
            } else {
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
            C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
            interfaceC21237p.invoke(interfaceC25604n, 0);
            interfaceC25604n.mo31831u();
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C159592 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> $contents;
        final /* synthetic */ C2096b0<Boolean> $sheetState;

        /* JADX WARN: Multi-variable type inference failed */
        public C159592(C2096b0<Boolean> c2096b0, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
            this.$sheetState = c2096b0;
            this.$contents = interfaceC21237p;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Window window) {
            if (window != null) {
                window.setWindowAnimations(0);
                C24875T.m30975a(window, false);
                window.setDimAmount(0.0f);
                window.addFlags(512);
            }
            return Unit.f64582a;
        }

        private static final float invoke$lambda$4$lambda$3(InterfaceC25516D1<Float> interfaceC25516D1) {
            return interfaceC25516D1.getValue().floatValue();
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            float backgroundDimAmount;
            InterfaceC25604n interfaceC25604n2;
            long jM9469b;
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            final Window dialogWindow = ModalDialogForBottomSheetKt.getDialogWindow(interfaceC25604n, 0);
            interfaceC25604n.mo31810P(5004770);
            boolean zMo31797C = interfaceC25604n.mo31797C(dialogWindow);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.g
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return ModalDialogForBottomSheetKt.C159592.invoke$lambda$2$lambda$1(dialogWindow);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C25549S c25549s = C25555V.f87862a;
            interfaceC25604n.mo31798D((InterfaceC21222a) objMo31795A);
            interfaceC25604n.mo31810P(1416729761);
            C2096b0<Boolean> c2096b0 = this.$sheetState;
            if (((Boolean) interfaceC25604n.mo31835y(ModalDialogForBottomSheetKt.LocalHasScrim)).booleanValue()) {
                jM9469b = C7017y.f23611h;
                interfaceC25604n2 = interfaceC25604n;
            } else {
                boolean zBooleanValue = ((Boolean) c2096b0.f6778c.getValue()).booleanValue();
                interfaceC25604n.mo31810P(1416739104);
                if (zBooleanValue) {
                    backgroundDimAmount = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC25604n, 6).getBackgroundDimAmount();
                } else {
                    if (zBooleanValue) {
                        throw new C8537n();
                    }
                    backgroundDimAmount = 0.0f;
                }
                float f10 = backgroundDimAmount;
                interfaceC25604n.mo31804J();
                interfaceC25604n2 = interfaceC25604n;
                jM9469b = C7017y.m9469b(C7017y.f23605b, invoke$lambda$4$lambda$3(C2110g.m3487b(f10, null, null, interfaceC25604n2, 0, 30)));
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(C3058w.m4886b(InterfaceC4280i.a.f14547a, jM9469b, C6981a0.f23513a), 1.0f);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            C5640w1 c5640w1M8242c = C5640w1.a.m8242c(interfaceC25604n2);
            InterfaceC4280i interfaceC4280iM8249c = C5646y1.m8249c(interfaceC4280iM8193d, new C5533H(c5640w1M8242c.f19119l, C5640w1.a.m8242c(interfaceC25604n2).f19110c));
            C4276e c4276e = InterfaceC4274c.a.f14524e;
            final InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = this.$contents;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8249c, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C25520F.m31681a(ModalDialogForBottomSheetKt.LocalHasScrim.mo31680b(Boolean.TRUE), C1853i.m3073c(-711305547, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2$2$1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n3, Integer num) {
                    invoke(interfaceC25604n3, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n3, int i11) {
                    if ((i11 & 3) == 2 && interfaceC25604n3.mo31820j()) {
                        interfaceC25604n3.mo31803I();
                    } else {
                        interfaceC21237p.invoke(interfaceC25604n3, 0);
                    }
                }
            }, interfaceC25604n2), interfaceC25604n2, 56);
            interfaceC25604n2.mo31831u();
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
    public static final void BottomSheet(final C2096b0<Boolean> sheetState, final InterfaceC21222a<Unit> onBackPressed, InterfaceC4280i interfaceC4280i, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> contents, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC4280i interfaceC4280i2;
        int i13;
        InterfaceC4280i interfaceC4280i3;
        boolean zIsTablet;
        InterfaceC25604n.a.C26305a c26305a;
        Object objMo31795A;
        C1763N0 c1763n0M3048k;
        Object objMo31795A2;
        C1767P0 c1767p0;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(sheetState, "sheetState");
        C19981l.m26525g(onBackPressed, "onBackPressed");
        C19981l.m26525g(contents, "contents");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-631733531);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(sheetState) : c25613qMo31819i.mo31797C(sheetState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onBackPressed) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(contents)) {
                    i13 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i13 = 1024;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                if (i14 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                zIsTablet = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(c25613qMo31819i, 6).isTablet(c25613qMo31819i, 0);
                c25613qMo31819i.mo31810P(-1505523319);
                c26305a = InterfaceC25604n.a.f87992a;
                if (zIsTablet) {
                    c1763n0M3048k = C1824p0.m3042e(null, 3);
                } else {
                    if (zIsTablet) {
                        throw new C8537n();
                    }
                    c25613qMo31819i.mo31810P(1849434622);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = new C2106e1(5);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c1763n0M3048k = C1824p0.m3048k((InterfaceC21233l) objMo31795A, 1);
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1505518174);
                if (zIsTablet) {
                    c1767p0 = C1824p0.m3043f(null, 3);
                } else {
                    if (zIsTablet) {
                        throw new C8537n();
                    }
                    C2075R0 c2075r0M3509f = C2128m.m3509f(0, 0, null, 7);
                    c25613qMo31819i.mo31810P(1849434622);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        objMo31795A2 = new C2109f1(4);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c1767p0 = new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1757K0((InterfaceC21233l) objMo31795A2), c2075r0M3509f), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
                }
                c25613qMo31819i.m31917Y(false);
                C1771S.m2997b(sheetState, null, c1763n0M3048k, c1767p0, null, C1853i.m3073c(-145182451, true, new C159583(onBackPressed, interfaceC4280i3, contents), c25613qMo31819i), c25613qMo31819i, 196608 | (i12 & 14));
                interfaceC4280i2 = interfaceC4280i3;
            } else {
                c25613qMo31819i.mo31803I();
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.e
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        C2096b0 c2096b0 = sheetState;
                        InterfaceC21222a interfaceC21222a = onBackPressed;
                        InterfaceC21237p interfaceC21237p = contents;
                        int i15 = i10;
                        int i16 = i11;
                        return ModalDialogForBottomSheetKt.BottomSheet$lambda$8(c2096b0, interfaceC21222a, interfaceC4280i2, interfaceC21237p, i15, i16, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(contents)) {
                i13 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i13 = 1024;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            if (i14 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            zIsTablet = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(c25613qMo31819i, 6).isTablet(c25613qMo31819i, 0);
            c25613qMo31819i.mo31810P(-1505523319);
            c26305a = InterfaceC25604n.a.f87992a;
            if (zIsTablet) {
                c1763n0M3048k = C1824p0.m3042e(null, 3);
            } else {
                if (zIsTablet) {
                    throw new C8537n();
                }
                c25613qMo31819i.mo31810P(1849434622);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = new C2106e1(5);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                c1763n0M3048k = C1824p0.m3048k((InterfaceC21233l) objMo31795A, 1);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1505518174);
            if (zIsTablet) {
                c1767p0 = C1824p0.m3043f(null, 3);
            } else {
                if (zIsTablet) {
                    throw new C8537n();
                }
                C2075R0 c2075r0M3509f2 = C2128m.m3509f(0, 0, null, 7);
                c25613qMo31819i.mo31810P(1849434622);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C2109f1(4);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                c1767p0 = new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1757K0((InterfaceC21233l) objMo31795A2), c2075r0M3509f2), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
            }
            c25613qMo31819i.m31917Y(false);
            C1771S.m2997b(sheetState, null, c1763n0M3048k, c1767p0, null, C1853i.m3073c(-145182451, true, new C159583(onBackPressed, interfaceC4280i3, contents), c25613qMo31819i), c25613qMo31819i, 196608 | (i12 & 14));
            interfaceC4280i2 = interfaceC4280i3;
        } else {
            if (i14 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            zIsTablet = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(c25613qMo31819i, 6).isTablet(c25613qMo31819i, 0);
            c25613qMo31819i.mo31810P(-1505523319);
            c26305a = InterfaceC25604n.a.f87992a;
            if (zIsTablet) {
                c1763n0M3048k = C1824p0.m3042e(null, 3);
            } else {
                if (zIsTablet) {
                    throw new C8537n();
                }
                c25613qMo31819i.mo31810P(1849434622);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = new C2106e1(5);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                c1763n0M3048k = C1824p0.m3048k((InterfaceC21233l) objMo31795A, 1);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1505518174);
            if (zIsTablet) {
                c1767p0 = C1824p0.m3043f(null, 3);
            } else {
                if (zIsTablet) {
                    throw new C8537n();
                }
                C2075R0 c2075r0M3509f3 = C2128m.m3509f(0, 0, null, 7);
                c25613qMo31819i.mo31810P(1849434622);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C2109f1(4);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                c1767p0 = new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1757K0((InterfaceC21233l) objMo31795A2), c2075r0M3509f3), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
            }
            c25613qMo31819i.m31917Y(false);
            C1771S.m2997b(sheetState, null, c1763n0M3048k, c1767p0, null, C1853i.m3073c(-145182451, true, new C159583(onBackPressed, interfaceC4280i3, contents), c25613qMo31819i), c25613qMo31819i, 196608 | (i12 & 14));
            interfaceC4280i2 = interfaceC4280i3;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.e
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    C2096b0 c2096b0 = sheetState;
                    InterfaceC21222a interfaceC21222a = onBackPressed;
                    InterfaceC21237p interfaceC21237p = contents;
                    int i15 = i10;
                    int i16 = i11;
                    return ModalDialogForBottomSheetKt.BottomSheet$lambda$8(c2096b0, interfaceC21222a, interfaceC4280i2, interfaceC21237p, i15, i16, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheet$lambda$8(C2096b0 c2096b0, InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        BottomSheet(c2096b0, interfaceC21222a, interfaceC4280i, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalHasScrim$lambda$0() {
        return false;
    }

    @SuppressLint({"ResourceType"})
    public static final void ModalDialogForBottomSheet(C2096b0<Boolean> sheetState, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> contents, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C19981l.m26525g(sheetState, "sheetState");
        C19981l.m26525g(contents, "contents");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1911969704);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(sheetState) : c25613qMo31819i.mo31797C(sheetState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(contents) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5804i(4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C5707j.m8286a((InterfaceC21222a) objMo31795A, new C5684H(false, false, null, false, false, 36), C1853i.m3073c(-1138189329, true, new C159592(sheetState, contents), c25613qMo31819i), c25613qMo31819i, C13449BR.tileUrl);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15968d(sheetState, contents, i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalDialogForBottomSheet$lambda$3(C2096b0 c2096b0, InterfaceC21237p interfaceC21237p, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ModalDialogForBottomSheet(c2096b0, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ConfigurationScreenWidthHeight"})
    public static final InterfaceC4280i amsModalBottomSheetModifier(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1900132906);
        AMSUIKitModalBottomSheetTheme.TabletMode tabletMode = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC25604n, 6).getTabletMode();
        if (C19981l.m26521c(tabletMode, AMSUIKitModalBottomSheetTheme.TabletMode.NotTablet.INSTANCE)) {
            InterfaceC4280i interfaceC4280iM8192c = C5589f1.m8192c(interfaceC4280i, 1.0f);
            interfaceC25604n.mo31804J();
            return interfaceC4280iM8192c;
        }
        if (!(tabletMode instanceof AMSUIKitModalBottomSheetTheme.TabletMode.Tablet)) {
            throw new C8537n();
        }
        InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(interfaceC4280i, 0.0f, sheetVerticalPadding(interfaceC25604n, 0), 1);
        AMSUIKitModalBottomSheetTheme.TabletMode.Tablet tablet = (AMSUIKitModalBottomSheetTheme.TabletMode.Tablet) tabletMode;
        float fM32752getMaxHeightD9Ej5fM = tablet.getDialogSize().m32752getMaxHeightD9Ej5fM();
        InterfaceC4280i interfaceC4280iM8206q = C5589f1.m8206q(interfaceC4280iM8150h, tablet.getDialogSize().m32756getMinWidthD9Ej5fM(), tablet.getDialogSize().m32754getMinHeightD9Ej5fM(), tablet.getDialogSize().m32753getMaxWidthD9Ej5fM(), fM32752getMaxHeightD9Ej5fM);
        interfaceC25604n.mo31804J();
        return interfaceC4280iM8206q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Window getDialogWindow(InterfaceC25604n interfaceC25604n, int i10) {
        ViewParent parent = ((View) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30413f)).getParent();
        InterfaceC5685I interfaceC5685I = parent instanceof InterfaceC5685I ? (InterfaceC5685I) parent : null;
        if (interfaceC5685I != null) {
            return interfaceC5685I.getWindow();
        }
        return null;
    }

    public static final InterfaceC5631t1 sheetImeOverlapInsets(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-263572310);
        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
        C5640w1 c5640w1M8242c = C5640w1.a.m8242c(interfaceC25604n);
        C5533H c5533h = new C5533H(c5640w1M8242c.f19110c, C5643x1.m8245a(0.0f, sheetVerticalPadding(interfaceC25604n, 0), 7));
        interfaceC25604n.mo31804J();
        return c5533h;
    }

    @SuppressLint({"ConfigurationScreenWidthHeight"})
    private static final float sheetVerticalPadding(InterfaceC25604n interfaceC25604n, int i10) {
        float fMax;
        interfaceC25604n.mo31810P(501468813);
        AMSUIKitModalBottomSheetTheme.TabletMode tabletMode = AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC25604n, 6).getTabletMode();
        if (C19981l.m26521c(tabletMode, AMSUIKitModalBottomSheetTheme.TabletMode.NotTablet.INSTANCE)) {
            fMax = 0;
        } else {
            if (!(tabletMode instanceof AMSUIKitModalBottomSheetTheme.TabletMode.Tablet)) {
                throw new C8537n();
            }
            AMSUIKitModalBottomSheetTheme.TabletMode.Tablet tablet = (AMSUIKitModalBottomSheetTheme.TabletMode.Tablet) tabletMode;
            fMax = Math.max((((Configuration) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp - tablet.getDialogSize().m32752getMaxHeightD9Ej5fM()) / 2, tablet.getDialogSize().m32755getMinVerticalPaddingD9Ej5fM());
        }
        interfaceC25604n.mo31804J();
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
