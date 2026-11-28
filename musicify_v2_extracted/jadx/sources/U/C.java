package U;

import O.D0;
import kotlin.Pair;
import kotlin.Unit;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p446w0.D4;
import p446w0.M4;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21585b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f21584a = i10;
        this.f21585b = obj;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iX0;
        switch (this.f21584a) {
            case 0:
                InterfaceC2404d interfaceC2404d = (InterfaceC2404d) obj;
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC6988n.O(interfaceC2404d) ? 4 : 2;
                }
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ((H0.h) this.f21585b).invoke(interfaceC2404d, 0, interfaceC6988n, Integer.valueOf((iIntValue & 14) | 48));
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                InterfaceC5440d0 interfaceC5440d0 = (InterfaceC5440d0) obj;
                y0 y0VarZ = ((Z) obj2).z(((O1.a) obj3).f14391a);
                if (O1.f.e(Float.NaN, Float.NaN)) {
                    iX0 = ((M4) this.f21585b).f78395m == D0.Vertical ? y0VarZ.f65019a / 2 : y0VarZ.f65020b / 2;
                } else {
                    iX0 = interfaceC5440d0.x0(Float.NaN);
                }
                return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.G.o(new Pair(D4.f78061f, Integer.valueOf(iX0))), new U5.G(y0VarZ, 12));
        }
    }
}
