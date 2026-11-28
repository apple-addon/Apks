package p377S;

import bi.C10086y;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import p108F.C1184K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5605l {

    /* JADX INFO: renamed from: a */
    public static final C1184K<InterfaceC4274c, InterfaceC20508a0> f19039a = m8224c(true);

    /* JADX INFO: renamed from: b */
    public static final C1184K<InterfaceC4274c, InterfaceC20508a0> f19040b = m8224c(false);

    /* JADX INFO: renamed from: c */
    public static final C5614o f19041c = new C5614o(InterfaceC4274c.a.f14520a, false);

    /* JADX INFO: renamed from: d */
    public static final a f19042d = a.f19043a;

    /* JADX INFO: renamed from: S.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20508a0 {

        /* JADX INFO: renamed from: a */
        public static final a f19043a = new a();

        @Override // p757m1.InterfaceC20508a0
        /* JADX INFO: renamed from: h */
        public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
            return interfaceC20514d0.mo9770G0(C4287a.m6455j(j10), C4287a.m6454i(j10), C10086y.f36820a, new C5602k(0));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8222a(final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-211209833);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(f19042d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: S.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C5605l.m8222a(interfaceC4280i, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8223b(AbstractC20556y0.a aVar, AbstractC20556y0 abstractC20556y0, InterfaceC20506Z interfaceC20506Z, EnumC4300n enumC4300n, int i10, int i11, InterfaceC4274c interfaceC4274c) {
        C4276e c4276e;
        Object objMo27064d = interfaceC20506Z.mo27064d();
        C5596i c5596i = objMo27064d instanceof C5596i ? (C5596i) objMo27064d : null;
        AbstractC20556y0.a.m27087j(aVar, abstractC20556y0, ((c5596i == null || (c4276e = c5596i.f19021L) == null) ? interfaceC4274c : c4276e).mo6428a((((long) abstractC20556y0.f66670a) << 32) | (((long) abstractC20556y0.f66671b) & 4294967295L), (((long) i10) << 32) | (((long) i11) & 4294967295L), enumC4300n));
    }

    /* JADX INFO: renamed from: c */
    public static final C1184K<InterfaceC4274c, InterfaceC20508a0> m8224c(boolean z10) {
        C1184K<InterfaceC4274c, InterfaceC20508a0> c1184k = new C1184K<>(9);
        C4276e c4276e = InterfaceC4274c.a.f14520a;
        c1184k.m2046m(c4276e, new C5614o(c4276e, z10));
        C4276e c4276e2 = InterfaceC4274c.a.f14521b;
        c1184k.m2046m(c4276e2, new C5614o(c4276e2, z10));
        C4276e c4276e3 = InterfaceC4274c.a.f14522c;
        c1184k.m2046m(c4276e3, new C5614o(c4276e3, z10));
        C4276e c4276e4 = InterfaceC4274c.a.f14523d;
        c1184k.m2046m(c4276e4, new C5614o(c4276e4, z10));
        C4276e c4276e5 = InterfaceC4274c.a.f14524e;
        c1184k.m2046m(c4276e5, new C5614o(c4276e5, z10));
        C4276e c4276e6 = InterfaceC4274c.a.f14525f;
        c1184k.m2046m(c4276e6, new C5614o(c4276e6, z10));
        C4276e c4276e7 = InterfaceC4274c.a.f14526g;
        c1184k.m2046m(c4276e7, new C5614o(c4276e7, z10));
        C4276e c4276e8 = InterfaceC4274c.a.f14527h;
        c1184k.m2046m(c4276e8, new C5614o(c4276e8, z10));
        C4276e c4276e9 = InterfaceC4274c.a.f14528i;
        c1184k.m2046m(c4276e9, new C5614o(c4276e9, z10));
        return c1184k;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20508a0 m8225d(InterfaceC4274c interfaceC4274c, boolean z10) {
        InterfaceC20508a0 interfaceC20508a0M2072d = (z10 ? f19039a : f19040b).m2072d(interfaceC4274c);
        return interfaceC20508a0M2072d == null ? new C5614o(interfaceC4274c, z10) : interfaceC20508a0M2072d;
    }
}
