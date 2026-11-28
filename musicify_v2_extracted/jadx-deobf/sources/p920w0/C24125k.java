package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p963y0.C25259o;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24125k implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f81095a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f81096b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC6991f0 f81097c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f81098d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f81099e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f81100f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long f81101g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ long f81102h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f81103j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1852h f81104k;

    public C24125k(InterfaceC21237p interfaceC21237p, C1852h c1852h, InterfaceC6991f0 interfaceC6991f0, long j10, float f10, long j11, long j12, long j13, InterfaceC21237p interfaceC21237p2, C1852h c1852h2) {
        this.f81095a = interfaceC21237p;
        this.f81096b = c1852h;
        this.f81097c = interfaceC6991f0;
        this.f81098d = j10;
        this.f81099e = f10;
        this.f81100f = j11;
        this.f81101g = j12;
        this.f81102h = j13;
        this.f81103j = interfaceC21237p2;
        this.f81104k = c1852h2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C24133l.m30389a(C1853i.m3073c(1367541877, true, new C24117j(this.f81103j, this.f81104k), interfaceC25604n2), null, this.f81095a, this.f81096b, this.f81097c, this.f81098d, this.f81099e, C24173q0.m30426e(C25259o.f86547a, interfaceC25604n2), this.f81100f, this.f81101g, this.f81102h, interfaceC25604n2, 6);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
