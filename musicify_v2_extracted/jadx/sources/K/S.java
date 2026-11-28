package K;

import p447w1.C6557l;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements p308oi.q<O0.i, InterfaceC6988n, Integer, O0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0 f9532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6557l f9534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f9535d;

    public S(B0 b10, boolean z10, C6557l c6557l, p308oi.a aVar) {
        this.f9532a = b10;
        this.f9533b = z10;
        this.f9534c = c6557l;
        this.f9535d = aVar;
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
        O0.i iVarD1 = E0.a(O0.i.a.f14365a, kVar, this.f9532a).d1(new O(kVar, null, false, this.f9533b, null, this.f9534c, this.f9535d));
        interfaceC6988n2.J();
        return iVarD1;
    }
}
