package p941x0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p150H.C1787a;
import p151H0.C1852h;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p377S.C5559T0;
import p377S.C5605l;
import p378S0.C5662l;
import p419U0.C6546f;
import p478X0.C7564a;
import p478X0.InterfaceC7566c;
import p757m1.C20464D;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p920w0.AbstractC23933J5;
import p920w0.C24121j3;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: x0.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24844w0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<C6546f> f84571a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC23933J5.b f84572b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5559T0 f84573c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f84574d;

    public C24844w0(InterfaceC25623t0 interfaceC25623t0, AbstractC23933J5.b bVar, C5559T0 c5559t0, C1852h c1852h) {
        this.f84571a = interfaceC25623t0;
        this.f84572b = bVar;
        this.f84573c = c5559t0;
        this.f84574d = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i interfaceC4280iM27011b = C20464D.m27011b(InterfaceC4280i.a.f14547a, "Container");
            final C24842v0 c24842v0 = new C24842v0(this.f84571a, InterfaceC25623t0.class, "value", "getValue()Ljava/lang/Object;", 0);
            final InterfaceC4274c.b bVarM30855f = C24777G0.m30855f(this.f84572b);
            float f10 = C24121j3.f81087a;
            final C5559T0 c5559t0 = this.f84573c;
            InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM27011b, new InterfaceC21233l() { // from class: w0.b3
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj;
                    long j10 = ((C6546f) c24842v0.get()).f22033a;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                    if (fIntBitsToFloat > 0.0f) {
                        float fMo6312A1 = interfaceC7566c.mo6312A1(C24121j3.f81087a);
                        EnumC4300n layoutDirection = interfaceC7566c.getLayoutDirection();
                        C5559T0 c5559t1 = c5559t0;
                        float fMo6312A2 = interfaceC7566c.mo6312A1(c5559t1.mo8155c(layoutDirection));
                        float fMo6429a = bVarM30855f.mo6429a(C22829a.m29134b(fIntBitsToFloat), C22829a.m29134b((Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)) - fMo6312A2) - interfaceC7566c.mo6312A1(c5559t1.mo8154b(interfaceC7566c.getLayoutDirection()))), interfaceC7566c.getLayoutDirection()) + fMo6312A2;
                        float f11 = 2;
                        float f12 = fIntBitsToFloat / f11;
                        float f13 = fMo6429a + f12;
                        float f14 = (f13 - f12) - fMo6312A1;
                        float f15 = f14 < 0.0f ? 0.0f : f14;
                        float f16 = f13 + f12 + fMo6312A1;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32));
                        float f17 = f16 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f16;
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                        float f18 = (-fIntBitsToFloat3) / f11;
                        float f19 = fIntBitsToFloat3 / f11;
                        C7564a.b bVarMo10004E1 = interfaceC7566c.mo10004E1();
                        long jM10022d = bVarMo10004E1.m10022d();
                        bVarMo10004E1.m10019a().save();
                        try {
                            bVarMo10004E1.f25717a.m10032g(f15, f18, f17, f19, 0);
                            interfaceC7566c.mo10035Z1();
                        } finally {
                            C1787a.m3023i(bVarMo10004E1, jM10022d);
                        }
                    } else {
                        interfaceC7566c.mo10035Z1();
                    }
                    return Unit.f64582a;
                }
            });
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8258c, interfaceC25604n2);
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
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            this.f84574d.invoke(interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
