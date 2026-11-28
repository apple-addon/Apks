package p558b0;

import bi.C10085x;
import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p377S.C5516B0;
import p520Z2.C8106c;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25643A;
import p985z1.C25672c;

/* JADX INFO: renamed from: b0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9683h {

    /* JADX INFO: renamed from: a */
    public static final Pair<List<C25672c.d<C25643A>>, List<C25672c.d<InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>>>> f35048a;

    /* JADX INFO: renamed from: b0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20508a0 {

        /* JADX INFO: renamed from: a */
        public static final a f35049a = new a();

        @Override // p757m1.InterfaceC20508a0
        /* JADX INFO: renamed from: h */
        public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(list.get(i10).mo27057z(j10));
            }
            return interfaceC20514d0.mo9770G0(C4287a.m6453h(j10), C4287a.m6452g(j10), C10086y.f36820a, new C5516B0(arrayList, 2));
        }
    }

    static {
        C10085x c10085x = C10085x.f36819a;
        f35048a = new Pair<>(c10085x, c10085x);
    }

    /* JADX INFO: renamed from: a */
    public static final void m14024a(C25672c c25672c, List<C25672c.d<InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>>> list, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1794596951);
        int i11 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31809O(c25672c) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                C25672c.d<InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>> dVar = list.get(i12);
                InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> interfaceC21238q = dVar.f88275a;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = a.f35049a;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                interfaceC21238q.invoke(c25672c.subSequence(dVar.f88276b, dVar.f88277c).f88265b, c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(true);
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8106c(i10, 1, c25672c, list);
        }
    }
}
