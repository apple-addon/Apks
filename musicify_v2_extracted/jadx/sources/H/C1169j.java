package H;

import kotlin.Unit;
import p506z0.D1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: H.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1169j extends kotlin.jvm.internal.n implements p308oi.q<U, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0.q<Object> f5809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r<Object> f5811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.r<InterfaceC1175m, Object, InterfaceC6988n, Integer, Unit> f5812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1169j(M0.q<Object> qVar, Object obj, r<Object> rVar, p308oi.r<? super InterfaceC1175m, Object, ? super InterfaceC6988n, ? super Integer, Unit> rVar2) {
        super(3);
        this.f5809a = qVar;
        this.f5810b = obj;
        this.f5811c = rVar;
        this.f5812d = rVar2;
    }

    @Override // p308oi.q
    public final Unit invoke(U u9, InterfaceC6988n interfaceC6988n, Integer num) {
        U u10 = u9;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n2.O(u10) : interfaceC6988n2.C(u10) ? 4 : 2;
        }
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            M0.q<Object> qVar = this.f5809a;
            boolean zO = interfaceC6988n2.O(qVar);
            Object obj = this.f5810b;
            boolean zC = zO | interfaceC6988n2.C(obj);
            r<Object> rVar = this.f5811c;
            boolean zC2 = zC | interfaceC6988n2.C(rVar);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC2 || objA == c0912a) {
                objA = new C1167i(qVar, obj, rVar);
                interfaceC6988n2.t(objA);
            }
            p506z0.V.c(u10, (p308oi.l) objA, interfaceC6988n2);
            F.K<Object, D1<O1.l>> k10 = rVar.f5858e;
            kotlin.jvm.internal.l.e(u10, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
            k10.m(obj, ((V) u10).f5702b);
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = new C1177n(u10);
                interfaceC6988n2.t(objA2);
            }
            this.f5812d.invoke((C1177n) objA2, obj, interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
