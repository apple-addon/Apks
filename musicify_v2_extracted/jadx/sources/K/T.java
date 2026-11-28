package K;

import p446w0.D3;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T implements p308oi.q<O0.i, InterfaceC6988n, Integer, O0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D3 f9546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f9548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f9549d;

    public T(D3 d10, boolean z10, p308oi.a aVar, p308oi.a aVar2) {
        this.f9546a = d10;
        this.f9547b = z10;
        this.f9548c = aVar;
        this.f9549d = aVar2;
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
        O0.i iVarD1 = E0.a(O0.i.a.f14365a, kVar, this.f9546a).d1(new Y(kVar, null, false, this.f9547b, this.f9548c, this.f9549d));
        interfaceC6988n2.J();
        return iVarD1;
    }
}
