package U;

import K.C1525b0;
import W.y0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: U.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2411k extends W.r<C2408h> implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0<C2408h> f21669a = new y0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F.A f21670b;

    public C2411k(p308oi.l<? super E, Unit> lVar) {
        lVar.invoke(this);
    }

    @Override // U.E
    public final void b(int i10, p308oi.l lVar, p308oi.l lVar2, H0.h hVar) {
        this.f21669a.a(i10, new C2408h(lVar, lVar2, hVar));
    }

    @Override // U.E
    public final void e(String str, final H0.h hVar) {
        F.A a10 = this.f21670b;
        if (a10 == null) {
            a10 = new F.A();
            this.f21670b = a10;
        }
        y0<C2408h> y0Var = this.f21669a;
        a10.e(y0Var.f24646b);
        final int i10 = y0Var.f24646b;
        g(str, null, new H0.h(-1588696110, new p308oi.q() { // from class: U.j
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                InterfaceC2404d interfaceC2404d = (InterfaceC2404d) obj;
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC6988n.O(interfaceC2404d) ? 4 : 2;
                }
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 19) != 18)) {
                    hVar.invoke(interfaceC2404d, Integer.valueOf(i10), interfaceC6988n, Integer.valueOf(iIntValue & 14));
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            }
        }, true));
    }

    @Override // U.E
    public final void g(Object obj, String str, final p308oi.q qVar) {
        this.f21669a.a(1, new C2408h(obj != null ? new D0.b(obj, 2) : null, new C1525b0(str, 2), new H0.h(-857469575, new p308oi.r() { // from class: U.i
            @Override // p308oi.r
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                InterfaceC2404d interfaceC2404d = (InterfaceC2404d) obj2;
                ((Integer) obj3).intValue();
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC6988n.O(interfaceC2404d) ? 4 : 2;
                }
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 131) != 130)) {
                    qVar.invoke(interfaceC2404d, interfaceC6988n, Integer.valueOf(iIntValue & 14));
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            }
        }, true)));
    }

    @Override // W.r
    public final y0 i() {
        return this.f21669a;
    }
}
