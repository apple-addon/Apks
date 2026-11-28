package p488Xb;

import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p389Sb.C6015b3;
import p568bc.C9916a;
import p568bc.C9922g;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Xb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7793q {
    /* JADX INFO: renamed from: a */
    public static final void m10251a(String text, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(766863300);
        int i11 = i10 | (c25613qMo31819i.mo31809O(text) ? 4 : 2);
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(text, C5550O0.m8149g(InterfaceC4280i.a.f14547a, C7792p.f26640a, C7792p.f26641b), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613qMo31819i), c25613q, i11 & 14, 0, 131064);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6015b3(text, i10, 1);
        }
    }
}
