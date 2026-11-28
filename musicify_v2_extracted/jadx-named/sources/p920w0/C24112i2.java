package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p438V0.C7017y;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.i2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24112i2 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f81036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24056b2 f81037b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f81038c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f81039d;

    public C24112i2(C1852h c1852h, C24056b2 c24056b2, boolean z10, C1852h c1852h2) {
        this.f81036a = c1852h;
        this.f81037b = c24056b2;
        this.f81038c = z10;
        this.f81039d = c1852h2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            boolean z10 = this.f81038c;
            C24056b2 c24056b2 = this.f81037b;
            C1852h c1852h = this.f81036a;
            if (c1852h != null) {
                interfaceC25604n2.mo31810P(-864613220);
                C25520F.m31681a(C24215w0.f81714a.mo31680b(new C7017y(z10 ? c24056b2.f80736b : c24056b2.f80739e)), C1853i.m3073c(1241781204, true, new C24096g2(c1852h), interfaceC25604n2), interfaceC25604n2, 56);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-864293207);
                interfaceC25604n2.mo31804J();
            }
            C25520F.m31681a(C24215w0.f81714a.mo31680b(new C7017y(z10 ? c24056b2.f80735a : c24056b2.f80738d)), C1853i.m3073c(-893579015, true, new C24104h2(c1852h, this.f81039d), interfaceC25604n2), interfaceC25604n2, 56);
            interfaceC25604n2.mo31810P(-863072055);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
