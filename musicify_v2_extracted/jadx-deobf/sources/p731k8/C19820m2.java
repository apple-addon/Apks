package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C2980U;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p567b9.C9861M;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.m2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19820m2 {
    /* JADX INFO: renamed from: a */
    public static final void m26317a(InterfaceC4280i interfaceC4280i, final String str, final String str2, final InterfaceC21233l<? super String, Unit> onVendorFootnoteClicked, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        Object obj;
        C25613q c25613q;
        C19981l.m26525g(onVendorFootnoteClicked, "onVendorFootnoteClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1855513626);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            obj = str;
            i12 |= c25613qMo31819i.mo31809O(obj) ? 32 : 16;
        } else {
            obj = str;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onVendorFootnoteClicked) ? 2048 : 1024;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280i3 = i13 != 0 ? InterfaceC4280i.a.f14547a : interfaceC4280i2;
            c25613qMo31819i.mo31810P(1875431915);
            boolean z10 = ((i12 & 7168) == 2048) | ((i12 & 896) == 256);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C9861M(onVendorFootnoteClicked, 1, str2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC4280i2 = interfaceC4280i3;
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(C4303q.m6519r(R.string.concert_vendor_footnote, new Object[]{obj}, c25613qMo31819i), ExtensionsKt.m19296b(C2980U.m4801c(interfaceC4280i3, false, null, null, (InterfaceC21222a) objMo31795A, 15), "vendor_footnote", c25613qMo31819i), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613qMo31819i), c25613q, 0, 0, 131064);
        }
        final InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.l2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    String str3 = str;
                    String str4 = str2;
                    InterfaceC21233l interfaceC21233l = onVendorFootnoteClicked;
                    C19820m2.m26317a(interfaceC4280i4, str3, str4, interfaceC21233l, (InterfaceC25604n) obj2, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
