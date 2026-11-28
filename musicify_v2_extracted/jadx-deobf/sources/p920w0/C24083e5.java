package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p803oi.InterfaceC21237p;
import p963y0.C25236O;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.e5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24083e5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f80905a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f80906b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f80907c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f80908d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f80909e;

    public C24083e5(C1852h c1852h, C1852h c1852h2, C1852h c1852h3, long j10, long j11) {
        this.f80905a = c1852h;
        this.f80906b = c1852h2;
        this.f80907c = c1852h3;
        this.f80908d = j10;
        this.f80909e = j11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C25520F.m31681a(C23995S5.f80362a.mo31680b(C24164o6.m30413a(C25236O.f86185h, interfaceC25604n2)), C1853i.m3073c(969655473, true, new C24075d5(this.f80905a, this.f80906b, this.f80907c, C24164o6.m30413a(C25236O.f86179b, interfaceC25604n2), this.f80908d, this.f80909e), interfaceC25604n2), interfaceC25604n2, 56);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
