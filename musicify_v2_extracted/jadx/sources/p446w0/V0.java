package p446w0;

import Ck.V;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f78676b;

    public /* synthetic */ V0(Object obj, int i10) {
        this.f78675a = i10;
        this.f78676b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f78675a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    S5.b((String) this.f78676b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
                } else {
                    interfaceC6988n.I();
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (interfaceC6988n2.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    N4 n10 = (N4) this.f78676b;
                    boolean zO = interfaceC6988n2.O(n10);
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        objA = new V(n10, 10);
                        interfaceC6988n2.t(objA);
                    }
                    N1.b((a) objA, null, false, null, null, C6512v0.f79863a, interfaceC6988n2, 1572864, 62);
                } else {
                    interfaceC6988n2.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
