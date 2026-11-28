package Z;

import K.E0;
import p308oi.q;
import p446w0.D3;
import p447w1.C6557l;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements q<O0.i, InterfaceC6988n, Integer, O0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D3 f27467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f27468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f27469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C6557l f27470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f27471e;

    public b(D3 d10, boolean z10, boolean z11, C6557l c6557l, p308oi.a aVar) {
        this.f27467a = d10;
        this.f27468b = z10;
        this.f27469c = z11;
        this.f27470d = c6557l;
        this.f27471e = aVar;
    }

    @Override // p308oi.q
    public final O0.i invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        interfaceC6988n2.P(-1525724089);
        Object objA = interfaceC6988n2.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = H4.b.b(interfaceC6988n2);
        }
        Q.k kVar = (Q.k) objA;
        O0.i iVarD1 = E0.a(O0.i.a.f14365a, kVar, this.f27467a).d1(new a(this.f27468b, kVar, null, false, this.f27469c, this.f27470d, this.f27471e));
        interfaceC6988n2.J();
        return iVarD1;
    }
}
