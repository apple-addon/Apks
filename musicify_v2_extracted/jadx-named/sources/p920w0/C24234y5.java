package p920w0;

import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.y5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24234y5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f81830a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f81831b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4709k f81832c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24206u5 f81833d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC6991f0 f81834e;

    public C24234y5(boolean z10, boolean z11, InterfaceC4709k interfaceC4709k, C24206u5 c24206u5, InterfaceC6991f0 interfaceC6991f0) {
        this.f81830a = z10;
        this.f81831b = z11;
        this.f81832c = interfaceC4709k;
        this.f81833d = c24206u5;
        this.f81834e = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C23877B5.f79771a.m30268a(this.f81830a, this.f81831b, this.f81832c, InterfaceC4280i.a.f14547a, this.f81833d, this.f81834e, C23877B5.f79775e, C23877B5.f79774d, interfaceC25604n2, 114822144, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
