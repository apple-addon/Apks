package p558b0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p089E1.C0953M;
import p151H0.C1853i;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4294h;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5863F5;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21340j;
import p807p0.InterfaceC21356r;
import p808p1.C21390G0;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9680g {

    /* JADX INFO: renamed from: a */
    public static final float f35037a;

    /* JADX INFO: renamed from: b */
    public static final float f35038b;

    static {
        float f10 = 25;
        f35037a = f10;
        f35038b = (f10 * 2.0f) / 2.4142137f;
    }

    /* JADX INFO: renamed from: a */
    public static final void m14022a(final InterfaceC21356r interfaceC21356r, final InterfaceC4280i interfaceC4280i, final long j10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1776202187);
        int i12 = (c25613qMo31819i.mo31809O(interfaceC21356r) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16);
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= ((i11 & 4) == 0 && c25613qMo31819i.mo31816f(j10)) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else if ((i11 & 4) != 0) {
                i12 &= -897;
                j10 = 9205357640488583168L;
            }
            c25613qMo31819i.m31918Z();
            int i13 = i12 & 14;
            boolean z10 = i13 == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5863F5(interfaceC21356r, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i, false, (InterfaceC21233l) objMo31795A);
            C21340j.m28088a(interfaceC21356r, InterfaceC4274c.a.f14521b, C1853i.m3073c(-1653527038, true, new InterfaceC21237p() { // from class: b0.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        long j11 = j10;
                        InterfaceC4280i interfaceC4280i2 = interfaceC4280iM30493b;
                        if (j11 != 9205357640488583168L) {
                            interfaceC25604n2.mo31810P(-1244013944);
                            InterfaceC4280i interfaceC4280iM8202m = C5589f1.m8202m(interfaceC4280i2, C4294h.m6477c(j11), C4294h.m6476b(j11), 0.0f, 0.0f, 12);
                            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14521b, false);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8202m, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C9680g.m14023b(null, interfaceC25604n2, 0, 1);
                            interfaceC25604n2.mo31831u();
                            interfaceC25604n2.mo31804J();
                        } else {
                            interfaceC25604n2.mo31810P(-1243644858);
                            C9680g.m14023b(interfaceC4280i2, interfaceC25604n2, 0, 0);
                            interfaceC25604n2.mo31804J();
                        }
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, i13 | C13449BR.textColorOverride);
        } else {
            c25613qMo31819i.mo31803I();
        }
        final long j11 = j10;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.c
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j12 = j11;
                    C9680g.m14022a(interfaceC21356r, interfaceC4280i, j12, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14023b(final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(694251107);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & 3) != 2)) {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            C0953M.m1662c(C4279h.m6433a(C5589f1.m8205p(interfaceC4280i, f35038b, f35037a), C21390G0.f69483a, new C9674e()), c25613qMo31819i);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, i11, interfaceC4280i) { // from class: b0.d

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4280i f35014a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f35015b;

                {
                    this.f35014a = interfaceC4280i;
                    this.f35015b = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C9680g.m14023b(this.f35014a, (InterfaceC25604n) obj, iM16738m, this.f35015b);
                    return Unit.f64582a;
                }
            };
        }
    }
}
