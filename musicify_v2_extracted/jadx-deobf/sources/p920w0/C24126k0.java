package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p438V0.C7017y;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24126k0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f81105a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f81106b;

    public C24126k0(long j10, C1852h c1852h) {
        this.f81105a = j10;
        this.f81106b = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C25520F.m31681a(C24215w0.f81714a.mo31680b(new C7017y(this.f81105a)), this.f81106b, interfaceC25604n2, 8);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
