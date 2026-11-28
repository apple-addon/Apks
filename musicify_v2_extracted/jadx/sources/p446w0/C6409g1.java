package p446w0;

import I.C1265t0;
import T0.A;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p331q0.C5750b0;
import p466x0.M;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6409g1 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6472p1 f79155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M f79156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0 f79157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F0 f79158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f79159e;

    public C6409g1(C6472p1 c6472p1, M m10, H0 h3, F0 f10, A a10) {
        this.f79155a = c6472p1;
        this.f79156b = m10;
        this.f79157c = h3;
        this.f79158d = f10;
        this.f79159e = a10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C6472p1 c6472p1 = this.f79155a;
            Long lD = c6472p1.d();
            Long lC = c6472p1.c();
            long jB = c6472p1.b();
            int iA = c6472p1.a();
            boolean zO = interfaceC6988n2.O(c6472p1);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new C5750b0(c6472p1, 2);
                interfaceC6988n2.t(objA);
            }
            p pVar = (p) objA;
            boolean zO2 = interfaceC6988n2.O(c6472p1);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new C1265t0(c6472p1, 9);
                interfaceC6988n2.t(objA2);
            }
            C6416h1.c(lD, lC, jB, iA, pVar, (l) objA2, this.f79156b, c6472p1.f79581a, this.f79157c, (Z3) c6472p1.f79584d.getValue(), this.f79158d, this.f79159e, interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
