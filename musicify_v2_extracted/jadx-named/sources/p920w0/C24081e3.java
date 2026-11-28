package p920w0;

import kotlin.Unit;
import p000A.C0002c;
import p151H0.C1852h;
import p151H0.C1853i;
import p335Q.InterfaceC4709k;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.e3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24081e3 implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f80896a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f80897b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0002c f80898c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4709k f80899d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f80900e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24206u5 f80901f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC6991f0 f80902g;

    public C24081e3(String str, boolean z10, C0002c c0002c, InterfaceC4709k interfaceC4709k, C1852h c1852h, C24206u5 c24206u5, InterfaceC6991f0 interfaceC6991f0) {
        this.f80896a = str;
        this.f80897b = z10;
        this.f80898c = c0002c;
        this.f80899d = interfaceC4709k;
        this.f80900e = c1852h;
        this.f80901f = c24206u5;
        this.f80902g = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p2 = interfaceC21237p;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31797C(interfaceC21237p2) ? 4 : 2;
        }
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C24034Y2 c24034y2 = C24034Y2.f80582a;
            C24206u5 c24206u5 = this.f80901f;
            InterfaceC6991f0 interfaceC6991f0 = this.f80902g;
            boolean z10 = this.f80897b;
            InterfaceC4709k interfaceC4709k = this.f80899d;
            c24034y2.m30357b(this.f80896a, interfaceC21237p2, z10, false, this.f80898c, interfaceC4709k, false, null, this.f80900e, null, c24206u5, null, C1853i.m3073c(-656940872, true, new C24073d3(z10, interfaceC4709k, c24206u5, interfaceC6991f0), interfaceC25604n2), interfaceC25604n2, (iIntValue << 3) & 112);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
