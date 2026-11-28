package L0;

import V.Z;
import V0.C2558y;
import V0.e0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p507z1.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11355a;

    public /* synthetic */ t(int i10) {
        this.f11355a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11355a) {
            case 0:
                return obj2;
            case 1:
                Z z10 = (Z) obj2;
                return p042bi.o.t(Integer.valueOf(z10.g()), Integer.valueOf(z10.h()));
            case 2:
                ((p027b3.c) obj).f35004f = ((Long) obj2).longValue();
                return Unit.f62964a;
            case 3:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                w wVar = (w) obj;
                e0 e0Var = (e0) obj2;
                return p042bi.o.p(H.a(new C2558y(e0Var.f23246a), H.f86263r, wVar), H.a(new U0.c(e0Var.f23247b), H.f86270z, wVar), Float.valueOf(e0Var.f23248c));
        }
    }
}
