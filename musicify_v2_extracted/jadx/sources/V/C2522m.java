package V;

import O4.C1813x;
import W.y0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: V.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2522m extends W.r<C2518i> implements M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2521l f23144d = new C2521l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f23145a = new S(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0<C2518i> f23146b = new y0<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23147c;

    public C2522m(p308oi.l<? super M, Unit> lVar) {
        lVar.invoke(this);
    }

    @Override // V.M
    public final void a(Object obj, p308oi.l lVar, final H0.h hVar) {
        this.f23146b.a(1, new C2518i(obj != null ? new D0.b(obj, 2) : null, new C2519j(lVar, 0), new C1813x(3), new H0.h(-291643851, new p308oi.r() { // from class: V.k
            @Override // p308oi.r
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                InterfaceC2530v interfaceC2530v = (InterfaceC2530v) obj2;
                ((Integer) obj3).getClass();
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC6988n.O(interfaceC2530v) ? 4 : 2;
                }
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 131) != 130)) {
                    hVar.invoke(interfaceC2530v, interfaceC6988n, Integer.valueOf(iIntValue & 14));
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            }
        }, true)));
        this.f23147c = true;
    }

    @Override // V.M
    public final void h(int i10, p308oi.l lVar, p308oi.p pVar, p308oi.l lVar2, H0.h hVar) {
        this.f23146b.a(i10, new C2518i(lVar, pVar == null ? f23144d : pVar, lVar2, hVar));
        if (pVar != null) {
            this.f23147c = true;
        }
    }

    @Override // W.r
    public final y0 i() {
        return this.f23146b;
    }
}
