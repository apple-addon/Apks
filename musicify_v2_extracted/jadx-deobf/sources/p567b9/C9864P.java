package p567b9;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p089E1.C0953M;
import p212K.C2980U;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b9.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9864P {
    /* JADX INFO: renamed from: a */
    public static final void m14172a(final String str, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-976336644);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(str, C5550O0.m8148f(C2980U.m4801c(InterfaceC4280i.a.f14547a, false, null, null, interfaceC21222a, 15), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i), c25613q, i11 & 14, 0, 131064);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, interfaceC21222a, i10) { // from class: b9.O

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f35988a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f35989b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C9864P.m14172a(this.f35988a, this.f35989b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
