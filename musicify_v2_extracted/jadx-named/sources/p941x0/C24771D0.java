package p941x0;

import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: x0.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24771D0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f84326a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25665X f84327b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f84328c;

    public C24771D0(long j10, C25665X c25665x, C1852h c1852h) {
        this.f84326a = j10;
        this.f84327b = c25665x;
        this.f84328c = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C24777G0.m30851b(this.f84326a, this.f84327b, this.f84328c, interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
