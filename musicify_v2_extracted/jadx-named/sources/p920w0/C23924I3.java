package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p941x0.C24816i0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.I3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23924I3 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f80057a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f80058b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f80059c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f80060d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f80061e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24816i0 f80062f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1852h f80063g;

    public C23924I3(int i10, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C1852h c1852h4, C24816i0 c24816i0, C1852h c1852h5) {
        this.f80057a = i10;
        this.f80058b = c1852h;
        this.f80059c = c1852h2;
        this.f80060d = c1852h3;
        this.f80061e = c1852h4;
        this.f80062f = c24816i0;
        this.f80063g = c1852h5;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C23973P3.m30319b(this.f80057a, this.f80058b, this.f80059c, this.f80060d, this.f80061e, this.f80062f, this.f80063g, interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
