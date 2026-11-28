package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0304a0;
import p151H0.C1853i;
import p170I.C2084W;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.C2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5839C2 {
    /* JADX INFO: renamed from: a */
    public static final void m8320a(final InterfaceC4280i interfaceC4280i, final String title, final String str, final boolean z10, final boolean z11, final InterfaceC21222a onSelected, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        int i12;
        int i13;
        C19981l.m26525g(title, "title");
        C19981l.m26525g(onSelected, "onSelected");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1591866621);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(title) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onSelected) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (z10) {
                i12 = 1866815947;
                i13 = R.string.selected;
            } else {
                i12 = 1866883465;
                i13 = R.string.unselected;
            }
            String strM3471c = C2084W.m3471c(c25613qMo31819i, i12, i13, c25613qMo31819i, false);
            c25613qMo31819i.mo31810P(1999897341);
            boolean zMo31809O = c25613qMo31819i.mo31809O(strM3471c);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C0304a0(strM3471c, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i, false, (InterfaceC21233l) objMo31795A);
            c25613qMo31819i.mo31810P(1999901114);
            boolean z12 = ((i11 & 7168) == 2048) | ((458752 & i11) == 131072);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: Sb.y2
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (!z10) {
                            onSelected.invoke();
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C5952S4.m8363a(interfaceC4280iM30493b, title, str, z11, false, false, false, (InterfaceC21222a) objMo31795A2, null, C1853i.m3073c(587084768, true, new C5832B2(z10, z11), c25613qMo31819i), c25613qMo31819i, (i11 & 112) | C16311C.ENCODING_PCM_32BIT | (i11 & 896) | ((i11 >> 3) & 7168), 368);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.z2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    boolean z13 = z11;
                    InterfaceC21222a interfaceC21222a = onSelected;
                    C5839C2.m8320a(interfaceC4280i, title, str, z10, z13, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
