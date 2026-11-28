package Ba;

import java.util.ArrayList;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f1027b;

    public I(ArrayList arrayList, InterfaceC7000t0 interfaceC7000t0) {
        this.f1026a = arrayList;
        this.f1027b = interfaceC7000t0;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A AppleMaterialDropdownMenu = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(AppleMaterialDropdownMenu, "$this$AppleMaterialDropdownMenu");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            for (C.d dVar : this.f1026a) {
                H0.h hVarC = H0.i.c(1941159963, true, new G(dVar), interfaceC6988n2);
                interfaceC6988n2.P(-1911751081);
                boolean zO = interfaceC6988n2.O(dVar);
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f1027b;
                boolean zO2 = zO | interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new F(dVar, 0, interfaceC7000t0);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p446w0.r.b(hVarC, (p308oi.a) objA, null, H0.i.c(1304280952, true, new H(dVar), interfaceC6988n2), false, null, null, interfaceC6988n2, 3078, 500);
            }
        }
        return Unit.f62964a;
    }
}
