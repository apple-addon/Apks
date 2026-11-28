package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.common.fragment.C11887e;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p212K.C3018i1;
import p214K1.C3076h;
import p282N8.InterfaceC3945q;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p559b1.C9743d;
import p568bc.C9916a;
import p568bc.C9922g;
import p648g0.C18612r;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p888u1.C23401f;
import p920w0.C23871B;
import p920w0.C23878C;
import p920w0.C23941L;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19715H1 {
    /* JADX INFO: renamed from: a */
    public static final void m26281a(int i10, InterfaceC4280i interfaceC4280i, InterfaceC21222a onSetLocationClicked, InterfaceC25604n interfaceC25604n) {
        int i11;
        C25613q c25613q;
        int i12 = 1;
        C19981l.m26525g(onSetLocationClicked, "onSetLocationClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1790366585);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onSetLocationClicked) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i);
            InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(C5550O0.m8150h(ExtensionsKt.m19296b(C5589f1.m8193d(interfaceC4280i, 1.0f), "concert_hub_no_location", c25613qMo31819i), C19718I1.f63604c, 0.0f, 2), C3018i1.m4849b(c25613qMo31819i), true, true);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4850c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.concert_ticket_icon_size));
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.ic_concerts_music_note_ticket, c25613qMo31819i, 54);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23984R1.m30322c(c9743dM29694b, null, interfaceC4280iM8203n, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, c25613qMo31819i, 48, 0);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar2, 0.0f, C19718I1.f63602a, 0.0f, 0.0f, 13);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.discover_concerts);
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
            C25519E1 c25519e2 = C5068n.f17226e;
            int i13 = i11;
            C23995S5.m30325b(strM6520s, interfaceC4280iM8152j, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36255i.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 131064);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.set_location_description), C5550O0.m8152j(aVar2, 0.0f, 0.0f, 0.0f, C19718I1.f63603b, 7), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 130040);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar2, "concert_hub_set_location_button", c25613qMo31819i);
            C5559T0 c5559t0 = C23878C.f79777a;
            C23871B c23871bM30270a = C23878C.m30270a(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36214x, 0L, 0L, 0L, c25613qMo31819i, 14);
            c25613qMo31819i.mo31810P(1180720153);
            boolean zMo31797C = ((i13 & 112) == 32) | c25613qMo31819i.mo31797C(interfaceC3945q);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C11887e(onSetLocationClicked, interfaceC3945q, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23941L.m30292a((InterfaceC21222a) objMo31795A, interfaceC4280iM19296b, false, null, c23871bM30270a, null, null, null, null, C19824o.f64077a, c25613qMo31819i, C16311C.ENCODING_PCM_32BIT, 492);
            c25613q = c25613qMo31819i;
            i12 = 1;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C18612r(interfaceC4280i, onSetLocationClicked, i10, i12);
        }
    }
}
