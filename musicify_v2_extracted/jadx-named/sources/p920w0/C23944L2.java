package p920w0;

import bb.C9908b;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p155H4.C1894b;
import p279N5.C3880e0;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5605l;
import p477X.C7543f;
import p477X.C7544g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21390G0;
import p921w1.C24249H;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: w0.L2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23944L2 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24154n4 f80125a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f80126b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4052G f80127c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f80128d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f80129e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f80130f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f80131g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f80132h;

    /* JADX INFO: renamed from: w0.L2$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f80133a;

        static {
            int[] iArr = new int[EnumC24162o4.values().length];
            try {
                iArr[EnumC24162o4.Expanded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC24162o4.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f80133a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C23944L2(C24154n4 c24154n4, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC4052G interfaceC4052G, boolean z10, String str, String str2, String str3, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        this.f80125a = c24154n4;
        this.f80126b = interfaceC21222a;
        this.f80127c = interfaceC4052G;
        this.f80128d = z10;
        this.f80129e = str;
        this.f80130f = str2;
        this.f80131g = str3;
        this.f80132h = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            final C24154n4 c24154n4 = this.f80125a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c24154n4);
            InterfaceC21222a<Unit> interfaceC21222a = this.f80126b;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21222a);
            InterfaceC4052G interfaceC4052G = this.f80127c;
            boolean zMo31797C = zMo31809O2 | interfaceC25604n2.mo31797C(interfaceC4052G);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C3880e0(c24154n4, interfaceC21222a, interfaceC4052G, 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            final InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
            InterfaceC4280i interfaceC4280iM6433a = C4279h.m6433a(aVar, C21390G0.f69483a, new InterfaceC21238q() { // from class: K.Q
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC4709k interfaceC4709k;
                    InterfaceC25604n interfaceC25604n3 = (InterfaceC25604n) obj2;
                    ((Integer) obj3).getClass();
                    interfaceC25604n3.mo31810P(-756081143);
                    InterfaceC2944B0 interfaceC2944B0 = (InterfaceC2944B0) interfaceC25604n3.mo31835y(C2950E0.f9550a);
                    if (interfaceC2944B0 instanceof InterfaceC2958I0) {
                        interfaceC25604n3.mo31810P(-1604682242);
                        interfaceC25604n3.mo31804J();
                        interfaceC4709k = null;
                    } else {
                        interfaceC25604n3.mo31810P(-1604549624);
                        Object objMo31795A2 = interfaceC25604n3.mo31795A();
                        if (objMo31795A2 == InterfaceC25604n.a.f87992a) {
                            objMo31795A2 = C1894b.m3197b(interfaceC25604n3);
                        }
                        interfaceC4709k = (InterfaceC4709k) objMo31795A2;
                        interfaceC25604n3.mo31804J();
                    }
                    InterfaceC4280i interfaceC4280iM4799a = C2980U.m4799a(InterfaceC4280i.a.f14547a, interfaceC4709k, interfaceC2944B0, true, null, interfaceC21222a2);
                    interfaceC25604n3.mo31804J();
                    return interfaceC4280iM4799a;
                }
            });
            boolean zMo31813c = interfaceC25604n2.mo31813c(this.f80128d) | interfaceC25604n2.mo31809O(c24154n4) | interfaceC25604n2.mo31809O(this.f80129e) | interfaceC25604n2.mo31809O(interfaceC21222a) | interfaceC25604n2.mo31809O(this.f80130f) | interfaceC25604n2.mo31797C(interfaceC4052G) | interfaceC25604n2.mo31809O(this.f80131g);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31813c || objMo31795A2 == c26305a) {
                final String str = this.f80130f;
                final String str2 = this.f80131g;
                final boolean z10 = this.f80128d;
                final String str3 = this.f80129e;
                final InterfaceC21222a<Unit> interfaceC21222a3 = this.f80126b;
                final InterfaceC4052G interfaceC4052G2 = this.f80127c;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: w0.G2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                        if (z10) {
                            C9908b c9908b = new C9908b(interfaceC21222a3, 7);
                            InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                            interfaceC24253L.mo11527d(C24275p.f81999v, new C24260a(str3, c9908b));
                            C24154n4 c24154n5 = c24154n4;
                            EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n5.f81236d.f84562g.getValue();
                            EnumC24162o4 enumC24162o5 = EnumC24162o4.PartiallyExpanded;
                            InterfaceC4052G interfaceC4052G3 = interfaceC4052G2;
                            if (enumC24162o4 == enumC24162o5) {
                                interfaceC24253L.mo11527d(C24275p.f81997t, new C24260a(str, new C7543f(c24154n5, interfaceC4052G3, c24154n5, 2)));
                            } else if (c24154n5.f81236d.m30891e().mo30881f(enumC24162o5)) {
                                interfaceC24253L.mo11527d(C24275p.f81998u, new C24260a(str2, new C7544g(c24154n5, 4, interfaceC4052G3)));
                            }
                        }
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(interfaceC21233l);
                objMo31795A2 = interfaceC21233l;
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM6433a, true, (InterfaceC21233l) objMo31795A2);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM30493b, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            this.f80132h.invoke(interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
