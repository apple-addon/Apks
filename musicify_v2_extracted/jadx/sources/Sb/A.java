package Sb;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f19325b;

    public A(p308oi.a aVar, boolean z10) {
        this.f19324a = z10;
        this.f19325b = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(2020509589);
            p308oi.a<Unit> aVar = this.f19325b;
            boolean zO = interfaceC6988n2.O(aVar);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2326z(0, aVar);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            E.b(this.f19324a, 0L, (p308oi.a) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
