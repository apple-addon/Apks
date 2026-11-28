package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.d5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24075d5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f80858a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f80859b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f80860c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C25665X f80861d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f80862e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f80863f;

    public C24075d5(C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C25665X c25665x, long j10, long j11) {
        this.f80858a = c1852h;
        this.f80859b = c1852h2;
        this.f80860c = c1852h3;
        this.f80861d = c25665x;
        this.f80862e = j10;
        this.f80863f = j11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            interfaceC25604n2.mo31810P(-168976609);
            C24115i5.m30376a(this.f80859b, this.f80858a, this.f80860c, this.f80861d, this.f80862e, this.f80863f, interfaceC25604n2, 0);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
