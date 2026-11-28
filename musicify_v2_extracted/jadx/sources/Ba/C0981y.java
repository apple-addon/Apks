package Ba;

import S.C2062f1;
import S.InterfaceC2050b1;
import S.T0;
import java.util.List;
import kotlin.Unit;
import p252m1.C5460n0;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ba.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0981y implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<C.d> f1210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f1211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f1212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p252m1.A f1213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f1214e;

    public C0981y(List list, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0, p252m1.A a10, InterfaceC7000t0 interfaceC7000t1) {
        this.f1210a = list;
        this.f1211b = aVar;
        this.f1212c = interfaceC7000t0;
        this.f1213d = a10;
        this.f1214e = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2;
        InterfaceC2050b1 remember = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(remember, "$this$remember");
        if ((iIntValue & 17) == 16 && interfaceC6988n3.j()) {
            interfaceC6988n3.I();
        } else {
            interfaceC6988n3.P(329039594);
            InterfaceC7000t0 interfaceC7000t0 = this.f1212c;
            O0.i.a aVar = O0.i.a.f14365a;
            List<C.d> list = this.f1210a;
            if (list == null) {
                interfaceC6988n2 = interfaceC6988n3;
            } else {
                int i10 = 0;
                for (Object obj : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    C.d dVar = (C.d) obj;
                    int i12 = i10;
                    C c10 = C.f988a;
                    E1 e10 = Rb.n.f17008c;
                    float f10 = ((p036bc.l) interfaceC6988n3.y(e10)).f35835u;
                    T0 t9 = new T0(f10, f10, f10, f10);
                    interfaceC6988n3.P(329052720);
                    j0 j0Var = j0.f1143a;
                    O0.i iVarD = j0.d(C2062f1.n(aVar, ((p036bc.l) interfaceC6988n3.y(e10)).f35834t), (l0) interfaceC7000t0.getValue());
                    interfaceC6988n3.P(329054325);
                    if (dVar.f1005d != null || i12 == 0) {
                        interfaceC6988n3.P(621020578);
                        boolean zO = interfaceC6988n3.O(dVar) | interfaceC6988n3.e(i12);
                        p252m1.A a10 = this.f1213d;
                        boolean zC = zO | interfaceC6988n3.C(a10);
                        Object objA = interfaceC6988n3.A();
                        if (zC || objA == InterfaceC6988n.a.f86081a) {
                            objA = new C0980x(dVar, i12, a10, this.f1214e);
                            interfaceC6988n3.t(objA);
                        }
                        interfaceC6988n3.J();
                        iVarD = C5460n0.a(iVarD, (p308oi.l) objA);
                    }
                    interfaceC6988n3.J();
                    interfaceC6988n3.J();
                    InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
                    c10.f(iVarD, t9, dVar.f1002a, p411u1.f.b(dVar.f1003b, interfaceC6988n3, 6), dVar.f1004c, dVar.f1006e, interfaceC6988n4, 1572864, 0);
                    interfaceC6988n3 = interfaceC6988n4;
                    i10 = i11;
                }
                interfaceC6988n2 = interfaceC6988n3;
                Unit unit = Unit.f62964a;
            }
            interfaceC6988n2.J();
            if (this.f1211b != null) {
                C c11 = C.f988a;
                E1 e11 = Rb.n.f17008c;
                float f11 = ((p036bc.l) interfaceC6988n2.y(e11)).f35835u;
                T0 t10 = new T0(f11, f11, f11, f11);
                j0 j0Var2 = j0.f1143a;
                c11.g(j0.d(C2062f1.n(aVar, ((p036bc.l) interfaceC6988n2.y(e11)).f35834t), (l0) interfaceC7000t0.getValue()), t10, this.f1211b, interfaceC6988n2, 3072);
            }
        }
        return Unit.f62964a;
    }
}
