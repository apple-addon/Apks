package p548a9;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: a9.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8464u {
    /* JADX INFO: renamed from: a */
    public static final void m10972a(final int i10, InterfaceC4280i.a aVar, final String text, InterfaceC25604n interfaceC25604n) {
        C25613q c25613q;
        final InterfaceC4280i.a aVar2;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-732546810);
        int i11 = (c25613qMo31819i.mo31809O(text) ? 4 : 2) | i10 | 48;
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            aVar2 = aVar;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(text, C5550O0.m8149g(C5589f1.m8194e(aVar3, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8)), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613q, i11 & 14, 0, 131064);
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(text, aVar2, i10) { // from class: a9.t

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f29335a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i.a f29336b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str = this.f29335a;
                    C8464u.m10972a(iM16738m, this.f29336b, str, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
