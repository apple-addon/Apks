package p930wa;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import p212K.C3058w;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p568bc.C9916a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24568H0 {
    /* JADX INFO: renamed from: a */
    public static final void m30652a(final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1929468949);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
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
            Float fValueOf = Float.valueOf(0.0f);
            C25519E1 c25519e1 = C5068n.f17225d;
            Pair pair = new Pair(fValueOf, new C7017y(C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36187a, 0.5f)));
            Pair pair2 = new Pair(Float.valueOf(0.2f), new C7017y(C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36187a, 0.1f)));
            Float fValueOf2 = Float.valueOf(0.3f);
            long j10 = C7017y.f23611h;
            Pair[] pairArr = {pair, pair2, new Pair(fValueOf2, new C7017y(j10)), new Pair(Float.valueOf(1.0f), new C7017y(j10))};
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C5605l.m8222a(C3058w.m4885a(C5589f1.m8193d(aVar2, 1.0f), AbstractC7014v.a.m9461d((Pair[]) Arrays.copyOf(pairArr, 4), 0L, 0L, 14), null, 6), c25613qMo31819i, 0);
            C5605l.m8222a(C3058w.m4885a(C5589f1.m8193d(aVar2, 1.0f), AbstractC7014v.a.m9465h((Pair[]) Arrays.copyOf(new Pair[]{new Pair(Float.valueOf(0.0f), new C7017y(j10)), new Pair(Float.valueOf(0.6f), new C7017y(j10)), new Pair(Float.valueOf(0.8f), new C7017y(C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36187a, 0.2f))), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36187a, 0.5f)))}, 4), 0.0f, 0.0f, 14), null, 6), c25613qMo31819i, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: wa.G0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C24568H0.m30652a(interfaceC4280i, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
