package p389Sb;

import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import p032Ba.C0336v;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p568bc.C9922g;
import p568bc.C9927l;
import p568bc.C9934s;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p970y7.C25294E;
import p970y7.C25296G;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.g6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6058g6 {
    /* JADX INFO: renamed from: a */
    public static final void m8407a(InterfaceC4280i interfaceC4280i, C6191z5 c6191z5, String str, String str2, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        C5988X5 c5988x5;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1368591164);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(c6191z5) ? 256 : 128) | (c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            C9934s c9934s = c6191z5.f20873a;
            C25519E1 c25519e1 = C5068n.f17226e;
            C5988X5 c5988x6 = new C5988X5(str, c9934s.f36413a, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36265s.m24823d(c25613qMo31819i), Log.LOG_LEVEL_OFF);
            c25613qMo31819i.mo31810P(-69966354);
            if (str2 == null) {
                c5988x5 = null;
            } else {
                c5988x5 = new C5988X5(str2, c6191z5.f20874b.f36413a, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36269w.m24823d(c25613qMo31819i), Log.LOG_LEVEL_OFF);
            }
            c25613qMo31819i.m31917Y(false);
            C9934s c9934s2 = c6191z5.f20876d;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C25294E.m31368e(C5589f1.m8197h(C5589f1.m8194e(interfaceC4280i, 1.0f), C25296G.f86793a, 0.0f, 2), c6191z5, interfaceC21222a, c25613qMo31819i, ((i11 >> 3) & 112) | ((i11 >> 9) & 896)), ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iMo8226a = C5620q.f19077a.mo8226a(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), InterfaceC4274c.a.f14523d);
            boolean zM19308n = ExtensionsKt.m19308n(c25613qMo31819i);
            float f10 = C25296G.f86797e;
            if (zM19308n) {
                f10 += C25296G.f86798f;
            }
            C5981W5.m8377b(C5550O0.m8150h(interfaceC4280iMo8226a, 0.0f, f10, 1), null, false, c9934s2.f36413a, c5988x6, c5988x5, true, c25613qMo31819i, 1573248, 2);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0336v(interfaceC4280i, c6191z5, str, str2, interfaceC21222a, i10);
        }
    }
}
