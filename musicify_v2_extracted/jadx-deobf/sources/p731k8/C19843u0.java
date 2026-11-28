package p731k8;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1319b;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23908G1;
import p920w0.C23995S5;
import p920w0.C24014V3;
import p920w0.C24134l0;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19843u0 {

    /* JADX INFO: renamed from: k8.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f64145a;

        public a(String str) {
            this.f64145a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(this.f64145a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36267u.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131070);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m26327a(final String label, final boolean z10, final InterfaceC21222a<Unit> onClick, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        boolean z11;
        Object objMo31795A;
        C25613q c25613q;
        final InterfaceC4280i interfaceC4280i3;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(label, "label");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1232350434);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(label) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClick) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 == 0) {
            if ((i10 & 3072) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                if (i13 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                float f10 = C23908G1.f79968a;
                C25519E1 c25519e1 = C5068n.f17225d;
                InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                C24014V3 c24014v3M30283a = C23908G1.m30283a(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36215y, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, c25613qMo31819i, 2428);
                C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
                InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(interfaceC4280i4, "concert_hub_filter_bottom_sheet_chip", c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1928904821);
                if ((i12 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z11 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C1319b(onClick, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                c25613q = c25613qMo31819i;
                C24134l0.m30394b(z10, (InterfaceC21222a) objMo31795A, C1853i.m3073c(523002129, true, new a(label), c25613qMo31819i), interfaceC4280iM19296b, false, null, c8364g, c24014v3M30283a, null, null, c25613q, ((i12 >> 3) & 14) | C13449BR.showDescription, 3696);
                interfaceC4280i3 = interfaceC4280i4;
            } else {
                c25613qMo31819i.mo31803I();
                c25613q = c25613qMo31819i;
                interfaceC4280i3 = interfaceC4280i2;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.t0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC4280i interfaceC4280i5 = interfaceC4280i3;
                        C19843u0.m26327a(label, z10, onClick, interfaceC4280i5, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 3072;
        interfaceC4280i2 = interfaceC4280i;
        if ((i12 & 1171) == 1170) {
            if (i13 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            float f11 = C23908G1.f79968a;
            C25519E1 c25519e2 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
            C24014V3 c24014v3M30283a2 = C23908G1.m30283a(((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36215y, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, c25613qMo31819i, 2428);
            C8364g c8364g2 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
            InterfaceC4280i interfaceC4280iM19296b2 = ExtensionsKt.m19296b(interfaceC4280i5, "concert_hub_filter_bottom_sheet_chip", c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1928904821);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z11) {
                objMo31795A = new C1319b(onClick, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C1319b(onClick, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24134l0.m30394b(z10, (InterfaceC21222a) objMo31795A, C1853i.m3073c(523002129, true, new a(label), c25613qMo31819i), interfaceC4280iM19296b2, false, null, c8364g2, c24014v3M30283a2, null, null, c25613q, ((i12 >> 3) & 14) | C13449BR.showDescription, 3696);
            interfaceC4280i3 = interfaceC4280i5;
        } else {
            if (i13 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            float f12 = C23908G1.f79968a;
            C25519E1 c25519e3 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
            C24014V3 c24014v3M30283a3 = C23908G1.m30283a(((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36215y, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36216z, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36170J, c25613qMo31819i, 2428);
            C8364g c8364g3 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
            InterfaceC4280i interfaceC4280iM19296b3 = ExtensionsKt.m19296b(interfaceC4280i6, "concert_hub_filter_bottom_sheet_chip", c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1928904821);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z11) {
                objMo31795A = new C1319b(onClick, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C1319b(onClick, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24134l0.m30394b(z10, (InterfaceC21222a) objMo31795A, C1853i.m3073c(523002129, true, new a(label), c25613qMo31819i), interfaceC4280iM19296b3, false, null, c8364g3, c24014v3M30283a3, null, null, c25613q, ((i12 >> 3) & 14) | C13449BR.showDescription, 3696);
            interfaceC4280i3 = interfaceC4280i6;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.t0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4280i interfaceC4280i7 = interfaceC4280i3;
                    C19843u0.m26327a(label, z10, onClick, interfaceC4280i7, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
