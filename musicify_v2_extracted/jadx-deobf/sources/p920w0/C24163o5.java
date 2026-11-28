package p920w0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p151H0.C1852h;
import p212K.C2965M;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p335Q.InterfaceC4709k;
import p371Re.C5173M;
import p377S.C5605l;
import p438V0.InterfaceC6991f0;
import p517Z.C8029c;
import p757m1.C20535o;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.o5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24163o5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f81370a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC6991f0 f81371b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f81372c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f81373d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2965M f81374e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f81375f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC4709k f81376g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f81377h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21222a<Unit> f81378j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f81379k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1852h f81380l;

    public C24163o5(InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0, long j10, float f10, C2965M c2965m, boolean z10, InterfaceC4709k interfaceC4709k, boolean z11, InterfaceC21222a interfaceC21222a, float f11, C1852h c1852h) {
        this.f81370a = interfaceC4280i;
        this.f81371b = interfaceC6991f0;
        this.f81372c = j10;
        this.f81373d = f10;
        this.f81374e = c2965m;
        this.f81375f = z10;
        this.f81376g = interfaceC4709k;
        this.f81377h = z11;
        this.f81378j = interfaceC21222a;
        this.f81379k = f11;
        this.f81380l = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C20535o c20535o = C24019W1.f80494a;
            InterfaceC4280i interfaceC4280iM7510c = C5173M.m7510c(C8029c.m10558a(C24147m5.m30404d(this.f81370a.mo6436d1(C24128k2.f81118a), this.f81371b, C24147m5.m30405e(this.f81372c, this.f81373d, interfaceC25604n2), this.f81374e, ((InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h)).mo6312A1(this.f81379k)), this.f81375f, this.f81376g, C23882C3.m30275a(0.0f, 7, 0L, false), this.f81377h, null, this.f81378j));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM7510c, interfaceC25604n2);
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
            this.f81380l.invoke(interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
