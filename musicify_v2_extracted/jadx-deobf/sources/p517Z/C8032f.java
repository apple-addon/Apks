package p517Z;

import p155H4.C1894b;
import p212K.C2950E0;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p920w0.C23889D3;
import p921w1.C24271l;
import p964y1.EnumC25271a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Z.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8032f implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, InterfaceC4280i> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23889D3 f27866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC25271a f27867b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f27868c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24271l f27869d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a f27870e;

    public C8032f(InterfaceC21222a interfaceC21222a, C23889D3 c23889d3, C24271l c24271l, EnumC25271a enumC25271a, boolean z10) {
        this.f27866a = c23889d3;
        this.f27867b = enumC25271a;
        this.f27868c = z10;
        this.f27869d = c24271l;
        this.f27870e = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21238q
    public final InterfaceC4280i invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        interfaceC25604n2.mo31810P(-1525724089);
        Object objMo31795A = interfaceC25604n2.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = C1894b.m3197b(interfaceC25604n2);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
        InterfaceC4280i interfaceC4280iMo6436d1 = C2950E0.m4784a(InterfaceC4280i.a.f14547a, interfaceC4709k, this.f27866a).mo6436d1(new C8036j(this.f27867b, interfaceC4709k, null, this.f27868c, this.f27869d, this.f27870e));
        interfaceC25604n2.mo31804J();
        return interfaceC4280iMo6436d1;
    }
}
