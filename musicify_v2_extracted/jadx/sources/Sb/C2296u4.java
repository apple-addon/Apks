package Sb;

import K.C1565w;
import O.C1768p;
import S.C2062f1;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2296u4 implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2241m4 f20501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.G f20502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1768p<C4> f20503c;

    public C2296u4(C2241m4 c2241m4, Nj.G g10, C1768p<C4> c1768p) {
        this.f20501a = c2241m4;
        this.f20502b = g10;
        this.f20503c = c1768p;
    }

    @Override // p308oi.q
    public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
        H.U AnimatedVisibility = u9;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
        O0.i.a aVar = O0.i.a.f14365a;
        C2241m4 c2241m4 = this.f20501a;
        O0.i iVarS = C2062f1.s(C1565w.b(aVar, c2241m4.f20318c, V0.a0.f23213a), c2241m4.f20319d);
        interfaceC6988n2.P(1707623945);
        Nj.G g10 = this.f20502b;
        boolean zC = interfaceC6988n2.C(g10);
        C1768p<C4> c1768p = this.f20503c;
        boolean zO = zC | interfaceC6988n2.O(c1768p) | interfaceC6988n2.O(c2241m4);
        Object objA = interfaceC6988n2.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new C2275r4(g10, c2241m4, c1768p, 0);
            interfaceC6988n2.t(objA);
        }
        interfaceC6988n2.J();
        p446w0.N1.b((p308oi.a) objA, iVarS, false, null, null, H0.i.c(887515317, true, new C2289t4(c2241m4, 0), interfaceC6988n2), interfaceC6988n2, 1572864, 60);
        return Unit.f62964a;
    }
}
