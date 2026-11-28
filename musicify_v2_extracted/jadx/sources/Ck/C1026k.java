package Ck;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import p173i1.C5058o;
import p506z0.C6967e1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1026k implements p308oi.q<O0.i, InterfaceC6988n, Integer, O0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f2365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f2366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1018c f2368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U0.c, Unit> f2369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p173i1.x, U0.c, Unit> f2370g;

    /* JADX WARN: Multi-variable type inference failed */
    public C1026k(Object obj, Q.k kVar, p308oi.a<Unit> aVar, boolean z10, InterfaceC1018c interfaceC1018c, p308oi.l<? super U0.c, Unit> lVar, p308oi.p<? super p173i1.x, ? super U0.c, Unit> pVar) {
        this.f2364a = obj;
        this.f2365b = kVar;
        this.f2366c = aVar;
        this.f2367d = z10;
        this.f2368e = interfaceC1018c;
        this.f2369f = lVar;
        this.f2370g = pVar;
    }

    @Override // p308oi.q
    public final O0.i invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
        O0.i composed = iVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        kotlin.jvm.internal.l.g(composed, "$this$composed");
        interfaceC6988n2.P(1321786060);
        Object objA = interfaceC6988n2.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            p506z0.S s10 = p506z0.V.f85954a;
            C6967e1 c6967e1 = new C6967e1(interfaceC6988n2.p());
            interfaceC6988n2.t(c6967e1);
            objA = c6967e1;
        }
        Nj.G g10 = (Nj.G) objA;
        interfaceC6988n2.P(-98757340);
        Object objA2 = interfaceC6988n2.A();
        if (objA2 == c0912a) {
            objA2 = C4.f.h(null);
            interfaceC6988n2.t(objA2);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
        Object objC = A.b.c(interfaceC6988n2, -98754771);
        if (objC == c0912a) {
            objC = C4.f.h(Boolean.FALSE);
            interfaceC6988n2.t(objC);
        }
        InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objC;
        interfaceC6988n2.J();
        interfaceC6988n2.P(-98752375);
        boolean zC = interfaceC6988n2.C(g10);
        Q.k kVar = this.f2365b;
        boolean zO = zC | interfaceC6988n2.O(kVar);
        p308oi.a<Unit> aVar = this.f2366c;
        boolean zO2 = zO | interfaceC6988n2.O(aVar);
        Object objA3 = interfaceC6988n2.A();
        if (zO2 || objA3 == c0912a) {
            objA3 = new C1019d(g10, this.f2365b, aVar, interfaceC7000t1, interfaceC7000t0);
            interfaceC6988n2.t(objA3);
        }
        interfaceC6988n2.J();
        Object obj = this.f2364a;
        p506z0.V.c(obj, (p308oi.l) objA3, interfaceC6988n2);
        boolean z10 = this.f2367d;
        Boolean boolValueOf = Boolean.valueOf(z10);
        interfaceC6988n2.P(-98737076);
        boolean zC2 = interfaceC6988n2.c(z10);
        InterfaceC1018c interfaceC1018c = this.f2368e;
        boolean zC3 = zC2 | interfaceC6988n2.C(interfaceC1018c) | interfaceC6988n2.C(g10) | interfaceC6988n2.O(kVar);
        p308oi.l<U0.c, Unit> lVar = this.f2369f;
        boolean zO3 = zC3 | interfaceC6988n2.O(lVar) | interfaceC6988n2.O(aVar);
        p308oi.p<p173i1.x, U0.c, Unit> pVar = this.f2370g;
        boolean zO4 = zO3 | interfaceC6988n2.O(pVar);
        Object objA4 = interfaceC6988n2.A();
        if (zO4 || objA4 == c0912a) {
            C1024i c1024i = new C1024i(this.f2367d, interfaceC1018c, pVar, lVar, interfaceC7000t1, g10, this.f2365b, interfaceC7000t0, aVar);
            interfaceC6988n2.t(c1024i);
            objA4 = c1024i;
        }
        interfaceC6988n2.J();
        C5058o c5058o = p173i1.M.f59444a;
        O0.i iVarD1 = composed.d1(new p173i1.L(obj, boolValueOf, null, (PointerInputEventHandler) objA4, 4));
        interfaceC6988n2.J();
        return iVarD1;
    }
}
