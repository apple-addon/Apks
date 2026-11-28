package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C11197g;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p559b1.C9743d;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19767Z0 {
    /* JADX INFO: renamed from: a */
    public static final void m26298a(int i10, InterfaceC4280i.a aVar, String query, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(query, "query");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2064878254);
        int i11 = i10 | 6;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(query) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C5550O0.m8150h(C5589f1.m8193d(aVar2, 1.0f), C19771a1.f63914b, 0.0f, 2), "concert_hub_location_empty_results", c25613qMo31819i);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.search_emptystate_magnifyingglass, c25613qMo31819i, 54);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23984R1.m30322c(c9743dM29694b, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, c25613qMo31819i, 48, 4);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar2, 0.0f, C19771a1.f63913a, 0.0f, 0.0f, 13);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.search_no_result_title);
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
            C25519E1 c25519e2 = C5068n.f17226e;
            aVar = aVar2;
            C23995S5.m30325b(strM6520s, interfaceC4280iM8152j, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36255i.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 131064);
            C23995S5.m30325b(C4303q.m6519r(R.string.no_searchresult, new Object[]{query}, c25613qMo31819i), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 130042);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        InterfaceC4280i.a aVar4 = aVar;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11197g(i10, 1, aVar4, query);
        }
    }
}
