package p449Vb;

import ai.C8537n;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p214K1.C3070b;
import p214K1.C3071c;
import p214K1.InterfaceC3079k;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.AbstractC6987d0;
import p438V0.AbstractC7014v;
import p438V0.C6997i0;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25645C;
import p985z1.C25646D;
import p985z1.C25654L;
import p985z1.C25665X;
import p985z1.C25694y;

/* JADX INFO: renamed from: Vb.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7128d0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Integer f24202a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f24203b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f24204c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f24205d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f24206e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f24207f;

    public C7128d0(Integer num, boolean z10, String str, String str2, boolean z11, String str3) {
        this.f24202a = num;
        this.f24203b = z10;
        this.f24204c = str;
        this.f24205d = str2;
        this.f24206e = z11;
        this.f24207f = str3;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        InterfaceC4280i.a aVar;
        C7128d0 c7128d0;
        boolean z10;
        InterfaceC25604n interfaceC25604n2;
        long j10;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            interfaceC25604n3.mo31810P(-260037569);
            C5620q c5620q = C5620q.f19077a;
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            Integer num2 = this.f24202a;
            if (num2 != null) {
                long j11 = ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36216z;
                interfaceC25604n3.mo31810P(-260034364);
                Object objMo31795A = interfaceC25604n3.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = AbstractC7014v.a.m9465h(new Pair[]{new Pair(Float.valueOf(0.5f), new C7017y(j11)), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.m9469b(j11, 0.2f)))}, 0.0f, 0.0f, 14);
                    interfaceC25604n3.mo31830t(objMo31795A);
                }
                AbstractC7014v abstractC7014v = (AbstractC7014v) objMo31795A;
                interfaceC25604n3.mo31804J();
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36242F.m24822c(interfaceC25604n3).m24823d(interfaceC25604n3);
                C25654L c25654l = c25665xM24823d.f88249a;
                float alpha = c25654l.f88198a.getAlpha();
                C25694y c25694y = c25665xM24823d.f88250b;
                int i11 = c25694y.f88338a;
                C25646D c25646d = c25665xM24823d.f88251c;
                C25645C c25645c = c25646d != null ? c25646d.f88154a : null;
                InterfaceC3079k c3070b = InterfaceC3079k.a.f9992a;
                if (abstractC7014v == null) {
                    j10 = j11;
                } else if (abstractC7014v instanceof C6997i0) {
                    j10 = j11;
                    long jM952k = C0514b.m952k(((C6997i0) abstractC7014v).f23578a, alpha);
                    if (jM952k != 16) {
                        c3070b = new C3071c(jM952k);
                    }
                } else {
                    j10 = j11;
                    if (!(abstractC7014v instanceof AbstractC6987d0)) {
                        throw new C8537n();
                    }
                    c3070b = new C3070b((AbstractC6987d0) abstractC7014v, alpha);
                }
                C25665X c25665x = new C25665X(new C25654L(c3070b, c25654l.f88199b, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, c25654l.f88203f, c25654l.f88204g, c25654l.f88205h, c25654l.f88206i, c25654l.f88207j, c25654l.f88208k, c25654l.f88209l, c25654l.f88210m, c25654l.f88211n, c25645c, c25654l.f88213p), new C25694y(i11, c25694y.f88339b, c25694y.f88340c, c25694y.f88341d, c25646d != null ? c25646d.f88155b : null, c25694y.f88343f, c25694y.f88344g, c25694y.f88345h, c25694y.f88346i), c25646d);
                String str = NumberFormat.getInstance(Locale.getDefault()).format(num2);
                InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(C5550O0.m8152j(aVar2, C7132f0.f24221b, C7132f0.f24220a, 0.0f, 0.0f, 12), InterfaceC4274c.a.f14520a);
                C19981l.m26522d(str);
                aVar = aVar2;
                i10 = 2;
                C23995S5.m30325b(str, interfaceC4280iMo8226a, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x, interfaceC25604n3, 0, 0, 131064);
                interfaceC25604n3 = interfaceC25604n3;
            } else {
                i10 = 2;
                aVar = aVar2;
            }
            interfaceC25604n3.mo31804J();
            InterfaceC4280i interfaceC4280iMo8226a2 = c5620q.mo8226a(C5589f1.m8194e(C5550O0.m8148f(aVar, C7132f0.f24221b), 1.0f), InterfaceC4274c.a.f14526g);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, this.f24203b ? InterfaceC4274c.a.f14533n : InterfaceC4274c.a.f14532m, interfaceC25604n3, 0);
            int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo8226a2, interfaceC25604n3);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n3.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n3.mo31801G();
            if (interfaceC25604n3.mo31817g()) {
                interfaceC25604n3.mo31802H(aVar3);
            } else {
                interfaceC25604n3.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
            C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
            interfaceC25604n3.mo31810P(-1562856263);
            String str2 = this.f24204c;
            if (str2 != null) {
                InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
                c7128d0 = this;
                C23995S5.m30325b(str2, null, ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36267u.m24823d(interfaceC25604n3), interfaceC25604n4, 0, 24960, 110586);
                interfaceC25604n3 = interfaceC25604n4;
            } else {
                c7128d0 = this;
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(-1562843408);
            String str3 = c7128d0.f24205d;
            boolean z11 = c7128d0.f24206e;
            if (str3 != null) {
                InterfaceC25604n interfaceC25604n5 = interfaceC25604n3;
                z10 = z11;
                C23995S5.m30325b(str3, null, ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, z11 ? i10 : 1, false, z11 ? 1 : Integer.MAX_VALUE, 0, null, ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36269w.m24823d(interfaceC25604n3), interfaceC25604n5, 0, 0, 110586);
                interfaceC25604n3 = interfaceC25604n5;
            } else {
                z10 = z11;
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(-1562827856);
            String str4 = c7128d0.f24207f;
            if (str4 != null) {
                InterfaceC25604n interfaceC25604n6 = interfaceC25604n3;
                C23995S5.m30325b(str4, null, ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, z10 ? i10 : 1, false, z10 ? 1 : Integer.MAX_VALUE, 0, null, ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36269w.m24823d(interfaceC25604n3), interfaceC25604n6, 0, 0, 110586);
                interfaceC25604n2 = interfaceC25604n6;
            } else {
                interfaceC25604n2 = interfaceC25604n3;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
