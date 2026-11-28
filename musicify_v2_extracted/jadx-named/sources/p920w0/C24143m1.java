package p920w0;

import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p151H0.C1853i;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p418U.InterfaceC6518d;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p921w1.C24266g;
import p941x0.AbstractC24786M;
import p941x0.C24785L;
import p941x0.C24789P;
import p963y0.C25258n;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24143m1 implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC24786M f81188a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24789P f81189b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Long f81190c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Long f81191d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<Long, Unit> f81192e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24785L f81193f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC23914H0 f81194g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC24042Z3 f81195h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C23900F0 f81196j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List<C24266g> f81197k;

    /* JADX WARN: Multi-variable type inference failed */
    public C24143m1(AbstractC24786M abstractC24786M, C24789P c24789p, Long l, Long l10, InterfaceC21233l<? super Long, Unit> interfaceC21233l, C24785L c24785l, InterfaceC23914H0 interfaceC23914H0, InterfaceC24042Z3 interfaceC24042Z3, C23900F0 c23900f0, List<C24266g> list) {
        this.f81188a = abstractC24786M;
        this.f81189b = c24789p;
        this.f81190c = l;
        this.f81191d = l10;
        this.f81192e = interfaceC21233l;
        this.f81193f = c24785l;
        this.f81194g = interfaceC23914H0;
        this.f81195h = interfaceC24042Z3;
        this.f81196j = c23900f0;
        this.f81197k = list;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x017f  */
    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        int i10;
        C24050a4 c24050a4;
        Object c24050a5;
        InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            C24789P c24789pMo30872j = this.f81188a.mo30872j(this.f81189b, iIntValue);
            InterfaceC4280i interfaceC4280iMo8773d = interfaceC6518d2.mo8773d();
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo8773d, interfaceC25604n2);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C25665X c25665xM30413a = C24164o6.m30413a(C25258n.f86542v, interfaceC25604n2);
            List<C24266g> list = this.f81197k;
            C23900F0 c23900f0 = this.f81196j;
            InterfaceC23914H0 interfaceC23914H0 = this.f81194g;
            AbstractC24786M abstractC24786M = this.f81188a;
            C24135l1 c24135l1 = new C24135l1(interfaceC23914H0, c24789pMo30872j, abstractC24786M, list, c23900f0);
            AbstractC24786M abstractC24786M2 = abstractC24786M;
            C23995S5.m30324a(c25665xM30413a, C1853i.m3073c(-577031469, true, c24135l1, interfaceC25604n2), interfaceC25604n2, 48);
            Long l = this.f81190c;
            Long l10 = this.f81191d;
            if (l == null || l10 == null) {
                abstractC24786M2 = abstractC24786M2;
                l = l;
                c23900f0 = c23900f0;
                interfaceC25604n2.mo31810P(186488258);
                interfaceC25604n2.mo31804J();
                c24050a4 = null;
            } else {
                interfaceC25604n2.mo31810P(185956701);
                boolean zMo31809O = interfaceC25604n2.mo31809O(l) | interfaceC25604n2.mo31809O(l10);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C24785L c24785lMo30864b = abstractC24786M2.mo30864b(l.longValue());
                    C24785L c24785lMo30864b2 = abstractC24786M2.mo30864b(l10.longValue());
                    long j10 = c24789pMo30872j.f84402f;
                    long j11 = c24785lMo30864b.f84390d;
                    if (j11 <= j10) {
                        long j12 = c24785lMo30864b2.f84390d;
                        long j13 = c24789pMo30872j.f84401e;
                        if (j12 < j13) {
                            c24050a5 = null;
                        } else {
                            boolean z10 = j11 >= j13;
                            boolean z11 = j12 <= j10;
                            int i11 = c24789pMo30872j.f84400d;
                            int i12 = z10 ? (c24785lMo30864b.f84389c + i11) - 1 : i11;
                            int i13 = (i11 + (z11 ? c24785lMo30864b2.f84389c : c24789pMo30872j.f84399c)) - 1;
                            c24050a5 = new C24050a4((((long) (i12 % 7)) << 32) | (((long) (i12 / 7)) & 4294967295L), (((long) (i13 % 7)) << 32) | (((long) (i13 / 7)) & 4294967295L), z10, z11);
                        }
                    } else {
                        c24050a5 = null;
                    }
                    interfaceC25604n2.mo31830t(c24050a5);
                } else {
                    c24050a5 = objMo31795A;
                }
                interfaceC25604n2.mo31804J();
                c24050a4 = (C24050a4) c24050a5;
            }
            C24004U0.m30343f(c24789pMo30872j, this.f81192e, this.f81193f.f84390d, l, l10, c24050a4, interfaceC23914H0, this.f81195h, c23900f0, abstractC24786M2.f84391a, interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
