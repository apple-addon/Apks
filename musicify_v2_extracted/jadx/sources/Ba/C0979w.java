package Ba;

import S.C2062f1;
import S.T0;
import kotlin.Unit;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ba.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0979w implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p025b1.d f1202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f1203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f1204c;

    public C0979w(p025b1.d dVar, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f1202a = dVar;
        this.f1203b = aVar;
        this.f1204c = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C c10 = C.f988a;
            E1 e10 = Rb.n.f17008c;
            float f10 = ((p036bc.l) interfaceC6988n2.y(e10)).f35835u;
            T0 t9 = new T0(f10, f10, f10, f10);
            j0 j0Var = j0.f1143a;
            c10.c(j0.d(C2062f1.n(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(e10)).f35834t), (l0) this.f1204c.getValue()), t9, this.f1202a, this.f1203b, interfaceC6988n2, 24576);
        }
        return Unit.f62964a;
    }
}
