package p930wa;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: wa.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24640w0 {
    /* JADX INFO: renamed from: a */
    public static final void m30678a(final int i10, final InterfaceC4280i interfaceC4280i, final String str, String str2, InterfaceC25604n interfaceC25604n) {
        C25613q c25613q;
        int i11;
        boolean z10;
        C25613q c25613q2;
        final String str3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-646774177);
        int i12 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128);
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str3 = str2;
            c25613q2 = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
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
            c25613qMo31819i.mo31810P(-1177245604);
            if (str != null) {
                i11 = i12;
                z10 = false;
                C23995S5.m30325b(str, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, (i12 >> 3) & 14, 0, 131066);
                c25613q = c25613qMo31819i;
            } else {
                c25613q = c25613qMo31819i;
                i11 = i12;
                z10 = false;
            }
            c25613q.m31917Y(z10);
            c25613q.mo31810P(-1177237625);
            if (str2 != null) {
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(InterfaceC4280i.a.f14547a, 0.0f, C24642x0.f84037a, 0.0f, 0.0f, 13);
                C25665X c25665xM24823d = ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613q);
                C25613q c25613q3 = c25613q;
                str3 = str2;
                C23995S5.m30325b(str3, interfaceC4280iM8152j, ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613q3, ((i11 >> 6) & 14) | 48, 0, 131064);
                c25613q2 = c25613q3;
            } else {
                c25613q2 = c25613q;
                str3 = str2;
            }
            c25613q2.m31917Y(z10);
            c25613q2.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, interfaceC4280i, str, str3) { // from class: wa.v0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4280i f84028a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f84029b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f84030c;

                {
                    this.f84028a = interfaceC4280i;
                    this.f84029b = str;
                    this.f84030c = str3;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str4 = this.f84029b;
                    String str5 = this.f84030c;
                    C24640w0.m30678a(iM16738m, this.f84028a, str4, str5, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
