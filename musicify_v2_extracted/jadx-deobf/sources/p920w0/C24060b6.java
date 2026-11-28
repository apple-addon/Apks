package p920w0;

import p170I.C2046C0;
import p170I.C2072P0;
import p170I.C2079T0;
import p170I.C2118i1;
import p170I.InterfaceC2049E;
import p294O0.InterfaceC4280i;
import p438V0.C6966L;
import p803oi.InterfaceC21238q;
import p963y0.EnumC25222A;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.b6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24060b6 implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, InterfaceC4280i> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0<Boolean> f80761a;

    public C24060b6(C2046C0<Boolean> c2046c0) {
        this.f80761a = c2046c0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final InterfaceC4280i invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        interfaceC25604n2.mo31810P(-1498516085);
        InterfaceC2049E interfaceC2049EM30346b = C24006U2.m30346b(EnumC25222A.FastSpatial, interfaceC25604n2);
        InterfaceC2049E interfaceC2049EM30346b2 = C24006U2.m30346b(EnumC25222A.FastEffects, interfaceC25604n2);
        C2079T0 c2079t0 = C2118i1.f6833a;
        C2046C0<Boolean> c2046c0 = this.f80761a;
        boolean zBooleanValue = ((Boolean) c2046c0.f6622a.f6777b.getValue()).booleanValue();
        interfaceC25604n2.mo31810P(-1553362193);
        float f10 = zBooleanValue ? 1.0f : 0.8f;
        interfaceC25604n2.mo31804J();
        Float fValueOf = Float.valueOf(f10);
        C25512C0 c25512c0 = c2046c0.f6625d;
        boolean zBooleanValue2 = ((Boolean) c25512c0.getValue()).booleanValue();
        interfaceC25604n2.mo31810P(-1553362193);
        float f11 = zBooleanValue2 ? 1.0f : 0.8f;
        interfaceC25604n2.mo31804J();
        Float fValueOf2 = Float.valueOf(f11);
        c2046c0.m3398e();
        interfaceC25604n2.mo31810P(386845748);
        interfaceC25604n2.mo31804J();
        C2046C0.d dVarM3420c = C2072P0.m3420c(c2046c0, fValueOf, fValueOf2, interfaceC2049EM30346b, c2079t0, interfaceC25604n2, 196608);
        boolean zBooleanValue3 = ((Boolean) c2046c0.f6622a.f6777b.getValue()).booleanValue();
        interfaceC25604n2.mo31810P(2073045083);
        float f12 = zBooleanValue3 ? 1.0f : 0.0f;
        interfaceC25604n2.mo31804J();
        Float fValueOf3 = Float.valueOf(f12);
        boolean zBooleanValue4 = ((Boolean) c25512c0.getValue()).booleanValue();
        interfaceC25604n2.mo31810P(2073045083);
        float f13 = zBooleanValue4 ? 1.0f : 0.0f;
        interfaceC25604n2.mo31804J();
        Float fValueOf4 = Float.valueOf(f13);
        c2046c0.m3398e();
        interfaceC25604n2.mo31810P(-281714272);
        interfaceC25604n2.mo31804J();
        InterfaceC4280i interfaceC4280iM9337b = C6966L.m9337b(interfaceC4280i2, ((Number) dVarM3420c.f6649h.getValue()).floatValue(), ((Number) dVarM3420c.f6649h.getValue()).floatValue(), ((Number) C2072P0.m3420c(c2046c0, fValueOf3, fValueOf4, interfaceC2049EM30346b2, c2079t0, interfaceC25604n2, 196608).f6649h.getValue()).floatValue(), 0.0f, null, 131064);
        interfaceC25604n2.mo31804J();
        return interfaceC4280iM9337b;
    }
}
